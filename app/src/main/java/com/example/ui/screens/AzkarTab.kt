package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.AzkarCategory
import com.example.data.AzkarItem
import com.example.data.AzkarLibrary
import com.example.ui.theme.LocalIsIslamicArtTheme
import com.example.viewmodel.PrayerViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun todayDateKey(): String {
    return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
}

private fun iconForAzkar(iconName: String): ImageVector = when (iconName) {
    "WbSunny" -> Icons.Default.WbSunny
    "NightsStay" -> Icons.Default.NightsStay
    "TaskAlt" -> Icons.Default.TaskAlt
    "Bedtime" -> Icons.Default.Bedtime
    "AlarmOn" -> Icons.Default.AlarmOn
    "Mosque" -> Icons.Default.Mosque
    "NotificationsActive" -> Icons.Default.NotificationsActive
    "WaterDrop" -> Icons.Default.WaterDrop
    "Home" -> Icons.Default.Home
    "Restaurant" -> Icons.Default.Restaurant
    "CleanHands" -> Icons.Default.CleanHands
    "FlightTakeoff" -> Icons.Default.FlightTakeoff
    "SelfImprovement" -> Icons.Default.SelfImprovement
    "Favorite" -> Icons.Default.Favorite
    "AutoAwesome" -> Icons.Default.AutoAwesome
    "Healing" -> Icons.Default.Healing
    "Cloud" -> Icons.Default.Cloud
    "AccountBalance" -> Icons.Default.AccountBalance
    "BrightnessHigh" -> Icons.Default.BrightnessHigh
    "MenuBook" -> Icons.Default.MenuBook
    else -> Icons.Default.VolunteerActivism
}

@Composable
fun AzkarTab(
    viewModel: PrayerViewModel,
    context: Context
) {
    val appLang by viewModel.appLang.collectAsStateWithLifecycle()
    val isIslamicArt = LocalIsIslamicArtTheme.current
    val prefs = remember { context.getSharedPreferences("azkar_daily_prefs", Context.MODE_PRIVATE) }
    val dateKey = remember { todayDateKey() }

    // Clear old days' counts once per day so daily Azkar start fresh
    LaunchedEffect(dateKey) {
        val lastDate = prefs.getString("last_date", null)
        if (lastDate != dateKey) {
            prefs.edit().clear().putString("last_date", dateKey).apply()
        }
    }

    var activeCategory by remember { mutableStateOf<AzkarCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedGroup by remember { mutableStateOf("all") }
    var showTasbihDialog by remember { mutableStateOf(false) }
    var progressVersion by remember { mutableIntStateOf(0) }

    fun getCompletedCountForCategory(category: AzkarCategory): Int {
        var done = 0
        category.items.forEachIndexed { idx, item ->
            val left = prefs.getInt("${dateKey}_${category.id}_$idx", item.count)
            if (left <= 0) done++
        }
        return done
    }

    if (showTasbihDialog) {
        TasbihCounterDialog(
            appLang = appLang,
            onDismiss = { showTasbihDialog = false }
        )
    }

    AnimatedContent(
        targetState = activeCategory,
        transitionSpec = {
            if (targetState != null) {
                slideInHorizontally(initialOffsetX = { it }) + fadeIn() togetherWith
                        slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut()
            } else {
                slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn() togetherWith
                        slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            }
        },
        label = "azkar_navigation"
    ) { category ->
        if (category != null) {
            BackHandler {
                progressVersion++
                activeCategory = null
            }
            AzkarDetailScreen(
                category = category,
                appLang = appLang,
                context = context,
                prefs = prefs,
                dateKey = dateKey,
                onProgressChanged = { progressVersion++ },
                onBack = {
                    progressVersion++
                    activeCategory = null
                }
            )
        } else {
            val totalCompleted = remember(progressVersion, dateKey) {
                AzkarLibrary.categories.sumOf { getCompletedCountForCategory(it) }
            }
            val totalItems = AzkarLibrary.totalAzkarCount
            val overallProgress = if (totalItems > 0) totalCompleted.toFloat() / totalItems.toFloat() else 0f

            val filteredCategories by remember(searchQuery, selectedGroup) {
                derivedStateOf {
                    val q = searchQuery.trim().lowercase()
                    AzkarLibrary.categories.filter { cat ->
                        val matchesGroup = selectedGroup == "all" || cat.group == selectedGroup
                        if (!matchesGroup) return@filter false
                        if (q.isEmpty()) return@filter true
                        cat.titleAr.contains(q, ignoreCase = true) ||
                                cat.titleEn.lowercase().contains(q) ||
                                cat.titleFr.lowercase().contains(q) ||
                                cat.items.any { item ->
                                    item.text.contains(q, ignoreCase = true) ||
                                            item.benefit.contains(q, ignoreCase = true) ||
                                            item.translation.lowercase().contains(q)
                                }
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp)
            ) {
                // Header Banner with Daily Progress
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            1.dp,
                            if (isIslamicArt) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = when (appLang) {
                                            "FR" -> "Azkar & Hisn al-Muslim"
                                            "EN" -> "Azkar & Remembrance"
                                            else -> "الأذكار وحصن المسلم"
                                        },
                                        fontSize = 23.sp,
                                        fontWeight = FontWeight.Black,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.testTag("azkar_header")
                                    )
                                    Text(
                                        text = if (appLang == "AR") {
                                            "${AzkarLibrary.categories.size} تصنيفاً • $totalItems ذِكْراً ودعاءً كاملاً"
                                        } else {
                                            "${AzkarLibrary.categories.size} categories • $totalItems complete supplications"
                                        },
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.VolunteerActivism,
                                        contentDescription = "Azkar",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }

                            // Daily progress bar
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = if (appLang == "AR") "إنجاز أذكار اليوم" else "Today's Progress",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "$totalCompleted / $totalItems",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { overallProgress.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            }

                            // Electronic Tasbih quick launch button
                            Button(
                                onClick = { showTasbihDialog = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("open_tasbih_btn"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.TouchApp,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when (appLang) {
                                        "FR" -> "Ouvrir le Tasbih électronique"
                                        "EN" -> "Open Electronic Tasbih"
                                        else -> "المسبحة الإلكترونية"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                // Search bar
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text(
                                text = when (appLang) {
                                    "FR" -> "Rechercher dans les azkar..."
                                    "EN" -> "Search azkar and duas..."
                                    else -> "ابحث في جميع الأذكار والأدعية..."
                                },
                                fontSize = 13.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("azkar_search_input")
                    )
                }

                // Category Group Filter Chips
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val groups = listOf(
                            "all" to (if (appLang == "AR") "الكل (${AzkarLibrary.categories.size})" else "All"),
                            "daily" to (if (appLang == "AR") "أذكار يومية" else "Daily"),
                            "worship" to (if (appLang == "AR") "العبادات" else "Worship"),
                            "life" to (if (appLang == "AR") "الحياة اليومية" else "Everyday"),
                            "dua" to (if (appLang == "AR") "الأدعية" else "Duas")
                        )
                        groups.forEach { (id, label) ->
                            FilterChip(
                                selected = selectedGroup == id,
                                onClick = { selectedGroup = id },
                                label = {
                                    Text(
                                        text = label,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                },
                                modifier = Modifier.testTag("azkar_group_$id")
                            )
                        }
                    }
                }

                if (filteredCategories.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SearchOff,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(36.dp)
                                )
                                Text(
                                    text = if (appLang == "AR") "لا توجد أذكار مطابقة للبحث." else "No matching azkar found.",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                } else {
                    items(filteredCategories, key = { it.id }) { cat ->
                        val completed = remember(progressVersion, dateKey, cat.id) {
                            getCompletedCountForCategory(cat)
                        }
                        val total = cat.items.size
                        val isAllDone = completed >= total && total > 0
                        val catProgress = if (total > 0) completed.toFloat() / total.toFloat() else 0f

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { activeCategory = cat }
                                .testTag("azkar_cat_${cat.id}"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isAllDone) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                } else MaterialTheme.colorScheme.surface
                            ),
                            border = BorderStroke(
                                width = if (isAllDone) 1.5.dp else 1.dp,
                                color = if (isAllDone) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(46.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .background(
                                                if (isAllDone) MaterialTheme.colorScheme.primary
                                                else MaterialTheme.colorScheme.primaryContainer
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (isAllDone) Icons.Default.Check else iconForAzkar(cat.iconName),
                                            contentDescription = cat.titleAr,
                                            tint = if (isAllDone) MaterialTheme.colorScheme.onPrimary
                                            else MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (appLang == "AR") cat.titleAr
                                            else if (appLang == "FR") cat.titleFr
                                            else cat.titleEn,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = if (appLang == "AR") "${cat.titleEn} • $total ذِكْر"
                                            else "${cat.titleAr} • $total items",
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (isAllDone) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.primaryContainer
                                    ) {
                                        Text(
                                            text = "$completed/$total",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isAllDone) MaterialTheme.colorScheme.onPrimary
                                            else MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                if (completed > 0) {
                                    LinearProgressIndicator(
                                        progress = { catProgress.coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(4.dp)
                                            .clip(RoundedCornerShape(2.dp)),
                                        color = MaterialTheme.colorScheme.primary,
                                        trackColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AzkarDetailScreen(
    category: AzkarCategory,
    appLang: String,
    context: Context,
    prefs: android.content.SharedPreferences,
    dateKey: String,
    onProgressChanged: () -> Unit,
    onBack: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var fontSize by remember { mutableFloatStateOf(20f) }

    val remainingCounts = remember(category.id, dateKey) {
        mutableStateMapOf<Int, Int>().apply {
            category.items.forEachIndexed { index, item ->
                put(index, prefs.getInt("${dateKey}_${category.id}_$index", item.count))
            }
        }
    }

    val completedItems = category.items.indices.count { (remainingCounts[it] ?: 1) <= 0 }
    val progress = if (category.items.isNotEmpty()) {
        completedItems.toFloat() / category.items.size.toFloat()
    } else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("azkar_detail_back_btn")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (appLang == "AR") category.titleAr
                    else if (appLang == "FR") category.titleFr
                    else category.titleEn,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (appLang == "AR") "مكتمل: $completedItems من ${category.items.size}"
                    else "Completed: $completedItems of ${category.items.size}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = { if (fontSize > 15f) fontSize -= 2f }) {
                Text("A-", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = { if (fontSize < 32f) fontSize += 2f }) {
                Text("A+", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
            IconButton(
                onClick = {
                    val editor = prefs.edit()
                    category.items.forEachIndexed { idx, item ->
                        remainingCounts[idx] = item.count
                        editor.putInt("${dateKey}_${category.id}_$idx", item.count)
                    }
                    editor.apply()
                    onProgressChanged()
                    Toast.makeText(
                        context,
                        if (appLang == "AR") "تمت إعادة تعيين عدّادات الأذكار" else "Counters reset",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                modifier = Modifier.testTag("azkar_reset_all_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reset all",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primaryContainer
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 36.dp)
        ) {
            items(category.items.size) { index ->
                val item: AzkarItem = category.items[index]
                val left = remainingCounts[index] ?: item.count
                val isCompleted = left <= 0

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (left > 0) {
                                val nextVal = left - 1
                                remainingCounts[index] = nextVal
                                prefs.edit().putInt("${dateKey}_${category.id}_$index", nextVal).apply()
                                haptic.performHapticFeedback(
                                    if (nextVal == 0) HapticFeedbackType.LongPress
                                    else HapticFeedbackType.TextHandleMove
                                )
                                onProgressChanged()
                            }
                        }
                        .testTag("azkar_card_${category.id}_$index"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCompleted) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                        else MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(
                        width = if (isCompleted) 1.5.dp else 1.dp,
                        color = if (isCompleted) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Top meta row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isCompleted) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = if (isCompleted) {
                                        if (appLang == "AR") "مكتمل ✓" else "Done ✓"
                                    } else {
                                        if (appLang == "AR") "المتبقي: $left / ${item.count}" else "$left / ${item.count}"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCompleted) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (left != item.count) {
                                    IconButton(
                                        onClick = {
                                            remainingCounts[index] = item.count
                                            prefs.edit().putInt("${dateKey}_${category.id}_$index", item.count).apply()
                                            onProgressChanged()
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.Undo,
                                            contentDescription = "Reset item",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = {
                                        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        cm.setPrimaryClip(ClipData.newPlainText("Dhikr", item.text))
                                        Toast.makeText(
                                            context,
                                            if (appLang == "AR") "تم نسخ الذِّكر" else "Copied",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val shareText = buildString {
                                            append(item.text)
                                            if (item.benefit.isNotEmpty()) append("\n\n${item.benefit}")
                                            if (item.source.isNotEmpty()) append("\n(${item.source})")
                                        }
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, category.titleAr))
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = "Share",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        // Arabic Dhikr Text
                        Text(
                            text = item.text,
                            fontSize = fontSize.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Right,
                            lineHeight = (fontSize * 1.65f).sp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        // English translation if non-Arabic or helpful
                        if (item.translation.isNotEmpty() && appLang != "AR") {
                            Text(
                                text = item.translation,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 18.sp,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        // Benefit & Source Box
                        if (item.benefit.isNotEmpty() || item.source.isNotEmpty()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    if (item.benefit.isNotEmpty()) {
                                        Text(
                                            text = item.benefit,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            lineHeight = 17.sp
                                        )
                                    }
                                    if (item.source.isNotEmpty()) {
                                        Text(
                                            text = "المصدر: ${item.source}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }

                        // Interactive Counter Button
                        Button(
                            onClick = {
                                if (left > 0) {
                                    val nextVal = left - 1
                                    remainingCounts[index] = nextVal
                                    prefs.edit().putInt("${dateKey}_${category.id}_$index", nextVal).apply()
                                    haptic.performHapticFeedback(
                                        if (nextVal == 0) HapticFeedbackType.LongPress
                                        else HapticFeedbackType.TextHandleMove
                                    )
                                    onProgressChanged()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isCompleted) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                                else MaterialTheme.colorScheme.primary,
                                contentColor = if (isCompleted) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            if (isCompleted) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "AR") "تقبّل الله منك" else "Completed",
                                    fontWeight = FontWeight.Bold
                                )
                            } else {
                                Text(
                                    text = if (appLang == "AR") "اضغط للتكرار ($left)" else "Tap to count ($left left)",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TasbihCounterDialog(
    appLang: String,
    onDismiss: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var phraseIdx by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(AzkarLibrary.tasbihPhrases[0].defaultTarget) }
    var count by remember { mutableIntStateOf(0) }
    val phrase = AzkarLibrary.tasbihPhrases[phraseIdx]
    val progress = if (target > 0) (count.toFloat() / target.toFloat()).coerceIn(0f, 1f) else 0f

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (appLang == "AR") "المسبحة الإلكترونية" else "Electronic Tasbih",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                // Phrase Selector chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AzkarLibrary.tasbihPhrases.forEachIndexed { idx, p ->
                        FilterChip(
                            selected = idx == phraseIdx,
                            onClick = {
                                phraseIdx = idx
                                target = p.defaultTarget
                                count = 0
                            },
                            label = { Text(p.arabic, fontSize = 12.sp, maxLines = 1) }
                        )
                    }
                }

                // Selected phrase display
                Text(
                    text = phrase.arabic,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
                if (appLang != "AR") {
                    Text(
                        text = phrase.translation,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                // Big Circular Tap Counter
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
                        .clickable {
                            count++
                            haptic.performHapticFeedback(
                                if (target > 0 && count == target) HapticFeedbackType.LongPress
                                else HapticFeedbackType.TextHandleMove
                            )
                        }
                        .testTag("tasbih_tap_circle"),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { if (target > 0) progress else 1f },
                        modifier = Modifier.fillMaxSize(),
                        strokeWidth = 8.dp,
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = count.toString(),
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (target > 0) "/ $target" else "∞",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Target selector + Reset
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf(33, 100, 0).forEach { tVal ->
                        FilterChip(
                            selected = target == tVal,
                            onClick = { target = tVal },
                            label = { Text(if (tVal == 0) "∞" else "$tVal") }
                        )
                    }
                    IconButton(onClick = { count = 0 }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset counter",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

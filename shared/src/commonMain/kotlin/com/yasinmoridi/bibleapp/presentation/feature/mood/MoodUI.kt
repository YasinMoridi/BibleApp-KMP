package com.yasinmoridi.bibleapp.presentation.feature.mood

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yasinmoridi.bibleapp.presentation.core.components.BottomNavBar
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.UIStrings

@Composable
fun MoodUI(
    onBack: () -> Unit,
    onNavigate: (Int) -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar(activeIndex = 0, onNavigate = onNavigate) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BibleTheme.colors.appBackground)
                .padding(paddingValues)
                .statusBarsPadding()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = UIStrings.BACK,
                        tint = AppColor.YELLOW_600
                    )
                }
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    tint = AppColor.YELLOW_600,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Check-in Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(24.dp))
                    .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(24.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = UIStrings.YOU_HAVE_COMPLETED,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = UIStrings.YOUR_CHECK_IN,
                    color = AppColor.YELLOW_600,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = UIStrings.APRIL_2026,
                    color = BibleTheme.colors.secondaryText,
                    fontSize = 9.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val days = listOf("SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT")
                    days.forEach { day ->
                        Text(
                            text = day,
                            color = BibleTheme.colors.secondaryText,
                            fontSize = 7.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val dates = listOf(13, 14, 15, 16, 17, 18, 19)
                    dates.forEachIndexed { index, date ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .padding(4.dp)
                                .background(
                                    if (index < 4) AppColor.YELLOW_600 else Color.Transparent,
                                    CircleShape
                                )
                                .border(
                                    1.dp,
                                    if (index < 4) Color.Transparent else BibleTheme.colors.border,
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = date.toString(),
                                color = if (index < 4) Color.White else BibleTheme.colors.primaryText,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Mood Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(BibleTheme.colors.morningBg, RoundedCornerShape(24.dp))
                    .border(1.dp, BibleTheme.colors.morningIcon.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "😊", fontSize = 28.sp)
                Text(
                    text = UIStrings.HAPPY,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = UIStrings.TODAY_MOOD,
                    color = BibleTheme.colors.secondaryText,
                    fontSize = 9.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Daily Reading Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Book,
                        contentDescription = null,
                        tint = AppColor.YELLOW_600,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = UIStrings.DAILY_READING_15,
                        color = AppColor.YELLOW_600,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                val readings = listOf(
                    "John 4:8-9" to true,
                    "John 13:35" to true,
                    "John 13:35" to false,
                    "John 13:35" to false,
                    "John 13:35" to false,
                    "1 Corinthians 13" to false,
                    "John 4:8-9" to false,
                    "John 4:8-9" to false
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(readings) { (ref, done) ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(
                                        if (done) AppColor.YELLOW_600 else Color.Transparent,
                                        RoundedCornerShape(2.dp)
                                    )
                                    .border(
                                        1.dp,
                                        if (done) Color.Transparent else BibleTheme.colors.border,
                                        RoundedCornerShape(2.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (done) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(8.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = ref,
                                color = BibleTheme.colors.secondaryText,
                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

package com.yasinmoridi.bibleapp.presentation.feature.journey

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpCenter
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yasinmoridi.bibleapp.presentation.core.components.BottomNavBar
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.UIStrings

@Composable
fun FaithJourneyUI(
    onNavigate: (Int) -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar(activeIndex = 3, onNavigate = onNavigate) }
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
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = UIStrings.FAITH_JOURNEY,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null,
                    tint = BibleTheme.colors.secondaryText,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Achievement Card
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(BibleTheme.colors.card2, RoundedCornerShape(24.dp))
                    .border(1.dp, AppColor.YELLOW_600.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(AppColor.YELLOW_600, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = UIStrings.FIRST_STEP_IN_FAITH,
                        color = BibleTheme.colors.primaryText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = UIStrings.BEGUN_JOURNEY,
                        color = BibleTheme.colors.secondaryText,
                        fontSize = 9.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Explore Scripture Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = UIStrings.EXPLORE_SCRIPTURE,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "(Instead of Learning Bible)",
                    color = BibleTheme.colors.secondaryText,
                    fontSize = 8.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                val exploreItems = listOf<Pair<ImageVector, String>>(
                    Icons.Default.CalendarToday to UIStrings.CALENDAR,
                    Icons.Default.Headphones to UIStrings.AUDIO,
                    Icons.Default.GridOn to UIStrings.CROSSWORD,
                    Icons.AutoMirrored.Filled.HelpCenter to UIStrings.DID_YOU_KNOW,
                    Icons.AutoMirrored.Filled.VolumeUp to UIStrings.SOUND,
                    Icons.Default.WbSunny to UIStrings.LIGHT,
                    Icons.Default.Settings to UIStrings.SETTINGS,
                    Icons.Default.Public to UIStrings.LANGUAGE
                )


                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.height(160.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(exploreItems) { (icon, label) ->
                        ExploreItem(icon, label)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // My Notes Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = UIStrings.MY_NOTES,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    NoteAction(Icons.Default.TextFields, UIStrings.NOTES_FONT, Modifier.weight(1f))
                    NoteAction(Icons.Default.Bookmark, UIStrings.SAVED, Modifier.weight(1f))
                    NoteAction(Icons.Default.HistoryEdu, UIStrings.HIGHLIGHTS, Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Study Progress Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = UIStrings.STUDY_PROGRESS,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(24.dp))
                        .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(24.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(AppColor.YELLOW_600.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = null,
                            tint = AppColor.YELLOW_600,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = UIStrings.NO_ACTIVITY,
                            color = BibleTheme.colors.primaryText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = UIStrings.BEGIN_BIBLE_JOURNEY,
                            color = BibleTheme.colors.secondaryText,
                            fontSize = 9.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ExploreItem(icon: ImageVector, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(14.dp))
                .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AppColor.YELLOW_600,
                modifier = Modifier.size(18.dp)
            )
        }
        Text(
            text = label,
            color = BibleTheme.colors.secondaryText,
            fontSize = 8.sp,
            textAlign = TextAlign.Center,
            lineHeight = 10.sp
        )
    }
}

@Composable
fun NoteAction(icon: ImageVector, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(14.dp))
            .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(14.dp))
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppColor.YELLOW_600,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = label,
            color = BibleTheme.colors.secondaryText,
            fontSize = 9.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

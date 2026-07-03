package com.yasinmoridi.bibleapp.presentation.feature.bible

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.automirrored.filled.VolumeUp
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
fun BibleUI(
    onBack: () -> Unit,
    onNavigate: (Int) -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar(activeIndex = 1, onNavigate = onNavigate) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BibleTheme.colors.quizCardBg)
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

                Text(
                    text = UIStrings.BIBLE,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = null,
                    tint = AppColor.YELLOW_600,
                    modifier = Modifier.size(20.dp)
                )
            }

            HorizontalDivider(color = BibleTheme.colors.border)

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = UIStrings.GENESIS_1,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                val verses = listOf(
                    1 to UIStrings.VERSE_1,
                    2 to UIStrings.VERSE_2,
                    3 to UIStrings.VERSE_3,
                    4 to UIStrings.VERSE_4,
                    5 to UIStrings.VERSE_5
                )

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(verses) { (number, text) ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = number.toString(),
                                color = AppColor.YELLOW_600,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(18.dp).padding(top = 2.dp)
                            )
                            Text(
                                text = text,
                                color = BibleTheme.colors.secondaryText,
                                fontSize = 11.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { /* Read more */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppColor.YELLOW_600, CircleShape),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = AppColor.YELLOW_600
                    ),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    Text(
                        text = UIStrings.READ_MORE,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

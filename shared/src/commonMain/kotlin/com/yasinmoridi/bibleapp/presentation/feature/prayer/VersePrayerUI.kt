package com.yasinmoridi.bibleapp.presentation.feature.prayer

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.UIStrings

@Composable
fun VersePrayerUI(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BibleTheme.colors.appBackground)
            .statusBarsPadding()
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            HeaderIcon(Icons.Default.Close, onClick = onBack)
            HeaderIcon(Icons.Default.MusicNote, tint = AppColor.YELLOW_600)
        }

        // Verse Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(24.dp))
                .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(24.dp))
                .padding(16.dp)
        ) {
            Text(
                text = UIStrings.VERSE_OF_THE_DAY,
                color = AppColor.YELLOW_600,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = UIStrings.JEREMIAH,
                color = BibleTheme.colors.secondaryText,
                fontSize = 9.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = UIStrings.HOME_VERSE,
                color = BibleTheme.colors.primaryText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                fontStyle = FontStyle.Italic,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionIconSmall(Icons.Default.MusicNote)
                ActionIconSmall(Icons.Default.Refresh)
                ActionIconSmall(Icons.AutoMirrored.Filled.VolumeUp)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Morning Pray Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = null,
                    tint = AppColor.YELLOW_600,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = UIStrings.MORNING_PRAY,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(24.dp))
                    .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(24.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = UIStrings.AMEN_TEXT,
                    color = BibleTheme.colors.secondaryText,
                    fontSize = 11.sp,
                    lineHeight = 20.sp
                )
                
                Text(
                    text = UIStrings.AMEN,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 12.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { /* Amen */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColor.YELLOW_600),
                    shape = CircleShape
                ) {
                    Text(
                        text = UIStrings.AMEN,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderIcon(
    icon: ImageVector,
    tint: Color = BibleTheme.colors.secondaryText,
    onClick: () -> Unit = {}
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(36.dp)
            .background(BibleTheme.colors.quizCardBg, CircleShape)
            .border(1.dp, BibleTheme.colors.border, CircleShape)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
fun ActionIconSmall(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(AppColor.YELLOW_600.copy(alpha = 0.15f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppColor.YELLOW_600,
            modifier = Modifier.size(14.dp)
        )
    }
}

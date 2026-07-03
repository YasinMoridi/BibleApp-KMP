package com.yasinmoridi.bibleapp.presentation.feature.home

import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bibleapp.shared.generated.resources.Res
import bibleapp.shared.generated.resources.img_header
import com.yasinmoridi.bibleapp.presentation.core.components.BottomNavBar
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.AppColor.PURPLE_600
import com.yasinmoridi.bibleapp.utils.AppColor.YELLOW_600
import com.yasinmoridi.bibleapp.utils.UIStrings
import org.jetbrains.compose.resources.painterResource

@Composable
fun HomeUI(
    onDetailClick: (String) -> Unit,
    onQuizClick: () -> Unit,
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
        ) {
            // Header Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            ) {
                Image(
                    painter = painterResource(Res.drawable.img_header),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Gradient Overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0x590A182C),
                                    Color(0xB30A182C)
                                )
                            )
                        )
                )

                // Top Right Quiz/Grid Icon
                IconButton(
                    onClick = onQuizClick,
                    modifier = Modifier
                        .padding(top = 40.dp, end = 16.dp)
                        .size(32.dp)
                        .background(Color.White.copy(alpha = 0.18f), RoundedCornerShape(8.dp))
                        .align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.Quiz,
                        contentDescription = "Quiz",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }

                // Bottom Verse Section
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp, start = 16.dp, end = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = UIStrings.DAY_1,
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = UIStrings.HOME_VERSE,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Italic,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = UIStrings.JEREMIAH,
                        color = Color.White.copy(alpha = 0.55f),
                        fontSize = 10.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Action Icons
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionIcon(Icons.Default.Refresh)
                        ActionIcon(Icons.Default.MusicNote)
                        ActionIcon(Icons.AutoMirrored.Filled.VolumeUp)
                    }

                }
            }

            // Main Content Section
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PrayCard(
                    icon = Icons.Default.WbSunny,
                    title = UIStrings.MORNING_PRAY,
                    subtitle = UIStrings.START_WITH_VERSE,
                    backgroundColor = BibleTheme.colors.morningCardBg,
                    mainColor = YELLOW_600,
                    onClick = { onDetailClick(UIStrings.MORNING_PRAY) }
                )

                PrayCard(
                    icon = Icons.Default.NightsStay,
                    title = UIStrings.EVENING_PRAY,
                    subtitle = UIStrings.START_WITH_VERSE,
                    backgroundColor = BibleTheme.colors.eveningCardBg,
                    mainColor = PURPLE_600,
                    onClick = { onDetailClick(UIStrings.EVENING_PRAY) }
                )
            }
        }
    }
}

@Composable
fun ActionIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .background(Color.White.copy(alpha = 0.2f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(14.dp)
        )
    }
}

@Composable
fun PrayCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    backgroundColor: Color,
    mainColor: Color,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor, RoundedCornerShape(20.dp))
            .border(1.dp, mainColor.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(mainColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = mainColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    color = BibleTheme.colors.secondaryText,
                    fontSize = 10.sp
                )
            }
        }

        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = mainColor,
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            modifier = Modifier.height(32.dp)
        ) {
            Text(
                text = UIStrings.START,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

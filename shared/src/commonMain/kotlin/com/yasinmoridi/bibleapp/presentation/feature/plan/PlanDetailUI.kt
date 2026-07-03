package com.yasinmoridi.bibleapp.presentation.feature.plan

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bibleapp.shared.generated.resources.Res
import bibleapp.shared.generated.resources.img_christ
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.UIStrings
import org.jetbrains.compose.resources.painterResource

@Composable
fun PlanDetailUI(onBack: () -> Unit) {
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
                text = UIStrings.MY_PLAN,
                color = BibleTheme.colors.primaryText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(48.dp))
        }

        // Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(24.dp))
        ) {
            Image(
                painter = painterResource(Res.drawable.img_christ),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp)
                    .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Text(
                    text = UIStrings.FAMILY,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }
        }

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = UIStrings.STRENGTH_OF_FAMILY,
                color = BibleTheme.colors.primaryText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = UIStrings.FAMILY_DESC,
                color = BibleTheme.colors.secondaryText,
                fontSize = 10.sp,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = BibleTheme.colors.border)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Book,
                    contentDescription = null,
                    tint = AppColor.YELLOW_600,
                    modifier = Modifier.size(14.dp)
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

            // Reading list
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

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                readings.chunked(2).forEach { rowItems ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        rowItems.forEach { (ref, done) ->
                            ReadingItem(
                                modifier = Modifier.weight(1f),
                                reference = ref,
                                isDone = done
                            )
                        }
                        if (rowItems.size < 2) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* Start */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColor.YELLOW_600),
                shape = CircleShape
            ) {
                Text(
                    text = UIStrings.START,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ReadingItem(
    modifier: Modifier = Modifier,
    reference: String,
    isDone: Boolean
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(
                    if (isDone) AppColor.YELLOW_600 else Color.Transparent,
                    RoundedCornerShape(2.dp)
                )
                .border(
                    1.dp,
                    if (isDone) Color.Transparent else BibleTheme.colors.border,
                    RoundedCornerShape(2.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isDone) {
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
            text = reference,
            color = BibleTheme.colors.secondaryText,
            fontSize = 10.sp
        )
    }
}

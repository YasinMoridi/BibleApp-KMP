package com.yasinmoridi.bibleapp.presentation.feature.plan

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bibleapp.shared.generated.resources.Res
import bibleapp.shared.generated.resources.img_christ
import com.yasinmoridi.bibleapp.presentation.core.components.BottomNavBar
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.UIStrings
import org.jetbrains.compose.resources.painterResource

@Composable
fun FindPlanUI(
    onPlanClick: () -> Unit,
    onNavigate: (Int) -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar(activeIndex = 2, onNavigate = onNavigate) }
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
                Column {
                    Text(
                        text = UIStrings.MY_PLAN,
                        color = BibleTheme.colors.primaryText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "4:15 pm",
                        color = BibleTheme.colors.secondaryText,
                        fontSize = 10.sp
                    )
                }
                Icon(
                    imageVector = Icons.Default.MoreHoriz,
                    contentDescription = null,
                    tint = BibleTheme.colors.secondaryText
                )
            }

            // Banner Image
            Image(
                painter = painterResource(Res.drawable.img_christ),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(horizontal = 12.dp)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Find Plan Section
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp)
            ) {
                Text(
                    text = UIStrings.FIND_PLAN,
                    color = BibleTheme.colors.primaryText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                val categories = listOf(
                    UIStrings.LOVE_CAREER,
                    UIStrings.FAMILY_BOND,
                    UIStrings.INNER_PEACE,
                    UIStrings.ENTIRE_BIBLE,
                    UIStrings.PERSONAL
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(categories) { category ->
                        PlanCategoryCard(
                            label = category,
                            onClick = onPlanClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlanCategoryCard(
    label: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(BibleTheme.colors.quizCardBg)
            .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(20.dp))
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(Res.drawable.img_christ),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = label,
            color = BibleTheme.colors.primaryText,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

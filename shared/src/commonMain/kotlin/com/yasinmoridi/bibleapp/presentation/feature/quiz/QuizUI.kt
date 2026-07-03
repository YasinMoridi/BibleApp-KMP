package com.yasinmoridi.bibleapp.presentation.feature.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yasinmoridi.bibleapp.presentation.core.theme.BibleTheme
import com.yasinmoridi.bibleapp.utils.AppColor
import com.yasinmoridi.bibleapp.utils.UIStrings

enum class AnswerState { CORRECT, WRONG, NONE }

@Composable
fun QuizUI(onBack: () -> Unit) {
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

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(4) { i ->
                    Box(
                        modifier = Modifier
                            .height(6.dp)
                            .width(if (i < 2) 24.dp else 16.dp)
                            .background(
                                color = if (i < 2) AppColor.YELLOW_600 else BibleTheme.colors.border,
                                shape = CircleShape
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.width(48.dp)) // To balance the back button
        }

        // Content
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            item {
                QuizCard(
                    questionIndex = 1,
                    question = UIStrings.FIRST_MAN_QUESTION,
                    options = listOf(UIStrings.EVE, UIStrings.SETH, UIStrings.CAIN, UIStrings.ADAM),
                    answerState = AnswerState.CORRECT
                )
            }
            item {
                QuizCard(
                    questionIndex = 2,
                    question = UIStrings.ARK_BUILDER_QUESTION,
                    options = listOf(UIStrings.MOSES, UIStrings.NOAH, UIStrings.DAVID, UIStrings.ABRAHAM),
                    answerState = AnswerState.WRONG
                )
            }
            item {
                QuizCard(
                    questionIndex = 3,
                    question = UIStrings.JESUS_BIRTHPLACE_QUESTION,
                    options = listOf(UIStrings.NAZARETH, UIStrings.JERUSALEM, UIStrings.BETHLEHEM, UIStrings.ROME),
                    answerState = AnswerState.NONE
                )
            }
        }
    }
}

@Composable
fun QuizCard(
    questionIndex: Int,
    question: String,
    options: List<String>,
    answerState: AnswerState
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BibleTheme.colors.quizCardBg, RoundedCornerShape(16.dp))
            .border(1.dp, BibleTheme.colors.border, RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        // Badge
        Box(
            modifier = Modifier
                .background(AppColor.YELLOW_600, CircleShape)
                .padding(horizontal = 12.dp, vertical = 2.dp)
        ) {
            Text(
                text = "${UIStrings.QUESTION} $questionIndex",
                color = Color.White,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Question
        Text(
            text = question,
            color = BibleTheme.colors.primaryText,
            fontSize = 9.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Options Grid (2 columns)
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OptionButton(
                    modifier = Modifier.weight(1f),
                    label = options[0],
                    state = if (answerState == AnswerState.WRONG) AnswerState.WRONG else AnswerState.NONE
                )
                OptionButton(
                    modifier = Modifier.weight(1f),
                    label = options[1],
                    state = AnswerState.NONE
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OptionButton(
                    modifier = Modifier.weight(1f),
                    label = options[2],
                    state = AnswerState.NONE
                )
                OptionButton(
                    modifier = Modifier.weight(1f),
                    label = options[3],
                    state = if (answerState == AnswerState.CORRECT) AnswerState.CORRECT else AnswerState.NONE
                )
            }
        }
    }
}

@Composable
fun OptionButton(
    modifier: Modifier = Modifier,
    label: String,
    state: AnswerState
) {
    val backgroundColor = when (state) {
        AnswerState.CORRECT -> AppColor.SUCCESS
        AnswerState.WRONG -> AppColor.ERROR
        AnswerState.NONE -> BibleTheme.colors.quizCardBg
    }
    
    val textColor = if (state == AnswerState.NONE) BibleTheme.colors.primaryText else Color.White
    val borderColor = when (state) {
        AnswerState.CORRECT -> AppColor.SUCCESS
        AnswerState.WRONG -> AppColor.ERROR
        AnswerState.NONE -> BibleTheme.colors.border
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor, CircleShape)
            .border(1.dp, borderColor, CircleShape)
            .padding(vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 9.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

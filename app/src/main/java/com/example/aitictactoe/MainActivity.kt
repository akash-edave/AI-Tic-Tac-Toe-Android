package com.example.aitictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aitictactoe.ui.theme.AITicTacToeTheme
import kotlinx.coroutines.delay


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AITicTacToeTheme {
                TicTacToeGame()
            }
        }
    }
}

@Composable
fun PlayerIcon() {

    Canvas(
        modifier = Modifier.size(58.dp)
    ) {

        val centerX = size.width / 2

        // Outer blue glow
        drawCircle(
            color = Color(0xFF008CFF),
            radius = size.minDimension / 2
        )

        // Inner dark ring
        drawCircle(
            color = Color(0xFF07182E),
            radius = size.minDimension / 2 - 5.dp.toPx()
        )

        // Head
        drawCircle(
            color = Color(0xFF42CFFF),
            radius = 9.dp.toPx(),
            center = Offset(centerX, 17.dp.toPx())
        )

        // Body
        drawRoundRect(
            color = Color(0xFF42CFFF),
            topLeft = Offset(
                centerX - 14.dp.toPx(),
                28.dp.toPx()
            ),
            size = Size(
                28.dp.toPx(),
                18.dp.toPx()
            ),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(
                10.dp.toPx()
            )
        )
    }
}

@Composable
fun RobotIcon() {

    Canvas(
        modifier = Modifier.size(58.dp)
    ) {

        val centerX = size.width / 2

        // Orange outer ring
        drawCircle(
            color = Color(0xFFFF8500),
            radius = size.minDimension / 2
        )

        // Inner ring
        drawCircle(
            color = Color(0xFF241208),
            radius = size.minDimension / 2 - 5.dp.toPx()
        )

        // Robot head
        drawRoundRect(
            color = Color(0xFFB9C8D5),
            topLeft = Offset(
                centerX - 18.dp.toPx(),
                19.dp.toPx()
            ),
            size = Size(
                36.dp.toPx(),
                25.dp.toPx()
            ),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(
                8.dp.toPx()
            )
        )

        // Face
        drawRoundRect(
            color = Color(0xFF07131F),
            topLeft = Offset(
                centerX - 14.dp.toPx(),
                23.dp.toPx()
            ),
            size = Size(
                28.dp.toPx(),
                17.dp.toPx()
            ),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(
                5.dp.toPx()
            )
        )

        // Eyes
        drawCircle(
            color = Color(0xFF19D8FF),
            radius = 3.dp.toPx(),
            center = Offset(
                centerX - 7.dp.toPx(),
                31.dp.toPx()
            )
        )

        drawCircle(
            color = Color(0xFF19D8FF),
            radius = 3.dp.toPx(),
            center = Offset(
                centerX + 7.dp.toPx(),
                31.dp.toPx()
            )
        )

        // Antenna
        drawLine(
            color = Color(0xFFB9C8D5),
            start = Offset(centerX, 19.dp.toPx()),
            end = Offset(centerX, 10.dp.toPx()),
            strokeWidth = 2.dp.toPx()
        )

        drawCircle(
            color = Color(0xFFFF9D22),
            radius = 3.dp.toPx(),
            center = Offset(centerX, 8.dp.toPx())
        )
    }
}

@Composable
fun ThreeDX(
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier.size(58.dp)) {

        val p = 12.dp.toPx()

        // Shadow/depth layer
        drawLine(
            color = Color(0xFF0066A8),
            start = Offset(p + 4, p + 8),
            end = Offset(size.width - p + 4, size.height - p + 8),
            strokeWidth = 15.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawLine(
            color = Color(0xFF0066A8),
            start = Offset(size.width - p + 4, p + 8),
            end = Offset(p + 4, size.height - p + 8),
            strokeWidth = 15.dp.toPx(),
            cap = StrokeCap.Round
        )

        // Main X
        drawLine(
            color = Color(0xFF35D8FF),
            start = Offset(p, p),
            end = Offset(size.width - p, size.height - p),
            strokeWidth = 12.dp.toPx(),
            cap = StrokeCap.Round
        )

        drawLine(
            color = Color(0xFF35D8FF),
            start = Offset(size.width - p, p),
            end = Offset(p, size.height - p),
            strokeWidth = 12.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Composable
fun ThreeDO(
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier.size(58.dp)) {

        // Deep shadow
        drawCircle(
            color = Color(0xFF9E3D00),
            radius = 23.dp.toPx(),
            center = Offset(
                size.width / 2 + 3.dp.toPx(),
                size.height / 2 + 5.dp.toPx()
            )
        )

        // Outer orange
        drawCircle(
            color = Color(0xFFFFA21A),
            radius = 22.dp.toPx()
        )

        // Inner dark
        drawCircle(
            color = Color(0xFF7D2600),
            radius = 12.dp.toPx()
        )

        // Highlight
        drawArc(
            color = Color(0xFFFFD36A),
            startAngle = 205f,
            sweepAngle = 105f,
            useCenter = false,
            style = Stroke(
                width = 4.dp.toPx(),
                cap = StrokeCap.Round
            ),
            size = Size(
                38.dp.toPx(),
                38.dp.toPx()
            ),
            topLeft = Offset(
                10.dp.toPx(),
                10.dp.toPx()
            )
        )
    }
}

@Composable
fun TicTacToeGame() {

    var board by remember {
        mutableStateOf(List(9) { "" })
    }

    var gameOver by remember {
        mutableStateOf(false)
    }

    var message by remember {
        mutableStateOf("YOUR TURN")
    }

    var aiThinking by remember {
        mutableStateOf(false)
    }

    var showResult by remember {
        mutableStateOf(false)
    }

    var difficulty by remember {
        mutableStateOf("EASY")
    }

    var playerScore by remember {
        mutableStateOf(0)
    }

    var aiScore by remember {
        mutableStateOf(0)
    }

    fun checkWinner(boardState: List<String>): String? {

        val lines = listOf(
            listOf(0, 1, 2),
            listOf(3, 4, 5),
            listOf(6, 7, 8),
            listOf(0, 3, 6),
            listOf(1, 4, 7),
            listOf(2, 5, 8),
            listOf(0, 4, 8),
            listOf(2, 4, 6)
        )

        for (line in lines) {

            val first = line[0]
            val second = line[1]
            val third = line[2]

            if (
                boardState[first].isNotEmpty() &&
                boardState[first] == boardState[second] &&
                boardState[first] == boardState[third]
            ) {
                return boardState[first]
            }
        }

        if (boardState.all { it.isNotEmpty() }) {
            return "Draw"
        }

        return null
    }

    fun aiMove(currentBoard: List<String>): Int {

        val emptyCells = currentBoard.indices.filter {
            currentBoard[it].isEmpty()
        }

        if (emptyCells.isEmpty()) {
            return -1
        }

        // EASY
        if (difficulty == "EASY") {
            return emptyCells.random()
        }

        // MEDIUM
        if (difficulty == "MEDIUM") {

            for (i in emptyCells) {
                val test = currentBoard.toMutableList()
                test[i] = "O"

                if (checkWinner(test) == "O") {
                    return i
                }
            }

            for (i in emptyCells) {
                val test = currentBoard.toMutableList()
                test[i] = "X"

                if (checkWinner(test) == "X") {
                    return i
                }
            }

            if (currentBoard[4].isEmpty()) {
                return 4
            }

            return emptyCells.random()
        }

        // HARD

        for (i in emptyCells) {
            val test = currentBoard.toMutableList()
            test[i] = "O"

            if (checkWinner(test) == "O") {
                return i
            }
        }

        for (i in emptyCells) {
            val test = currentBoard.toMutableList()
            test[i] = "X"

            if (checkWinner(test) == "X") {
                return i
            }
        }

        if (currentBoard[4].isEmpty()) {
            return 4
        }

        val corners = listOf(0, 2, 6, 8).filter {
            currentBoard[it].isEmpty()
        }

        if (corners.isNotEmpty()) {
            return corners.random()
        }

        return emptyCells.random()
    }

    LaunchedEffect(aiThinking) {

        if (aiThinking && !gameOver) {

            delay(550)

            val move = aiMove(board)

            if (move >= 0) {

                val newBoard = board.toMutableList()

                newBoard[move] = "O"

                board = newBoard

                val result = checkWinner(newBoard)

                if (result != null) {

                    gameOver = true

                    showResult = true

                    message = when (result) {
                        "O" -> {
                            aiScore++
                            "AI WINS 🤖"
                        }

                        "Draw" -> "DRAW 🤝"

                        else -> "YOUR TURN"
                    }

                } else {

                    message = "YOUR TURN"
                }
            }

            aiThinking = false
        }
    }

    val background = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF020817),
            Color(0xFF06162D),
            Color(0xFF081B32),
            Color(0xFF030711)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {

        // BLUE LIGHT
        Box(
            modifier = Modifier
                .size(360.dp)
                .align(Alignment.TopStart)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0x5530AFFF),
                            Color.Transparent
                        )
                    )
                )
        )

        // ORANGE LIGHT
        Box(
            modifier = Modifier
                .size(360.dp)
                .align(Alignment.TopEnd)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0x55FF7200),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = 16.dp,
                    vertical = 28.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            // =========================
            // 3D TITLE
            // =========================

            Box(
                modifier = Modifier
                    .shadow(
                        25.dp,
                        RoundedCornerShape(28.dp)
                    )
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF071B38),
                                Color(0xFF10172A),
                                Color(0xFF25150A)
                            )
                        ),
                        RoundedCornerShape(28.dp)
                    )
                    .border(
                        2.dp,
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF00B7FF),
                                Color(0xFF2364A8),
                                Color(0xFFFF8A00)
                            )
                        ),
                        RoundedCornerShape(28.dp)
                    )
                    .padding(
                        horizontal = 25.dp,
                        vertical = 13.dp
                    )
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "TIC-TAC-TOE",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF42D8FF)
                    )

                    Text(
                        text = "HUMAN  VS  AI",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            // =========================
            // YOU + AI
            // =========================

            // =========================
// SCORE
// =========================

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        15.dp,
                        RoundedCornerShape(20.dp)
                    )
                    .background(
                        Color(0xFF071A31),
                        RoundedCornerShape(20.dp)
                    )
                    .border(
                        1.5.dp,
                        Color(0xFF236B99),
                        RoundedCornerShape(20.dp)
                    )
                    .padding(
                        horizontal = 24.dp,
                        vertical = 10.dp
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "YOU",
                        color = Color(0xFF42D8FF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = playerScore.toString(),
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Text(
                    text = "VS",
                    color = Color(0xFF7189A3),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "AI",
                        color = Color(0xFFFF9D22),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = aiScore.toString(),
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

            }

                Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // YOU

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .shadow(
                            15.dp,
                            RoundedCornerShape(20.dp)
                        )
                        .background(
                            Color(0xFF071A34),
                            RoundedCornerShape(20.dp)
                        )
                        .border(
                            1.5.dp,
                            Color(0xFF00A8FF),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 7.dp
                        )
                ) {

                    PlayerIcon()

                    Spacer(modifier = Modifier.size(8.dp))

                    Column {

                        Text(
                            text = "YOU",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "X",
                            color = Color(0xFF37D7FF),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                // AI

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .shadow(
                            15.dp,
                            RoundedCornerShape(20.dp)
                        )
                        .background(
                            Color(0xFF241308),
                            RoundedCornerShape(20.dp)
                        )
                        .border(
                            1.5.dp,
                            Color(0xFFFF8500),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 7.dp
                        )
                ) {

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {

                        Text(
                            text = "AI",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "O",
                            color = Color(0xFFFF9D22),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Spacer(modifier = Modifier.size(8.dp))

                    RobotIcon()
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            // =========================
// AI DIFFICULTY
// =========================

            Text(
                text = "AI DIFFICULTY",
                color = Color(0xFF8FDFFF),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                listOf("EASY", "MEDIUM", "HARD").forEach { mode ->

                    Button(
                        onClick = {
                            difficulty = mode

                            board = List(9) { "" }
                            gameOver = false
                            aiThinking = false
                            message = "YOUR TURN"
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (difficulty == mode)
                                    Color(0xFF087FEA)
                                else
                                    Color(0xFF10253D)
                        )
                    ) {
                        Text(
                            text = mode,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // =========================
            // STATUS
            // =========================

            Box(
                modifier = Modifier
                    .shadow(
                        18.dp,
                        RoundedCornerShape(30.dp)
                    )
                    .background(
                        Color(0xFF071A31),
                        RoundedCornerShape(30.dp)
                    )
                    .border(
                        2.dp,
                        Color(0xFF119EFF),
                        RoundedCornerShape(30.dp)
                    )
                    .padding(
                        horizontal = 40.dp,
                        vertical = 10.dp
                    )
            ) {

                Text(
                    text = message,
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // =========================
            // 3D BOARD
            // =========================

            Box(
                modifier = Modifier
                    .shadow(
                        30.dp,
                        RoundedCornerShape(30.dp)
                    )
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF0B294B),
                                Color(0xFF101D31),
                                Color(0xFF21150D)
                            )
                        ),
                        RoundedCornerShape(30.dp)
                    )
                    .border(
                        2.dp,
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF009DFF),
                                Color(0xFF173D62),
                                Color(0xFFFF7900)
                            )
                        ),
                        RoundedCornerShape(30.dp)
                    )
                    .padding(12.dp)
            ) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    for (row in 0..2) {

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            for (col in 0..2) {

                                val index = row * 3 + col

                                Box(
                                    modifier = Modifier
                                        .size(92.dp)
                                        .shadow(
                                            14.dp,
                                            RoundedCornerShape(18.dp)
                                        )
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color(0xFF19395D),
                                                    Color(0xFF081523)
                                                )
                                            ),
                                            RoundedCornerShape(18.dp)
                                        )
                                        .border(
                                            1.5.dp,
                                            Color(0xFF1E679B),
                                            RoundedCornerShape(18.dp)
                                        )
                                        .clickable(
                                            enabled =
                                                board[index].isEmpty() &&
                                                        !gameOver &&
                                                        !aiThinking
                                        ) {

                                            val newBoard =
                                                board.toMutableList()

                                            newBoard[index] = "X"

                                            board = newBoard

                                            val result =
                                                checkWinner(newBoard)

                                            if (result != null) {

                                                gameOver = true

                                                showResult = true

                                                message = when (result) {
                                                    "X" -> {
                                                        playerScore++
                                                        "YOU WIN 🎉"
                                                    }

                                                    "Draw" -> "DRAW 🤝"

                                                    else -> "GAME OVER"
                                                }

                                            } else {

                                                message =
                                                    "AI THINKING... 🤖"

                                                aiThinking = true
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {

                                    when (board[index]) {

                                        "X" -> ThreeDX()

                                        "O" -> ThreeDO()

                                        else -> {

                                            // Empty tile highlight
                                            Box(
                                                modifier = Modifier
                                                    .size(14.dp)
                                                    .background(
                                                        Color(0xFF17334E),
                                                        RoundedCornerShape(50)
                                                    )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (showResult) {

                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Color(0xDD061326),
                                RoundedCornerShape(24.dp)
                            )
                            .border(
                                2.dp,
                                Color(0xFF168BFF),
                                RoundedCornerShape(24.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = when {
                                    message.contains("YOU WIN") -> "YOU WIN 🎉"
                                    message.contains("AI WINS") -> "AI WINS 🤖"
                                    else -> "DRAW 🤝"
                                },
                                color = when {
                                    message.contains("YOU WIN") ->
                                        Color(0xFF42D8FF)

                                    message.contains("AI WINS") ->
                                        Color(0xFFFF9D22)

                                    else ->
                                        Color.White
                                },
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "$playerScore  -  $aiScore",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = {
                                    board = List(9) { "" }
                                    gameOver = false
                                    aiThinking = false
                                    showResult = false
                                    message = "YOUR TURN"
                                },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF087FEA)
                                )
                            ) {
                                Text(
                                    text = "PLAY AGAIN",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // =========================
            // NEW GAME
            // =========================

            Button(
                onClick = {

                    board = List(9) { "" }
                    gameOver = false
                    aiThinking = false
                    message = "YOUR TURN"
                },
                modifier = Modifier
                    .shadow(
                        22.dp,
                        RoundedCornerShape(30.dp)
                    )
                    .height(58.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF087FEA)
                )
            ) {

                Text(
                    text = "↻   NEW GAME",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }



            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "THINK  •  PLAN  •  WIN",
                color = Color(0xFF7790AA),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}
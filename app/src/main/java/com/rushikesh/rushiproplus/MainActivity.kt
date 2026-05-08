package com.rushikesh.rushiproplus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rushikesh.rushiproplus.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RushiProPlusTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }

    when (currentScreen) {
        Screen.HOME -> HomeScreen(
            onScanResume = { currentScreen = Screen.SCAN_RESUME },
            onAddCandidate = { currentScreen = Screen.ADD_CANDIDATE },
            onViewCandidates = { currentScreen = Screen.VIEW_CANDIDATES }
        )
        Screen.SCAN_RESUME -> PlaceholderScreen("Scan Resume", "Upload and parse a resume PDF or text file") {
            currentScreen = Screen.HOME
        }
        Screen.ADD_CANDIDATE -> PlaceholderScreen("Add Candidate", "Manually enter candidate details") {
            currentScreen = Screen.HOME
        }
        Screen.VIEW_CANDIDATES -> PlaceholderScreen("View Candidates", "Browse all stored candidates") {
            currentScreen = Screen.HOME
        }
    }
}

enum class Screen {
    HOME, SCAN_RESUME, ADD_CANDIDATE, VIEW_CANDIDATES
}

@Composable
fun HomeScreen(
    onScanResume: () -> Unit,
    onAddCandidate: () -> Unit,
    onViewCandidates: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkNavy)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo / Header
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(ElectricBlue, ElectricBlueVariant)
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "R+",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Rushi Pro Plus",
                color = TextPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "by Optima HR",
                color = ElectricBlue,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Smart Recruitment Management",
                color = TextSecondary,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Scan Resume Button
            ActionButton(
                text = "Scan Resume",
                subText = "Parse PDF / Text Resume",
                icon = Icons.Default.Description,
                backgroundColor = ElectricBlue,
                onClick = onScanResume
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Add Candidate Button
            ActionButton(
                text = "Add Candidate",
                subText = "Enter details manually",
                icon = Icons.Default.PersonAdd,
                backgroundColor = AccentGreen,
                onClick = onAddCandidate
            )

            Spacer(modifier = Modifier.height(16.dp))

            // View Candidates Button
            ActionButton(
                text = "View Candidates",
                subText = "Browse & search database",
                icon = Icons.Default.Group,
                backgroundColor = WhatsAppGreen,
                onClick = onViewCandidates
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Footer
            Text(
                text = "100% Offline • Secure • Fast",
                color = TextSecondary,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ActionButton(
    text: String,
    subText: String,
    icon: ImageVector,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 8.dp
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = text,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subText,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, description: String, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkNavy),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = description,
                color = TextSecondary,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
            ) {
                Text("Back to Home")
            }
        }
    }
}

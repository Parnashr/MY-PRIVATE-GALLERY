package com.myprivategallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val RoyalBlue = Color(0xFF1746A2)
private val PaleBlue = Color(0xFFEAF1FF)
private val Gold = Color(0xFFC69A36)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = RoyalBlue,
                secondary = Gold,
                background = Color(0xFFF8FAFF),
                surface = Color.White
            )) {
                GalleryHome()
            }
        }
    }
}

@Composable
private fun GalleryHome() {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF8FAFF)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Column {
                Text("MY PRIVATE GALLERY", color = RoyalBlue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Your personal photo & video space", color = Color(0xFF596579), fontSize = 14.sp)
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = PaleBlue)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Welcome to your gallery", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = RoyalBlue)
                    Spacer(Modifier.height(8.dp))
                    Text("A calm, private place for your memories.", color = Color(0xFF344054))
                    Spacer(Modifier.height(14.dp))
                    Text("Private account • Separate family libraries", color = Color(0xFF475467), fontSize = 12.sp)
                }
            }

            Text("Your gallery", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF172B4D))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                FeatureCard("Photos", "Photo albums", Modifier.weight(1f))
                FeatureCard("Videos", "Video albums", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                FeatureCard("Favorites", "Saved moments", Modifier.weight(1f))
                FeatureCard("Backup", "Sync status", Modifier.weight(1f))
            }

            Spacer(Modifier.weight(1f))
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Setup in progress", color = RoyalBlue, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Login, private cloud sync and media upload will be connected after secure email delivery is configured and tested.",
                        color = Color(0xFF596579),
                        fontSize = 13.sp
                    )
                }
            }
            Text("Original files on your phone will never be deleted automatically.", color = Color(0xFF667085), fontSize = 12.sp)
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(104.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(title, color = RoyalBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = Color(0xFF667085), fontSize = 12.sp)
        }
    }
}

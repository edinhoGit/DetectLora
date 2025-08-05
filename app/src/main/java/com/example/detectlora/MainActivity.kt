package com.example.detectlora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
//import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.detectlora.ui.theme.Orange
import com.example.detectlora.ui.theme.White
import com.example.detectlora.ui.theme.DarkText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DetectLoraScreen()
        }
    }
}

@Composable
fun DetectLoraScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Orange),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text("Aplicativo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = White)
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(0.85f)
                .aspectRatio(0.55f),
            shape = RoundedCornerShape(24.dp)
        ) {
            DetectLoraPhoneUI()
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier
                .background(White, RoundedCornerShape(50))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Check, contentDescription = "Check", tint = Orange)
            Spacer(Modifier.width(8.dp))
            Text("DetectLora app", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun DetectLoraPhoneUI() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Orange)
            Icon(Icons.Default.Notifications, contentDescription = "Sino", tint = Orange)
        }
        Spacer(Modifier.height(32.dp))
        Text("📡", fontSize = 48.sp)
        Text("DetectLora", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(24.dp))
        DetectLoraButton("Visualizar")
        DetectLoraButton("Meus registros")
        DetectLoraButton("Acionar alarme")
        Spacer(Modifier.weight(1f))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text("Voltar", color = Color.Gray)
            Text("Autenticação", color = Color.Gray)
            Text("Sair", color = Color.Gray)
        }
    }
}

@Composable
fun DetectLoraButton(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Orange, RoundedCornerShape(10.dp)) // cor da "borda"
            .padding(2.dp) // espessura da borda
    ) {
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = White,
                contentColor = DarkText
            ),
            shape = RoundedCornerShape(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            Text(text)
        }
    }

}
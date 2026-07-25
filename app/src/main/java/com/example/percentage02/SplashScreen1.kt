package com.example.percentage02

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.percentage02.ui.theme.IvoryWhite
import com.example.percentage02.ui.theme.Percentage02Theme

class SplashScreen1 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Handler(Looper.getMainLooper()).postDelayed(
        {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000
        )
        enableEdgeToEdge()
        setContent {
            Percentage02Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            // .padding(innerPadding)
                            // .padding(bottom = 16.dp, top = 250.dp)
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color(0xFF303030),
                                        Color(0xFF1f1f1f),
                                        Color(0xFF121212)

                                    )
                                )
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Image(
                            painter = painterResource(R.drawable.img2),
                            contentDescription = "img",
                            modifier = Modifier
                                .padding(top = 250.dp)
                                .size(300.dp)

                        )

                        Text(
                            modifier = Modifier.padding(bottom = 24.dp),
                            text = "Designed by Abhay Saini",
                            fontSize = 16.sp,
                            color = IvoryWhite
                        )
                    }

                }
            }
        }
    }
}

package com.refood.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.R

@Composable
fun AuthLayout(
    title: String,
    fields: @Composable ColumnScope.() -> Unit,
    buttonText: String,
    onButtonClick: () -> Unit,
    footer: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB21F1F))
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopEnd)
                .offset(x = 30.dp, y = (-120).dp)
                .background(
                    color = Color.White.copy(alpha = 0.15f),
                    shape = CircleShape
                )
        )

        Box(
            modifier = Modifier
                .size(130.dp)
                .align(Alignment.TopEnd)
                .offset(x = 60.dp, y = (-10).dp)
                .background(
                    color = Color.White.copy(alpha = 0.20f),
                    shape = CircleShape
                )
        )

        Column(Modifier.padding(20.dp)) {
            Icon(
                Icons.AutoMirrored.Default.ArrowBack,
                contentDescription = "",
                tint = Color.White
            )

            Spacer(Modifier.height(20.dp))

            Text(
                title,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.BottomCenter)
                .padding(top = 128.dp),
            color = Color.White,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(8.dp))

                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "",
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 88.dp),
                    contentScale = ContentScale.FillWidth
                )

                Spacer(Modifier.height(40.dp))

                fields()

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = onButtonClick,
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 80.dp)
                        .height(48.dp),
                    colors = ButtonColors(
                        contentColor = Color.White,
                        containerColor = Color(0xFFB21F1F),
                        disabledContentColor = Color.Red,
                        disabledContainerColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) { Text(buttonText, fontSize = 16.sp) }

                Spacer(Modifier.height(16.dp))

                footer()
            }
        }
    }
}
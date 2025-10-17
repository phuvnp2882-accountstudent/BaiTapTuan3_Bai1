package com.example.baitaptuan3_bai1.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun IconScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Trang chủ",
                    tint = Color.Blue,
                    modifier = Modifier.size(48.dp)
                )
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Tìm kiếm",
                    tint = Color.Red,
                    modifier = Modifier.size(48.dp)
                )
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Yêu thích",
                    tint = Color.Magenta,
                    modifier = Modifier.size(48.dp)
                )
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Cài đặt",
                    tint = Color.Gray,
                    modifier = Modifier.size(48.dp)
                )
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Tài khoản",
                    tint = Color.Green,
                    modifier = Modifier.size(48.dp)
                )
            }

            Button(
                onClick = {
                    navController.navigate("home")
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text(text = "Trở về trang chủ", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewIconScreen() {
    BaiTapTuan3_Bai1Theme {
        IconScreen(navController = rememberNavController())
    }
}

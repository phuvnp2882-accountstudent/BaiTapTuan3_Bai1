package com.example.baitaptuan3_bai1.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState

@Composable
fun HomeScreen(navController: NavController) {
    val listState = rememberLazyListState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        state = listState
    ) {
        item {
            Text("UI Components List", style = MaterialTheme.typography.titleLarge)
            Text("Display")
        }
        item { ButtonItem("Text", "Hiển thị chữ") { navController.navigate("text") } }
        item { ButtonItem("Image", "Hiển thị ảnh") { navController.navigate("image") } }
        item { ButtonItem("Icon", "Hiển thị biểu tượng") { navController.navigate("icon") } }
        item { ButtonItem("Card", "Hiển thị thẻ") { navController.navigate("card") } }
        item { ButtonItem("Surface", "Hiển thị bề mặt") { navController.navigate("surface") } }

        item { Text("Input") }
        item { ButtonItem("TextField", "Ô nhập dữ liệu") { navController.navigate("textfield") } }
        item { ButtonItem("Button", "Nút bấm") { navController.navigate("button") } }
        item { ButtonItem("CheckBox", "Tích chọn") { navController.navigate("checkbox") } }
        item { ButtonItem("Switch", "Nút gạt") { navController.navigate("switch") } }
        item { ButtonItem("RadioButton", "Nút chọn một") { navController.navigate("radiobutton") } }
        item { ButtonItem("Slider", "Thanh trượt giá trị") { navController.navigate("slider") } }

        item { Text("Layout") }
        item { ButtonItem("Row Layout", "Bố cục hàng ngang") { navController.navigate("layout_row") } }
        item { ButtonItem("Column Layout", "Bố cục hàng dọc") { navController.navigate("layout_column") } }
    }
}

@Composable
fun ButtonItem(title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomeScreen() {
    BaiTapTuan3_Bai1Theme {
        HomeScreen(navController = rememberNavController())
    }
}

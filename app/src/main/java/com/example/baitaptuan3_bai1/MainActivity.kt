package com.example.baitaptuan3_bai1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.baitaptuan3_bai1.ui.theme.BaiTapTuan3_Bai1Theme
import com.example.baitaptuan3_bai1.ui.theme.ButtonScreen
import com.example.baitaptuan3_bai1.ui.theme.CardScreen
import com.example.baitaptuan3_bai1.ui.theme.CheckBoxScreen
import com.example.baitaptuan3_bai1.ui.theme.ColumnScreen
import com.example.baitaptuan3_bai1.ui.theme.HomeScreen
import com.example.baitaptuan3_bai1.ui.theme.IconScreen
import com.example.baitaptuan3_bai1.ui.theme.ImageScreen
import com.example.baitaptuan3_bai1.ui.theme.RadioButtonScreen
import com.example.baitaptuan3_bai1.ui.theme.RowScreen
import com.example.baitaptuan3_bai1.ui.theme.SliderScreen
import com.example.baitaptuan3_bai1.ui.theme.SurfaceScreen
import com.example.baitaptuan3_bai1.ui.theme.SwitchScreen
import com.example.baitaptuan3_bai1.ui.theme.TextFieldScreen
import com.example.baitaptuan3_bai1.ui.theme.TextScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BaiTapTuan3_Bai1Theme {
                Scaffold { innerPadding ->
                    MainNavigation(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") { HomeScreen(navController) }
        composable("text") { TextScreen(navController) }
        composable("image") { ImageScreen(navController) }
        composable("textfield") { TextFieldScreen(navController) }
        composable("layout_row") { RowScreen(navController) }
        composable("layout_column") { ColumnScreen(navController) }
        composable("icon") { IconScreen(navController) }
        composable("card") { CardScreen(navController) }
        composable("surface") { SurfaceScreen(navController) }
        composable("button") { ButtonScreen(navController) }
        composable("checkbox") { CheckBoxScreen(navController) }
        composable("switch") { SwitchScreen(navController) }
        composable("radiobutton") { RadioButtonScreen(navController) }
        composable("slider") { SliderScreen(navController) }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMainNavigation() {
    BaiTapTuan3_Bai1Theme {
        MainNavigation()
    }
}

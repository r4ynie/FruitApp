package com.example.firstjetcompose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import com.example.firstjetcompose.ui.screens.login.LoginViewModel
import com.example.firstjetcompose.ui.screens.login.LoginModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstjetcompose.R
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.firstjetcompose.navigation.MainApp
import com.example.firstjetcompose.ui.theme.FirstJetComposeTheme
import com.example.firstjetcompose.ui.theme.Purple40
import com.example.firstjetcompose.ui.screens.login.LoginScreen
import com.example.firstjetcompose.ui.planetListScreen.PlanetListScreen
import com.example.firstjetcompose.ui.fruitListScreen.FruitListScreen

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                LoginScreen(
//                    name = "Android",
//                    modifier = Modifier.padding(innerPadding)
//                )
//            }
//        }
//    }
//}


//@Composable
//fun LoginScreen(name: String, modifier: Modifier = Modifier) {
//    var username by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFF08D7C5))
//    ) {
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(horizontal = 24.dp)
//        ) {
//
//            Spacer(modifier = Modifier.height(120.dp))
//
//            Icon(
//                imageVector = Icons.Default.AccountCircle,
//                contentDescription = "Profile",
//                tint = Color.White,
//                modifier = Modifier.size(140.dp)
//            )
//
//            Spacer(modifier = Modifier.height(40.dp))
//
//
//            OutlinedTextField(
//                value = username,
//                onValueChange = { username = it },
//                placeholder = { Text("Username") },
//                shape = RoundedCornerShape(25.dp),
//                colors = OutlinedTextFieldDefaults.colors(
//                    focusedBorderColor = Color.White,
//                    unfocusedBorderColor = Color.White,
//                    focusedContainerColor = Color.Transparent,
//                    unfocusedContainerColor = Color.Transparent,
//                    focusedTextColor = Color.White,
//                    unfocusedTextColor = Color.White,
//                    focusedPlaceholderColor = Color.White,
//                    unfocusedPlaceholderColor = Color.White
//                ),
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            OutlinedTextField(
//                value = password,
//                onValueChange = { password = it },
//                placeholder = { Text("Password") },
//                visualTransformation = PasswordVisualTransformation(),
//                shape = RoundedCornerShape(25.dp),
//                colors = OutlinedTextFieldDefaults.colors(
//                    focusedBorderColor = Color.White,
//                    unfocusedBorderColor = Color.White,
//                    focusedContainerColor = Color.Transparent,
//                    unfocusedContainerColor = Color.Transparent,
//                    focusedTextColor = Color.White,
//                    unfocusedTextColor = Color.White,
//                    focusedPlaceholderColor = Color.White,
//                    unfocusedPlaceholderColor = Color.White
//                ),
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            Spacer(modifier = Modifier.height(30.dp))
//
//            Button(
//                onClick = {},
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color.White
//                ),
//                shape = RoundedCornerShape(30.dp),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(56.dp)
//            ) {
//                Text(
//                    text = "Login",
//                    color = Color.Black,
//                    fontSize = 18.sp
//                )
//            }
//
//            Spacer(modifier = Modifier.height(40.dp))
//
//            Text(
//                text = "Social Login",
//                color = Color.White,
//                fontSize = 18.sp
//            )
//
//            Spacer(modifier = Modifier.height(20.dp))
//            Row(
//                horizontalArrangement = Arrangement.spacedBy(24.dp)
//            ) {
//
////                Icon(
////                    imageVector = Icons.Default.AccountCircle,
////                    contentDescription = null,
////                    modifier = Modifier.size(64.dp)
////                )
//                Image(
//                    painter = painterResource(id =R.drawable.linkdin),
//                    contentDescription = "Sample Galery Icon",
//                    modifier = Modifier.size(64.dp)
//                )
//
//                Image(painter = painterResource(id = R.drawable.instagram),
//                    contentDescription = "Sample Galery Icon",
//                    modifier = Modifier.size(64.dp)
//                )
//                Image(painter = painterResource(id = R.drawable.facebook),
//                    contentDescription = "Sample Galery Icon",
//                    modifier = Modifier.size(64.dp)
//                )
//            }
//        }
//    }
//}


//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//
//    LoginScreen("LoginScreen")
//
//}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            val currentBackStackEntry by
            navController.currentBackStackEntryAsState()

            val canNavigateBack =
                currentBackStackEntry != null &&
                        navController.previousBackStackEntry != null

            val currentRoute =
                currentBackStackEntry?.destination?.route

            val appBarTitle = when {

                currentRoute == "login" -> "Login"

                currentRoute == "fruitList" -> "Fruit List"

                currentRoute == "fruitDetail/{fruitName}" -> "Fruit Detail"

                else -> "Demo App"
            }

            FirstJetComposeTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),

                    topBar = {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .background(Purple40)
                        ) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = appBarTitle,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(vertical = 12.dp)
                                )
                            }

                            if (canNavigateBack) {

                                Row {

                                    TextButton(
                                        onClick = {
                                            navController.popBackStack()
                                        }
                                    ) {

                                        Text(
                                            text = "Back",
                                            fontSize = 18.sp,
                                            color = Color.Black
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->

                    MainApp(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}




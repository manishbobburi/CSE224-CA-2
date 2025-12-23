package com.example.ca2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SignupScreen()
        }
    }
}

@Composable
fun SignupScreen() {

    val context = LocalContext.current

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var userType by remember { mutableStateOf("") }
    var darkMode by remember { mutableStateOf(true) }
    var showSuccessMessage by remember { mutableStateOf(false) }

    val darkBackgroundColor = Color(0xFF1E1E1E)
    val lightBackgroundColor = Color.White
    val darkTextColor = Color.LightGray
    val lightTextColor = Color.Black
    val darkTitleColor = Color.White
    val lightTitleColor = Color.Black
    val darkTextFieldBackgroundColor = Color(0xFF333333)
    val lightTextFieldBackgroundColor = Color.LightGray.copy(alpha = 0.3f)
    val accentColor = Color(0xFF377E39)
    val successBackgroundColor = Color(0xFF2E6B30)

    val backgroundColor = if (darkMode) darkBackgroundColor else lightBackgroundColor
    val textColor = if (darkMode) darkTextColor else lightTextColor
    val titleColor = if (darkMode) darkTitleColor else lightTitleColor
    val textFieldBackgroundColor = if (darkMode) darkTextFieldBackgroundColor else lightTextFieldBackgroundColor

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
        ) {

            Text(
                text = "Signup",
                color = titleColor,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(text = "Username", color = textColor)
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = textFieldBackgroundColor,
                    unfocusedContainerColor = textFieldBackgroundColor,
                    disabledContainerColor = textFieldBackgroundColor,
                    cursorColor = textColor,
                    focusedTextColor = titleColor,
                    unfocusedTextColor = titleColor,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Password", color = textColor)
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = textFieldBackgroundColor,
                    unfocusedContainerColor = textFieldBackgroundColor,
                    disabledContainerColor = textFieldBackgroundColor,
                    cursorColor = textColor,
                    focusedTextColor = titleColor,
                    unfocusedTextColor = titleColor,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Select User Type", color = textColor)

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = userType == "Student",
                    onClick = { userType = "Student" }
                )
                Text("Student", color = textColor)

                Spacer(modifier = Modifier.width(20.dp))

                RadioButton(
                    selected = userType == "Admin",
                    onClick = { userType = "Admin" }
                )
                Text("Admin", color = textColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Dark Mode", color = textColor)
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = darkMode,
                    onCheckedChange = { darkMode = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = accentColor,
                        checkedTrackColor = accentColor.copy(alpha = 0.5f)
                    )
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                onClick = {

                    if (username.length < 4) {
                        Toast
                            .makeText(
                                context,
                                "Username must be at least 4 characters",
                                Toast.LENGTH_SHORT
                            )
                            .show()
                    } else if (password.length < 6) {
                        Toast
                            .makeText(
                                context,
                                "Password must be at least 6 characters",
                                Toast.LENGTH_SHORT
                            )
                            .show()
                    } else if (userType.isEmpty()) {
                        Toast
                            .makeText(context, "Please select user type", Toast.LENGTH_SHORT)
                            .show()
                    } else {

                        Log.d("SignupData", "Username: $username")
                        Log.d("SignupData", "Password: $password")
                        Log.d("SignupData", "UserType: $userType")

                        showSuccessMessage = true

                        val intent = Intent(context, HomeActivity::class.java)
                        context.startActivity(intent)
                    }
                }
            ) {
                Text("Signup", color = Color.White)
            }
        }

        if (showSuccessMessage) {
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = successBackgroundColor
                ),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Signed Up Successfully", color = Color.White)
                }
            }
        }
    }
}

/* Dummy receiver activity just for intent reference */
class HomeActivity : ComponentActivity()

@Preview(showBackground = true)
@Composable
fun SignupPreview() {
    SignupScreen()
}

package com.myprivategallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.GoTrue
import io.github.jan.supabase.gotrue.SessionStatus
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.launch

private const val SUPABASE_URL = "https://haqbwxsrgnentmihtitq.supabase.co"
private const val SUPABASE_PUBLISHABLE_KEY = "sb_publishable_wuJBDybObpN7i7bTxx8VTA_gmlkCp5w"

private val supabase = createSupabaseClient(
    supabaseUrl = SUPABASE_URL,
    supabaseKey = SUPABASE_PUBLISHABLE_KEY
) {
    install(GoTrue) {
        autoLoadFromStorage = true
    }
}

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
                GalleryApp()
            }
        }
    }
}

@Composable
private fun GalleryApp() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var signedInEmail by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("Sign in with your own private account.") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        supabase.gotrue.sessionStatus.collect { status ->
            when (status) {
                is SessionStatus.Authenticated -> signedInEmail = status.session.user?.email
                SessionStatus.NotAuthenticated -> signedInEmail = null
                SessionStatus.LoadingFromStorage -> message = "Checking saved sign-in…"
                SessionStatus.NetworkError -> message = "Network unavailable. Check your internet connection."
            }
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF8FAFF)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                Text("MY PRIVATE GALLERY", color = RoyalBlue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Your personal photo & video space", color = Color(0xFF596579), fontSize = 14.sp)
            }

            if (signedInEmail == null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PaleBlue)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Welcome to your gallery", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = RoyalBlue)
                        Spacer(Modifier.height(6.dp))
                        Text("Each family member signs in separately. Your gallery is private to your account.", color = Color(0xFF344054))
                    }
                }

                Text("Private account login", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF172B4D))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email address") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true
                )
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !busy && email.contains("@") && password.isNotBlank(),
                    onClick = {
                        busy = true
                        message = "Signing in…"
                        scope.launch {
                            try {
                                supabase.gotrue.loginWith(Email) {
                                    this.email = email.trim()
                                    this.password = password
                                }
                                message = "Signed in."
                            } catch (e: Exception) {
                                message = e.message ?: "Sign in failed. Please check your details."
                            } finally {
                                busy = false
                            }
                        }
                    }
                ) { Text(if (busy) "Please wait…" else "Sign in") }

                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !busy && email.contains("@") && password.length >= 8,
                    onClick = {
                        busy = true
                        message = "Creating your account…"
                        scope.launch {
                            try {
                                supabase.gotrue.signUpWith(Email) {
                                    this.email = email.trim()
                                    this.password = password
                                }
                                message = "Account request sent. If email confirmation is enabled, check your inbox."
                            } catch (e: Exception) {
                                message = e.message ?: "Account creation failed."
                            } finally {
                                busy = false
                            }
                        }
                    }
                ) { Text("Create account") }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PaleBlue)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Welcome back", color = RoyalBlue, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text(signedInEmail ?: "", color = Color(0xFF344054))
                        Spacer(Modifier.height(8.dp))
                        Text("Your account is signed in. Private cloud gallery and uploads are the next implementation stage.", color = Color(0xFF344054))
                    }
                }
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !busy,
                    onClick = {
                        busy = true
                        scope.launch {
                            try {
                                supabase.gotrue.logout()
                                message = "Signed out."
                            } catch (e: Exception) {
                                message = e.message ?: "Sign out failed."
                            } finally {
                                busy = false
                            }
                        }
                    }
                ) { Text("Sign out") }
            }

            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Account status", color = RoyalBlue, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(5.dp))
                    Text(message, color = Color(0xFF596579), fontSize = 13.sp)
                }
            }

            Spacer(Modifier.weight(1f))
            Text("Original files on your phone are never deleted automatically.", color = Color(0xFF667085), fontSize = 12.sp)
            Text("Secure login foundation · Media upload and editing are not yet enabled", color = Color(0xFF667085), fontSize = 11.sp)
        }
    }
}

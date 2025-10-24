package com.example.bank_misr_sign_in

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bank_misr_sign_in.ui.theme.Bank_misr_sign_inTheme
import java.net.IDN

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bank_misr_sign_inTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginDesign(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
private fun LoginDesign(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 20.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 80.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.bm_icon),
                contentDescription = "Bank Misr Logo"
            )
            Text(
                stringResource(id = R.string.language_toggle),
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.clickable {
                    // TODO: Add advanced language switching logic here
                }
            )
        }
        LoginForm()
        Spacer(modifier = Modifier.height(32.dp))
        HelpLink()
        Spacer(modifier = Modifier.height(24.dp))

        // --- Bottom Features ---
        BottomFeatures()
    }
}

@Composable
private fun LoginForm() {
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    // ✅ Check if both fields are filled
    val isFormValid = username.isNotBlank() && password.isNotBlank()

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Username field
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text(stringResource(id = R.string.username_label)) },
            shape = RoundedCornerShape(8.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Password field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(id = R.string.password_label)) },
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            trailingIcon = {
                val image = if (passwordVisible)
                    R.drawable.baseline_visibility_24
                else
                    R.drawable.baseline_visibility_off_24

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = painterResource(id = image),
                        contentDescription = "Toggle password visibility"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Forgot Password
        TextButton(
            onClick = { /* Handle forgot password */ },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Text(
                text = stringResource(id = R.string.forgot_link),
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ Button with dynamic color and enable state
        Button(
            onClick = { /* Handle login */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            enabled = isFormValid,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isFormValid) Color.Red else Color(0xFFBDBDBD), // ✅ fixed typo
                contentColor = Color.White
            )
        ) {
            Text(
                text = stringResource(id = R.string.login_button),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
private fun HelpLink() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            // This reads from your strings.xml file!
            text = stringResource(id = R.string.help_text),
            fontSize = 14.sp,
            color = Color.Gray
        )
        Text(
            // This reads from your strings.xml file!
            text = stringResource(id = R.string.contact_link),
            color = Color(0xFFD32F2F), // Red color
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            modifier = Modifier.clickable { /* Handle contact us */ }
        )
    }
}

@Composable
private fun FeatureIcon(@DrawableRes iconResId: Int, text: String) { // <-- CHANGED
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(70.dp) // Constrain width for text wrapping
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {

            Image(
                painter = painterResource(id = iconResId), // <-- CHANGED
                contentDescription = text,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(50.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = text,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp
        )
    }
}
// --- Helper function for the bottom 4 icons ---
@Composable
private fun BottomFeatures() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.Top
    ) {
        // We use our other helper 'FeatureIcon' here
        FeatureIcon(
            iconResId = R.drawable.our_products, // <-- CHANGED
            text = stringResource(id = R.string.feature_products)
        )
        FeatureIcon(
            iconResId = R.drawable.exchange_rate, // <-- CHANGED
            text = stringResource(id = R.string.feature_exchange)
        )
        FeatureIcon(
            iconResId = R.drawable.security_tips, // <-- CHANGED
            text = stringResource(id = R.string.feature_security)
        )
        FeatureIcon(
            iconResId = R.drawable.nearest_branch_or_atm, // <-- CHANGED
            text = stringResource(id = R.string.feature_atm)
        )
    }
}
@Composable
@Preview(showBackground = false, showSystemUi = true)
private fun LoginDesignPreview() {
    LoginDesign(Modifier)
}


package dario.cortez.practicaautenticacioncortezd.presentation.login

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import dario.cortez.practicaautenticacioncortezd.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import dario.cortez.practicaautenticacioncortezd.ui.theme.Black
import dario.cortez.practicaautenticacioncortezd.ui.theme.SelectedField
import dario.cortez.practicaautenticacioncortezd.ui.theme.UnselectedField
import dario.cortez.practicaautenticacioncortezd.ui.theme.White

@Composable
fun LoginScreen(auth: FirebaseAuth, navigateToHome: ()-> Unit ) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()
        .background(Black)
        .padding(horizontal = 32.dp), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(painter = painterResource(id = R.drawable.volver_ic),
            contentDescription = "",
            tint = White,
            modifier = Modifier.padding(vertical = 24.dp).size(24.dp))
        Text("Email", color = White, fontWeight = FontWeight.Bold, fontSize = 40.sp)
        TextField(value = email, onValueChange = {email = it}, modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = UnselectedField,
                focusedContainerColor = SelectedField) )
        Spacer(Modifier.height(48.dp))

        Text("Password", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 40.sp)
        TextField(value = password, onValueChange = {password = it}, modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = UnselectedField,
                focusedContainerColor = SelectedField) )
        Spacer(Modifier.height(48.dp))
        Button(onClick = { auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful){
                navigateToHome()
                Log.i("ESTADO", "LOGIN OK")
            }else{
                Log.i("ESTADO", "LOGIN ERROR")
            }
        } }
        ){
            Text(text = "LogIn")
        }
    }
}
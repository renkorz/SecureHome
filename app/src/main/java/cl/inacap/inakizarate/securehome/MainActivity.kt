package cl.inacap.inakizarate.securehome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Punto de entrada de la app.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SecureHomeApp()
        }
    }
}

// Muestrá que pantalla se muestra
@Composable
fun SecureHomeApp() {
    // Variable de estado que revisa si esta conectado el usuario
    // "remember" hace que el android no olvide algo aunque parpadee la pantalla
    var isLoggedIn by remember { mutableStateOf(false) }

    if (isLoggedIn) {
        // Si se logea muestra panel de control
        ControlScreen()
    }
}


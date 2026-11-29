package dario.cortez.practicaautenticacioncortezd.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val Colores = darkColorScheme(
    primary = Green,
    background = Black
)

@Composable
fun PracticaAutenticacionCortezDTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Colores,
        content = content
    )
}
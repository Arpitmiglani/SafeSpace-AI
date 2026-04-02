// Alert.kt
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

// --- Variant Enum (replaces cva) ---
enum class AlertVariant {
    DEFAULT,
    DESTRUCTIVE
}

// --- Main Alert Container ---
@Composable
fun Alert(
    variant: AlertVariant = AlertVariant.DEFAULT,
    modifier: Modifier = Modifier,
    icon: (@Composable (() -> Unit))? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val (backgroundColor, contentColor, borderColor) = getAlertColors(variant)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {

        // Optional Icon (replaces SVG logic)
        icon?.let {
            Box(modifier = Modifier.padding(end = 8.dp)) {
                it()
            }
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            ProvideTextStyle(
                value = MaterialTheme.typography.bodySmall.copy(color = contentColor)
            ) {
                content()
            }
        }
    }
}

// --- Title ---
@Composable
fun AlertTitle(
    text: String
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium
    )
}

// --- Description ---
@Composable
fun AlertDescription(
    text: String
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

// --- Styling Logic (replaces cva variants) ---
@Composable
fun getAlertColors(variant: AlertVariant): Triple<Color, Color, Color> {
    return when (variant) {

        AlertVariant.DEFAULT -> Triple(
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.onSurface,
            MaterialTheme.colorScheme.outline
        )

        AlertVariant.DESTRUCTIVE -> Triple(
            MaterialTheme.colorScheme.error.copy(alpha = 0.1f),
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
        )
    }
}
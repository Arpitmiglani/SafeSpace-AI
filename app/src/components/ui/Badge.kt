// Badge.kt
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

// --- Variant Enum (replaces cva) ---
enum class BadgeVariant {
    DEFAULT,
    SECONDARY,
    DESTRUCTIVE,
    OUTLINE
}

// --- Badge Composable ---
@Composable
fun Badge(
    text: String,
    variant: BadgeVariant = BadgeVariant.DEFAULT,
    modifier: Modifier = Modifier
) {
    val (bgColor, contentColor, borderColor) = getBadgeColors(variant)

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = 20.dp)
            .background(bgColor, RoundedCornerShape(6.dp))
            .then(
                if (borderColor != null)
                    Modifier.border(1.dp, borderColor, RoundedCornerShape(6.dp))
                else Modifier
            )
            .padding(horizontal = 10.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor
        )
    }
}

// --- Color System (replaces cva variants) ---
@Composable
fun getBadgeColors(
    variant: BadgeVariant
): Triple<Color, Color, Color?> {

    return when (variant) {

        BadgeVariant.DEFAULT -> Triple(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary,
            null
        )

        BadgeVariant.SECONDARY -> Triple(
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.onSecondary,
            null
        )

        BadgeVariant.DESTRUCTIVE -> Triple(
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.onError,
            null
        )

        BadgeVariant.OUTLINE -> Triple(
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.onSurface,
            MaterialTheme.colorScheme.outline
        )
    }
}
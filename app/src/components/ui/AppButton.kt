// AppButton.kt
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

// --- Variants (replaces cva) ---
enum class ButtonVariant {
    DEFAULT,
    DESTRUCTIVE,
    OUTLINE,
    SECONDARY,
    GHOST,
    LINK
}

// --- Sizes ---
enum class ButtonSize {
    DEFAULT,
    SM,
    LG,
    ICON
}

// --- Main Button ---
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.DEFAULT,
    size: ButtonSize = ButtonSize.DEFAULT,
    enabled: Boolean = true,
    icon: (@Composable (() -> Unit))? = null
) {
    val colors = getButtonColors(variant)
    val padding = getButtonPadding(size)

    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(getCornerRadius(size)),
        color = colors.container,
        contentColor = colors.content,
        tonalElevation = if (variant == ButtonVariant.DEFAULT) 2.dp else 0.dp,
        modifier = modifier
            .then(
                if (variant == ButtonVariant.OUTLINE)
                    Modifier.border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
                else Modifier
            )
    ) {
        Row(
            modifier = Modifier.padding(padding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            icon?.let {
                Box(modifier = Modifier.padding(end = 6.dp)) {
                    it()
                }
            }

            if (size != ButtonSize.ICON) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

// --- Colors ---
data class ButtonColors(
    val container: Color,
    val content: Color
)

@Composable
fun getButtonColors(variant: ButtonVariant): ButtonColors {
    return when (variant) {

        ButtonVariant.DEFAULT -> ButtonColors(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary
        )

        ButtonVariant.DESTRUCTIVE -> ButtonColors(
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.onError
        )

        ButtonVariant.OUTLINE -> ButtonColors(
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.onSurface
        )

        ButtonVariant.SECONDARY -> ButtonColors(
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.onSecondary
        )

        ButtonVariant.GHOST -> ButtonColors(
            Color.Transparent,
            MaterialTheme.colorScheme.onSurface
        )

        ButtonVariant.LINK -> ButtonColors(
            Color.Transparent,
            MaterialTheme.colorScheme.primary
        )
    }
}

// --- Size Handling ---
fun getButtonPadding(size: ButtonSize): PaddingValues {
    return when (size) {
        ButtonSize.SM -> PaddingValues(horizontal = 12.dp, vertical = 6.dp)
        ButtonSize.LG -> PaddingValues(horizontal = 24.dp, vertical = 12.dp)
        ButtonSize.ICON -> PaddingValues(10.dp)
        else -> PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    }
}

fun getCornerRadius(size: ButtonSize): Int {
    return when (size) {
        ButtonSize.SM -> 6
        ButtonSize.LG -> 10
        else -> 8
    }
}
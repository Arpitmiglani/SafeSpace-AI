// Breadcrumb.kt
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// --- Data Model (Cleaner than multiple components) ---
data class BreadcrumbItem(
    val label: String,
    val onClick: (() -> Unit)? = null
)

// --- Main Breadcrumb ---
@Composable
fun Breadcrumb(
    items: List<BreadcrumbItem>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, item ->

            // Item
            Text(
                text = item.label,
                style = MaterialTheme.typography.bodySmall,
                color = if (item.onClick != null)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = if (item.onClick != null) {
                    Modifier.clickable { item.onClick.invoke() }
                } else Modifier
            )

            // Separator (>)
            if (index < items.lastIndex) {
                Text(
                    text = "›",
                    modifier = Modifier.padding(horizontal = 6.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
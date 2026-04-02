// Accordion.kt
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Stateless Accordion Item (Recommended for production) ---
@Composable
fun AccordionItem(
    title: String,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        // Trigger
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToggle() }
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium
            )

            val rotation by animateFloatAsState(
                targetValue = if (isExpanded) 180f else 0f,
                animationSpec = tween(200),
                label = "arrowRotation"
            )

            Text(
                text = "⌄",
                fontSize = 16.sp,
                modifier = Modifier.rotate(rotation)
            )
        }

        // Content with animation
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(animationSpec = tween(200)) + fadeIn(),
            exit = shrinkVertically(animationSpec = tween(200)) + fadeOut()
        ) {
            Column(modifier = Modifier.padding(bottom = 16.dp)) {
                content()
            }
        }

        Divider()
    }
}


// --- Stateful Accordion (Simple Usage) ---
@Composable
fun Accordion(
    items: List<AccordionData>
) {
    var expandedIndex by remember { mutableStateOf<Int?>(null) }

    Column {
        items.forEachIndexed { index, item ->
            AccordionItem(
                title = item.title,
                isExpanded = expandedIndex == index,
                onToggle = {
                    expandedIndex = if (expandedIndex == index) null else index
                }
            ) {
                item.content()
            }
        }
    }
}


// --- Data Model ---
data class AccordionData(
    val title: String,
    val content: @Composable () -> Unit
)
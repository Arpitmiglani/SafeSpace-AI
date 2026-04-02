// StatsRow.kt
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class StatItem(
    val label: String,
    val value: Int,
    val type: StatType
)

enum class StatType {
    INCIDENTS,
    ALERTS,
    CONTACTS,
    POINTS
}

@Composable
fun StatsRow(
    incidentCount: Int = 0,
    alertCount: Int = 0,
    contactCount: Int = 0,
    points: Int = 0
) {

    val stats = listOf(
        StatItem("Incidents", incidentCount, StatType.INCIDENTS),
        StatItem("Alerts", alertCount, StatType.ALERTS),
        StatItem("Contacts", contactCount, StatType.CONTACTS),
        StatItem("Points", points, StatType.POINTS)
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        stats.chunked(2).forEachIndexed { rowIndex, rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEachIndexed { index, stat ->
                    AnimatedStatCard(
                        stat = stat,
                        delay = (rowIndex * 2 + index) * 50,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedStatCard(
    stat: StatItem,
    delay: Int,
    modifier: Modifier = Modifier
) {

    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(delay.toLong())
        visible = true
    }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 300),
        label = "alphaAnim"
    )

    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else 20f,
        animationSpec = tween(durationMillis = 300),
        label = "offsetAnim"
    )

    val (color, icon) = getStatStyle(stat.type)

    Card(
        modifier = modifier
            .graphicsLayer {
                translationY = offsetY
                this.alpha = alpha
            },
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = icon,
                fontSize = 18.sp,
                color = color
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = stat.value.toString(),
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = stat.label,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.alpha(0.7f)
                )
            }
        }
    }
}

// --- Helpers ---

@Composable
fun getStatStyle(type: StatType): Pair<Color, String> {
    return when (type) {
        StatType.INCIDENTS -> Pair(
            MaterialTheme.colorScheme.primary,
            "📄"
        )

        StatType.ALERTS -> Pair(
            MaterialTheme.colorScheme.tertiary,
            "⚠️"
        )

        StatType.CONTACTS -> Pair(
            MaterialTheme.colorScheme.secondary,
            "👥"
        )

        StatType.POINTS -> Pair(
            MaterialTheme.colorScheme.primary,
            "🏆"
        )
    }
}
// Calendar.kt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppCalendar(
    modifier: Modifier = Modifier,
    onDateSelected: (Long?) -> Unit
) {
    val state = rememberDatePickerState()

    DatePicker(
        state = state,
        modifier = modifier
    )

    // Callback
    LaunchedEffect(state.selectedDateMillis) {
        onDateSelected(state.selectedDateMillis)
    }
}
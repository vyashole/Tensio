package tech.vyas.tensio.presentation.screen.addrecord

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.domain.usecase.AddBpEntryUseCase
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AddRecordViewModel @Inject constructor(
    private val addBpEntry: AddBpEntryUseCase
) : ViewModel() {

    var measuredAt by mutableStateOf(LocalDateTime.now())
        private set
    var systolic by mutableStateOf("")
        private set
    var diastolic by mutableStateOf("")
        private set
    var pulse by mutableStateOf("")
        private set
    var comments by mutableStateOf("")
        private set

    fun onMeasuredAtChange(value: LocalDateTime) {
        measuredAt = value
    }

    fun onSystolicChange(value: String) {
        systolic = value
    }

    fun onDiastolicChange(value: String) {
        diastolic = value
    }

    fun onPulseChange(value: String) {
        pulse = value
    }

    fun onCommentsChange(value: String) {
        comments = value
    }

    fun saveEntry(onSuccess: () -> Unit) {
        val sys = systolic.toIntOrNull() ?: return
        val dia = diastolic.toIntOrNull() ?: return
        val pls = pulse.toIntOrNull() ?: return
        viewModelScope.launch {
            addBpEntry(
                BpEntry(
                    measuredAt = measuredAt,
                    systolic = sys,
                    diastolic = dia,
                    pulse = pls,
                    comments = comments.ifBlank { null }
                )
            )
            onSuccess()
        }
    }
}

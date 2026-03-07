package tech.vyas.tensio.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.domain.usecase.AddBpEntryUseCase
import tech.vyas.tensio.domain.usecase.DeleteBpEntryUseCase
import tech.vyas.tensio.domain.usecase.GetBpEntriesUseCase
import tech.vyas.tensio.domain.usecase.UpdateBpEntryUseCase
import javax.inject.Inject

@HiltViewModel
class BpEntryViewModel @Inject constructor(
    private val getBpEntries: GetBpEntriesUseCase,
    private val addBpEntry: AddBpEntryUseCase,
    private val updateBpEntry: UpdateBpEntryUseCase,
    private val deleteBpEntry: DeleteBpEntryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BpEntryUiState(isLoading = true))
    val uiState: StateFlow<BpEntryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getBpEntries()
                .catch { e ->
                    _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
                }
                .collect { entries ->
                    _uiState.update { it.copy(entries = entries, isLoading = false) }
                }
        }
    }

    fun addEntry(entry: BpEntry) {
        viewModelScope.launch { addBpEntry(entry) }
    }

    fun updateEntry(entry: BpEntry) {
        viewModelScope.launch { updateBpEntry(entry) }
    }

    fun deleteEntry(entry: BpEntry) {
        viewModelScope.launch { deleteBpEntry(entry) }
    }
}

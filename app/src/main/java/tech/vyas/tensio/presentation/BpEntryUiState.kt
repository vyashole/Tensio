package tech.vyas.tensio.presentation

import tech.vyas.tensio.domain.model.BpEntry

data class BpEntryUiState(
    val entries: List<BpEntry> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

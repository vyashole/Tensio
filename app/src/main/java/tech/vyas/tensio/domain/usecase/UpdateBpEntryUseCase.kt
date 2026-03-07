package tech.vyas.tensio.domain.usecase

import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.domain.repository.BpEntryRepository
import javax.inject.Inject

class UpdateBpEntryUseCase @Inject constructor(
    private val repository: BpEntryRepository
) {
    suspend operator fun invoke(entry: BpEntry) = repository.updateEntry(entry)
}

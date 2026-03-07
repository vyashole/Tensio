package tech.vyas.tensio.domain.usecase

import kotlinx.coroutines.flow.Flow
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.domain.repository.BpEntryRepository
import javax.inject.Inject

class GetBpEntriesUseCase @Inject constructor(
    private val repository: BpEntryRepository
) {
    operator fun invoke(): Flow<List<BpEntry>> = repository.getAllEntries()
}

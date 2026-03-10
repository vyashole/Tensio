package tech.vyas.tensio.data.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import tech.vyas.tensio.data.local.dao.BpEntryDao
import tech.vyas.tensio.data.local.database.TensioDatabase
import tech.vyas.tensio.data.repository.BpEntryRepositoryImpl
import tech.vyas.tensio.domain.repository.BpEntryRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DatabaseModule {

    @Binds
    @Singleton
    abstract fun bindBpEntryRepository(
        impl: BpEntryRepositoryImpl
    ): BpEntryRepository

    companion object {
        @Provides
        @Singleton
        fun provideDatabase(@ApplicationContext context: Context): TensioDatabase =
            Room.databaseBuilder(context, TensioDatabase::class.java, "tensio_db")
                .addMigrations(TensioDatabase.MIGRATION_1_2)
                .build()

        @Provides
        @Singleton
        fun provideBpEntryDao(database: TensioDatabase): BpEntryDao =
            database.bpEntryDao()
    }
}

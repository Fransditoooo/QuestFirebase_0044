package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.Siswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch

sealed interface StatusUiDetail {
    data class Success(val siswa: Siswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(
    private val idSiswa: Long,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetail.Loading
            statusUiDetail = try {
                val siswa = repositorySiswa.getSiswaById(idSiswa)
                if (siswa != null) {
                    StatusUiDetail.Success(siswa)
                } else {
                    StatusUiDetail.Error
                }
            } catch (e: Exception) {
                StatusUiDetail.Error
            }
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.deleteDataSiswa(idSiswa)
    }
}

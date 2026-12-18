package com.example.myfirebase.repositori

import com.example.myfirebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun deleteDataSiswa(id: Long)
}

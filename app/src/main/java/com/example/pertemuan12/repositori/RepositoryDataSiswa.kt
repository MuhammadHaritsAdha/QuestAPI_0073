package com.example.pertemuan12.repositori

import com.example.pertemuan12.modeldata.DataSiswa
import com.example.pertemuan12.apiservice.ServiceApiSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa() : List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa) :retrofit2.Response<Void>
    suspend fun getSatuSiswa(id:Int) : DataSiswa
    suspend fun editSatuSiswa(id:Int,dataSiswa: DataSiswa):retrofit2.Response<Void>
    suspend fun hapusSatuSiswa(id:Int):retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
):RepositoryDataSiswa{
    override suspend fun getDataSiswa() : List<DataSiswa> = serviceApiSiswa.getSiswa()
    override suspend fun postDataSiswa(dataSiswa: DataSiswa):retrofit2.Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)
    override suspend fun getSatuSiswa(id: Int): DataSiswa {
        val allSiswa = runCatching { serviceApiSiswa.getSiswa() }.getOrNull()
        val foundInList = allSiswa?.find { it.id == id }
        if (foundInList != null) {
            return foundInList
        }
        return runCatching { serviceApiSiswa.getSatuSiswa(id) }
            .getOrElse {
                runCatching { serviceApiSiswa.getSatuTeman(id) }
                    .getOrThrow()
            }
    }

    override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> {
        return runCatching { serviceApiSiswa.editSatuSiswa(id, dataSiswa) }
            .getOrElse {
                runCatching { serviceApiSiswa.editSatuSiswaPost(id, dataSiswa) }
                    .getOrElse { serviceApiSiswa.editSatuSiswaBody(dataSiswa) }
            }
    }

    override suspend fun hapusSatuSiswa(id: Int): Response<Void> {
        return runCatching { serviceApiSiswa.hapusSatuSiswa(id) }
            .getOrElse {
                runCatching { serviceApiSiswa.hapusSatuSiswaPost(id) }
                    .getOrElse { serviceApiSiswa.hapusSatuSiswaGet(id) }
            }
    }
}
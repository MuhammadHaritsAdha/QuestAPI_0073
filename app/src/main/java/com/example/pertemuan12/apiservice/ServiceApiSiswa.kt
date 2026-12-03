package com.example.pertemuan12.apiservice

import com.example.pertemuan12.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST(value = "insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): Response<Void>

    @GET(value = "bacaTeman.php")
    suspend fun getSatuSiswa(@Query(value = "id") id: Int): DataSiswa

    @GET(value = "bacaTeman.php")
    suspend fun getSiswaWithId(@Query(value = "id") id: Int): List<DataSiswa>

    @GET(value = "baca1Teman.php")
    suspend fun getSatuTeman(@Query(value = "id") id: Int): DataSiswa

    @PUT(value = "editTM.php")
    suspend fun editSatuSiswa(@Query(value = "id") id: Int, @Body dataSiswa: DataSiswa): Response<Void>

    @POST(value = "editTM.php")
    suspend fun editSatuSiswaPost(@Query(value = "id") id: Int, @Body dataSiswa: DataSiswa): Response<Void>

    @POST(value = "editTM.php")
    suspend fun editSatuSiswaBody(@Body dataSiswa: DataSiswa): Response<Void>

    @DELETE(value = "deleteTM.php")
    suspend fun hapusSatuSiswa(@Query(value = "id") id: Int): Response<Void>

    @POST(value = "deleteTM.php")
    suspend fun hapusSatuSiswaPost(@Query(value = "id") id: Int): Response<Void>

    @GET(value = "deleteTM.php")
    suspend fun hapusSatuSiswaGet(@Query(value = "id") id: Int): Response<Void>
}
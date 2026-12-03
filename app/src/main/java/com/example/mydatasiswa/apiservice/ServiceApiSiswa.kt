package com.example.mydatasiswa.apiservice

import com.example.mydatasiswa.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @GET("bacaTeman.php/(id)")
    suspend fun getStatusSiswa(@Query("id") id: Int): DataSiswa

    @PUT("editTM.php/(id)")
    suspend fun editDataSiswa(@Query("id") id:Int, @Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @DELETE("deletTM.php/(id)")
    suspend fun hapusStatusSiswa(@Query("id") id: Int):retrofit2.Response<Void>

}
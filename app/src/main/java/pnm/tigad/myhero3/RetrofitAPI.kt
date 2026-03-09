package pnm.tigad.myhero3

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitAPI {

    val retrofit = Retrofit.Builder()
        .baseUrl("https://indonesia-public-static-api.vercel.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: heroService = retrofit.create(heroService::class.java)

    val retrofitPotter = Retrofit.Builder()
        .baseUrl("https://potterapi-fedeperin.vercel.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val potterService: PotterService = retrofitPotter.create(PotterService::class.java)
}
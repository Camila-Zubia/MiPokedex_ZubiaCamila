package zubia.camila.mypokedex.model.data.retrofit

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import zubia.camila.mypokedex.model.domain.Pokemon
import zubia.camila.mypokedex.model.dto.ListElementDTO
import zubia.camila.mypokedex.model.dto.PokemonDTO

interface ApiService{
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id" ) pokemonNum: Int): Response<PokemonDTO>

    @GET("pokemon")
    suspend fun getPokemons(): Response<List<ListElementDTO>>


}
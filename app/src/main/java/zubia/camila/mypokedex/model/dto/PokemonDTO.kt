package zubia.camila.mypokedex.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonDTO(@SerialName("id") val number: Int,
                      val name: String,
                      val height: Float,
                      val weight: Float,
                      val abilities: Array<AbilityDTO>,
                      @SerialName("sprites") val image: ImageDTO,
                      val types: Array<TypeDTO>)
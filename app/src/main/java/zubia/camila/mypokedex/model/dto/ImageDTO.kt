package zubia.camila.mypokedex.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImageDTO(@SerialName("front_default") val frontDefault: String,
    @SerialName("bak_default") val backDefault: String)

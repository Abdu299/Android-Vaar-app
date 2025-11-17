@file:Suppress("NAME_SHADOWING")

package no.uio.ifi.in2000.team1.vrapp.model.metalertsData

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.double
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

object ApiManage {

    suspend fun featuresArray(client:HttpClient, url:String) : JsonArray?{ //returns all data
         return try{
             val response = client.get(url)
             val jsonStr = response.bodyAsText()
             val jsonEle: JsonElement= Json.parseToJsonElement(jsonStr)
             if (response.status.value >= 400) {
                 return null
             }
             jsonEle.jsonObject["features"]?.jsonArray

        }catch (e: Exception){
             println("error at return_f")
            return null
        }

    }
     fun returnGeo(ele: JsonElement?) : Geometry?{ // returns geometry for weatherData
        if (ele == null){return null}
         return try {
            val type = ele.jsonObject["type"]?.jsonPrimitive?.content

            val firstArray = ele.jsonObject["coordinates"]?.jsonArray?.first()?.jsonArray
            if (firstArray?.first()?.jsonArray?.firstOrNull() !is JsonArray) {


                val coordinates = ele.jsonObject["coordinates"]?.jsonArray?.map { it ->
                    it.jsonArray.map { it ->
                        it.jsonArray.map {
                            it.jsonPrimitive.double
                        }
                    }
                }
                if (coordinates != null && type != null) {
                    Geometry(coordinates, type)
                } else {
                    return null
                }
            }else{
                val coordinates = ele.jsonObject["coordinates"]?.jsonArray?.map { it ->
                    it.jsonArray.map { it ->
                        it.jsonArray.map { it ->
                            it.jsonArray.map {
                                it.jsonPrimitive.double
                            }
                        }
                    }
                }
                val transformedList: List<List<List<Double>>>? = coordinates?.map { it.first() }
                if (coordinates != null && type != null) {
                    Geometry(transformedList!!, type)
                } else {
                    return null
                }
            }

        }catch (e: Exception){
            println("error at return_G")
            return null
        }
    }
     fun returnWhen (ele: JsonElement?): When?{ //returns When for geometry
        if (ele == null){return null}
        return try {
            val interval = ele.jsonObject["interval"]?.jsonArray?.map {
                it.jsonPrimitive.content
            }

            if (interval != null){
                When(interval)

            }else{null}
        }catch (e:Exception){
            println("error at return_w")
            return null
        }
    }
    fun returnProperties(ele: JsonElement?) : Properties? {
        if (ele == null){return null}
       return  try {
            val area= ele.jsonObject["area"]?.jsonPrimitive?.content
            val awarenessResponse= ele.jsonObject["awarenessResponse"]?.jsonPrimitive?.content
            val awarenessSeriousness= ele.jsonObject["awarenessSeriousness"]?.jsonPrimitive?.content
            val awarenessLevel= ele.jsonObject["awareness_level"]?.jsonPrimitive?.content
            val awarenessType= ele.jsonObject["awareness_type"]?.jsonPrimitive?.content
            val certainty= ele.jsonObject["certainty"]?.jsonPrimitive?.content
            val consequences= ele.jsonObject["consequences"]?.jsonPrimitive?.content

            val county= ele.jsonObject["county"]?.jsonArray?.map {
                it.jsonPrimitive.content
            }

            val description= ele.jsonObject["description"]?.jsonPrimitive?.content
            val event= ele.jsonObject["event"]?.jsonPrimitive?.content
            val eventAwarenessName= ele.jsonObject["eventAwarenessName"]?.jsonPrimitive?.content
            val eventEndingTime= ele.jsonObject["eventEndingTime"]?.jsonPrimitive?.content
            val geographicDomain= ele.jsonObject["geographicDomain"]?.jsonPrimitive?.content
            val id= ele.jsonObject["id"]?.jsonPrimitive?.content
            val instruction= ele.jsonObject["instruction"]?.jsonPrimitive?.content

            val resources= returnResorsProp(ele.jsonObject["resources"]?.jsonArray)

            val riskMatrixColor= ele.jsonObject["riskMatrixColor"]?.jsonPrimitive?.content
            val severity= ele.jsonObject["severity"]?.jsonPrimitive?.content
            val title= ele.jsonObject["title"]?.jsonPrimitive?.content
            val triggerLevel= ele.jsonObject["triggerLevel"]?.jsonPrimitive?.content
            val type= ele.jsonObject["type"]?.jsonPrimitive?.content


            if (title != null && description!= null && consequences != null && awarenessSeriousness != null && awarenessResponse != null && awarenessLevel != null && id != null) {
                Properties(
                    area,
                    awarenessResponse,
                    awarenessSeriousness,
                    awarenessLevel,
                    awarenessType,
                    certainty,
                    consequences,
                    county,
                    description,
                    event,
                    eventAwarenessName,
                    eventEndingTime,
                    geographicDomain,
                    id,
                    instruction,
                    resources,
                    riskMatrixColor,
                    severity,
                    title,
                    triggerLevel,
                    type
                )
            }
           else{
               null
            }

        }catch (e:Exception){
            println("error at return_p")
            return null
        }
    }
    private  fun returnResorsProp(ele: JsonArray?):List<Resource>?{
        if (ele == null){return null}
        return try {
            ele.mapNotNull {del ->
                val description = del.jsonObject["description"]?.jsonPrimitive?.content
                val mimeType = del.jsonObject["mimeType"]?.jsonPrimitive?.content
                val uri = del.jsonObject["uri"]?.jsonPrimitive?.content

                if (description != null && mimeType != null && uri != null) {
                    Resource(description, mimeType, uri)
                } else {
                    null
                }
            }
        }catch (e:Exception){
            println("error at return_p_r")
            return null
        }
    }
}


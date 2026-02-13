private const val BASE_URL = "https://unstats.un.org/sdgapi/swagger/#/"

Private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build

interface ODSApi {
    @GET("v1/sdg/Goal/{goalCode}/Target/List")
    suspend fun getGoalTargets(
        @Path("goalCode") goalCode: String,
        @Query("includechildren") includeChildren: Boolean = true
    ): List <GoalTargets>
}

object ODSApi {
    val retrofitService: ODSApi by lazy {
        retrofit.create(ODSApi::class.java)
    }
}

sealed interface OdsUiState{
    data class Success(val ODS: List<ODSModel>): OdsUiState
    object error : OdsUiState
    object loading : OdsUiState
}

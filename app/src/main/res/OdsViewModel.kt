class OdsViewModel : ViewModel{

    var OdsUiState : OdsUiState by mutableStateOf(OdsUiState.Loading)
        private set

    init {
        getOds()
    }

    private fun getOds(){
        viewModelScope.launch{
            OdsUiState = try {
                val result = OdsApi.retrofitService.getOds()
                OdsUiState.Success(result)
            }catch (e: IOException){
                OdsUiState.Error
            }
        }
    }
}
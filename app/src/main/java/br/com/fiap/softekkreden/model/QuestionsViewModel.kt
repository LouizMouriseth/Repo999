import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class QuestionsViewModel : ViewModel() {

    private val _questions = MutableLiveData<List<Question>>()
    val questions: LiveData<List<Question>> = _questions

    fun carregarQuestions() {
        RetrofitClient.instance.getQuestions().enqueue(object : Callback<List<Question>> {
            override fun onResponse(call: Call<List<Question>>, response: Response<List<Question>>) {
                if (response.isSuccessful) {
                    val lista = response.body()
                    _questions.value = lista ?: emptyList()
                    Log.d("QuestionsViewModel", "Perguntas recebidas: ${lista?.size}")
                } else {
                    println("Erro: ${response.code()}")
                    Log.e("QuestionsViewModel", "Erro no GET: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Question>>, t: Throwable) {
                Log.e("QuestionsViewModel", "Falha no GET: ${t.message}")
            }
        })
    }
}

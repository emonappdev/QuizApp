package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import com.example.quizapp.databinding.ActivityPlayBinding
import kotlin.collections.get




class PlayActivity : AppCompatActivity() {
    private val viewModel: PlayViewModel by viewModels()
    lateinit var binding: ActivityPlayBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
           val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
       }


        showCurrentQuestion()




        binding.nextBtn.setOnClickListener {
            val selectedIndex =
                binding.radioGroupBtn
                    .indexOfChild(findViewById
                        (binding.radioGroupBtn.checkedRadioButtonId))
            if (selectedIndex != -1){
                viewModel.checkAnswer(selectedIndex)
                setNextQuestion()
            }else{
                Toast .makeText(this,"Please select any Question", Toast.LENGTH_LONG).show()
            }




        }

    }

    private fun showCurrentQuestion() {

        val currentQuestion = viewModel.getCurrentQuestion()

        binding.questionTv.text = currentQuestion.question
        binding.option1.text = currentQuestion.option[0]
        binding.option2.text = currentQuestion.option[1]
        binding.option3.text = currentQuestion.option[2]
        binding.option4.text = currentQuestion.option[3]
        binding.radioGroupBtn.clearCheck()
    }


    private fun PlayActivity.setNextQuestion() {

        val nextQuestion = viewModel.getNextQuestion()

        if (nextQuestion != null) {
            showCurrentQuestion()
        } else {
            val resultsIntent = Intent(this@PlayActivity, ResultActivity::class.java)
            resultsIntent.putExtra("Score", viewModel.getScore())
            startActivity(resultsIntent)
        }

    }


}
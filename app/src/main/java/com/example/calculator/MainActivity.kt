package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.calculator.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var oldText = ""
    var sign: Sign? = null
     var lastNumber: Double = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.activityMain)
        addCallBacks()


    }

    private fun addCallBacks() {
        binding.CBTN.setOnClickListener { clearInput() }
        binding.equalBTN.setOnClickListener { binding.textResult.text = doCurrentOperation().toString() }
        binding.plusBTN.setOnClickListener { prepareOperation(Sign.PLUS) }
        binding.minusBTN.setOnClickListener { prepareOperation(Sign.MINUS) }
        binding.devideBTN.setOnClickListener { prepareOperation(Sign.DEIVIDE) }
        binding.modulsBTN.setOnClickListener { prepareOperation(Sign.MODULUS) }
        binding.multiplyBTN.setOnClickListener { prepareOperation(Sign.MULTIPLY) }
    }

    private fun doCurrentOperation(): Double {
        val secondNumber = binding.textResult.text.toString().toDouble()
         return when (sign){
            Sign.PLUS -> lastNumber +secondNumber
            Sign.DEIVIDE -> lastNumber / secondNumber
            Sign.MODULUS ->lastNumber % secondNumber
            Sign.MULTIPLY -> lastNumber * secondNumber
            Sign.MINUS -> lastNumber - secondNumber
            null -> 0.0
        }
    }


    fun clickNumber(view: View) {
        clearInput()
        val btn = view as Button
        val btnText = btn.text.toString()
        if (oldText.length < 8) {
            oldText  += btnText
                binding.textResult.text = oldText
        } else {
            Toast.makeText(baseContext,"You Can't Enter more than 8 values", Toast.LENGTH_LONG).show()
        }
    }
    private fun clearInput(){
        oldText = ""
        binding.textResult.text = ""
    }
    private fun prepareOperation(inputSign:Sign){
        lastNumber = binding.textResult.text.toString().toDouble()
        sign = inputSign
        clearInput()
    }



}
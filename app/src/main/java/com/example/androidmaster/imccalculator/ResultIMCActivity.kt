package com.example.androidmaster.imccalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.androidmaster.R
import com.example.androidmaster.imccalculator.ImcCalculatorActivity.Companion.IMC_KEY


class ResultIMCActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvResult: TextView
    private lateinit var tvIMC: TextView
    private lateinit var tvMessage: TextView
    private lateinit var btnReCalculate: Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result_imcactivity)
        val result: Double = intent.extras?.getDouble(IMC_KEY) ?: -1.0
        initComponents()
        initUI(result)
        initListener()
    }
//funcion para un boton que haga retroceder a la pantalla anterior
private fun initListener(){
    btnReCalculate.setOnClickListener {
        onBackPressedDispatcher.onBackPressed()
    }
}

    private fun initUI(result: Double) {
        tvIMC.text = result.toString()
        when (result) {
            in 0.00..18.50 -> {//bajo peso
                tvResult.text = getString(R.string.resultado_peso_bajo)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.peso_bajo))// como pintar un mensaje del color requerido
                tvMessage.text = getString(R.string.descripcion_peso_bajo)
            }

            in 18.51..24.99 -> {//peso normal
                tvResult.text = getString(R.string.resultado_peso_normal)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.peso_normal))
                tvMessage.text = getString(R.string.descipcion_peso_normal)
            }

            in 25.00..29.99 -> {//sobrepeso
                tvResult.text = getString(R.string.resultado_sobrepeso)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.peso_sobrepeso))
                tvMessage.text = getString(R.string.descripcion_sobrepeso)
            }

            in 30.00..99.00 -> {//obesidad
                tvResult.text = getString(R.string.resultado_obesidad)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.obesidad))
                tvMessage.text = getString(R.string.descripcion_obesidad)
            }
            else-> {//error
                tvResult.text = getString(R.string.error)
                tvIMC.text= getString(R.string.error)
                tvMessage.text = getString(R.string.error)
            }
        }
    }

    private fun initComponents() {
        tvTitle = findViewById(R.id.tvTitle)
        tvResult = findViewById(R.id.tvResult)
        tvIMC = findViewById(R.id.tvIMC)
        tvMessage = findViewById(R.id.tvMessage)
        btnReCalculate = findViewById(R.id.btnReCalculate)
    }

}
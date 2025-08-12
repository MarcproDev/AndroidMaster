package com.example.androidmaster.imccalculator

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.example.androidmaster.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.slider.RangeSlider
import java.text.DecimalFormat
import kotlin.math.pow
import kotlin.math.roundToInt

class ImcCalculatorActivity : AppCompatActivity() {

    private var isMaleSelected: Boolean = true
    private var isFemaleSelected: Boolean = false
    private var currentWeight: Int = 60
    private var currentAge: Int = 50

    private var currentHeight: Int = 120


    private lateinit var viewMale: CardView
    private lateinit var viewFemale: CardView
    private lateinit var tvHeight: TextView
    private lateinit var rsHeight: RangeSlider
    private lateinit var btnAdditionWeight: FloatingActionButton
    private lateinit var btnSubtractWeight: FloatingActionButton
    private lateinit var tvWeight: TextView
    private lateinit var btnSubstractionAge: FloatingActionButton
    private lateinit var btnAdditionAge: FloatingActionButton
    private lateinit var tvAge: TextView
    private lateinit var btnCalculator: Button

    companion object {
        const val IMC_KEY = "IMC_RESULT"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_imc_calculator)
        initComponents()
        initListeners()
        initUI()
    }

    private fun initComponents() {
        viewMale = findViewById(R.id.viewMale)
        viewFemale = findViewById(R.id.viewFemale)
        tvHeight = findViewById(R.id.tvHeight)
        rsHeight = findViewById(R.id.rsHeight)
        btnAdditionWeight = findViewById(R.id.btnAdditionWeight)
        btnSubtractWeight = findViewById(R.id.btnSubtractWeight)
        tvWeight = findViewById(R.id.tvWeight)
        btnSubstractionAge = findViewById(R.id.btnSubstractionAge)
        btnAdditionAge = findViewById(R.id.btnAdditionAge)
        tvAge = findViewById(R.id.tvAge)
        btnCalculator = findViewById(R.id.btnCalculator)

    }

    @SuppressLint("SetTextI18n")
    private fun initListeners() {

        viewMale.setOnClickListener {
            changeGender()
            setGenderColor()
        }
        viewFemale.setOnClickListener {
            changeGender()
            setGenderColor()
        }
        rsHeight.addOnChangeListener { _, value, _ ->
            val df =
                DecimalFormat("#.##") //forma de formatear para que no se use el numero decimal y se muestre entero.
            currentHeight = df.format(value).toInt()
            tvHeight.text = "$currentHeight cm"
        }


        btnAdditionWeight.setOnClickListener {
            currentWeight += 1
            setWeight()
        }
        btnSubtractWeight.setOnClickListener {
            currentWeight -= 1
            setWeight()
        }
        btnSubstractionAge.setOnClickListener {
            currentAge -= 1
            setAge()
        }
        btnAdditionAge.setOnClickListener {
            currentAge += 1
            setAge()
        }
        btnCalculator.setOnClickListener {
            val result = calculateIMC()
            navigateToResult(result)
        }
    }

    private fun navigateToResult(result: Double) {
        val intent = Intent(this, ResultIMCActivity::class.java)
        intent.putExtra(IMC_KEY, result)
        startActivity(intent)
    }

    private fun calculateIMC(): Double {
        val heightInMeters = currentHeight.toDouble() / 100
        val imc = currentWeight / (heightInMeters.pow(2))
        val roundedImc = (imc * 100).roundToInt() / 100.0
        return roundedImc
    }

    private fun setAge() {
        tvAge.text = currentAge.toString()
    }

    private fun setWeight() {
        tvWeight.text = currentWeight.toString()
    }

    private fun changeGender() {
        isMaleSelected = !isMaleSelected
        isFemaleSelected = !isFemaleSelected

    }

    private fun setGenderColor() {
        viewMale.setCardBackgroundColor(getBackgroundColor(isMaleSelected))
        viewFemale.setCardBackgroundColor(getBackgroundColor(isFemaleSelected))

    }

    private fun getBackgroundColor(isSelectedComponent: Boolean): Int {
        val colorReference = if (isSelectedComponent) {
            R.color.background_component_selected
        } else {
            R.color.background_component
        }
        return ContextCompat.getColor(this, colorReference)


    }

    private fun initUI() {
        setGenderColor()
        setWeight()
        setAge()
    }
}


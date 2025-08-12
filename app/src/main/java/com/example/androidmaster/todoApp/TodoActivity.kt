package com.example.androidmaster.todoApp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidmaster.R
import com.example.androidmaster.todoApp.TaskCategory.*

class TodoActivity : AppCompatActivity() {
    /*listOf : es el que se encarga de mostrar en la app lo que se va a ver*/
    private val tasks = mutableListOf(
        Task("pruebaBusiness", Business),
        Task("pruebaPersonal", Personal),
        Task("pruebaOther", Other)
    )
    private val categories = listOf(
        Business,
        Personal,
        Other
    )
    private lateinit var rvCategories: RecyclerView
    private lateinit var rvTask: RecyclerView
    private lateinit var categoriesAdapter: CategoriesAdapter
    private lateinit var taskAdapter: TaskAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_todo)
        initComponent()
        initUi()
    }

    private fun initUi() {
        categoriesAdapter = CategoriesAdapter(categories)
        /*layoutManager: se encarga de que la vista sea vertical u horizontal*/
        rvCategories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = categoriesAdapter

        taskAdapter = TaskAdapter(tasks)
        rvTask.layoutManager = LinearLayoutManager(this)
        rvTask.adapter = taskAdapter
    }

    private fun initComponent() {
        rvCategories = findViewById(R.id.rvCategories)
        rvTask = findViewById(R.id.rvTask)
    }
}
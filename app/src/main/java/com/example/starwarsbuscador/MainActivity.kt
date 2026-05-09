package com.example.starwarsbuscador.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.starwarsbuscador.R
import com.example.starwarsbuscador.ui.adapters.CharacterAdapter
import com.example.starwarsbuscador.viewmodel.MainViewModel
import com.example.starwarsbuscador.viewmodel.UiState

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: CharacterAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvError: TextView
    private lateinit var btnRetry: Button
    private lateinit var editTextSearch: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        setupViews()
        setupRecyclerView()
        observeViewModel()
        setupSearchListener()
    }

    private fun setupViews() {
        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)
        tvError = findViewById(R.id.tvError)
        btnRetry = findViewById(R.id.btnRetry)
        editTextSearch = findViewById(R.id.editTextSearch)

        btnRetry.setOnClickListener {
            viewModel.fetchCharacters()
        }
    }

    private fun setupRecyclerView() {
        adapter = CharacterAdapter()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.uiState.observe(this) { state ->
            when (state) {
                is UiState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                    tvError.visibility = View.GONE
                    btnRetry.visibility = View.GONE
                }
                is UiState.Success -> {
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                    tvError.visibility = View.GONE
                    btnRetry.visibility = View.GONE
                    adapter.submitList(state.characters)
                }
                is UiState.Error -> {
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.GONE
                    tvError.visibility = View.VISIBLE
                    btnRetry.visibility = View.VISIBLE
                    tvError.text = state.message
                }
            }
        }
    }

    private fun setupSearchListener() {
        editTextSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.filterCharacters(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}
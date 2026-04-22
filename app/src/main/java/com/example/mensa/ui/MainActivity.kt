package com.example.mensa.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.mensa.R
import com.example.mensa.databinding.ActivityMainBinding
import com.example.mensa.viewmodel.MensaViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MensaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Observe UI state
        lifecycleScope.launchWhenStarted {
            viewModel.uiState.collectLatest { state ->
                when (state) {
                    is MensaViewModel.UiState.Loading -> showLoading()
                    is MensaViewModel.UiState.Success -> {
                        hideLoading()
                        binding.viewPager.adapter = WeekPagerAdapter(state.days ?: emptyList())
                    }
                    is MensaViewModel.UiState.Error -> showError(state.throwable)
                }
            }
        }

        // Default: load TU Dresden main mensa (ID 59)
        viewModel.loadWeek(canteenId = 59)

        // Toolbar spinner for canteen selection
        setupCanteenSpinner()
    }

    private fun showLoading() = binding.progressBar.visibility = android.view.View.VISIBLE
    private fun hideLoading() = binding.progressBar.visibility = android.view.View.GONE
    private fun showError(throwable: Throwable?) {
        hideLoading()
        binding.errorText.text = throwable?.localizedMessage ?: "Unknown error"
        binding.errorText.visibility = android.view.View.VISIBLE
    }

    /** Populate the toolbar spinner with a few known canteens */
    private fun setupCanteenSpinner() {
        val canteens = listOf(
            Pair("TU Dresden – Hauptmensa", 59),
            Pair("HTWK Dresden – Matrix Mensa", 115),   // verify ID via search if needed
            Pair("TU Dresden – Mensa Johannes‑Kepler‑Straße", 60),
            Pair("TU Dresden – Mensa Heisenbergstraße", 61)
        )

        val adapter = android.widget.ArrayAdapter<String>(
            this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            canteens.map { it.first }
        )
        adapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        binding.toolbarSpinner.adapter = adapter

        binding.toolbarSpinner.onItemSelectedListener = object :
            android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, pos: Int, id: Long) {
                val (_, canteenId) = canteens[pos]
                viewModel.loadWeek(canteenId = canteenId)
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }
    }
}
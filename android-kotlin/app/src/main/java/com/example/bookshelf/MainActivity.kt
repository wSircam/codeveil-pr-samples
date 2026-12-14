package com.example.bookshelf

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.bookshelf.ui.ShelfViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val viewModel: ShelfViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val host = supportFragmentManager.findFragmentById(R.id.navHost) as NavHostFragment
        setupActionBarWithNavController(host.navController)

        val count = findViewById<TextView>(R.id.bookCount)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { count.text = it.books.size.toString() }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val host = supportFragmentManager.findFragmentById(R.id.navHost) as NavHostFragment
        return host.navController.navigateUp() || super.onSupportNavigateUp()
    }
}

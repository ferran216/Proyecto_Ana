package com.example.reusear.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.reusear.databinding.ActivityProjectDetailBinding
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.data.models.ItemCondition
import kotlinx.coroutines.launch

class CommunityItemDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProjectDetailBinding
    private var itemId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProjectDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        itemId = intent.getLongExtra("ITEM_ID", -1)

        if (itemId != -1L) {
            loadItemDetails()
        } else {
            finish()
        }
    }

    private fun loadItemDetails() {
        lifecycleScope.launch {
            val database = AppDatabase.getDatabase(applicationContext)
            val item = database.communityItemDao().getItemById(itemId)

            item?.let {
                binding.apply {
                    projectTitle.text = it.title
                    projectDescription.text = it.description
                    projectCategory.text = it.category
                    projectDifficulty.text = when (it.condition) {
                        ItemCondition.NUEVO -> "Nuevo"
                        ItemCondition.COMO_NUEVO -> "Como nuevo"
                        ItemCondition.BUEN_ESTADO -> "Buen estado"
                        ItemCondition.USADO -> "Usado"
                        ItemCondition.NECESITA_REPARACION -> "Necesita reparación"
                    }
                    projectTime.text = if (it.isOffered) "Ofrezco" else "Busco"

                    materialsList.text = "Ubicación: ${it.location}\n\nContacto: ${it.contactInfo}"
                    materialsLabel.text = "Información de contacto"
                    stepsLabel.visibility = android.view.View.GONE
                    stepsList.visibility = android.view.View.GONE
                    toggleCompletedButton.visibility = android.view.View.GONE
                    toggleFavoriteButton.visibility = android.view.View.GONE
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}


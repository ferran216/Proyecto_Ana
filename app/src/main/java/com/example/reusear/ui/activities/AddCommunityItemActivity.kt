package com.example.reusear.ui.activities

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.reusear.R
import com.example.reusear.databinding.ActivityAddCommunityItemBinding
import com.example.reusear.data.models.CommunityItem
import com.example.reusear.data.models.ItemCondition
import com.example.reusear.ui.viewmodels.CommunityViewModel

class AddCommunityItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCommunityItemBinding
    private val viewModel: CommunityViewModel by viewModels()
    private var selectedImageUri: Uri? = null

    private val requestCameraPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Take photo
            Toast.makeText(this, "Funcionalidad de cámara (implementar CameraX)", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, R.string.camera_permission_required, Toast.LENGTH_SHORT).show()
        }
    }

    private val pickImage = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            selectedImageUri = it
            binding.imagePreview.setImageURI(it)
            binding.imagePreview.visibility = android.view.View.VISIBLE
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCommunityItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.add_item)

        setupSpinners()
        setupButtons()
    }

    private fun setupSpinners() {
        // Category spinner
        val categories = arrayOf(
            getString(R.string.cat_garden),
            getString(R.string.cat_office),
            getString(R.string.cat_decoration),
            getString(R.string.cat_textile),
            getString(R.string.cat_furniture),
            getString(R.string.cat_electronics),
            getString(R.string.cat_toys),
            getString(R.string.cat_books),
            getString(R.string.cat_other)
        )
        binding.categorySpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        // Condition spinner
        val conditions = arrayOf(
            getString(R.string.condition_new),
            getString(R.string.condition_like_new),
            getString(R.string.condition_good),
            getString(R.string.condition_used),
            getString(R.string.condition_needs_repair)
        )
        binding.conditionSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            conditions
        )
    }

    private fun setupButtons() {
        binding.takePhotoButton.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED
            ) {
                // Take photo
                Toast.makeText(this, "Funcionalidad de cámara (implementar CameraX)", Toast.LENGTH_SHORT).show()
            } else {
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }
        }

        binding.choosePhotoButton.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.saveButton.setOnClickListener {
            saveItem()
        }
    }

    private fun saveItem() {
        val title = binding.titleInput.text.toString().trim()
        val description = binding.descriptionInput.text.toString().trim()
        val location = binding.locationInput.text.toString().trim()
        val contact = binding.contactInput.text.toString().trim()

        if (title.isEmpty() || description.isEmpty() || location.isEmpty() || contact.isEmpty()) {
            Toast.makeText(this, "Por favor rellena todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val category = binding.categorySpinner.selectedItem.toString()
        val condition = when (binding.conditionSpinner.selectedItemPosition) {
            0 -> ItemCondition.NUEVO
            1 -> ItemCondition.COMO_NUEVO
            2 -> ItemCondition.BUEN_ESTADO
            3 -> ItemCondition.USADO
            else -> ItemCondition.NECESITA_REPARACION
        }
        val isOffered = binding.offerRadio.isChecked

        val item = CommunityItem(
            title = title,
            description = description,
            category = category,
            condition = condition,
            location = location,
            contactInfo = contact,
            imageUrl = selectedImageUri?.toString(),
            isOffered = isOffered
        )

        viewModel.insertItem(item)
        Toast.makeText(this, R.string.item_added_message, Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}


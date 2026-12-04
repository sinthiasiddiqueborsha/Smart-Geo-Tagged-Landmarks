package com.example.smartlandmarks.ui.add

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.smartlandmarks.R
import com.example.smartlandmarks.location.LocationHelper
import com.example.smartlandmarks.ui.LandmarkViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

class AddLandmarkFragment : Fragment() {

    private val viewModel: LandmarkViewModel by activityViewModels()
    private lateinit var locationHelper: LocationHelper

    private var selectedImageUri: Uri? = null
    private lateinit var etTitle: TextInputEditText
    private lateinit var etLat: TextInputEditText
    private lateinit var etLon: TextInputEditText
    private lateinit var ivPreview: ImageView

    private val imagePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            ivPreview.setImageURI(uri)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_landmark, container, false)
        locationHelper = LocationHelper(requireContext())

        etTitle = view.findViewById(R.id.et_title)
        etLat = view.findViewById(R.id.et_lat)
        etLon = view.findViewById(R.id.et_lon)
        ivPreview = view.findViewById(R.id.iv_preview)

        val btnGetGps = view.findViewById<MaterialButton>(R.id.btn_get_gps)
        val btnSelectImage = view.findViewById<MaterialButton>(R.id.btn_select_image)
        val btnSave = view.findViewById<MaterialButton>(R.id.btn_save)

        val etLandmarkId = view.findViewById<TextInputEditText>(R.id.et_landmark_id)
        val btnDeleteById = view.findViewById<MaterialButton>(R.id.btn_delete_by_id)
        val btnRestoreById = view.findViewById<MaterialButton>(R.id.btn_restore_by_id)

        btnGetGps.setOnClickListener {
            GlobalScope.launch(Dispatchers.Main) {
                val loc = locationHelper.getCurrentLocation()
                if (loc != null) {
                    etLat.setText(loc.latitude.toString())
                    etLon.setText(loc.longitude.toString())
                    Toast.makeText(requireContext(), "GPS fetched successfully", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Unable to fetch location", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnSelectImage.setOnClickListener {
            imagePickerLauncher.launch("image/*")
        }

        btnSave.setOnClickListener {
            val titleStr = etTitle.text.toString().trim()
            val latStr = etLat.text.toString().trim()
            val lonStr = etLon.text.toString().trim()

            if (titleStr.isEmpty() || latStr.isEmpty() || lonStr.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val latVal = latStr.toDoubleOrNull() ?: 0.0
            val lonVal = lonStr.toDoubleOrNull() ?: 0.0

            val titleBody = titleStr.toRequestBody("text/plain".toMediaTypeOrNull())
            val latBody = latVal.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            val lonBody = lonVal.toString().toRequestBody("text/plain".toMediaTypeOrNull())

            var imagePart: MultipartBody.Part? = null
            if (selectedImageUri != null) {
                val file = getFileFromUri(selectedImageUri!!)
                if (file != null) {
                    if (file.length() > 2 * 1024 * 1024) {
                        Toast.makeText(requireContext(), "Image size exceeds 2MB limit", Toast.LENGTH_LONG).show()
                        return@setOnClickListener
                    }
                    val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                    imagePart = MultipartBody.Part.createFormData("image", file.name, requestFile)
                }
            }

            btnSave.isEnabled = false
            Toast.makeText(requireContext(), "Creating landmark...", Toast.LENGTH_SHORT).show()

            viewModel.createLandmark(titleBody, latBody, lonBody, imagePart) { result ->
                activity?.runOnUiThread {
                    btnSave.isEnabled = true
                    result.fold(
                        onSuccess = {
                            Toast.makeText(requireContext(), "Landmark created successfully!", Toast.LENGTH_SHORT).show()
                            etTitle.text?.clear()
                            etLat.text?.clear()
                            etLon.text?.clear()
                            ivPreview.setImageDrawable(null)
                            selectedImageUri = null
                        },
                        onFailure = { err ->
                            Toast.makeText(requireContext(), "Error: ${err.message}", Toast.LENGTH_LONG).show()
                        }
                    )
                }
            }
        }

        btnDeleteById.setOnClickListener {
            val idStr = etLandmarkId.text.toString().trim()
            val landmarkId = idStr.toIntOrNull()
            if (landmarkId == null) {
                Toast.makeText(requireContext(), "Please enter a valid Landmark ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            btnDeleteById.isEnabled = false
            viewModel.deleteLandmark(landmarkId) { result ->
                activity?.runOnUiThread {
                    btnDeleteById.isEnabled = true
                    if (result.isSuccess) {
                        Toast.makeText(requireContext(), "Landmark $landmarkId deleted successfully!", Toast.LENGTH_SHORT).show()
                        etLandmarkId.text?.clear()
                    } else {
                        Toast.makeText(requireContext(), "Failed to delete landmark", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        btnRestoreById.setOnClickListener {
            val idStr = etLandmarkId.text.toString().trim()
            val landmarkId = idStr.toIntOrNull()
            if (landmarkId == null) {
                Toast.makeText(requireContext(), "Please enter a valid Landmark ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            btnRestoreById.isEnabled = false
            viewModel.restoreLandmark(landmarkId) { result ->
                activity?.runOnUiThread {
                    btnRestoreById.isEnabled = true
                    if (result.isSuccess) {
                        Toast.makeText(requireContext(), "Landmark $landmarkId restored successfully!", Toast.LENGTH_SHORT).show()
                        etLandmarkId.text?.clear()
                    } else {
                        Toast.makeText(requireContext(), "Failed to restore landmark", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        return view
    }

    private fun getFileFromUri(uri: Uri): File? {
        try {
            val inputStream = requireContext().contentResolver.openInputStream(uri) ?: return null
            val file = File(requireContext().cacheDir, "upload_image_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            inputStream.close()
            outputStream.close()
            return file
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }
}

package com.example.mypro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import java.util.Locale

class MainFragment : Fragment() {

    private lateinit var spinnerFlatType: Spinner
    private lateinit var etSquareMeters: EditText
    private lateinit var etPreviewResult: EditText
    private lateinit var btnCalculate: Button
    private lateinit var btnBack: Button

    private val flatTypes = arrayOf("1-комнатная квартира", "2-комнатная квартира", "3-комнатная квартира", "Студия")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        spinnerFlatType = view.findViewById(R.id.spinnerFlatType)
        etSquareMeters = view.findViewById(R.id.etSquareMeters)
        etPreviewResult = view.findViewById(R.id.etPreviewResult)
        btnCalculate = view.findViewById(R.id.btnCalculate)
        btnBack = view.findViewById(R.id.btnBack)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, flatTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFlatType.adapter = adapter

        btnBack.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RegistrationFragment())
                .commit()
        }

        btnCalculate.setOnClickListener {
            val metersText = etSquareMeters.text.toString().trim()

            if (metersText.isEmpty()) {
                Snackbar.make(view, "Введите количество метров", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val squareMeters = metersText.toDoubleOrNull()
            if (squareMeters == null || squareMeters <= 0.0) {
                Snackbar.make(view, "Введите корректное число", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val flatType = spinnerFlatType.selectedItem.toString()
            val result = calculateCost(flatType, squareMeters)
            val formattedResult = String.format(Locale.US, "%.2f тыс. руб.", result)
            etPreviewResult.setText(formattedResult)

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ResultFragment.newInstance(flatType, squareMeters, result))
                .addToBackStack(null)
                .commit()
        }
    }

    private fun calculateCost(flatType: String, squareMeters: Double): Double {
        val costPerMeter = 100.0
        val coefficient = when (flatType) {
            "1-комнатная квартира" -> 1.4
            "2-комнатная квартира" -> 1.0
            "3-комнатная квартира" -> 0.8
            "Студия" -> 1.1
            else -> 1.0
        }
        return costPerMeter * squareMeters * coefficient
    }
}

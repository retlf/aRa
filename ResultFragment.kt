package com.example.mypro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.util.Locale

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvFlatType = view.findViewById<TextView>(R.id.tvFlatType)
        val tvSquareMeters = view.findViewById<TextView>(R.id.tvSquareMeters)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        val btnMenu = view.findViewById<Button>(R.id.btnMenu)

        val flatType = arguments?.getString("flatType") ?: ""
        val squareMeters = arguments?.getDouble("squareMeters") ?: 0.0
        val resultValue = arguments?.getDouble("resultValue") ?: 0.0

        tvFlatType.text = "Тип квартиры: $flatType"
        tvSquareMeters.text = "Площадь: ${String.format(Locale.US, "%.2f", squareMeters)} м²"
        tvResult.text = "Стоимость: ${String.format(Locale.US, "%.2f", resultValue)} тыс. руб."

        btnRegister.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RegistrationFragment())
                .commit()
        }

        btnMenu.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, MainFragment())
                .commit()
        }
    }

    companion object {
        fun newInstance(flatType: String, squareMeters: Double, resultValue: Double): ResultFragment {
            val fragment = ResultFragment()
            fragment.arguments = Bundle().apply {
                putString("flatType", flatType)
                putDouble("squareMeters", squareMeters)
                putDouble("resultValue", resultValue)
            }
            return fragment
        }
    }
}

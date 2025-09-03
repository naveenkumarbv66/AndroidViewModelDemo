package com.naveen.viewmodeldemo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import android.widget.TextView
import android.widget.Button
import android.widget.LinearLayout
import com.naveen.viewmodeldemo.viewmodel.TestAndroidViewModel
import com.naveen.viewmodeldemo.viewmodel.TestViewModel

class SecondFragment : Fragment() {
    private val testViewModel: TestViewModel by viewModels()
    private val testAndroidViewModel: TestAndroidViewModel by viewModels()

    private lateinit var counterTextView: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val context = requireContext()
        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            val padding = (16 * resources.displayMetrics.density).toInt()
            setPadding(padding, padding, padding, padding)
        }

        val header = TextView(context).apply {
            text = "Hello from SecondFragment: ".plus(testViewModel.getString()).plus(" & ").plus(testAndroidViewModel.getString())
        }
        counterTextView = TextView(context).apply {
            text = "Count: ".plus(testViewModel.getCounterValue().toString())
        }
        val incrementButton = Button(context).apply {
            text = "Increment"
            setOnClickListener { testViewModel.increment() }
        }

        root.addView(header)
        root.addView(counterTextView)
        root.addView(incrementButton)

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        testViewModel.counter.observe(viewLifecycleOwner) { value ->
            counterTextView.text = "Count: ".plus(value.toString())
        }
    }
}


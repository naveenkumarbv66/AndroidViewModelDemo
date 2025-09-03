package com.naveen.viewmodeldemo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.widget.TextView
import android.widget.Button
import android.widget.LinearLayout
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.naveen.viewmodeldemo.viewmodel.TestAndroidViewModel
import com.naveen.viewmodeldemo.viewmodel.TestViewModel
import kotlinx.coroutines.launch

class SampleFragment : Fragment() {

    private val testViewModel: TestViewModel by activityViewModels()
    private val testAndroidViewModel: TestAndroidViewModel by activityViewModels()

    private lateinit var counterTextView: TextView
    private lateinit var vm2CountTextView: TextView
    private lateinit var vm2MessageTextView: TextView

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
            text = "First Fragment: ".plus(testViewModel.getString()).plus(" & ").plus(testAndroidViewModel.getString())
        }
        counterTextView = TextView(context).apply {
            text = "Count: ".plus(testViewModel.getCounterValue().toString())
        }
        vm2CountTextView = TextView(context).apply {
            text = "VM2 Count: 0"
        }
        vm2MessageTextView = TextView(context).apply {
            text = "VM2 Message: "
        }
        val incrementButton = Button(context).apply {
            text = "Increment"
            setOnClickListener { testViewModel.increment() }
        }

        root.addView(header)
        root.addView(counterTextView)
        root.addView(vm2CountTextView)
        root.addView(vm2MessageTextView)
        root.addView(incrementButton)

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        testViewModel.counter.observe(viewLifecycleOwner) { value ->
            counterTextView.text = "Count: ".plus(value.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    testAndroidViewModel.countFlow.collect { value ->
                        vm2CountTextView.text = "VM2 Count: ".plus(value.toString())
                    }
                }
                launch {
                    testAndroidViewModel.messageFlow.collect { value ->
                        vm2MessageTextView.text = "VM2 Message: ".plus(value)
                    }
                }
            }
        }
    }
}


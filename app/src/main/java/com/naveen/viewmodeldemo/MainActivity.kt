package com.naveen.viewmodeldemo

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import com.naveen.viewmodeldemo.ui.theme.ViewModelDemoTheme
import com.naveen.viewmodeldemo.viewmodel.TestAndroidViewModel
import com.naveen.viewmodeldemo.viewmodel.TestViewModel
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.livedata.observeAsState

class MainActivity : FragmentActivity() {

    private val testViewModel: TestViewModel by viewModels()
    private val testAndroidViewModel: TestAndroidViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "VM1=${testViewModel.getString()} VM2=${testAndroidViewModel.getString()}")
        enableEdgeToEdge()
        setContent {
            ViewModelDemoTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                ) { innerPadding ->
                    Column(modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(Color.LightGray)
                    ) {
                        val counterValue by testViewModel.counter.observeAsState(0)
                        val vm2Count by testAndroidViewModel.countFlow.collectAsState()
                        val vm2Message by testAndroidViewModel.messageFlow.collectAsState()
                        Greeting(
                            name = "Android: ".plus(testViewModel.getString()).plus(" And ").plus(testAndroidViewModel.getString())
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Counter: ".plus(counterValue.toString()))

                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { testViewModel.increment() }) {
                            Text("Increment Counter")
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Text("VM2 Count: ".plus(vm2Count.toString()))
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { testAndroidViewModel.incrementCount() }) {
                            Text("Increment VM2 Count")
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("VM2 Message:")
                        TextField(
                            value = vm2Message,
                            onValueChange = { testAndroidViewModel.updateMessage(it) },
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { showSampleFragment() }) {
                            Text("Open Fragment")
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { showSecondFragment() }) {
                            Text("Open Second Fragment")
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        AndroidView(
                            modifier = Modifier
                                .fillMaxSize(),
                            factory = { context ->
                                android.widget.FrameLayout(context).apply {
                                    id = R.id.fragment_container
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    private fun showSampleFragment() {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, SampleFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun showSecondFragment() {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, SecondFragment())
            .addToBackStack(null)
            .commit()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ViewModelDemoTheme {
        Greeting("Android")
    }
}
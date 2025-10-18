package com.lanyu.adsdk

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lanyu.adsdk.library.AdSdk
import com.lanyu.adsdk.library.tasks.AdSdkCallback
import com.lanyu.adsdk.library.tasks.NewsTask
import com.lanyu.adsdk.ui.theme.AdSdkTheme
import org.json.JSONObject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AdSdk.init(this.applicationContext, "3511")
        enableEdgeToEdge()
        setContent {
            AdSdkTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = "Hello $name!"
        )
        Button(onClick = {
            val newsTask = NewsTask()
            newsTask.pull("wx3511_123456", object : AdSdkCallback<JSONObject> {
                override fun onSuccess(result: JSONObject?) {
                    Log.d("MainActivity", "Pull success: $result")
                    result?.let {
                        newsTask.execute(it, object : AdSdkCallback<JSONObject> {
                            override fun onSuccess(result: JSONObject?) {
                                Log.d("MainActivity", "Execute success")
                            }

                            override fun onFail(code: Int, msg: String?) {
                                Log.e("MainActivity", "Execute failed: $code - $msg")
                            }
                        })
                    }
                }

                override fun onFail(code: Int, msg: String?) {
                    Log.e("MainActivity", "Pull failed: $code - $msg")
                }
            })
        }) {
            Text("Run NewsTask")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AdSdkTheme {
        Greeting("Android")
    }
}

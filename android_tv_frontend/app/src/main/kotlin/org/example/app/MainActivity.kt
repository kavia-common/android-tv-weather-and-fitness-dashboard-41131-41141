package org.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.example.app.ui.theme.TvAppTheme

/**
 * PUBLIC_INTERFACE
 * MainActivity is the entry point for the Android TV app.
 * It hosts the Compose content tree and will be extended in later steps
 * to include Weather and Fitness dashboard navigation.
 */
class MainActivity : ComponentActivity() {

    /**
     * PUBLIC_INTERFACE
     * onCreate initializes the Compose UI content using Material3 with our TV theme.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TvAppTheme {
                // Material3-only surface; no AndroidX TV-specific imports required
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    App()
                }
            }
        }
    }
}

/**
 * PUBLIC_INTERFACE
 * App is a placeholder Composable entry. It will be replaced with
 * navigation and TV-optimized UI in subsequent steps.
 */
@Composable
fun App() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Android TV Compose App • Placeholder",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

/**
 * PUBLIC_INTERFACE
 * Preview of the App composable for design-time verification.
 */
@Preview(showBackground = true)
@Composable
fun AppPreview() {
    TvAppTheme {
        App()
    }
}

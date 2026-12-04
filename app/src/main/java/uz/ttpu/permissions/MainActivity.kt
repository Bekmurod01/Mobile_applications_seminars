package uz.ttpu.permissions

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import uz.ttpu.permissions.ui.theme.PermissionsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PermissionsTheme {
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
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PermissionsTheme {
        Greeting("Android")
    }
}

//**Question 1 — Permission workflow**
//The four decisions of the permission workflow are:
//1. Decide whether the permission is needed at all.
//2. Identify the permission category.
//3. Declare the permission in the AndroidManifest.xml file.
//4. Request or check the permission using the correct method.
//An example that works without requesting permission is selecting a photo using Android Photo Picker. The user selects the photo, and the app receives access to that selected photo without needing broad storage permission.
//This is the best option because it follows the principle of requesting only the permissions that the app really needs and gives users more privacy and control.

//**Question 2 — Three categories of Android permissions**
//Android permissions have three main categories:
//1. **Install-time permissions:** These are granted automatically during app installation. This category includes normal permissions and signature permissions. Signature permissions are granted only to apps signed with the same certificate as the app that declared the permission.
//2. **Runtime permissions:** These require the user to approve access through a permission dialog while the app is running. For example, CAMERA.
//3. **Special permissions:** These require the user to enable access manually through the Android Settings screen. For example, SYSTEM_ALERT_WINDOW.
//The permission category determines how much code is needed. Install-time permissions usually need only a manifest declaration, runtime permissions need checking and a request dialog, and special permissions need a Settings screen and a permission-state check when returning to the app.

//**Question 3 — Normal permissions**
//A normal permission does not need a runtime check or permission dialog because Android automatically grants it during app installation when it is declared in AndroidManifest.xml.
//If the manifest declaration is missing, the app may throw a `SecurityException` when it tries to access the protected feature.
//Examples of normal permissions include:
//1. `INTERNET` — allows the app to access the internet.
//2. `ACCESS_NETWORK_STATE` — allows the app to check network connectivity.
//3. `VIBRATE` — allows the app to use the device's vibration feature.

//**Question 4 — Signature permissions**
//A signature permission is granted only to applications signed with the same certificate as the application that declared the permission.
//The permission is declared in the manifest using:
//xml
//<permission
//android:name="uz.ttpu.bank.permission.READ_ACCOUNTS"
//android:protectionLevel="signature" />
//In this situation, Wallet receives the permission if it is signed with the same certificate as Bank. The third-party application does not receive the permission because it has a different signing certificate.
//Android does not show a permission dialog because the system checks the signing certificates automatically.

//**Question 5 — Install-time permissions**
//Install-time permissions are declared in the AndroidManifest.xml file and processed by the Android system during app installation. They do not require a runtime permission dialog while the app is running.
//The system grants these permissions during installation if their requirements are satisfied.
//The two kinds of permissions in this category are:
//1. Normal permissions — automatically granted during installation.
//2. Signature permissions — granted only to applications signed with the same certificate as the application that declared the permission.


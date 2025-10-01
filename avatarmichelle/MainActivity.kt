package com.example.avatarmichelle

/* Nama: Christiana Michelle Savita
   NIM: 235150401111014
   Kelas: SI-D
   Mata Kuliah: Pengembangan Aplikasi Mobile
 */

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvatarApp()
        }
    }
}

@Composable
fun AvatarApp() {
    // State tiap bagian wajah
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8BBD0)), // pastel pink
    ) {
        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color(0xFFD81B60)), // Dark Pink untuk header
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "AvatarApp",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        // AVATAR DI TENGAH
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .size(320.dp)
                    .padding(16.dp),
                //shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
           ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    AvatarFaceWithImages(
                        showBrow = showBrow,
                        showEye = showEye,
                        showNose = showNose,
                        showMouth = showMouth
                    )
                }
            }
        }

        // FOOTER CHECKBOX
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(15.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                CheckboxWithLabel("Brow", showBrow) { showBrow = it }
                CheckboxWithLabel("Eye", showEye) { showEye = it }
                CheckboxWithLabel("Nose", showNose) { showNose = it }
                CheckboxWithLabel("Mouth", showMouth) { showMouth = it }
            }
        }
    }
}

@Composable
fun CheckboxWithLabel(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFFFF9800),
                uncheckedColor = Color.Gray
            )
        )
        Text(
            text = label,
            color = Color.Black,
            fontSize = 12.sp
        )
    }
}

@Composable
fun AvatarFaceWithImages(
    showBrow: Boolean,
    showEye: Boolean,
    showNose: Boolean,
    showMouth: Boolean
) {
    Box(
        modifier = Modifier.size(280.dp),
        contentAlignment = Alignment.Center
    ) {
        // Base
        Image(
            painter = painterResource(id = R.drawable.avatar_base),
            contentDescription = "Avatar Base Face",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )

        if (showBrow) {
            Image(
                painter = painterResource(id = R.drawable.avatar_brow),
                contentDescription = "Eyebrows",
                modifier = Modifier
                    .size(120.dp)
                    .offset(y = (-40).dp),
                contentScale = ContentScale.Fit
            )
        }

        if (showEye) {
            Image(
                painter = painterResource(id = R.drawable.avatar_eye),
                contentDescription = "Eyes",
                modifier = Modifier
                    .size(125.dp)
                    .offset(y = (-10).dp),
                contentScale = ContentScale.Fit
            )
        }

        if (showNose) {
            Image(
                painter = painterResource(id = R.drawable.avatar_nose),
                contentDescription = "Nose",
                modifier = Modifier
                    .size(40.dp)
                    .offset(y = 20.dp),
                contentScale = ContentScale.Fit
            )
        }

        if (showMouth) {
            Image(
                painter = painterResource(id = R.drawable.avatar_mouth),
                contentDescription = "Mouth",
                modifier = Modifier
                    .size(65.dp)
                    .offset(y = 55.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AvatarAppPreview() {
    AvatarApp()
}







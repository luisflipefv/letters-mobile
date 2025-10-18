package com.luisf.letters.ui

import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.luisf.letters.ui.theme.LettersTheme
import com.luisf.letters.viewmodel.WritingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LettersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WritingScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun WritingScreen (modifier: Modifier = Modifier,
                   viewModel: WritingViewModel = viewModel()){
    var topic by remember { mutableStateOf("") }
    var essayText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "Preparador de redação",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = topic,
            onValueChange = {topic = it},
            label = {Text("Tema da redação")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.padding(16.dp))

        OutlinedTextField(
            value = essayText,
            onValueChange = { essayText = it},
            label = { Text("Digite sua redação aqui...")},
            modifier = Modifier.fillMaxWidth().weight(1f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick ={ viewModel.submmitForCorrection(topic, essayText) },
            modifier = Modifier.fillMaxWidth()) {
                Text("Corrigir redação")
        }
    }
    

}

@Preview(showBackground = true)
@Composable
fun WritingScreenPreview(){
    LettersTheme {
        WritingScreen()
    }
}

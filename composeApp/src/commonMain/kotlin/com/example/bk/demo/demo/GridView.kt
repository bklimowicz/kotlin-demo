package com.example.bk.demo.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun GridView() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().background(Color.hsl(230f, 1f,0.136f))
        ) {

            Row(modifier = Modifier.fillMaxWidth()) {
                Text("Warhammer points notebook", modifier = Modifier.fillMaxWidth(), color = Color.White, fontSize = 20.sp, textAlign = TextAlign.Center)
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                Column(modifier = Modifier.weight(3f))
                {
                    Text(
                        "Gracz 1",
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
                Column(modifier = Modifier.weight(3f))
                {
                    Text(
                        "Gracz 2",
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(0.dp, 5.dp))
            {
                Column(modifier = Modifier.weight(3f))
                {

                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 1 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 1 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
                VerticalDivider()
                Column(modifier = Modifier.weight(3f))
                {

                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 1 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 1 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(0.dp, 5.dp))
            {
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
                VerticalDivider()
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(0.dp, 5.dp))
            {
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
                VerticalDivider()
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(0.dp, 5.dp))
            {
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
                VerticalDivider()
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(0.dp, 5.dp))
            {
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
                VerticalDivider()
                Column(modifier = Modifier.weight(3f))
                {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Primary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp), keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        )
                        )
                        TextField(state = rememberTextFieldState(initialText = "0"), label = { Text("Runda 2 Secondary") }, modifier = Modifier.weight(1f).padding(2.dp, 0.dp))
                    }
                }
            }
        }
    }
}
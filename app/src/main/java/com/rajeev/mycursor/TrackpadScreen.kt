package com.rajeev.mycursor

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun TrackpadScreen(client: MouseClient, modifier: Modifier) {

    var lastX by remember { mutableFloatStateOf(0f) }
    var lastY by remember { mutableFloatStateOf(0f) }

    Column(modifier = modifier.fillMaxSize()) {

        // FULL SCREEN TOUCHPAD
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color(0xFFEFEFEF))
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            lastX = offset.x
                            lastY = offset.y
                        },
                        onDrag = { change, dragAmount ->
                            val (dx, dy) = dragAmount

                            val json = """
                                {"type":"move","dx":$dx,"dy":$dy}
                            """.trimIndent()

                            client.send(json)

                            lastX = change.position.x
                            lastY = change.position.y
                        }
                    )
                }
        )

        // BUTTON ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                client.send("""{"type":"left_click"}""")
            }) {
                Text("Left Click")
            }

            Button(onClick = {
                client.send("""{"type":"right_click"}""")
            }) {
                Text("Right Click")
            }
        }
    }
}

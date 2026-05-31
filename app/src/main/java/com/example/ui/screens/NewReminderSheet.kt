package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.data.Condition
import com.example.data.ReminderEntity
import com.example.ui.theme.*
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun NewReminderSheet(
    onSave: (ReminderEntity) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var radius by remember { mutableStateOf(150f) }
    var condition by remember { mutableStateOf(Condition.ENTERING) }
    
    // Default coordinate: let's use New York for the prototype as shown in screenshot
    var location by remember { mutableStateOf(LatLng(40.7128, -74.0060)) }
    
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(location, 14f)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .padding(bottom = 24.dp)
    ) {
        Text("New reminder", fontSize = 24.sp, color = TextPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        
        Text("WHAT SHOULD WE NUDGE YOU ABOUT?", color = TextSecondary, fontSize = 12.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            placeholder = { Text("e.g. Pick up milk", color = TextSecondary) },
            trailingIcon = { Icon(Icons.Default.Mic, contentDescription = "Voice", tint = TextSecondary) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BackgroundDark,
                unfocusedContainerColor = BackgroundDark,
                focusedBorderColor = PrimaryOrange,
                unfocusedBorderColor = StrokeDark,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        
        Spacer(Modifier.height(24.dp))
        Text("WHERE? TAP THE MAP", color = TextSecondary, fontSize = 12.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(1.dp, StrokeDark, RoundedCornerShape(16.dp))
        ) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(zoomControlsEnabled = true),
                onMapClick = { latLng ->
                    location = latLng
                }
            ) {
                Marker(
                    state = MarkerState(position = location),
                    title = "Reminder Location"
                )
                Circle(
                    center = location,
                    radius = radius.toDouble(),
                    fillColor = PrimaryOrange.copy(alpha = 0.2f),
                    strokeColor = PrimaryOrange,
                    strokeWidth = 2f
                )
            }
        }
        
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("TRIGGER RADIUS: ${radius.toInt()} M", color = TextSecondary, fontSize = 12.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
        }
        Spacer(Modifier.height(8.dp))
        Slider(
            value = radius,
            onValueChange = { radius = it },
            valueRange = 50f..1000f,
            colors = SliderDefaults.colors(
                thumbColor = PrimaryOrange,
                activeTrackColor = PrimaryOrange,
                inactiveTrackColor = StrokeDark
            )
        )
        
        Spacer(Modifier.height(24.dp))
        Text("WHEN TO NUDGE", color = TextSecondary, fontSize = 12.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ConditionButton(text = "Entering", isSelected = condition == Condition.ENTERING, modifier = Modifier.weight(1f)) { condition = Condition.ENTERING }
            ConditionButton(text = "Leaving", isSelected = condition == Condition.LEAVING, modifier = Modifier.weight(1f)) { condition = Condition.LEAVING }
            ConditionButton(text = "Both", isSelected = condition == Condition.BOTH, modifier = Modifier.weight(1f)) { condition = Condition.BOTH }
        }
        
        Spacer(Modifier.height(32.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = onCancel,
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BackgroundDark)
            ) {
                Text("Cancel", color = TextPrimary)
            }
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onSave(ReminderEntity(
                            title = title,
                            latitude = location.latitude,
                            longitude = location.longitude,
                            radius = radius,
                            condition = condition
                        ))
                    }
                },
                modifier = Modifier.weight(1.5f).height(56.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (title.isNotBlank()) PrimaryOrange else PrimaryOrange.copy(alpha = 0.5f)
                ),
                enabled = title.isNotBlank()
            ) {
                Text("Save reminder", color = BackgroundDark, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ConditionButton(text: String, isSelected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(if (isSelected) BackgroundDark else Color.Transparent)
            .border(1.dp, if (isSelected) PrimaryOrange else StrokeDark, RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = if (isSelected) PrimaryOrange else TextSecondary)
    }
}

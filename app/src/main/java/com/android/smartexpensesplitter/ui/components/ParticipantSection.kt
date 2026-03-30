package com.android.smartexpensesplitter.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.smartexpensesplitter.domain.model.Participant

@Composable
fun ParticipantSection(
    participants: List<Participant>,
    onAddParticipant: (String) -> Unit,
) {
    Column {

        Text(
            text = "Participants",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        AddParticipantInput(onAddParticipant)

        Spacer(modifier = Modifier.height(12.dp))

        ParticipantList(participants)

    }
}

@Composable
fun AddParticipantInput(
    onAddParticipant: (String) -> Unit
) {

    var text by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.weight(1f),
            placeholder = { Text(text = "Enter Name") },
            singleLine = true
        )

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = {
                if (text.isNotBlank()) {
                    onAddParticipant(text.trim())
                    text = ""
                }
            }
        ) {
            Text(text = "Add")
        }

    }

}

@Composable
fun ParticipantList(
    participants: List<Participant>
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(participants) { participant ->
            ParticipantChip(participant.name)
        }
    }

}


@Composable
fun ParticipantChip(
    name: String
) {
    AssistChip(
        onClick = {},
        label = { Text(name) }
    )
}
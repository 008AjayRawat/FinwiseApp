package com.android.finwise.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.android.finwise.R
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.LightGreen

@Composable
fun PasswordTextField(
    label: String,
    value: String = "",
    placeholder: String,
    onValueChange: (String) -> Unit
) {

    Text(
        text = label,
        modifier = Modifier.padding(start = 12.dp, bottom = 8.dp)
    )

    // TODO: Add visibility toggle
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        shape = RoundedCornerShape(36.dp),
        prefix = { Spacer(modifier = Modifier.width(4.dp)) },
        placeholder = { Text(placeholder, color = LettersAndIcons.copy(alpha = 0.5F)) },
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_hide_password),
                contentDescription = null,
                modifier = Modifier.padding(end = 4.dp)
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
            focusedContainerColor = LightGreen,
            unfocusedContainerColor = LightGreen
        ),
        modifier = Modifier.fillMaxWidth()

    )
}
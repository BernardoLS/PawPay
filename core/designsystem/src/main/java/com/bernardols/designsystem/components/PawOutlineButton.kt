package com.bernardols.designsystem.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bernardols.designsystem.theme.PawPrimary

@Composable
@Preview
fun PawOutlineButton(
    modifier: Modifier = Modifier,
    text: String = "Outline Button",
    onClick: () -> Unit = {}
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),

    ) {
        Text(
            text = text,
            fontSize = 16.sp
        )
    }
}
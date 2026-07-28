package com.bernardols.designsystem.components

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bernardols.designsystem.theme.ButtonTextDimens

@Composable
fun PawTextButton(
    modifier: Modifier? = Modifier,
    onClick: ()-> Unit,
    text: String
) {
    TextButton(
        modifier= modifier ?: Modifier,
        onClick = onClick,
    ) {
        Text(
            text = text,
            fontSize = ButtonTextDimens.default
        )
    }
}
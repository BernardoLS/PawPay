package com.bernardols.home.view.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bernardols.designsystem.theme.PawSpacing
import com.bernardols.home.view.composables.HomeHeader

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onLogoutClick: () -> Unit,
) {

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color= MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(PawSpacing.large)
        ) {
            HomeHeader {
                viewModel.logout {
                    onLogoutClick()
                }
            }

            Spacer(modifier = Modifier.height(PawSpacing.extraLarge))

            Card(
                modifier = Modifier.padding(20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(PawSpacing.mediumLarge)
                ) {
                    Text(
                        text = "Saldo total disponível",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(PawSpacing.small))
                    Text(
                        text = "R$ 1.250,00",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(PawSpacing.small))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(PawSpacing.small)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .padding(PawSpacing.large)
                ) {
                    Text(
                        text = "Nenhuma movimentação recente",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
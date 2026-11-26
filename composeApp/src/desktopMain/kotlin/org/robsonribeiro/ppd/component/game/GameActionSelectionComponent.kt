package org.robsonribeiro.ppd.component.game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import org.robsonribeiro.ppd.component.game.logic.GameAction
import org.robsonribeiro.ppd.values.ColorResources
import org.robsonribeiro.ppd.values.Padding

const val CONCEDE = "Concede"

// Sem padding vertical: os 5 botões dividem uma altura pequena e o padding padrão (8dp) cortava o texto.
private val ActionButtonContentPadding = PaddingValues(horizontal = Padding.small, vertical = Padding.none)

@Composable
private fun ActionButtonText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.button,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
fun GameActionSelectionComponent(
    modifier: Modifier,
    currentAction: GameAction,
    concede: () -> Unit,
    onClick: (GameAction) -> Unit
) {
    Card(
        modifier = modifier,
        elevation = Padding.tiny,
        shape = RoundedCornerShape(Padding.regular)
    ) {
        Column (
            Modifier.padding(Padding.small),
            verticalArrangement = Arrangement.spacedBy(Padding.small),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GameAction.entries.forEach { action ->
                val isSelected = action == currentAction
                OutlinedButton(
                    modifier = Modifier.weight(1f).fillMaxSize(),
                    contentPadding = ActionButtonContentPadding,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = if (isSelected) ColorResources.BlackRich else ColorResources.White,
                        contentColor = if (isSelected) ColorResources.White else ColorResources.BlackRich
                    ),
                    border = BorderStroke(
                        Padding.single,
                        if (isSelected) ColorResources.BlackRich else ColorResources.BlackRich.copy(alpha = 0.2f)
                    ),
                    onClick = {
                        onClick(action)
                    }
                ) {
                    ActionButtonText(action.toString())
                }
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxSize(),
                contentPadding = ActionButtonContentPadding,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = ColorResources.RedPantoneDarker,
                    contentColor = ColorResources.White
                ),
                onClick = concede
            ) {
                ActionButtonText(CONCEDE)
            }

        }
    }
}
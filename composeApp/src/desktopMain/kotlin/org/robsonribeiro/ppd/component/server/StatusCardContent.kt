package org.robsonribeiro.ppd.component.server

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.robsonribeiro.ppd.values.ColorResources
import org.robsonribeiro.ppd.values.Padding
import org.robsonribeiro.ppd.values.empty

/**
 * Conteúdo dos cartões de status (servidor e jogador), em três linhas curtas que cabem
 * na largura de meia tela sem quebrar:
 *
 *   [ícone] Título
 *   ● Status
 *   Detalhe
 */
@Composable
fun StatusCardContent(
    icon: ImageVector,
    title: String,
    status: String,
    detail: String,
    isActive: Boolean,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Padding.regular, vertical = Padding.small),
        verticalArrangement = Arrangement.spacedBy(Padding.tiny, Alignment.CenterVertically)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Padding.small)
        ) {
            Icon(
                modifier = Modifier.size(18.dp),
                imageVector = icon,
                contentDescription = String.empty,
                tint = ColorResources.BlackRich,
            )
            SingleLineText(
                text = title,
                style = MaterialTheme.typography.subtitle2.copy(fontWeight = FontWeight.Bold)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Padding.small)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color = if (isActive) ColorResources.GreenEmerald else ColorResources.DefeaterGray,
                        shape = CircleShape
                    )
            )
            SingleLineText(
                text = status,
                style = MaterialTheme.typography.body2
            )
        }
        SingleLineText(
            text = detail,
            style = MaterialTheme.typography.caption,
            color = ColorResources.BlackRich.copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun SingleLineText(
    text: String,
    style: androidx.compose.ui.text.TextStyle,
    color: Color = ColorResources.BlackRich,
) {
    Text(
        text = text,
        style = style,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

package org.robsonribeiro.ppd.component.server

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.onPointerEvent
import org.jetbrains.compose.resources.vectorResource
import org.robsonribeiro.ppd.model.ClientState
import org.robsonribeiro.ppd.values.ColorResources
import org.robsonribeiro.ppd.values.Padding
import org.robsonribeiro.ppd.values.StringResources.PLAYER_CARD_CLICK_JOIN
import org.robsonribeiro.ppd.values.StringResources.PLAYER_CARD_DETAIL_CONNECTED
import org.robsonribeiro.ppd.values.StringResources.PLAYER_CARD_STATUS_DISCONNECTED
import org.robsonribeiro.ppd.values.StringResources.PLAYER_CARD_TITLE
import ppd.composeapp.generated.resources.Res
import ppd.composeapp.generated.resources.ic_add_user
import ppd.composeapp.generated.resources.ic_server_host



@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ConnectClientButtonComponent(
    modifier: Modifier = Modifier,
    clientState: ClientState,
    onClick: ()->Unit
) {

    var isHoveringOver by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .onPointerEvent(eventType = PointerEventType.Enter){ isHoveringOver = true }
            .onPointerEvent(eventType = PointerEventType.Exit){ isHoveringOver = false }
            .clickable {
                onClick()
                isHoveringOver = !isHoveringOver
            }
            .border(
                width = Padding.tiny,
                color = if (clientState.isConnected) ColorResources.GreenEmerald else Color.Transparent,
                shape = RoundedCornerShape(Padding.regular)
            ),
        elevation = if (isHoveringOver) Padding.large else Padding.tiny,
        shape = RoundedCornerShape(Padding.regular)
    ) {
        StatusCardContent(
            icon = vectorResource(Res.drawable.ic_add_user),
            title = PLAYER_CARD_TITLE,
            status = if (clientState.isConnected) clientState.clientId.orEmpty() else PLAYER_CARD_STATUS_DISCONNECTED,
            detail = if (clientState.isConnected) PLAYER_CARD_DETAIL_CONNECTED else PLAYER_CARD_CLICK_JOIN,
            isActive = clientState.isConnected
        )
    }
}
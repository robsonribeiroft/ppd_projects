package org.robsonribeiro.ppd.helper

import androidx.compose.foundation.window.WindowDraggableArea
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowScope
import androidx.compose.ui.window.WindowState
import org.robsonribeiro.ppd.component.WindowBarComponent
import java.awt.GraphicsEnvironment
import java.awt.Rectangle
import java.awt.Toolkit
import java.io.File
import java.io.RandomAccessFile
import java.nio.channels.FileLock

@Composable
fun WindowScope.windowTitleBar(onExitApplication: ()-> Unit) = WindowDraggableArea {
    WindowBarComponent { onExitApplication() }
}

fun screenDimensions(
    verticalPadding: Int = 40,
    horizontalPadding: Int = 40,
): Pair<Int, Int> {
    val displayMode = GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.displayMode
    val width = (displayMode.width/2) - horizontalPadding
    val height = displayMode.height - verticalPadding
    return width to height
}

fun screenDimensions(
    verticalWeight: Float = 1f,
    horizontalWeight: Float = 1f,
    verticalPadding: Int = 40,
    horizontalPadding: Int = 40,
): Pair<Int, Int> {
    val displayMode = GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.displayMode
    val width = (displayMode.width*horizontalWeight).toInt() - horizontalPadding
    val height = (displayMode.height*verticalWeight).toInt() - verticalPadding
    return width to height
}

fun Pair<Int, Int>.toDpSize() = DpSize(first.dp, second.dp)

enum class WindowSide { LEFT, RIGHT }

/**
 * Área útil da tela principal: desconta a barra de menu e o Dock do macOS
 * (ou a barra de tarefas no Windows/Linux), para a janela não ficar escondida atrás deles.
 */
fun usableScreenBounds(): Rectangle {
    val configuration = GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.defaultConfiguration
    val bounds = configuration.bounds
    val insets = Toolkit.getDefaultToolkit().getScreenInsets(configuration)
    return Rectangle(
        bounds.x + insets.left,
        bounds.y + insets.top,
        bounds.width - insets.left - insets.right,
        bounds.height - insets.top - insets.bottom
    )
}

/** Janela ocupando metade da área útil da tela, para duas instâncias ficarem lado a lado. */
fun halfScreenWindowState(side: WindowSide): WindowState {
    val area = usableScreenBounds()
    val halfWidth = area.width / 2
    val x = if (side == WindowSide.LEFT) area.x else area.x + halfWidth
    return WindowState(
        placement = WindowPlacement.Floating,
        position = WindowPosition(x.dp, area.y.dp),
        size = DpSize(halfWidth.dp, area.height.dp)
    )
}

private var windowSideLock: FileLock? = null

/**
 * A primeira instância aberta fica com a metade esquerda da tela e as seguintes com a direita.
 * O lock é liberado automaticamente pelo sistema quando o processo termina.
 */
fun claimWindowSide(): WindowSide {
    return try {
        val lockFile = File(System.getProperty("java.io.tmpdir"), "ppd-window-left.lock")
        val channel = RandomAccessFile(lockFile, "rw").channel
        val lock = channel.tryLock()
        if (lock != null) {
            windowSideLock = lock
            WindowSide.LEFT
        } else {
            channel.close()
            WindowSide.RIGHT
        }
    } catch (e: Exception) {
        WindowSide.LEFT
    }
}
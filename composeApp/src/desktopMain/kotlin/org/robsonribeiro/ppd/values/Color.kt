package org.robsonribeiro.ppd.values

import androidx.compose.ui.graphics.Color

object ColorResources {
    val BlackRich = Color(0xFF041619)
    val BlueCeltic = Color(0xFF3870B2)
    val BluePrussian = Color(0xFF083042)
    val BlueRoyal = Color(0xFF0A2463)
    val BlueRoyalDarker = Color(0xFF081D4E)
    val GreenEmerald = Color(0xFF37BF6E)
    val RedPantone = Color(0xFFE63946)
    val RedPantoneDarker = Color(0xFFCB1928)
    val BaseBackground = Color(0xFFe8eaed)
    val DefeaterGray = Color(0xFF808080)
    val White = Color(0xFFFFFFFF)

    val background_gradient = listOf(
        BlueRoyalDarker, BlueRoyalDarker,
        BlackRich, BlackRich, BlackRich,
        BlueRoyalDarker, BlueRoyalDarker,
        BlackRich, BlackRich,
        BlueRoyalDarker, BlueRoyalDarker,
        BlackRich, BlackRich
    )

//    val defeat_gradient = listOf(
//        RedPantone.darken(1.6f), RedPantone.darken(1.3f),
//        RedPantone, RedPantone.darken(0.9f),
//        RedPantone.darken(0.6f), RedPantone.darken(0.3f)
//    )

    // Usados num gradiente horizontal: cor original nas pontas e 20% mais escura no centro, atrás do texto.
    val defeat_gradient = listOf(
        DefeaterGray,
        DefeaterGray.darken(0.8f),
        DefeaterGray
    )

    val win_gradient = listOf(
        GreenEmerald,
        GreenEmerald.darken(0.8f),
        GreenEmerald
    )


}

/** [darkFactor] é a fração do brilho mantida: 1.0 = cor original, 0.8 = 20% mais escura, 0.0 = preto. */
fun Color.darken(darkFactor: Float): Color {

    val clampedFactor = darkFactor.coerceIn(0.0f, 1.0f)

    val newRed = this.red * clampedFactor
    val newGreen = this.green * clampedFactor
    val newBlue = this.blue * clampedFactor

    return Color(
        red = newRed,
        green = newGreen,
        blue = newBlue,
        alpha = this.alpha
    )
}

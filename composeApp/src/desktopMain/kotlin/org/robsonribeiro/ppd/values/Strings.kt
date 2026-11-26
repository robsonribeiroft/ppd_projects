package org.robsonribeiro.ppd.values

val String.Companion.empty get() = ""

object StringResources {

    const val APPLICATION_NAME = "PPD"

    const val CHAT_HEADER = "Chat"
    const val CHAT_TEXT_FIELD_HINT = "Write a message"

    const val SERVER_CARD_TITLE = "Server"
    const val SERVER_CARD_STATUS_DISABLED = "Disabled"
    const val SERVER_CARD_STATUS_RUNNING = "Running"
    const val SERVER_CARD_CLICK_SETUP = "Click to set up"

    const val PLAYER_CARD_TITLE = "Player"
    const val PLAYER_CARD_STATUS_DISCONNECTED = "Not connected"
    const val PLAYER_CARD_DETAIL_CONNECTED = "Connected"
    const val PLAYER_CARD_CLICK_JOIN = "Click to join"


    const val INFO_DIALOG_TITLE_JOIN_WITH_DISABLED_SERVER = "Not possible to Join"
    const val INFO_DIALOG_DESCRIPTION_JOIN_WITH_DISABLED_SERVER = "Before join, you must initialize the server!"
}
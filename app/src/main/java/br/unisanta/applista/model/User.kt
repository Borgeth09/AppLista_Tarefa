package br.unisanta.applista.model

import android.hardware.camera2.CameraExtensionSession.StillCaptureLatency

data class User(
    val name:String = "",
    val descricao: String="",
    var marcar: String = "Pendente"
)

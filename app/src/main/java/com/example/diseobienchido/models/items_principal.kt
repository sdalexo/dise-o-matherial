package com.example.diseobienchido.models

sealed class items_principal(
    var image:Int?,
    var title:String,
    var details:String
){
    object item_principal1: items_principal(
        null,
        "cuentas",
        "detalle cuenta 1"
    )
    object item_principal2: items_principal(
        null,
        "tarjetas de credito",
        "Detalle tarjeta 1"
    )
    object item_principal3: items_principal(
        null,
        "Recompensas",
        "Detalle recompensas 1"
    )
    object item_principal4: items_principal(
        null,
        "Inversiones",
        "Detalle Inversiones 1"
    )
    object item_principal5: items_principal(
        null,
        "Creditos",
        "Detalle Creditos 1"
    )
}

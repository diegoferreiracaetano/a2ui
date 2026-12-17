package com.diegoferreiracaetano.a2ui.catalog

import androidx.a2ui.compose.ui.A2uiCatalog
import com.diegoferreiracaetano.a2ui.catalog.component.BoardingPassComponent
import com.diegoferreiracaetano.a2ui.catalog.component.ButtonComponent
import com.diegoferreiracaetano.a2ui.catalog.component.ColumnComponent
import com.diegoferreiracaetano.a2ui.catalog.component.OptionToggleComponent
import com.diegoferreiracaetano.a2ui.catalog.component.SeatOptionComponent
import com.diegoferreiracaetano.a2ui.catalog.component.TitleComponent
import com.diegoferreiracaetano.a2ui.catalog.component.TripCardComponent

val TripCatalogV1 = A2uiCatalog(
    catalogId = "myapp://catalogs/trips/v1",
    components = listOf(
        ColumnComponent, TitleComponent, TripCardComponent, BoardingPassComponent,
        SeatOptionComponent, OptionToggleComponent, ButtonComponent,
    ),
)

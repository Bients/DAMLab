package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.example.project.ui.pantallas.CatalogoPantalla
import org.example.project.ui.pantallas.FormularioProducto
import org.example.project.ui.pantallas.catalogoDemo

@Composable
@Preview
fun App() {
    MaterialTheme {
        // La lista completa vive en el composable padre
        var productos by remember {
            mutableStateOf(catalogoDemo)
        }

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            FormularioProducto(
                alGuardar = { nuevoProducto ->
                    productos = productos + nuevoProducto
                }
            )

            HorizontalDivider()

            CatalogoPantalla(
                productos = productos,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
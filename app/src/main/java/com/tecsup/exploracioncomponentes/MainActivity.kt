package com.tecsup.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentsExplorationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ComponentsExplorationApp()
                }
            }
        }
    }
}

@Composable
fun ComponentsExplorationApp() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item { TextComponentsSection() }
        item { ButtonComponentsSection() }
        item { InputComponentsSection() }
        item { ContainerComponentsSection() }
        item { ListComponentsSection() }
        item { IconComponentsSection() }
    }
}

// TEXTO - Text Component
@Composable
fun TextComponentsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes de Texto",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Text básico - Muestra texto simple",
                fontSize = 16.sp
            )
            Text(
                text = "Text con estilo - Color personalizado",
                fontSize = 14.sp,
                color = Color.Blue,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// BOTONES - Button Components
@Composable
fun ButtonComponentsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes de Botón",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(onClick = { }) {
                    Text("Button")
                }

                OutlinedButton(onClick = { }) {
                    Text("Outlined")
                }

                TextButton(onClick = { }) {
                    Text("Text Button")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            FloatingActionButton(
                onClick = { },
                modifier = Modifier.size(56.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    }
}

// CAMPOS DE ENTRADA - Input Components
@Composable
fun InputComponentsSection() {
    var textValue by remember { mutableStateOf("") }
    var numberValue by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes de Entrada",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            // TextField
            TextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = { Text("TextField") },
                placeholder = { Text("Ingresa texto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // OutlinedTextField
            OutlinedTextField(
                value = numberValue,
                onValueChange = { numberValue = it },
                label = { Text("Número") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Checkbox
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
                Text("Checkbox - Acepto términos")
            }

            // RadioButton
            Column {
                Text("RadioButton:")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == 0,
                        onClick = { selectedOption = 0 }
                    )
                    Text("Opción 1")

                    Spacer(modifier = Modifier.width(16.dp))

                    RadioButton(
                        selected = selectedOption == 1,
                        onClick = { selectedOption = 1 }
                    )
                    Text("Opción 2")
                }
            }
        }
    }
}

// CONTENEDORES - Container Components
@Composable
fun ContainerComponentsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes Contenedores",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Box
            Text("Box - Superpone elementos:")
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.LightGray, RoundedCornerShape(8.dp))
            ) {
                Text(
                    "Fondo",
                    modifier = Modifier.align(Alignment.Center)
                )
                Text(
                    "Esquina",
                    modifier = Modifier.align(Alignment.TopEnd).padding(4.dp),
                    fontSize = 12.sp,
                    color = Color.Red
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Row
            Text("Row - Elementos horizontales:")
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.Red, CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.Green, CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.Blue, CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Column
            Text("Column - Elementos verticales:")
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .background(
                                when(index) {
                                    0 -> Color.Red
                                    1 -> Color.Green
                                    else -> Color.Blue
                                }.copy(alpha = 0.7f),
                                RoundedCornerShape(4.dp)
                            )
                    )
                }
            }
        }
    }
}

// LISTAS - List Components
@Composable
fun ListComponentsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes de Lista",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "LazyColumn - Lista eficiente:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))

            val items = listOf(
                "Elemento 1" to "Descripción del primer elemento",
                "Elemento 2" to "Descripción del segundo elemento",
                "Elemento 3" to "Descripción del tercer elemento"
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                items(items) { (title, description) ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        shape = RoundedCornerShape(0.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = title,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp
                            )
                            Text(
                                text = description,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

// ICONOS - Icon Components
@Composable
fun IconComponentsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Componentes de Iconos",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text("Icon - Iconos de Material Design:")
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Inicio",
                    tint = Color.Blue
                )
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Persona",
                    tint = Color.Green
                )
                Icon(
                    Icons.Default.Email,
                    contentDescription = "Email",
                    tint = Color.Red
                )
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Favorito",
                    tint = Color.Magenta
                )
                Icon(
                    Icons.Default.Menu,
                    contentDescription = "Menú",
                    tint = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("IconButton - Botón con icono:")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(onClick = { }) {
                    Icon(Icons.Default.Check, contentDescription = "Confirmar")
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar")
                }
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 2000)
@Composable
fun ComponentsExplorationPreview() {
    ComponentsExplorationTheme {
        ComponentsExplorationApp()
    }
}

// Preview individual para cada sección
@Preview(showBackground = true)
@Composable
fun TextComponentsPreview() {
    ComponentsExplorationTheme {
        TextComponentsSection()
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonComponentsPreview() {
    ComponentsExplorationTheme {
        ButtonComponentsSection()
    }
}

@Preview(showBackground = true)
@Composable
fun InputComponentsPreview() {
    ComponentsExplorationTheme {
        InputComponentsSection()
    }
}

@Preview(showBackground = true)
@Composable
fun ContainerComponentsPreview() {
    ComponentsExplorationTheme {
        ContainerComponentsSection()
    }
}

@Preview(showBackground = true)
@Composable
fun ListComponentsPreview() {
    ComponentsExplorationTheme {
        ListComponentsSection()
    }
}

@Preview(showBackground = true)
@Composable
fun IconComponentsPreview() {
    ComponentsExplorationTheme {
        IconComponentsSection()
    }
}

// Tema básico
@Composable
fun ComponentsExplorationTheme(content: @Composable () -> Unit) {
    MaterialTheme {
        content()
    }
}
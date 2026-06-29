package com.example.learningrhythm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Pantalla {
    LOGIN,
    MENU,
    PRACTICA,
    NIVELES,
    LOGROS,
    OPCIONES
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LearningRhythmApp()
        }
    }
}
@Composable
fun LearningRhythmApp() {
    var pantallaActual by remember { mutableStateOf(Pantalla.LOGIN) }
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF101010)
        ) {
            when (pantallaActual) {
                Pantalla.LOGIN -> LoginScreen(
                    onIngresar = { pantallaActual = Pantalla.MENU }
                )

                Pantalla.MENU -> MenuScreen(
                    onPractica = { pantallaActual = Pantalla.PRACTICA },
                    onNiveles = { pantallaActual = Pantalla.NIVELES },
                    onLogros = { pantallaActual = Pantalla.LOGROS },
                    onOpciones = { pantallaActual = Pantalla.OPCIONES }
                )

                Pantalla.PRACTICA -> PracticaScreen(
                    onVolver = { pantallaActual = Pantalla.MENU }
                )

                Pantalla.NIVELES -> NivelesScreen(
                    onVolver = { pantallaActual = Pantalla.MENU }
                )

                Pantalla.LOGROS -> LogrosScreen(
                    onVolver = { pantallaActual = Pantalla.MENU }
                )

                Pantalla.OPCIONES -> OpcionesScreen(
                    onVolver = { pantallaActual = Pantalla.MENU },
                    onCerrarSesion = { pantallaActual = Pantalla.LOGIN }
                )
            }
        }
    }
}
@Composable
fun LoginScreen(onIngresar: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(Color.DarkGray),
            contentAlignment = Alignment.Center
        ) {
            Text("♪", fontSize = 54.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Learning Rhythm",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = { Text("Usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = campoTextoColores()
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            colors = campoTextoColores()
        )
        Spacer(modifier = Modifier.height(22.dp))
        Button(
            onClick = onIngresar,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF444444))
        ) {
            Text("Ingresar / Jugar", fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Crear cuenta",
            color = Color.White,
            modifier = Modifier.clickable { }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text("O ingresar con", color = Color.LightGray)
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SocialCircle("G")
            SocialCircle("FB")
            SocialCircle("IG")
        }
    }
}
@Composable
fun MenuScreen(
    onPractica: () -> Unit,
    onNiveles: () -> Unit,
    onLogros: () -> Unit,
    onOpciones: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("𝄞", fontSize = 70.sp, color = Color.White)
        Text(
            text = "Learning\nRhythm",
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 36.sp
        )
        Spacer(modifier = Modifier.height(40.dp))
        MenuButton("Práctica", onPractica)
        MenuButton("Niveles", onNiveles)
        MenuButton("Logros", onLogros)
        MenuButton("Opciones", onOpciones)
    }
}
@Composable
fun PracticaScreen(onVolver: () -> Unit) {
    var progreso by remember { mutableFloatStateOf(0.35f) }
    var bpm by remember { mutableFloatStateOf(100f) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Header("Práctica", onVolver)
        Spacer(modifier = Modifier.height(20.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Figura rítmica", color = Color.LightGray)
                Spacer(modifier = Modifier.height(10.dp))
                Text("♩  ♪♪  ♩  ♩", color = Color.White, fontSize = 42.sp)
                Text("TA   TI-TI   TA   TA", color = Color.LightGray)
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Tempo: ${bpm.toInt()} BPM", color = Color.White)
            Text("Compás: 4/4", color = Color.White)
        }
        Slider(
            value = bpm,
            onValueChange = { bpm = it },
            valueRange = 60f..160f
        )
        Text("Progreso ${(progreso * 100).toInt()}%", color = Color.White)
        LinearProgressIndicator(
            progress = { progreso },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp),
            color = Color.White,
            trackColor = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(30.dp))
        Box(
            modifier = Modifier
                .size(190.dp)
                .align(Alignment.CenterHorizontally)
                .clip(CircleShape)
                .background(Color(0xFF303030))
                .clickable {
                    if (progreso < 1f) progreso += 0.10f
                },
            contentAlignment = Alignment.Center
        ) {
            Text("TAP\nAQUÍ", color = Color.White, fontSize = 28.sp)
        }
        Spacer(modifier = Modifier.height(30.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { },
                modifier = Modifier.weight(1f)
            ) {
                Text("Iniciar")
            }
            Button(
                onClick = { },
                modifier = Modifier.weight(1f)
            ) {
                Text("Pausar")
            }
            Button(
                onClick = { progreso = 0f },
                modifier = Modifier.weight(1f)
            ) {
                Text("Repetir")
            }
        }
    }
}
@Composable
fun NivelesScreen(onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Header("Niveles", onVolver)

        Spacer(modifier = Modifier.height(20.dp))

        NivelSeccion("Básico", 1, 5, desbloqueados = 3)
        NivelSeccion("Intermedio", 6, 10, desbloqueados = 0)
        NivelSeccion("Avanzado", 11, 15, desbloqueados = 0)

        Spacer(modifier = Modifier.height(20.dp))

        Text("✓ Completado     🔒 Bloqueado", color = Color.White)
    }
}
@Composable
fun LogrosScreen(onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Header("Logros", onVolver)

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Estadistica("25/60", "Logros")
                Estadistica("7", "Racha")
                Estadistica("62%", "Progreso")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Logros recientes", color = Color.White, fontSize = 20.sp)

        Spacer(modifier = Modifier.height(12.dp))

        LogroItem("🏅 Primer paso", "Completa el Nivel 1", "100%")
        LogroItem("🎯 Constante", "Practica 5 días seguidos", "100%")
        LogroItem("⏱ A tiempo", "Acierta 50 figuras rítmicas", "80%")
        LogroItem("🏆 Ritmo maestro", "Completa todos los niveles básicos", "40%")
    }
}
@Composable
fun OpcionesScreen(
    onVolver: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    var sonido by remember { mutableStateOf(true) }
    var vibracion by remember { mutableStateOf(true) }
    var modoOscuro by remember { mutableStateOf(true) }
    var notificaciones by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Header("Opciones", onVolver)
        Spacer(modifier = Modifier.height(20.dp))
        OpcionSwitch("Sonido", sonido) { sonido = it }
        OpcionSwitch("Vibración", vibracion) { vibracion = it }
        OpcionTexto("Idioma", "Español")
        OpcionSwitch("Modo oscuro", modoOscuro) { modoOscuro = it }
        OpcionSwitch("Notificaciones", notificaciones) { notificaciones = it }
        OpcionTexto("Cuenta", ">")
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = onCerrarSesion,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF444444))
        ) {
            Text("Cerrar sesión")
        }
    }
}
@Composable
fun Header(titulo: String, onVolver: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "←",
            color = Color.White,
            fontSize = 30.sp,
            modifier = Modifier.clickable { onVolver() }
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(
            text = titulo,
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun MenuButton(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
    ) {
        Text(texto, fontSize = 20.sp)
    }
}
@Composable
fun SocialCircle(texto: String) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Color.DarkGray),
        contentAlignment = Alignment.Center
    ) {
        Text(texto, color = Color.White)
    }
}
@Composable
fun NivelSeccion(
    titulo: String,
    inicio: Int,
    fin: Int,
    desbloqueados: Int
) {
    Text(titulo, color = Color.White, fontSize = 20.sp)

    Spacer(modifier = Modifier.height(10.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        for (nivel in inicio..fin) {
            val estaDesbloqueado = nivel < inicio + desbloqueados
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        if (estaDesbloqueado) Color.White else Color.DarkGray
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (estaDesbloqueado) "$nivel" else "🔒",
                    color = if (estaDesbloqueado) Color.Black else Color.White
                )
            }
        }
    }
    Spacer(modifier = Modifier.height(22.dp))
}
@Composable
fun Estadistica(numero: String, texto: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(numero, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(texto, color = Color.LightGray, fontSize = 14.sp)
    }
}
@Composable
fun LogroItem(titulo: String, descripcion: String, porcentaje: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(titulo, color = Color.White, fontWeight = FontWeight.Bold)
                Text(descripcion, color = Color.LightGray, fontSize = 13.sp)
            }

            Text(porcentaje, color = Color.White)
        }
    }
}
@Composable
fun OpcionSwitch(
    texto: String,
    valor: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .background(Color(0xFF1E1E1E), RoundedCornerShape(10.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(texto, color = Color.White, fontSize = 18.sp)
        Switch(checked = valor, onCheckedChange = onChange)
    }
}
@Composable
fun OpcionTexto(texto: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .background(Color(0xFF1E1E1E), RoundedCornerShape(10.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(texto, color = Color.White, fontSize = 18.sp)
        Text(valor, color = Color.LightGray)
    }
}
@Composable
fun campoTextoColores() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedBorderColor = Color.White,
    unfocusedBorderColor = Color.Gray,
    focusedLabelColor = Color.White,
    unfocusedLabelColor = Color.LightGray,
    cursorColor = Color.White
)
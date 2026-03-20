package com.example.primera_app


import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.primera_app.ui.theme.DarkBlue
import com.example.primera_app.ui.theme.Primera_AppTheme
import com.example.primera_app.ui.theme.SkyBlue


private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.v(TAG, "onCreate Called") // LogCat
        val toast = Toast.makeText(this, "onCreate Called",
            Toast.LENGTH_LONG)
        toast.show()

        enableEdgeToEdge() // Hace que se utilice toda la pantalla
        setContent {
            Primera_AppTheme {
                BirthDayGreetingWithImage()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.v(TAG, "onStart Called") // LogCat
        val toast = Toast.makeText(this, "onStart Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onResume() {
        super.onResume()
        Log.v(TAG, "onResume Called") // LogCat
        val toast = Toast.makeText(this, "onResume Called",
            Toast.LENGTH_LONG)
        toast.show()
        // onRestart, onPausa, onStop
    }

    override fun onRestart() {
        super.onRestart()
        Log.v(TAG, "onRestart Called") // LogCat
        val toast = Toast.makeText(this, "onRestart Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onPause() {
        super.onPause()
        Log.v(TAG, "onPause Called") // LogCat
        val toast = Toast.makeText(this, "onPause Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onStop() {
        super.onStop()
        Log.v(TAG, "onStop Called") // LogCat
        val toast = Toast.makeText(this, "onStop Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.v(TAG, "onDestroy Called") // LogCat
        val toast = Toast.makeText(this, "onDestroy Called",
            Toast.LENGTH_LONG)
        toast.show()
    }
}

private fun Calendario(intentContext: Context) {
    val calendarIntent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse("content://com.android.calendar/time")
    }

    try {
        ContextCompat.startActivity(intentContext, calendarIntent, null)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            intentContext,
            "No se encontró una aplicación de calendario",
            Toast.LENGTH_LONG
        ).show()
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun BirthDayGreetingWithImage() {
    var counter by rememberSaveable() { mutableStateOf(0) }

    var context = LocalContext.current
    Scaffold(
        topBar = {
            ClickerAppBar(
                onShareButtonClicked = {
                    Calendario(context)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SkyBlue)
                    .statusBarsPadding() // Separa la barra del tope superior
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(SkyBlue)
                .padding(innerPadding)
        ) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.img_iconos_apps),
                    contentDescription = stringResource(id = R.string.descripcion),
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentScale = ContentScale.FillWidth
                )

                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.awuas),
                        contentDescription = "Cuidado",
                        modifier = Modifier
                            .clickable { counter++ }
                            .width(75.dp)
                            .height(75.dp)
                    )
                    Text(
                        text = counter.toString(),
                        color = Color.White,
                        modifier = Modifier
                            .padding(start = 10.dp)
                            .wrapContentWidth(Alignment.CenterHorizontally)
                            .fillMaxWidth()
                    )
                }
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    item {
                        Image(
                            painter = painterResource(id = R.drawable.img1_row),
                            contentDescription = stringResource(id = R.string.descrip_img1_row),
                            modifier = Modifier
                                .height(150.dp)
                                .width(300.dp)
                                .padding(5.dp)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.img2_row),
                            contentDescription = stringResource(id = R.string.descrip_img2_row),
                            modifier = Modifier
                                .height(150.dp)
                                .width(300.dp)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.img3_row),
                            contentDescription = stringResource(id = R.string.descrip_img3_row),
                            modifier = Modifier
                                .height(150.dp)
                                .width(300.dp)
                                .padding(5.dp)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.img4_row),
                            contentDescription = stringResource(id = R.string.descrip_img4_row),
                            modifier = Modifier
                                .height(150.dp)
                                .width(300.dp)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.img5_row),
                            contentDescription = stringResource(id = R.string.descrip_img5_row),
                            modifier = Modifier
                                .height(150.dp)
                                .width(300.dp)
                                .padding(5.dp)
                        )
                    }
                }
            }
            item {
                TextInfoMessage()
            }
        }
    }
}

@Composable
fun TextInfoMessage() {
    Text(
        text = stringResource(id = R.string.texto_1),
        fontSize = 35.sp,
        color = DarkBlue,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .wrapContentWidth(Alignment.CenterHorizontally)
            .padding(20.dp)
            .fillMaxWidth()
        )
    Text(
        text = stringResource(id = R.string.texto_2),
        fontSize = 26.sp,
        color = Color.White,
        textAlign = TextAlign.Justify,
        modifier = Modifier
            .wrapContentWidth(Alignment.CenterHorizontally)
            .padding(40.dp)
            .fillMaxWidth()
    )
    Text(
        text = stringResource(R.string.texto_3),
        fontSize = 26.sp,
        color = Color.White,
        textAlign = TextAlign.Left,
        modifier = Modifier
            .wrapContentWidth(Alignment.CenterHorizontally)
            .padding(40.dp)
    )
}

// Posible funcion para hacer lo del icono me abra calendario
// usando la funcion de Calendario()
@Composable
private fun ClickerAppBar(
    onShareButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.app_name),
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
        )
        IconButton(onClick = onShareButtonClicked) {
            /*
            Icon(
                //imageVector = Icons.Filled.DateRange,
                painter = painterResource(R.drawable.calendario),
                contentDescription = stringResource(R.string.descrip_calender),
                tint = Color.White
            )
            */
        }

        MinimalDropdownMenu()
    }
}
@Preview
@Composable
fun MinimalDropdownMenu () {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box(modifier = Modifier
        .padding(16.dp) // Padding necesario para que se vea bien la app
    ) {
        IconButton(onClick = { expanded = !expanded }) {
            // Icono clasico de los 3 botones
            Icon(
                Icons.Default.MoreVert,
                contentDescription = "More Options",
                tint = Color.White
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_opt1)) },
                leadingIcon = { Icon(Icons.Default.AccountCircle, contentDescription = null) },
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com"))
                    context.startActivity(intent)
                    expanded = false
                }
            )

            HorizontalDivider()

            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_opt2)) },
                leadingIcon = { Icon(Icons.Default.Settings, contentDescription = null) },
                trailingIcon = { Icon(Icons.Default.KeyboardArrowRight, contentDescription = null) },
                onClick = {
                    val intent = Intent(android.provider.Settings.ACTION_LOCALE_SETTINGS)
                    context.startActivity(intent)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_opt3)) },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/1234567890"))
                    context.startActivity(intent)
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_opt4)) },
                leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("content://contacts/people/"))
                    context.startActivity(intent)
                    expanded = false
                }
            )

            HorizontalDivider()

            DropdownMenuItem(
                text = { Text(stringResource(R.string.menu_opt5)) },
                leadingIcon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                trailingIcon = { Icon(Icons.Default.Close, contentDescription = null) },
                onClick = {
                    (context as? android.app.Activity)?.finish()
                }
            )
        }
    }
}
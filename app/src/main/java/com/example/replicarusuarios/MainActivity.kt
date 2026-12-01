package com.example.replicarusuarios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.replicarusuarios.viewmodel.UserViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                UserReplicatorScreen()
            }
        }
    }
}

@Composable
fun UserReplicatorScreen() {
    val viewModel: UserViewModel = viewModel(factory = UserViewModel.Factory)

    val uiState by viewModel.uiState.collectAsState()
    Scaffold (
        topBar = { TopBarComponent() }
    ) {
        Column (
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp)
                    .padding(it),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row (modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically) {

                    Button(onClick = { viewModel.inicializarUsuarios() }) {
                        Text("Inicializar Usuarios")
                    }

                    Button(onClick = { viewModel.replicarUsuarios() }) {
                        Text("Replicar Usuarios")
                    }

                }
                HorizontalDivider(Modifier.padding(top =  50.dp))

                Text(modifier =  Modifier.padding(top =  50.dp),
                     text = "Estado de la consulta: ${uiState.apiQueryState}")
                Text(uiState.message)
            }

        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent() {
    TopAppBar(
        modifier =  Modifier.height(130.dp),
        title = {
            Row(modifier =  Modifier.fillMaxWidth().padding(start =  20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Replicar Usuarios...")
            }
        }
    )
}
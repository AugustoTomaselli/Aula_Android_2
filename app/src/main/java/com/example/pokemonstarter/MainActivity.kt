package com.example.pokemonstarter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemonstarter.ui.theme.PokemonStarterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonStarterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                }
            }
        }
    }
}

val starters = listOf(
    Pokemon("Bulbassaur", R.drawable.bulbassaur),
    Pokemon("Charmander", R.drawable.charmander),
    Pokemon(imageRes = R.drawable.squirtle, name = "Squirtle")
)

data class Pokemon(
    val name: String = "",
    val imageRes: Int =
        R.drawable.pokeball_unselected
)

@Composable
fun PokemonStarterScreen(modifier: Modifier = Modifier) {
    val pokemonSelected by remember { mutableStateOf(starters.first()) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Pokeheader("Escolha seu Pokemon inicial")

        Pokecard(pokemonSelected)
    }
}

@Composable
fun Pokeheader(label: String) {
    Text(
        label,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}


@Composable
fun Pokecard(
    pokemon: Pokemon
) {
    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = pokemon.imageRes),
            contentDescription = "Pokemon selecionado é o ${pokemon.name}",
            modifier = Modifier.size(250.dp)
        )
        Text(
            text = pokemon.name.uppercase(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PokemonOption(
    pokemon: Pokemon,
    selected: Boolean,
    onSelected: (Pokemon) -> Unit
) {
    Column(
        modifier = Modifier
            .clickable {
                onSelected(pokemon)
            }
            .padding(8.dp)
            ,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = if (selected) painterResource(R.drawable.pokeball_selected)
            else painterResource(R.drawable.pokeball_selected),
            contentDescription = pokemon.name,
            modifier = Modifier.size(40.dp),
            colorFilter = if (isSystemInDarkTheme() && !selected) ColorFilter.tint(Color.White)else null
        )
    }
}

@Composable
fun PokemonOptionList (
    options: List<Pokemon>,
    pokemonSelected: Pokemon,
    onSelected: (Pokemon) -> Unit,
) {
    Row(horizontalArrangement =
        Arrangement.spacedBy(8.dp)) {
        options.forEach { pokemon ->
            PokemonOption(
                pokemon = pokemon,
                selected = pokemon ==
                        pokemonSelected,
                onSelected = onSelected
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun PokemonStarterScreenPreview() {
    PokemonStarterTheme {
        PokemonStarterScreen()

    }
}

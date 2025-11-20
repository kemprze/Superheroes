package com.kemprze.superheroes
import Cabin
import SuperheroesTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kemprze.superheroes.model.Hero
import com.kemprze.superheroes.model.HeroesRepository
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AppBarRow
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface

class HeroesScreen {

    @Composable
    fun HeroCard(hero: Hero, modifier: Modifier = Modifier) {
        Card(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .weight(2f)
                    ) {
                        Text(
                            text = stringResource(hero.nameRes),
                            style = MaterialTheme.typography.displaySmall
                        )
                        Text(
                            text = stringResource(hero.descriptionRes),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    Box() {
                        Image(
                            painter = painterResource(hero.imageRes),
                            contentDescription = stringResource(hero.nameRes),
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .size(72.dp)
                                .clip(MaterialTheme.shapes.small),
                        )
                    }
                }
            }
    }

    @Composable
    fun HeroesList(modifier: Modifier = Modifier) {
        val heroesList = HeroesRepository.heroes
        LazyColumn(
            modifier = modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(heroesList) {
                hero -> HeroCard(hero = hero)
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HeroesBar(modifier: Modifier = Modifier) {
        CenterAlignedTopAppBar(title = {
            Row {
                Text(text = "Superheroes",
                    style = MaterialTheme.typography.displayLarge)
            }
        },
            modifier = modifier
        )
    }
    @Composable
    fun mainProgram(modifier: Modifier = Modifier) {
        Scaffold (topBar = {HeroesBar()},
            modifier = modifier.fillMaxSize()) { innerPadding ->
            HeroesList(modifier = Modifier.padding(innerPadding))
        }
    }

    @Preview
    @Composable
    fun HeroesPreview() {
        SuperheroesTheme(darkTheme = false) {
            mainProgram()
        }
    }

    @Preview
    @Composable
    fun HeroesPreviewDarkMode() {
        SuperheroesTheme(darkTheme = true) {
            mainProgram()
        }
    }
}
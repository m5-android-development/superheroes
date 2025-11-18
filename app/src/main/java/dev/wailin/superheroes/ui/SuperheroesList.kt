package dev.wailin.superheroes.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import dev.wailin.superheroes.R
import dev.wailin.superheroes.model.Hero

@Composable
fun SuperheroesList(
    superheroes: List<Hero>,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .padding(
                start = dimensionResource(R.dimen.padding_medium),
                end = dimensionResource(R.dimen.padding_medium),
            ),
    ) {
        items(superheroes) { superhero ->
            SuperheroListItem(
                superhero = superhero,
                modifier = Modifier
                    .padding(bottom = dimensionResource(R.dimen.padding_small))
            )
        }
    }
}

@Composable
fun SuperheroListItem(
    superhero: Hero,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(R.dimen.elevation_small),
        ),
        modifier = modifier
            .clip(MaterialTheme.shapes.small),
    ) {
        Row(
            modifier = Modifier
                .padding(dimensionResource(R.dimen.padding_medium))
                .height(dimensionResource(R.dimen.content_size))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(end = dimensionResource(R.dimen.padding_medium))
                    .weight(1f)
            ) {
                Text(
                    text = stringResource(superhero.nameRes),
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(superhero.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }

            Image(
                painter = painterResource(superhero.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.content_size))
                    .clip(MaterialTheme.shapes.small)
            )
        }
    }
}
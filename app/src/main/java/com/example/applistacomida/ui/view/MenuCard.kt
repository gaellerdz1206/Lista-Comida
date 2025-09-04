package com.example.applistacomida.ui.view

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.resolveDefaults
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import data.DataSource
import model.Platillo


@Composable
fun MenuCard(
    modifier: Modifier = Modifier,
    platillo: Platillo
){
    Card (modifier.padding(8.dp)) {
        Row(
            modifier= Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ){
            Image(
                painter = painterResource(platillo.drawableResourceId),
                contentDescription = stringResource(id = platillo.stringResourceId),
                modifier = Modifier
                    .height(200.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

        Column (
            modifier.fillMaxWidth()
        ){

            Text(
                text = LocalContext.current.getString(platillo.stringResourceId),
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text=platillo.precio,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text=platillo.oferta,
                color = Color.Blue,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
}

package com.example.applistacomida.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.applistacomida.ui.view.MenuCard
import model.Platillo
import androidx.compose.foundation.lazy.items

@Composable

fun MenuCardList(
    platilloList: List<Platillo>,
    modifier: Modifier = Modifier
){
    LazyColumn (modifier){
        items(platilloList){
            platillo -> MenuCard(
                platillo = platillo,
            modifier = modifier.padding(10.dp)
            )
        }
    }
}
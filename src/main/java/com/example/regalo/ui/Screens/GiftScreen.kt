package com.example.regalo.ui.Screens

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.regalo.viewmodel.GiftViewModel

@Composable
fun GiftScreen(
    viewModel: GiftViewModel = viewModel(),
    giftImageResId: Int
){
    val isWrappedState = viewModel.isWrapped.collectAsState(initial = true)
    val isWrapped = isWrappedState.value
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isWrapped) "Tienes un regalo" else "felis nabidad",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(300.dp)
                .shadow(10.dp, RoundedCornerShape(16.dp))
        ) {
            Image(
                painter = painterResource(id = giftImageResId),
                contentDescription = "Tu regalo para esta navidad",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable {
                        if (!isWrapped) viewModel.wrapGift()
                    }
            )
            androidx.compose.animation.AnimatedVisibility(
                visible = isWrapped,
                exit = fadeOut(animationSpec = tween(1000)) +
                        scaleOut(animationSpec = tween(1000), targetScale = 1.5f),
                modifier = Modifier.align(Alignment.Center)
            ) {
                GiftWrapping(funcionDesenvolver = { viewModel.unwrapGift() })
            }
        }
        if (!isWrapped) {
            Text(
                text = "Espero que te guste",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Black,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
    }
}
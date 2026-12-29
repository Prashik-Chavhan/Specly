package com.pc.specly.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

@Composable
fun BottomNavGraph(modifier: Modifier = Modifier) {
    val bottomBackStack = rememberNavBackStack(BottomRoute.Home)

    Scaffold(
        bottomBar = {
            BottomBar(
                selectedRoute = bottomBackStack.last() as BottomRoute,
                onItemClick = {
                    bottomBackStack.removeLastOrNull()
                    bottomBackStack.add(it)
                },
                modifier = Modifier.padding(12.dp)
            )
        },
        modifier = modifier
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = bottomBackStack,
            entryProvider = entryProvider {
                entry<BottomRoute.Home> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Home Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Hardware> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Hardware Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Battery> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Battery Screen!!!"
                        )
                    }
                }
                entry<BottomRoute.Sensor> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Welcome to Sensor Screen!!!"
                        )
                    }
                }
            }
        )
    }
}
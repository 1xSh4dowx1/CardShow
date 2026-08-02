package com.github.iselgt

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import cardgames.core.model.Card
import cardgames.core.model.JokerColor
import cardgames.core.model.Rank
import cardgames.core.model.Suit
import com.github.iselgt.ui.components.card.AccessibleMetrics
import com.github.iselgt.ui.components.card.CardMetrics
import com.github.iselgt.ui.components.card.CardStyle
import com.github.iselgt.ui.components.card.ClassicColors
import com.github.iselgt.ui.components.card.DarkColors
import com.github.iselgt.ui.components.card.PlayingCard
import com.github.iselgt.ui.components.card.VintageColors

fun main(): Unit = application {
    Window(onCloseRequest = ::exitApplication, title = "Cards Show") {
        MaterialTheme {
            Surface {
                var colors by remember { mutableStateOf(ClassicColors) }
                var accessible by remember { mutableStateOf(false) }
                val style = CardStyle(
                    metrics = if (accessible) AccessibleMetrics else CardMetrics(),
                    colors = colors,
                )

                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(onClick = { colors = ClassicColors }) { Text("Classic") }
                        Button(onClick = { colors = DarkColors }) { Text("Dark") }
                        Button(onClick = { colors = VintageColors }) { Text("Vintage") }
                        Spacer(Modifier.weight(1f))
                        OutlinedButton(onClick = { accessible = !accessible }) {
                            Text(if (accessible) "Normal" else "Acessível")
                        }
                    }

                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(Rank.entries.toList().chunked(2)) { rankPair ->
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                rankPair.forEachIndexed { index, rank ->
                                    if (index > 0) Spacer(Modifier.width(8.dp))
                                    Suit.entries.forEach { suit ->
                                        PlayingCard(card = Card.Standard(suit, rank), style = style)
                                    }
                                }
                                if (rankPair.last() == Rank.KING) {
                                    Spacer(Modifier.width(8.dp))
                                    PlayingCard(card = Card.Joker(JokerColor.RED), style = style)
                                    PlayingCard(card = Card.Joker(JokerColor.BLACK), style = style)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

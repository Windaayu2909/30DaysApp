package pnm.tigade.app30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReadingApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingApp() {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("30 Days of Reading") }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 32.dp  // Tambahan padding bawah agar card terakhir tidak terpotong
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            itemsIndexed(readingList) { index, item ->
                DayCard(
                    dayNumber = index + 1,
                    item = item
                )
            }
        }
    }
}

/* ---------------------------------------------------------
   DAY CARD — satu kartu yang bisa di-click untuk expand
   --------------------------------------------------------- */

@Composable
fun DayCard(
    dayNumber: Int,
    item: ReadingIdea
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded }
    ) {

        Column(Modifier.padding(16.dp)) {

            // --- BARIS 1: Day 1 / Day 2 / Day 3 ---
            Text(
                text = "Day $dayNumber",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(4.dp))

            // --- BARIS 2: Judul ---
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))

            // --- GAMBAR ---
            Image(
                painter = painterResource(item.image),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )

            // --- EXPANDED CONTENT ---
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column {
                    Spacer(Modifier.height(12.dp))

                    // Penjelasan (description)
                    Text(item.description)

                    Spacer(Modifier.height(8.dp))

                    // Reference
                    Text(
                        item.reference,
                        modifier = Modifier.align(Alignment.End),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}


/* ---------------------------------------------------------
   DATA CLASS
   --------------------------------------------------------- */
data class ReadingIdea(
    val title: String,
    val description: String,
    val reference: String,
    val image: Int
)
/* ---------------------------------------------------------
   DATA LIST
   --------------------------------------------------------- */

val readingList = listOf(
    ReadingIdea(
        title = "Read 10 pages",
        description = "Mulai hari pertama dengan membaca 10 halaman dari buku favoritmu.",
        reference = "Tip: Bacalah di tempat yang tenang.",
        image =  R.drawable.gambar1_read10pages
    ),
    ReadingIdea(
        title = "Try a new genre",
        description = "Cobalah membaca genre yang belum pernah kamu baca.",
        reference = "Rekomendasi: Fantasi atau Misteri.",
        image = R.drawable.gambar2_trynewgenre
    ),
    ReadingIdea(
        title = "Read outdoors",
        description = "Luangkan waktu 10–20 menit untuk membaca di luar ruangan, seperti di taman, teras rumah, atau tempat terbuka lainnya. Suasana baru dapat membantu meningkatkan fokus dan memberikan pengalaman membaca yang lebih menyenangkan.",
        reference = "Tip: Pilih tempat dengan pencahayaan alami dan suasana yang tenang.",
        image = R.drawable.gambar3_readoutdoors
    )
)
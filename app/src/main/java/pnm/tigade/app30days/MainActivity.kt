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

            // --- GAMBAR (ukuran berubah saat expanded) ---
            Image(
                painter = painterResource(item.image),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (expanded) 240.dp else 160.dp),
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
    ),
    ReadingIdea(
        title = "Set a reading goal",
        description = "Tetapkan target membaca untuk minggu ini. Misalnya, selesaikan 1 buku atau baca 30 menit setiap hari.",
        reference = "Tip: Tulis target di notes agar tidak lupa.",
        image = R.drawable.gambar4_setgoal
    ),
    ReadingIdea(
        title = "Read before bed",
        description = "Biasakan membaca 15-20 menit sebelum tidur. Ini membantu relaksasi dan meningkatkan kualitas tidur.",
        reference = "Tip: Hindari membaca dari layar gadget.",
        image = R.drawable.gambar5_readbeforebed
    ),
    ReadingIdea(
        title = "Join a book club",
        description = "Bergabunglah dengan komunitas pembaca atau book club untuk berdiskusi tentang buku favoritmu.",
        reference = "Rekomendasi: Cari di media sosial atau Goodreads.",
        image = R.drawable.gambar6_bookclub
    ),
    ReadingIdea(
        title = "Read a classic novel",
        description = "Pilih satu novel klasik yang selama ini ingin kamu baca, seperti Pride and Prejudice atau To Kill a Mockingbird.",
        reference = "Tip: Mulai dengan yang paling menarik bagimu.",
        image = R.drawable.gambar7_classicnovel
    ),
    ReadingIdea(
        title = "Create a reading list",
        description = "Buat daftar 10 buku yang ingin kamu baca dalam 3 bulan ke depan. Prioritaskan berdasarkan minat.",
        reference = "Tip: Gunakan aplikasi Goodreads untuk tracking.",
        image = R.drawable.gambar8_readinglist
    ),
    ReadingIdea(
        title = "Read a biography",
        description = "Pelajari kisah inspiratif dari tokoh yang kamu kagumi melalui buku biografi atau memoir.",
        reference = "Rekomendasi: Steve Jobs, Becoming, atau Long Walk to Freedom.",
        image = R.drawable.gambar9_biography
    ),
    ReadingIdea(
        title = "Visit a library",
        description = "Kunjungi perpustakaan terdekat dan jelajahi koleksi buku yang tersedia. Pinjam minimal 2 buku.",
        reference = "Tip: Perpustakaan sering punya buku langka dan gratis!",
        image = R.drawable.gambar10_visitlibrary
    ),
    ReadingIdea(
        title = "Read poetry",
        description = "Luangkan waktu untuk membaca kumpulan puisi. Nikmati keindahan bahasa dan makna yang dalam.",
        reference = "Rekomendasi: Rupi Kaur, Sapardi Djoko Damono.",
        image = R.drawable.gambar11_poetry
    ),
    ReadingIdea(
        title = "Audiobook experience",
        description = "Coba dengarkan audiobook saat bepergian, olahraga, atau melakukan pekerjaan rumah.",
        reference = "Platform: Audible, Google Play Books, Spotify.",
        image = R.drawable.gambar12_audiobook
    ),
    ReadingIdea(
        title = "Read with coffee/tea",
        description = "Nikmati momen membaca sambil menyeruput kopi atau teh favorit. Ciptakan suasana yang nyaman.",
        reference = "Tip: Pilih tempat dengan pencahayaan yang baik.",
        image = R.drawable.gambar13_coffeereading
    ),
    ReadingIdea(
        title = "Read a self-help book",
        description = "Baca buku pengembangan diri untuk meningkatkan motivasi dan produktivitas.",
        reference = "Rekomendasi: Atomic Habits, The Power of Now.",
        image = R.drawable.gambar14_selfhelp
    ),
    ReadingIdea(
        title = "Share a book review",
        description = "Tulis review singkat tentang buku yang baru selesai kamu baca dan bagikan di media sosial.",
        reference = "Tip: Ceritakan apa yang membuatmu menyukainya.",
        image = R.drawable.gambar15_sharebookreview
    ),
    ReadingIdea(
        title = "Read graphic novels",
        description = "Jelajahi dunia cerita melalui graphic novel atau komik. Visual dan cerita yang menarik!",
        reference = "Rekomendasi: Watchmen, Sandman, Persepolis.",
        image = R.drawable.gambar16_graphicnovels
    ),
    ReadingIdea(
        title = "Read non-fiction",
        description = "Perluas wawasan dengan membaca buku non-fiksi tentang sains, sejarah, atau teknologi.",
        reference = "Rekomendasi: Sapiens, Educated, Brief History of Time.",
        image = R.drawable.gambar17_nonfiction
    ),
    ReadingIdea(
        title = "Morning reading routine",
        description = "Mulai hari dengan membaca 10-15 menit di pagi hari untuk meningkatkan fokus dan semangat.",
        reference = "Tip: Baca sambil sarapan atau setelah bangun tidur.",
        image = R.drawable.gambar18_morningreading
    ),
    ReadingIdea(
        title = "Read short stories",
        description = "Baca kumpulan cerpen untuk menikmati cerita lengkap dalam waktu singkat.",
        reference = "Rekomendasi: Seno Gumira Ajidarma, Edgar Allan Poe.",
        image = R.drawable.gambar19_shortstories
    ),
    ReadingIdea(
        title = "Swap books with friends",
        description = "Tukar buku dengan teman untuk mendapatkan rekomendasi personal dan menghemat budget.",
        reference = "Tip: Pilih buku yang sudah selesai dibaca.",
        image = R.drawable.gambar20_bookswap
    ),
    ReadingIdea(
        title = "Read in different languages",
        description = "Tantang dirimu dengan membaca buku dalam bahasa asing yang sedang kamu pelajari.",
        reference = "Tip: Mulai dengan buku anak-anak atau komik.",
        image = R.drawable.gambar21_multilanguages
    ),
    ReadingIdea(
        title = "Create a cozy reading nook",
        description = "Siapkan sudut baca yang nyaman di rumah dengan bantal, selimut, dan pencahayaan yang baik.",
        reference = "Tip: Tambahkan tanaman kecil untuk suasana lebih segar.",
        image = R.drawable.gambar22_readingnook
    ),
    ReadingIdea(
        title = "Read a thriller/mystery",
        description = "Rasakan ketegangan dan kejutan dengan membaca novel thriller atau misteri yang menegangkan.",
        reference = "Rekomendasi: Gone Girl, The Girl on the Train, Dan Brown.",
        image = R.drawable.gambar23_thrillermystery
    ),
    ReadingIdea(
        title = "Track your reading progress",
        description = "Catat buku yang sudah selesai dibaca dan berapa halaman yang sudah kamu baca hari ini.",
        reference = "Tools: Goodreads, Reading List app, atau jurnal pribadi.",
        image = R.drawable.gambar24_trackprogress
    ),
    ReadingIdea(
        title = "Read about different cultures",
        description = "Perluas perspektif dengan membaca buku tentang budaya, tradisi, dan kehidupan di negara lain.",
        reference = "Rekomendasi: Memoirs of a Geisha, The Kite Runner.",
        image = R.drawable.gambar25_differentcultures
    ),
    ReadingIdea(
        title = "Reread a favorite book",
        description = "Kembali ke buku favoritmu dan temukan detail atau makna baru yang mungkin terlewatkan.",
        reference = "Tip: Perhatikan karakter dan plot dengan perspektif baru.",
        image = R.drawable.gambar26_reread
    ),
    ReadingIdea(
        title = "Read an award-winning book",
        description = "Pilih buku pemenang penghargaan seperti Booker Prize, Pulitzer, atau Nobel Literature.",
        reference = "Rekomendasi: Cek daftar pemenang penghargaan terbaru.",
        image = R.drawable.gambar27_awardwinner
    ),
    ReadingIdea(
        title = "Read with background music",
        description = "Coba membaca sambil mendengarkan musik instrumental atau ambient untuk meningkatkan konsentrasi.",
        reference = "Rekomendasi: Lo-fi hip hop, classical, atau nature sounds.",
        image = R.drawable.gambar28_musicreading
    ),
    ReadingIdea(
        title = "Donate or sell old books",
        description = "Bersihkan rak bukumu dan donasikan atau jual buku yang sudah tidak dibaca untuk berbagi kebahagiaan.",
        reference = "Tip: Donasi ke perpustakaan, sekolah, atau panti asuhan.",
        image = R.drawable.gambar29_donatebooks
    ),
    ReadingIdea(
        title = "Reflect on your reading journey",
        description = "Di hari terakhir, renungkan apa yang sudah kamu pelajari dan capai dalam 30 hari terakhir. Rayakan pencapaianmu!",
        reference = "Tip: Tulis refleksi di jurnal atau bagikan pengalaman.",
        image = R.drawable.gambar30_reflect
    )
)
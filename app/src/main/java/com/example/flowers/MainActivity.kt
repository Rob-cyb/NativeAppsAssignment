package com.example.flowers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.flowers.model.Flower
import com.example.flowers.model.FlowerViewModel
import com.example.flowers.ui.theme.FlowersTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlowersTheme {
                FlowerApp()
            }
        }
    }
}

//naviagtion locations
enum class FlowerPath {
    RanFlower,
    PicFlower,
    ButtonFlower
}

//displays different flower
@Composable
fun FlowerArchApp(
    viewModel: FlowerViewModel = viewModel(),
    modifier: Modifier = Modifier,

) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        FlowerClick(
            flower = uiState.currentFlower,
            onFlowerClick = viewModel::onFlowerClicked,
            modifier = Modifier
        )
    }

}

//pulls data from viewModel and uses it with each button click
@Composable
fun FlowerClick(
    flower: Flower,
    onFlowerClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(flower.imageResourceId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(194.dp),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .padding(top = 16.dp, bottom = 6.dp)
        ) {
            Button(onClick = onFlowerClick) {
                Text(stringResource(R.string.flower))
            }
        }
    }
}

//moves to next page
@Composable
fun NextPage(navController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate(FlowerPath.PicFlower.name) }) {
            Text(stringResource(R.string.nextPage))
        }
    }
}

//goes back a page and moves onto the next page
@Composable
fun BackButton(navController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate(FlowerPath.RanFlower.name) }) {
            Text(stringResource(R.string.backpage))
        }
        Button(onClick = { navController.navigate(FlowerPath.ButtonFlower.name) }) {
            Text(stringResource(R.string.nextPage))
        }
    }
}

//takes page back to home page
@Composable
fun BackToHomeButton(navController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate(FlowerPath.PicFlower.name) }) {
            Text(stringResource(R.string.backpage))
        }
    }
}

//displays api
@Composable
fun NextPageScreen(
    viewModel: PlantViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val plants by viewModel.plants.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(plants.size) { index ->
                        val plant = plants[index]
                        PlantCardBox(index = index, plant = plant)
                    }
                }
            }
        }
    }
}

//displays api
@Composable
fun PlantCardBox(index: Int, plant: Plant) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            val plantName = plant.common_name ?: plant.scientific_name?.firstOrNull() ?: "Unknown Plant"
            Text(
                text = "Plant #${index + 1}: $plantName",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

//lazy grid filled with pictures of flowers
@Composable
fun FlowerGrid() {
    val listState = rememberLazyListState()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.35f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            userScrollEnabled = true
        ) {
            items(50) { index ->
                val imageUrl = when (index % 4) {
                    0 -> "https://th.bing.com/th/id/R.4c2fa4f3f6d34521c79133564ee25a18?rik=qeeB8TcGE5VlOA&riu=http%3a%2f%2fgetwallpapers.com%2fwallpaper%2ffull%2f1%2f1%2f2%2f967385-large-beautiful-flowers-wallpaper-1920x1080.jpg&ehk=ZjKW%2fI6bfDNt8jD1gca%2fpgkf44E53KpP1PXCROj%2bYgE%3d&risl=&pid=ImgRaw&r=0"
                    1 -> "https://images.pexels.com/photos/35646/pexels-photo.jpg?cs=srgb&dl=close-up-dahlia-flower-35646.jpg&fm=jpg"
                    2 -> "https://th.bing.com/th/id/R.c5bfaf9ddc747606bcf90f4db47bd757?rik=Bz%2fpawHbRKTbPg&pid=ImgRaw&r=0"
                    else -> "https://tse1.mm.bing.net/th/id/OIP.ge_0brdQaZD07qhPX8XacgHaE8?r=0&rs=1&pid=ImgDetMain&o=7&rm=3"
                }
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Flowers",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

//radio buttons with flower choice
@Composable
fun ChooseFlower(navController: NavHostController, modifier: Modifier = Modifier) {
    val radioOptions = listOf("Rose", "Tulip", "Snowdrop", "ForgetMeNot", "Peony", "Lily")
    val (selectedOption, onOptionSelected) = remember { mutableStateOf(radioOptions[0]) }


    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Choose a flower"
        )
        Column(modifier = Modifier.selectableGroup()) {
            radioOptions.forEach { text ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .selectable(
                            selected = (text == selectedOption),
                            onClick = { onOptionSelected(text) },
                            role = Role.RadioButton
                        )
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (text == selectedOption),
                        onClick = null
                    )
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            }
        }
        FlowerGrid()
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom,
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate(FlowerPath.PicFlower.name) }) {
                Text(stringResource(R.string.backpage))
            }
        }
    }
}

//pulls code together and makes app
@Composable
fun FlowerApp() {
    val navController = rememberNavController()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NavHost(
                navController = navController,
                startDestination = FlowerPath.RanFlower.name,
                modifier = Modifier.fillMaxSize()
            ) {

                composable(FlowerPath.RanFlower.name) {
                    FlowerArchApp(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentSize(Alignment.Center)
                    )

                    NextPage(
                        navController = navController,
                        modifier = Modifier.fillMaxWidth()
                    )


                }
                composable(FlowerPath.PicFlower.name) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        NextPageScreen(modifier = Modifier.weight(1f))
                        BackButton(navController = navController)
                    }
                }
                composable(FlowerPath.ButtonFlower.name) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        ChooseFlower(navController = navController, modifier = Modifier.weight(1f))
                        BackToHomeButton(navController = navController)
                    }
                }
            }
        }
    }
}

data class PlantResponse(
    val data: List<Plant>?
)

data class Plant(
    val id: Int,
    val common_name: String?,
    val scientific_name: List<String>?,
    val cycle: String?,
    val watering: String?
)

//calls api
interface PerenualApiService {
    @GET("api/v2/species-list")
    suspend fun getPlants(
        @Query("key") apiKey: String
    ): PlantResponse

    companion object {
        private const val BASE_URL = "https://perenual.com/"

        fun create(): PerenualApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(PerenualApiService::class.java)
        }
    }
}

//back up flowers if there is no wifi
class PlantViewModel : ViewModel() {
    private val _plants = MutableStateFlow<List<Plant>>(emptyList())
    val plants: StateFlow<List<Plant>> = _plants.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val apiService = PerenualApiService.create()
    private val apiKey = "sk-LO7B6aeb046472a5320542"

    private val mockPlants = listOf(
        Plant(id = 1, common_name = "Rose", scientific_name = listOf("Rosa"), cycle = "Perennial", watering = "Frequent"),
        Plant(id = 2, common_name = "Tulip", scientific_name = listOf("Tulipa"), cycle = "Perennial", watering = "Average"),
        Plant(id = 3, common_name = "Sunflower", scientific_name = listOf("Helianthus"), cycle = "Annual", watering = "Average")
    )

    init {
        fetchPlants()
    }

    fun fetchPlants() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = apiService.getPlants(apiKey)
                _plants.value = if (!response.data.isNullOrEmpty()) {
                    response.data
                } else {
                    mockPlants
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _plants.value = mockPlants
            } finally {
                _isLoading.value = false
            }
        }
    }
}



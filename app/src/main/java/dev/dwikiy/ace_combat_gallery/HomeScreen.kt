package dev.dwikiy.ace_combat_gallery

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import dev.dwikiy.ace_combat_gallery.ui.theme.*
import kotlin.math.absoluteValue

// In HomeScreen.kt (or a new SampleData.kt file)
val aircraftList = listOf(
    Aircraft(
        name = "F-22A Raptor",
        nickname = "The Apex Predator",
        imageRes = R.drawable.f22_raptor,
        description = "An American single-seat, twin-engine, all-weather stealth tactical fighter aircraft developed for the United States Air Force.",
        country = "USA",
        role = "Air Superiority Fighter",
        topSpeed = "Mach 2.25 (2,414 km/h)",
        armament = "1× M61A2 Vulcan, AIM-120, AIM-9",
        firstFlight = "September 7, 1997",
        manufacturer = "Lockheed Martin"
    ),
    Aircraft(
        name = "Su-57 Felon",
        nickname = "The Ghost of Razgriz",
        imageRes = R.drawable.su57_felon,
        description = "A Russian single-seat, twin-engine stealth multirole fighter aircraft developed for air superiority and attack operations.",
        country = "Russia",
        role = "Stealth Multirole Fighter",
        topSpeed = "Mach 2.0 (2,140 km/h)",
        armament = "1× 30mm GSh-30-1, R-77, R-73",
        firstFlight = "January 29, 2010",
        manufacturer = "Sukhoi"
    ),
    Aircraft(
        name = "X-02S Strike Wyvern",
        nickname = "The Unsung War Hero",
        imageRes = R.drawable.x02s_strikewyvern,
        description = "An experimental stealth fighter aircraft known for its unique variable-geometry wings and exceptional performance in all flight regimes.",
        country = "Erusea (Fictional)",
        role = "Experimental Fighter",
        topSpeed = "Mach 3.5+ (Classified)",
        armament = "Advanced Missiles & Lasers",
        firstFlight = "2019 (In-Game)",
        manufacturer = "Erusean Military"
    ),
    Aircraft(
        name = "F-15C Eagle",
        nickname = "Sky Dominator",
        imageRes = R.drawable.f22_raptor,
        description = "American all-weather tactical fighter designed to gain and maintain air superiority in all aspects of aerial combat.",
        country = "USA",
        role = "Air Superiority Fighter",
        topSpeed = "Mach 2.5 (2,665 km/h)",
        armament = "1× M61 Vulcan, AIM-7, AIM-9",
        firstFlight = "July 27, 1972",
        manufacturer = "McDonnell Douglas"
    ),
    Aircraft(
        name = "MiG-29 Fulcrum",
        nickname = "Deadly Strike",
        imageRes = R.drawable.su57_felon,
        description = "Soviet twin-engine jet fighter aircraft designed as an air superiority fighter during the 1970s.",
        country = "Russia/USSR",
        role = "Multirole Fighter",
        topSpeed = "Mach 2.25 (2,400 km/h)",
        armament = "1× 30mm GSh-30-1, R-27, R-73",
        firstFlight = "October 6, 1977",
        manufacturer = "Mikoyan"
    ),
    Aircraft(
        name = "Eurofighter Typhoon",
        nickname = "The Storm",
        imageRes = R.drawable.x02s_strikewyvern,
        description = "European multinational twin-engine, canard delta wing, multirole fighter.",
        country = "Europe (UK, Germany, Italy, Spain)",
        role = "Multirole Fighter",
        topSpeed = "Mach 2.0 (2,495 km/h)",
        armament = "1× Mauser BK-27, IRIS-T, Meteor",
        firstFlight = "March 27, 1994",
        manufacturer = "Eurofighter GmbH"
    )
)

//@Composable
//fun HomeScreen () {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.Black)
//            .padding(16.dp),
//        contentAlignment = Alignment.Center
//
//    ) {
//        SleekAudioPlayer()
//    }
//}

@Composable
fun AircraftCard(
    aircraft: Aircraft,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    // Animated shimmer effect
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val shimmerOffset by infiniteTransition.animateFloat(
        initialValue = -1000f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 10f)
            .clickable { onClick() }
            .shadow(
                elevation = 24.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = NeonBlue.copy(alpha = 0.5f),
                ambientColor = SkyBlue.copy(alpha = 0.3f)
            ),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box {
            // Main image
            Image(
                painter = painterResource(id = aircraft.imageRes),
                contentDescription = aircraft.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Gradient overlay with glassmorphism
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                MilitaryBlue.copy(alpha = 0.3f),
                                JetBlack.copy(alpha = 0.9f)
                            ),
                            startY = 200f
                        )
                    )
            )

            // Shimmer effect
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawBehind {
                        drawRect(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    NeonBlue.copy(alpha = 0.1f),
                                    Color.Transparent
                                ),
                                start = Offset(shimmerOffset, 0f),
                                end = Offset(shimmerOffset + 200f, size.height)
                            )
                        )
                    }
            )

            // Border glow effect
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                NeonBlue.copy(alpha = 0.5f),
                                GoldAccent.copy(alpha = 0.5f),
                                NeonBlue.copy(alpha = 0.5f)
                            )
                        ),
                        shape = RoundedCornerShape(24.dp)
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                // Country badge
                Text(
                    text = aircraft.country.uppercase(),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldAccent,
                    modifier = Modifier
                        .background(
                            MilitaryBlue.copy(alpha = 0.7f),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = aircraft.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = aircraft.nickname,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = NeonBlue
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = aircraft.description,
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Stats row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatBadge(label = "Role", value = aircraft.role.take(10))
                    StatBadge(label = "Speed", value = aircraft.topSpeed.take(12))
                }
            }
        }
    }
}

@Composable
fun StatBadge(label: String, value: String) {
    Column(
        modifier = Modifier
            .background(
                JetBlack.copy(alpha = 0.6f),
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label.uppercase(),
            fontSize = 9.sp,
            color = SkyBlue,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            fontSize = 11.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AircraftPager(
    modifier: Modifier = Modifier,
    onAircraftClick: (Aircraft) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { aircraftList.size })

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 16.dp
        ) { page ->
            val aircraft = aircraftList[page]
            val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue

            AircraftCard(
                aircraft = aircraft,
                onClick = { onAircraftClick(aircraft) },
                modifier = Modifier.graphicsLayer {
                    // Enhanced 3D transformation
                    alpha = lerp(start = 0.4f, stop = 1f, fraction = 1f - pageOffset.coerceIn(0f, 1f))
                    scaleY = lerp(start = 0.75f, stop = 1f, fraction = 1f - pageOffset.coerceIn(0f, 1f))
                    scaleX = lerp(start = 0.85f, stop = 1f, fraction = 1f - pageOffset.coerceIn(0f, 1f))

                    // Add rotation for depth effect
                    rotationY = lerp(start = -25f, stop = 0f, fraction = 1f - pageOffset.coerceIn(0f, 1f))

                    // Add translation for parallax
                    translationX = lerp(start = -50f, stop = 0f, fraction = 1f - pageOffset.coerceIn(0f, 1f))
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Enhanced page indicators
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .background(
                    MilitaryBlue.copy(alpha = 0.3f),
                    RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            repeat(pagerState.pageCount) { iteration ->
                val isSelected = pagerState.currentPage == iteration
                val width by animateDpAsState(
                    targetValue = if (isSelected) 24.dp else 8.dp,
                    animationSpec = tween(300),
                    label = "indicator"
                )
                val color by animateColorAsState(
                    targetValue = if (isSelected) NeonBlue else SilverGrey.copy(alpha = 0.5f),
                    animationSpec = tween(300),
                    label = "color"
                )

                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(width = width, height = 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Page counter
        Text(
            text = "${pagerState.currentPage + 1} / ${pagerState.pageCount}",
            color = SilverGrey,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun AnimatedBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "background")

    // Animated moving stars/particles
    val offset1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "star1"
    )

    val offset2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 800f,
        animationSpec = infiniteRepeatable(
            animation = tween(15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "star2"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        JetBlack,
                        MilitaryBlue,
                        JetBlack
                    )
                )
            )
            .drawBehind {
                // Draw animated "stars" or particles
                for (i in 0..50) {
                    val x = (i * 137f + offset1) % size.width
                    val y = (i * 73f + offset2) % size.height
                    drawCircle(
                        color = Color.White.copy(alpha = 0.3f),
                        radius = 2f,
                        center = Offset(x, y)
                    )
                }

                for (i in 0..30) {
                    val x = (i * 157f + offset2) % size.width
                    val y = (i * 97f + offset1) % size.height
                    drawCircle(
                        color = NeonBlue.copy(alpha = 0.2f),
                        radius = 3f,
                        center = Offset(x, y)
                    )
                }
            }
    )
}

@Composable
fun HomeScreen() {
    var selectedAircraft by remember { mutableStateOf<Aircraft?>(null) }
    var showTitle by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        ExoPlayerManager.stop()
        showTitle = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Animated background
        AnimatedBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Title with animation
            AnimatedVisibility(
                visible = showTitle,
                enter = fadeIn(animationSpec = tween(1000)) + slideInVertically(
                    initialOffsetY = { -100 },
                    animationSpec = tween(1000, easing = FastOutSlowInEasing)
                )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Text(
                        text = "ACE COMBAT",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NeonBlue,
                        letterSpacing = 4.sp
                    )
                    Text(
                        text = "AIRCRAFT GALLERY",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = GoldAccent,
                        letterSpacing = 2.sp
                    )
                }
            }

            // The pager will take up most of the space
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                AircraftPager(onAircraftClick = { aircraft ->
                    selectedAircraft = aircraft
                })
            }

            // The audio player will be at the bottom
            SleekAudioPlayer()
        }

        // Detail view overlay
        selectedAircraft?.let { aircraft ->
            AircraftDetailScreen(
                aircraft = aircraft,
                onDismiss = { selectedAircraft = null }
            )
        }
    }
}
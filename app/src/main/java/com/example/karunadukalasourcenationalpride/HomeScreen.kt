package com.example.karunadukalasourcenationalpride

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onLogout: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var currentSpecialView by remember { mutableStateOf<String?>(null) } // "events", "signup", "artDetail", "mapExplore", "profileDetail"
    var selectedArtForm by remember { mutableStateOf<ArtForm?>(null) }
    var profileDetailTitle by remember { mutableStateOf("") }

    Scaffold(
        bottomBar = {
            if (currentSpecialView == null) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    val items = listOf(
                        Triple("Home", Icons.Default.Home, 0),
                        Triple("Explore", Icons.Default.Search, 1),
                        Triple("Map", Icons.Default.Place, 2),
                        Triple("Profile", Icons.Default.Person, 3)
                    )
                    items.forEach { (label, icon, index) ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Icon(imageVector = icon, contentDescription = label, tint = if(selectedTab == index) Color(0xFFD81B60) else Color.Gray) },
                            label = { Text(label, color = if(selectedTab == index) Color(0xFFD81B60) else Color.Gray) },
                            colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFFFF9EE))
        ) {
            when (currentSpecialView) {
                "events" -> EventFeedContent(onBack = { currentSpecialView = null })
                "signup" -> SignUpContent(onBack = { currentSpecialView = null })
                "artDetail" -> ArtFormDetailContent(artForm = selectedArtForm, onBack = { currentSpecialView = null })
                "mapExplore" -> MapExploreContent(onBack = { currentSpecialView = null })
                "profileDetail" -> ProfileDetailContent(title = profileDetailTitle, onBack = { currentSpecialView = null })
                else -> {
                    when (selectedTab) {
                        0 -> HomeContent(
                            onNavigateToExplore = { selectedTab = 1 },
                            onNavigateToMap = { selectedTab = 2 },
                            onNavigateToEvents = { currentSpecialView = "events" },
                            onNavigateToSignUp = { currentSpecialView = "signup" },
                            onSelectArtForm = { art -> 
                                selectedArtForm = art
                                currentSpecialView = "artDetail"
                            }
                        )
                        1 -> ExploreContent(onSelectArtForm = { art ->
                            selectedArtForm = art
                            currentSpecialView = "artDetail"
                        })
                        2 -> MapContent(onExploreLocations = { currentSpecialView = "mapExplore" })
                        3 -> ProfileContent(
                            onLogout = onLogout,
                            onNavigateToDetail = { title ->
                                profileDetailTitle = title
                                currentSpecialView = "profileDetail"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileDetailContent(title: String, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFD81B60))
            }
            Text(text = title, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(imageVector = Icons.Default.Info, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "Details for $title will appear here.", color = Color.Gray)
                Text(text = "Currently in Guest Mode", fontSize = 12.sp, color = Color.LightGray)
            }
        }
    }
}

@Composable
fun HomeContent(
    onNavigateToExplore: () -> Unit,
    onNavigateToMap: () -> Unit,
    onNavigateToEvents: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onSelectArtForm: (ArtForm) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(text = "Featured Art Forms", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            item { 
                val art = ArtForm("Yakshagana", "Theatre", "Coastal Karnataka", "Traditional theatre form that combines dance, music, and dialogue with intricate costumes and storytelling.")
                FeaturedArtCard(art.category, art.name, art.description, art.region, Modifier.width(280.dp), onClick = { onSelectArtForm(art) }) 
            }
            item { 
                val art = ArtForm("Dollu Kunitha", "Dance", "North Karnataka", "A powerful, rhythmic drum dance performed by the Kuruba community during major festivals and celebrations.")
                FeaturedArtCard(art.category, art.name, art.description, art.region, Modifier.width(280.dp), onClick = { onSelectArtForm(art) }) 
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Quick Access", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                QuickAccessCard("Explore Arts", "Browse heritage", Modifier.weight(1f), onClick = onNavigateToExplore)
                QuickAccessCard("Artisan Map", "Find masters", Modifier.weight(1f), onClick = onNavigateToMap)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                QuickAccessCard("Sign Up", "Join workshop", Modifier.weight(1f), onClick = onNavigateToSignUp)
                QuickAccessCard("Event Feed", "Local events", Modifier.weight(1f), onClick = onNavigateToEvents)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Upcoming Activities", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
            Text(
                text = "See All",
                color = Color(0xFFD81B60),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToEvents() }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        ActivityCard("June 15", "Yakshagana Mahotsava", "Performance • Udupi Town Hall", onClick = onNavigateToEvents)
        ActivityCard("June 22", "Gombe Habba (Toy Fair)", "Exhibition • Ramanagara Grounds", onClick = onNavigateToEvents)
        ActivityCard("July 05", "Mysore Art Workshop", "Workshop • Mysuru Kala Mandira", onClick = onNavigateToEvents)
    }
}

@Composable
fun ArtFormDetailContent(artForm: ArtForm?, onBack: () -> Unit) {
    if (artForm == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(250.dp).background(Color(0xFFFFC107))) {
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart).padding(8.dp)) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                Surface(color = Color(0xFFD81B60), shape = RoundedCornerShape(16.dp)) {
                    Text(text = artForm.category, color = Color.White, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = artForm.name, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Region: ${artForm.region}", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFD81B60))
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Description", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = artForm.description + "\n\n" + 
                "This traditional art form has been passed down through generations and represents the rich cultural tapestry of Karnataka. It involves specialized training, unique instruments, and elaborate costumes that tell stories from ancient epics and local folklore.",
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = Color(0xFF444444)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            Text(text = "Gallery", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(100.dp).background(Color.LightGray, RoundedCornerShape(8.dp)))
                Box(modifier = Modifier.size(100.dp).background(Color.LightGray, RoundedCornerShape(8.dp)))
                Box(modifier = Modifier.size(100.dp).background(Color.LightGray, RoundedCornerShape(8.dp)))
            }

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { /* Save to Favorites */ },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD81B60)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("ADD TO FAVORITES", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun MapExploreContent(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth().weight(0.6f).background(Color(0xFFFFF9EE))) {
            Icon(
                imageVector = Icons.Default.Map,
                contentDescription = null,
                modifier = Modifier.fillMaxSize().padding(32.dp).alpha(0.2f),
                tint = Color.Black
            )
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart).padding(16.dp)) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFD81B60))
            }
            
            // Detailed Pins
            ArtistPin(Modifier.align(Alignment.TopCenter).offset(x = (-50).dp, y = 100.dp), "Udupi Heritage")
            ArtistPin(Modifier.align(Alignment.Center).offset(x = 80.dp, y = (-40).dp), "Bidar Fort")
            ArtistPin(Modifier.align(Alignment.BottomCenter).offset(x = 0.dp, y = (-150).dp), "Mysuru Palace")
            ArtistPin(Modifier.align(Alignment.Center).offset(x = (-100).dp, y = 60.dp), "Ramnagaram Center")
            ArtistPin(Modifier.align(Alignment.TopEnd).offset(x = (-60).dp, y = 150.dp), "Hampi Ruins")
        }
        
        Column(modifier = Modifier.weight(0.4f).padding(16.dp).background(Color.White, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))) {
            Text(text = "Nearby Centers", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item { MakerCard("Mysuru Kala Mandira", "Traditional Art Center", "0.5 km away") }
                item { MakerCard("Artisan's Hub", "Craft Collective", "1.2 km away") }
                item { MakerCard("Heritage Workshop", "Learning Center", "2.5 km away") }
            }
        }
    }
}

@Composable
fun SignUpContent(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var interest by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFD81B60))
            }
            Text(text = "Sign Up", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Join our community of art enthusiasts and masters. Get early access to workshops and events.", fontSize = 16.sp, color = Color.Gray)
        
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = interest,
            onValueChange = { interest = it },
            label = { Text("Primary Interest (e.g. Dance, Pottery)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* Handle Sign Up */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD81B60)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("CREATE ACCOUNT", fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "By signing up, you agree to our Terms and Conditions and Privacy Policy.",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

data class ArtForm(val name: String, val category: String, val region: String, val description: String)

@Composable
fun ExploreContent(onSelectArtForm: (ArtForm) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Dance", "Music", "Theatre", "Craft")
    
    val allArtForms = listOf(
        ArtForm("Yakshagana", "Theatre", "Coastal Karnataka", "Traditional theatre form that combines dance, music, and dialogue with intricate costumes and storytelling."),
        ArtForm("Dollu Kunitha", "Dance", "North Karnataka", "A powerful, rhythmic drum dance performed by the Kuruba community during major festivals."),
        ArtForm("Channapatna Toys", "Craft", "Ramanagara", "Wooden toys made with ivory wood and lac dye, famous for their safe and vibrant colors."),
        ArtForm("Mysore Painting", "Craft", "Mysuru", "Traditional South Indian painting known for its gold foil work and delicate lines."),
        ArtForm("Veeragase", "Dance", "Malnad", "A vigorous dance based on Hindu mythology, performed during Dasara."),
        ArtForm("Kamsale", "Music", "Mysuru", "Unique folk art performed by devotees of Mahadeshwara, using brass cymbals."),
        ArtForm("Bidriware", "Craft", "Bidar", "Metal handicraft with silver inlay on a blackened alloy of zinc and copper."),
        ArtForm("Lambani Embroidery", "Craft", "Ballari", "Colorful textile art by the Lambani tribe, involving mirrors and shells.")
    )

    val filteredArt = allArtForms.filter { art ->
        (selectedCategory == "All" || art.category == selectedCategory) &&
        (searchQuery.isEmpty() || art.name.contains(searchQuery, ignoreCase = true))
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Art Forms", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Filter by name...") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Color.LightGray,
                unfocusedBorderColor = Color.LightGray
            )
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(categories) { category ->
                val isSelected = selectedCategory == category
                Surface(
                    onClick = { selectedCategory = category },
                    shape = RoundedCornerShape(24.dp),
                    color = if (isSelected) Color(0xFFD81B60) else Color(0xFFFFC107),
                    modifier = Modifier.height(40.dp)
                ) {
                    Box(modifier = Modifier.padding(horizontal = 20.dp), contentAlignment = Alignment.Center) {
                        Text(
                            text = category,
                            color = if (isSelected) Color.White else Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            items(filteredArt) { art ->
                FeaturedArtCard(
                    category = art.category,
                    title = art.name,
                    description = art.description,
                    region = art.region,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onSelectArtForm(art) }
                )
            }
        }
    }
}

@Composable
fun EventFeedContent(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFD81B60))
            }
            Text(text = "Event Feed", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                ActivityCard(
                    date = "June 15",
                    title = "Yakshagana Mahotsava",
                    detail = "Performance • Udupi Town Hall\nExperience the grand Coastal Karnataka theatre tradition with live music and dramatic storytelling."
                )
            }
            item {
                ActivityCard(
                    date = "June 22",
                    title = "Gombe Habba (Toy Fair)",
                    detail = "Exhibition • Ramanagara Grounds\nA traditional showcase of Channapatna toys, handcrafted dolls, and local artisan stalls."
                )
            }
            item {
                ActivityCard(
                    date = "July 05",
                    title = "Mysore Art Workshop",
                    detail = "Workshop • Mysuru Kala Mandira\nLearn the intricate gold foil work and unique sketching techniques of Mysore Paintings from masters."
                )
            }
            item {
                ActivityCard(
                    date = "August 10",
                    title = "Hampi Utsav",
                    detail = "Festival • Hampi Ruins\nAnnual cultural extravaganza in the historic city of Hampi featuring music, dance, and puppet shows."
                )
            }
        }
    }
}

@Composable
fun MapContent(onExploreLocations: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Find Centers & Makers", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))
        
        // Visual Map Representation
        Card(
            onClick = onExploreLocations,
            modifier = Modifier.fillMaxWidth().height(260.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                // Background map placeholder
                Icon(
                    imageVector = Icons.Default.Map,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().padding(24.dp).alpha(0.1f),
                    tint = Color.Black
                )
                
                // Artist Pin Examples
                ArtistPin(Modifier.align(Alignment.TopCenter).offset(x = (-40).dp, y = 40.dp), "Udupi")
                ArtistPin(Modifier.align(Alignment.Center).offset(x = 60.dp, y = (-20).dp), "Bidar")
                ArtistPin(Modifier.align(Alignment.BottomCenter).offset(x = 20.dp, y = (-50).dp), "Mysuru")
                ArtistPin(Modifier.align(Alignment.Center).offset(x = (-80).dp, y = 50.dp), "Ramanagara")

                Text(
                    text = "Tap to explore locations",
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp),
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Makers & Cultural Centers", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { MakerCard("Ramesh Hegde", "Master Yakshagana Artist", "Udupi Center") }
            item { MakerCard("Basavaraj S.", "Dollu Kunitha Guru", "Hubballi Academy") }
            item { MakerCard("Sumathi Devi", "Mysore Painting Expert", "Mysuru Kala Mandira") }
            item { MakerCard("Srinivas M.", "Toy Artisan", "Channapatna Workshop") }
            item { MakerCard("Karnataka Shilpa Academy", "Sculpture Center", "Bengaluru") }
        }
    }
}

@Composable
fun ArtistPin(modifier: Modifier, label: String) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFFD81B60), modifier = Modifier.size(32.dp))
        Surface(color = Color.White, shape = RoundedCornerShape(4.dp), shadowElevation = 2.dp) {
            Text(text = label, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MakerCard(name: String, role: String, location: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(50.dp).background(Color(0xFFFFC107), CircleShape), contentAlignment = Alignment.Center) {
                Icon(imageVector = Icons.Default.EmojiPeople, contentDescription = null, tint = Color.Black.copy(0.6f))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = name, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
                Text(text = role, fontSize = 14.sp, color = Color.Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Place, contentDescription = null, tint = Color(0xFFD81B60), modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = location, fontSize = 12.sp, color = Color(0xFFD81B60))
                }
            }
        }
    }
}

@Composable
fun ProfileContent(onLogout: () -> Unit, onNavigateToDetail: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Profile", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(24.dp))
        
        // Profile Header
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(70.dp).background(Color(0xFFFFC107), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null, modifier = Modifier.size(40.dp), tint = Color.Black.copy(0.6f))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "Guest Learner", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
                    Text(text = "Karnataka Heritage Explorer", fontSize = 14.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        // Account Information Section
        Text(text = "Account Information", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))
        AccountInfoRow(Icons.Default.Email, "Email", "guest@karunadakala.com", onClick = { onNavigateToDetail("Email Settings") })
        AccountInfoRow(Icons.Default.AccountCircle, "Membership", "Free Guest Plan", onClick = { onNavigateToDetail("Membership Details") })
        AccountInfoRow(Icons.Default.Language, "Language", "English / Kannada", onClick = { onNavigateToDetail("Language Preferences") })

        Spacer(modifier = Modifier.height(32.dp))
        
        // Saved Activities & Collections
        Text(text = "Saved Activities", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
        Spacer(modifier = Modifier.height(16.dp))
        ProfileOptionCard("Saved Workshops", "Enrolled: 0", onClick = { onNavigateToDetail("Saved Workshops") })
        Spacer(modifier = Modifier.height(12.dp))
        ProfileOptionCard("Favorite Art Forms", "Yakshagana, Bidri Art", onClick = { onNavigateToDetail("Favorite Art Forms") })
        Spacer(modifier = Modifier.height(12.dp))
        ProfileOptionCard("Visited Locations", "Mysuru, Channapatna", onClick = { onNavigateToDetail("Visited Locations") })

        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = onLogout, 
            modifier = Modifier.fillMaxWidth().height(56.dp), 
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD81B60)), 
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("LOGOUT", fontWeight = FontWeight.Bold, color = Color.White)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun AccountInfoRow(icon: ImageVector, label: String, value: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = Color(0xFFD81B60), modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = label, fontSize = 12.sp, color = Color.Gray)
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF2D2926))
        }
        Spacer(modifier = Modifier.weight(1f))
        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
    }
}

@Composable
fun FeaturedArtCard(category: String, title: String, description: String, region: String, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Card(
        onClick = onClick,
        modifier = modifier.padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Category Pill
            Surface(
                color = Color(0xFFD81B60),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = category,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(text = title, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D2926))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = description, color = Color.Gray, fontSize = 15.sp, lineHeight = 20.sp, maxLines = 3, overflow = TextOverflow.Ellipsis)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = region, color = Color(0xFFD81B60), fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

@Composable
fun QuickAccessCard(title: String, subtitle: String, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Card(
        onClick = onClick,
        modifier = modifier.height(80.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.Center) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF2D2926))
            Text(text = subtitle, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ActivityCard(date: String, title: String, detail: String, onClick: () -> Unit = {}) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = date, color = Color(0xFFD81B60), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF2D2926))
            Text(text = detail, color = Color.Gray, fontSize = 14.sp)
        }
    }
}

@Composable
fun ProfileOptionCard(title: String, subtitle: String, onClick: () -> Unit = {}) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(), 
        shape = RoundedCornerShape(12.dp), 
        colors = CardDefaults.cardColors(containerColor = Color.White), 
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF2D2926))
                Text(text = subtitle, color = Color.Gray, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.weight(1f))
            Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
        }
    }
}

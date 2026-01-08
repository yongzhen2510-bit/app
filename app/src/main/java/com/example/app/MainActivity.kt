package com.example.app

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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.ui.theme.南港展覽館appTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            南港展覽館appTheme {
                homescreen()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homescreen(){
    data class Event(
        val date: String,
        val house: String,
        val text: String
    )
    val events = listOf(Event("2023.1.14","1館","「元宇宙 web3.0 下一個奇蹟 THE NEXT MAGIC」，並未訂定南港展覽館二館場地"),
                        Event("2023.2.5","2館","台北南港展覽2館倉儲空間出租"),
                        Event("2023.2.7","1館 2館","112年經濟部國際企業經營班熱烈報名中 (112/1/11-4/7)"),
                        Event("2023.2.7","1館 2館","南港2館電費調整公告"),
                        Event("2023.2.13","2館","青青婚宴文創集團」團隊進駐南港2館7樓星光會議中心，提供會議茶點及餐飲服務。"),
                        Event("2023.2.21","2館","南港展覽館2館7樓星光會議中心場地並未統包給任何業者，各界若有場地需求請洽南港2館業務窗口。"))
    Scaffold(topBar =
        {TopAppBar(
            navigationIcon =
                { IconButton (onClick = { } ) {
                    Icon( imageVector = Icons.Default.Menu,
                          contentDescription = "" ) }
                },
            title = { Box (modifier = Modifier.fillMaxWidth(),
                           contentAlignment = Alignment.Center)
            {Image(painter = painterResource(R.drawable.title),
                   contentDescription = "",
                   modifier = Modifier
                       .fillMaxWidth()
                       .height(50.dp))
            }},
            actions = { Spacer(modifier = Modifier.width(50.dp)) }
        )}
    ){ paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues))
        {
            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(265.dp), contentAlignment = Alignment.Center)
            {
                Image(painter = painterResource(R.drawable.big),
                      contentDescription = null,
                      modifier = Modifier.fillMaxSize(),
                      contentScale = ContentScale.Crop)
            }
            Text(text = "媒體中心",
                 fontSize = 20.sp,
                 fontWeight = FontWeight.Bold,
                 modifier = Modifier.padding(start = 20.dp, top = 24.dp, bottom = 8.dp)
            )
            Column{
                LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp))
                {
                    items(events){ event ->
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.Top)
                        {
                            Column(
                                modifier = Modifier.width(90.dp).fillMaxHeight()
                            ) {
                                Text(
                                    text = event.date,
                                    fontSize = 16.sp,
                                    color = Color.Gray,
                                    modifier = Modifier.align(Alignment.Start)
                                )
                                Text(
                                    text = event.house,
                                    fontSize = 16.sp,
                                    color = Color(0xFF009688),
                                    modifier = Modifier.align(Alignment.CenterHorizontally)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier
                                .fillMaxWidth()
                                .padding(end = 16.dp))
                            {
                                Text(text = event.text,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black)
                            }
                        }
                        Divider()
                    }
                }
            }
        }
    }
}

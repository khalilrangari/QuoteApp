package com.vxceed.quoteapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.vxceed.quoteapp.ui.theme.QuoteAppTheme
import com.vxceed.quoteapp.ui.theme.TextPoppinsBoldBlack24
import com.vxceed.quoteapp.ui.theme.TextPoppinsMediumBlack16
import com.vxceed.quoteapp.ui.theme.TextPoppinsRegularBlack12
import com.vxceed.quoteapp.ui.theme.TextPoppinsRegularBlack16
import com.vxceed.quoteapp.ui.theme.Typography

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                LocalContext.current.resources.getString(R.string.lbl_Explore),
                style = Typography.TextPoppinsBoldBlack24
            )
        }
        item {
            Text(
                LocalContext.current.resources.getString(R.string.lbl_awesomeQuotes),
                style = Typography.TextPoppinsRegularBlack16
            )
        }
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .height(200.dp)
                    .background(color = Color.Blue)
            ) {
                AsyncImage(
                    model = "https://i.pinimg.com/736x/1a/fd/3f/1afd3f3fd73871816c92cf7cdbbd449f.jpg",
                    contentDescription = "banner",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Crop
                )
            }
        }
        item {
            titleWithViewMore(
                title = LocalContext.current.resources.getString(R.string.lbl_latestQuotes),
                viewMore = LocalContext.current.resources.getString(R.string.lbl_viewMore)
            )
        }
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(5) {
                    loadLatestQuote(modifier)
                }
            }
        }
        item {
            titleWithViewMore(
                title = LocalContext.current.resources.getString(R.string.lbl_categories),
                viewMore = LocalContext.current.resources.getString(R.string.lbl_viewMore)
            )
        }
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(10) {
                    LoadCategoryView(modifier)
                }
            }
        }
        item {
            titleWithViewMore(
                title = LocalContext.current.resources.getString(R.string.lbl_trendingQuotes),
                viewMore = LocalContext.current.resources.getString(R.string.lbl_viewMore)
            )
        }
    }
}

@Composable
fun titleWithViewMore(title: String, viewMore: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title, style = Typography.TextPoppinsMediumBlack16
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = viewMore, style = Typography.TextPoppinsRegularBlack16
        )
    }
}

@Composable
fun loadLatestQuote(modifier: Modifier = Modifier) {

    Card(
        modifier = Modifier
            .width(180.dp)
            .clip(RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1E40AF), Color(0xFF1E40AF).copy(alpha = 0.6f)
                        )
                    )
                )
                .padding(all = 16.dp),
        ) {
            Row() {
                Surface(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape),
                    color = Color.White.copy(alpha = 0.2f)
                ) { }
                Spacer(modifier = Modifier.weight(1f))
                Surface(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E40AF).copy(alpha = 0.5f))
                ) {
                    Icon(
                        Icons.Default.Favorite,
                        "",
                        Modifier
                            .size(36.dp)
                            .padding(all = 8.dp),
                        tint = Color.Blue
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E40AF).copy(alpha = 0.5f))
                ) {
                    Icon(
                        Icons.Default.Share,
                        "",
                        Modifier
                            .size(36.dp)
                            .padding(all = 8.dp),
                        tint = Color.Blue
                    )
                }
            }

            Spacer(modifier = Modifier.height(68.dp))

            Text(
                LocalContext.current.getString(R.string.lbl_quoteMsg1),
                style = Typography.TextPoppinsRegularBlack16.copy(color = Color.DarkGray)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                LocalContext.current.getString(R.string.lbl_author),
                style = Typography.TextPoppinsRegularBlack12
            )
        }
    }
}

@Composable
fun LoadCategoryView(modifier: Modifier = Modifier) {
    Card(
        modifier = Modifier
            .width(90.dp)
            .clip(RoundedCornerShape(8.dp)),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)

    ) {
        Column(
            modifier = Modifier
                .background(
                    Color(0xFFF10404).copy(alpha = 0.2f)
                )
                .fillMaxWidth()
                .padding(all = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape),
                color = Color(0xFFF10404).copy(alpha = 0.3f)
            ) {
                Icon(
                    Icons.Default.Favorite,
                    "favorite",
                    Modifier
                        .size(36.dp)
                        .padding(all = 8.dp),
                    tint = Color(0xFFF10404)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Life", style = Typography.TextPoppinsRegularBlack16)

        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    QuoteAppTheme {
        HomeScreen()
    }
}
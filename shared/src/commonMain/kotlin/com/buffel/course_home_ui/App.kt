package com.buffel.course_home_ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import course_home_ui.shared.generated.resources.Res
import course_home_ui.shared.generated.resources.compose
import course_home_ui.shared.generated.resources.compose_multiplatform
import course_home_ui.shared.generated.resources.desktop
import course_home_ui.shared.generated.resources.ios
import course_home_ui.shared.generated.resources.kotlin
import course_home_ui.shared.generated.resources.notification
import course_home_ui.shared.generated.resources.phone
import course_home_ui.shared.generated.resources.search
import course_home_ui.shared.generated.resources.star
import course_home_ui.shared.generated.resources.turning
import course_home_ui.shared.generated.resources.user
import course_home_ui.shared.generated.resources.web
import org.jetbrains.compose.resources.painterResource

@Composable
@Preview
fun App() {
    MaterialTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xFFFFFFFF))
                .padding(horizontal = 12.dp)
                .safeContentPadding()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(Res.drawable.user),
                    contentDescription = "Profile",
                    modifier = Modifier.size(45.dp)
                        .clip(shape = RoundedCornerShape(40.dp))
                        .background(color = Color(0xFFFBE0FF))
                        .padding(8.dp),
                    colorFilter = ColorFilter.tint(color = Color(0xFFAA0DC8)),
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .wrapContentWidth()
                            .wrapContentHeight()
                    ) {
                        Text(
                            text = "স্বাগতম",
                            fontSize = 14.sp
                        )
                        Text(
                            text = "আজকে কি শিখবেন?",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF196129)
                        )
                    }

                    Icon(
                        painter = painterResource(Res.drawable.notification),
                        contentDescription = "notification",
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(color = Color(0x83BFBFBF))
                            .padding(6.dp)
                    )

                }

            }



            var search by remember { mutableStateOf("") }
            val isPreview = LocalInspectionMode.current
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = search,
                    onValueChange = {search=it},
                    placeholder = {
                        Text(
                            text = "Search course or brand"
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painterResource(Res.drawable.search),
                            contentDescription = null,
                            modifier = Modifier.size(25.dp)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .height(50.dp)
                        .weight(1f)
                        .focusProperties { canFocus = !isPreview }
                        .clip(shape = RoundedCornerShape(14.dp)),
                    singleLine = true
                )

                Spacer(Modifier.width(8.dp))

                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            Color(0xFFAA0DC8),
                            RoundedCornerShape(12.dp)
                        )
                ) {
                    Icon(
                        painterResource(Res.drawable.turning),
                        null,
                        tint = Color.White,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }
            Spacer(
                Modifier.height(8.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(
                        shape = RoundedCornerShape(16.dp)
                    )
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF585BF1),
                                Color(0xFF181CC6)
                            )
                        )
                    )
                    .padding(10.dp)
            ) {

                Text(
                    text = "Compose Multiplatfrom",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
                Spacer(
                    Modifier.height(10.dp)
                )
                Text(
                    text = "শেখা শুরু করুন",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )

                Spacer(
                    Modifier.height(10.dp)
                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF181CC6),
                        containerColor = Color.White
                    ),
                ){
                    Text(
                        text = "শুরু করুন",
                        fontSize = 18.sp
                    )
                }

            }
            Spacer(
                Modifier.height(12.dp)
            )
            Text(
                text = "ক্যাটাগরি",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(
                Modifier.height(12.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth()
                    .wrapContentHeight(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(
                    modifier = Modifier.wrapContentWidth()
                        .wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painterResource(Res.drawable.phone),
                        contentDescription = "android",
                        colorFilter = ColorFilter.tint(color = Color(0xFF181CC6)),
                        modifier = Modifier.size(60.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(color = Color(0x36181CC6))
                            .padding(10.dp)
                    )
                    Spacer(
                        Modifier.height(5.dp)
                    )
                    Text(
                        text = "Android",
                        fontSize = 16.sp,
                    )
                }

                Column(
                    modifier = Modifier.wrapContentWidth()
                        .wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painterResource(Res.drawable.ios),
                        contentDescription = "android",
                        colorFilter = ColorFilter.tint(color = Color(0xFF181CC6)),
                        modifier = Modifier.size(60.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(color = Color(0x36181CC6))
                            .padding(10.dp)
                    )
                    Spacer(
                        Modifier.height(5.dp)
                    )
                    Text(
                        text = "iOS",
                        fontSize = 16.sp,
                    )
                }

                Column(
                    modifier = Modifier.wrapContentWidth()
                        .wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painterResource(Res.drawable.web),
                        contentDescription = "android",
                        colorFilter = ColorFilter.tint(color = Color(0xFF181CC6)),
                        modifier = Modifier.size(60.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(color = Color(0x36181CC6))
                            .padding(10.dp)
                    )
                    Spacer(
                        Modifier.height(5.dp)
                    )
                    Text(
                        text = "Web",
                        fontSize = 16.sp,
                    )
                }

                Column(
                    modifier = Modifier.wrapContentWidth()
                        .wrapContentHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painterResource(Res.drawable.desktop),
                        contentDescription = "android",
                        colorFilter = ColorFilter.tint(color = Color(0xFF181CC6)),
                        modifier = Modifier.size(60.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(color = Color(0x36181CC6))
                            .padding(10.dp)
                    )
                    Spacer(
                        Modifier.height(5.dp)
                    )
                    Text(
                        text = "Desktop",
                        fontSize = 16.sp,
                    )
                }
            }
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "জনপ্রিয় কোর্স",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "সব দেখুন",
                    fontSize = 16.sp,
                    color = Color(0xFF181CC6)
                )
            }
            Spacer(
                modifier = Modifier.height(10.dp)
            )
            Card(
                modifier = Modifier.fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Row(
                    Modifier.fillMaxWidth()
                        .wrapContentHeight()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(Res.drawable.kotlin),
                        contentDescription = "kotlin",
                        modifier = Modifier.size(60.dp),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.wrapContentWidth()
                                .wrapContentHeight()
                                .padding(horizontal = 8.dp),
                        ) {

                            Text(
                                text = "কটলিন বেসিক",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "১২ টি লেসন"
                            )

                        }

                        Row(
                            modifier = Modifier
                                .wrapContentWidth(),
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Image(
                                painterResource(Res.drawable.star),
                                contentDescription = "kotlin",
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "4.8",
                                color = Color.Red
                            )

                        }
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(10.dp)
            )
            Card(
                modifier = Modifier.fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Row(
                    Modifier.fillMaxWidth()
                        .wrapContentHeight()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(Res.drawable.compose_multiplatform),
                        contentDescription = "kotlin",
                        modifier = Modifier.size(60.dp),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.wrapContentWidth()
                                .wrapContentHeight()
                                .padding(horizontal = 8.dp),
                        ) {

                            Text(
                                text = "Compose layuout",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "৮ টি লেসন"
                            )

                        }

                        Row(
                            modifier = Modifier
                                .wrapContentWidth(),
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Image(
                                painterResource(Res.drawable.star),
                                contentDescription = "kotlin",
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "4.7",
                                color = Color.Red
                            )

                        }
                    }
                }
            }

        }
    }
}

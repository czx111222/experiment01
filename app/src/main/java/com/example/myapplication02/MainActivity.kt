package com.example.myapplication02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication02.ui.theme.MyApplication02Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication02Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 主界面内容
                    PersonalCard(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// 个人名片主组件
@Composable
fun PersonalCard(modifier: Modifier = Modifier) {
    // 背景使用蓝色
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2196F3)) // 蓝色背景
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        // 卡片容器
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. 头像
                Image(
                    painter = painterResource(id = R.drawable.avatar), // 需添加头像资源
                    contentDescription = "个人头像",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape) // 圆形头像
                        .background(Color.LightGray) // 占位背景
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 2. 姓名和副标题
                Text(
                    text = "程兆勋",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Android Material Design",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3. 分割线
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(Color.LightGray)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 4. 可输入的联系方式区域
                ContactInputFields()

                Spacer(modifier = Modifier.height(24.dp))

                // 5. 社交图标（示例）
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_linkedin), // 需添加图标
                        contentDescription = "LinkedIn",
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_github), // 需添加图标
                        contentDescription = "GitHub",
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_wechat), // 需添加图标
                        contentDescription = "微信",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
    }
}

// 联系方式输入区域组件
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactInputFields() {
    // 存储输入内容的状态
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // 电话输入
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                imageVector = Icons.Default.Phone, // 使用系统内置电话图标
                contentDescription = "电话图标",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = { Text("15256543910") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 邮箱输入
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                imageVector = Icons.Default.Email, // 系统内置邮箱图标
                contentDescription = "2505313775@qq.com",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("2505313775@qq.com") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 位置输入
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                imageVector = Icons.Default.LocationOn, // 系统内置位置图标
                contentDescription = "位置图标",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("江苏") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}

// 预览函数
@Preview(showBackground = true)
@Composable
fun PersonalCardPreview() {
    MyApplication02Theme {
        PersonalCard()
    }
}
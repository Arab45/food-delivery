package online.olayiwola.fooddeliverypage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import online.olayiwola.fooddeliverypage.ui.theme.FoodDeliveryPageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodDeliveryPageTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FoodDelivery(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun FoodDelivery( modifier: Modifier = Modifier){
    Column (
        modifier = modifier.background(Color.White).fillMaxSize().padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Image(
            painter = painterResource( id = R.drawable.order_image),
            contentDescription = "clock",
            modifier = Modifier.size(200.dp)
        )
        Text(
            text = "Wait for pick up by driver",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color= Color.Black
        )
        Text(
            text = "When it is taken the driver will be taken immediately",
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
        )

        FoodConnect(icon = painterResource(id = R.drawable.check_circle_24dp_e3e3e3_fill0_wght400_grad0_opsz24), content = "Order accepted", subContent = "wait for the collection time")
        FoodConnect(icon = painterResource(id = R.drawable.order_approve_24dp_e3e3e3_fill0_wght400_grad0_opsz24), content = "Preparing pick by driver", subContent = "We started process your orders.This \norder will be ready accepted by the \ndriver soon")
        FoodConnect(icon = painterResource(id = R.drawable.move_24dp_e3e3e3_fill0_wght400_grad0_opsz24), content = "Ready to delivery", subContent = "Driver send your order")

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(6.dp),
            border = BorderStroke( 2.dp, color = Color.Black)
        ) {
            Text(
                text = "Track my order",
                color = Color.White
            )
        }
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            border = BorderStroke( 2.dp, color = Color.Black),
            shape = RoundedCornerShape(6.dp)
        ) {
            Text(
                text = "Back to home",
                color = Color.Black
            )
        }
    }
}

@Composable
fun FoodConnect( icon: Painter, content: String, subContent: String){

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.padding(top = 4.dp)
        )
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ){
            Text(
                text = content,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subContent,
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Preview( showBackground = true )
@Composable
fun FoodPreview(){
    FoodDelivery()
}


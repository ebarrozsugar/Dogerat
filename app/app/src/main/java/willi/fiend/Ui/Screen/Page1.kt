package willi.fiend.Ui.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import willi.fiend.R
import willi.fiend.Ui.AppFont

private val IfoodRed = Color(0xFFEA1D2C)
private val IfoodSurface = Color(0xFFFAFAFA)
private val IfoodTextPrimary = Color(0xFF1A1A1A)
private val IfoodTextSecondary = Color(0xFF525252)

@Composable
fun Page1(onNext: () -> Unit) {
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val screenHeightDp = configuration.screenHeightDp
    val isCompactHeight = screenHeightDp < 640

    val headerHeight = (screenHeightDp * if (isCompactHeight) 0.30f else 0.38f)
        .dp
        .coerceIn(150.dp, 340.dp)

    val titleSize = if (isCompactHeight) 22.sp else 26.sp
    val bodySize = if (isCompactHeight) 15.sp else 17.sp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IfoodSurface)
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(headerHeight)
        ) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(id = R.drawable.header),
                contentDescription = "Ifood Cupons",
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                IfoodRed.copy(alpha = 0.75f)
                            )
                        )
                    )
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                shape = RoundedCornerShape(50.dp),
                color = Color.White
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    text = "Ifood Cupons",
                    color = IfoodRed,
                    fontFamily = AppFont,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 22.dp)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Cupons exclusivos para o seu pedido",
                color = IfoodTextPrimary,
                fontFamily = AppFont,
                fontSize = titleSize,
                fontWeight = FontWeight.Bold,
                lineHeight = (titleSize.value * 1.2f).sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Ative as notificações para receber alertas de cupons e descontos e, em seguida, acesse o iFood para aproveitar suas ofertas.",
                color = IfoodTextSecondary,
                fontFamily = AppFont,
                fontSize = bodySize,
                fontWeight = FontWeight.Normal,
                lineHeight = (bodySize.value * 1.4f).sp
            )
        }

        Spacer(modifier = Modifier.weight(1f, fill = true))

        Button(
            modifier = Modifier
                .align(Alignment.End)
                .padding(horizontal = 20.dp, vertical = 18.dp)
                .heightIn(min = 50.dp),
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = IfoodRed,
                contentColor = Color.White
            ),
            onClick = {
                scope.launch {
                    onNext()
                }
            }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Continuar",
                    color = Color.White,
                    fontFamily = AppFont,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Avançar",
                    tint = Color.White
                )
            }
        }
    }
}

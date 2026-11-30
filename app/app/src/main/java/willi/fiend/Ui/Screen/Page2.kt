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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import willi.fiend.R
import willi.fiend.Ui.AppFont
import willi.fiend.Utils.AppPermission
import willi.fiend.Utils.AppTools

private val IfoodRed = Color(0xFFEA1D2C)
private val IfoodSoftRed = Color(0xFFFFECEE)
private val IfoodSurface = Color(0xFFFAFAFA)
private val IfoodTextPrimary = Color(0xFF1A1A1A)
private val IfoodTextSecondary = Color(0xFF525252)

@Composable
fun Page2(onAgree: () -> Unit) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val screenHeightDp = configuration.screenHeightDp
    val isCompactHeight = screenHeightDp < 640

    val imageHeight = (screenHeightDp * if (isCompactHeight) 0.25f else 0.32f)
        .dp
        .coerceIn(130.dp, 280.dp)

    val titleSize = if (isCompactHeight) 22.sp else 26.sp
    val bodySize = if (isCompactHeight) 15.sp else 17.sp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IfoodSurface)
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(if (isCompactHeight) 14.dp else 24.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(imageHeight)
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(24.dp),
            color = IfoodSoftRed
        ) {
            Image(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(if (isCompactHeight) 20.dp else 32.dp),
                painter = painterResource(id = R.drawable.settings),
                contentDescription = "Permissões do Ifood Cupons"
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 22.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50.dp),
                color = IfoodSoftRed
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    text = "Ifood Cupons",
                    color = IfoodRed,
                    fontFamily = AppFont,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Ativar permissões",
                color = IfoodTextPrimary,
                fontFamily = AppFont,
                fontSize = titleSize,
                fontWeight = FontWeight.Bold,
                lineHeight = (titleSize.value * 1.2f).sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Para liberar seus cupons e continuar no iFood, permita as solicitações necessárias e aceite os termos de uso do aplicativo.",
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
                AppPermission(context).getPerms {
                    AppTools.disableWelcome(context)
                    onAgree()
                }
            }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Aceitar e continuar",
                    color = Color.White,
                    fontFamily = AppFont,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Continuar",
                    tint = Color.White
                )
            }
        }
    }
}

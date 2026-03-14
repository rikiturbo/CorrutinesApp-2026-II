package com.example.corrutinesapp_2026_ii.ui

import android.R.attr.onClick
import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.corrutinesapp_2026_ii.R
import com.example.corrutinesapp_2026_ii.ui.theme.CorrutinesApp2026IITheme
import com.example.corrutinesapp_2026_ii.viewmodel.MainViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun CorrutinesApp(mainVM: MainViewModel,modifier: Modifier){

    var changeColor by remember{
        mutableStateOf(false)
    }

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Button(onClick = {changeColor = !changeColor},
            colors = ButtonDefaults.buttonColors(
                if (changeColor) Color.Black else Color.Blue
            )){
            Text(text = stringResource(R.string.cambio_de_color))
        }

        Spacer(modifier = modifier.height(30.dp))
        Text(text = "Contador 1: ${mainVM.countTime1} [s]",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold)

        Spacer(modifier = modifier.height(10.dp))

        Text(text = "Contador 2: ${mainVM.countTime2} [s]",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold)

        Spacer(modifier = modifier.height(30.dp))

        Button(onClick = {mainVM.iniciarContadores()}){
            Text(text = stringResource(R.string.realizar_consulta))
        }
        Spacer(modifier = modifier.height(30.dp))

        Button(onClick = {mainVM.cancelarContadores()}){
            Text(text = stringResource(R.string.cancelar_consulta))
        }
    }
}

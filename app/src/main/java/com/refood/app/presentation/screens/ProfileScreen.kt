package com.refood.app.ui.screens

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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.R
import com.refood.app.presentation.theme.ReFoodTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileScreen()
            EditProfileScreen()
        }
    }
}


@Composable
fun ProfileScreen(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(
            text = "Perfil",
            fontSize = 30.sp,
            modifier = Modifier
                .padding(top = 50.dp)
                .align(Alignment.CenterHorizontally)
        )

        Image(
            Icons.Default.AccountCircle,
            contentDescription = null,
            modifier = Modifier
                .size(130.dp)
                .align(Alignment.CenterHorizontally)
        )

        Text(
            text = "Usuario 1",
            fontSize = 30.sp,
            modifier = Modifier
                .padding(top = 3.dp)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.padding(bottom = 20.dp))



        Card (
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ){
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ){
                Text(
                    text = "Te has salvado",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.padding(bottom = 16.dp))


                Text(
                    "25 Kg",
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.padding(bottom = 10.dp))


                Text(
                    "de Comida",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            }

        }

        Spacer(modifier = Modifier.padding(bottom = 20.dp))


        Text(
            "Tus donaciones",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Card (
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ){
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ){
                Row (
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = null,
                        modifier = Modifier
                            .size(50.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Row (
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,

                        ){
                        Text("Ensalada")

                        Text("5Kg")

                    }






                }



                Text(
                    "Calle Mayor 123",

                    )
            }

        }

        Spacer(modifier = Modifier.padding(bottom = 20.dp))


        Card (
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ){
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ){
                Row (
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = null,
                        modifier = Modifier
                            .size(50.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Row (
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,

                        ){
                        Text("Ensalada")

                        Text("5Kg")

                    }






                }



                Text(
                    "Calle Mayor 123",

                    )
            }

        }


    }


}

@Composable
fun EditProfileScreen(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Editar Perfil",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(top = 40.dp, bottom = 20.dp)
                .align(Alignment.CenterHorizontally)
        )
        Box(
            contentAlignment = Alignment.BottomEnd,
            modifier = Modifier.padding(bottom = 20.dp)
        ){
            Image(
                Icons.Default.AccountCircle,
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(130.dp)
            )
            IconButton(
                onClick = {},
                modifier = Modifier
                    .size(36.dp)
                    .background(Color.LightGray, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar foto"
                )
            }
        }

        OutlinedTextField(
            value = "Usuario 1",
            onValueChange = {},
            label = { Text("Nombre de usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height( 12.dp))

        OutlinedTextField(
            value = "usuario@mail.com",
            onValueChange = {  },
            label = { Text("Correo electrónico") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height( 12.dp))


        OutlinedTextField(
            value = "+51 900 123 456",
            onValueChange = {  },
            label = { Text("Teléfono") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(12.dp))


        OutlinedTextField(
            value = "****",
            onValueChange = {  },
            label = { Text("Contraseña") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))







        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonColors(
                contentColor = Color.White,
                containerColor = Color(0xFFB21F1F),
                disabledContentColor = Color.Red,
                disabledContainerColor = Color.Black
            )
        ) {
            Text(
                "Guardar Cambios",
                fontSize = 18.sp
            )
        }




    }
}


@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    ReFoodTheme {
        ProfileScreen()
    }
}

@Preview(showBackground = true)
@Composable
private fun PEditProfileScreenPreview() {
    ReFoodTheme {
        EditProfileScreen()
    }
}
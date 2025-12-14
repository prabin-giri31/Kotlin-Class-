package com.example.mobileapp
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.test.espresso.base.Default
import com.example.mobileapp.model.UserModel
import com.example.mobileapp.repository.UserRepoImpl
import com.example.mobileapp.ui.theme.White
import com.example.mobileapp.viewModel.userViewModel
import java.util.Calendar


class RegistrationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegisterBody()

        }
    }
}

@Composable
fun RegisterBody() {

    val userViewModel = remember { userViewModel(UserRepoImpl()) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }
    var terms by remember { mutableStateOf(false) }

    var context = LocalContext.current

    var calendar = Calendar.getInstance()

    var year = calendar.get(Calendar.YEAR)
    var month = calendar.get(Calendar.MONTH)
    var day = calendar.get(Calendar.DAY_OF_MONTH)


    var selectedDate by remember { mutableStateOf("") }


    var datepicker = DatePickerDialog(
        context, { _, y, m, d ->
            selectedDate = "$y/${m + 1}/$d"

        },
        year, month, day
    )

    var expanded by remember { mutableStateOf(false) }
    var selectedOptionText by remember { mutableStateOf("Selected Option") }

    val options = listOf("Option 1", "Option 2", "Option 3")

    var textFieldSize by remember { mutableStateOf(Size.Zero) }  //to capture  testfield and size

    val sharedPreference = context.
    getSharedPreferences("User",
        Context.MODE_PRIVATE)


    val editor = sharedPreference.edit()

    Scaffold { padding ->




            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(White)
            ) {
                Spacer(modifier = Modifier.height(50.dp))
                Text(
                    "Register",
                    style = TextStyle(
                        textAlign = TextAlign.Center,
                        color = Color.Black,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(15.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { data ->
                        email = data
                    },
                    shape = RoundedCornerShape(15.dp),
                    placeholder = {
                        Text("abc@gmail.com")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Gray,
                        unfocusedContainerColor = Color.Gray,
                        focusedIndicatorColor = Color.Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )

                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                    },
                    trailingIcon = {
                        IconButton(onClick = {
                            visibility = !visibility
                        }) {
                            Icon(
                                painter = if (visibility)
                                    painterResource(R.drawable.baseline_visibility_24)
                                else
                                    painterResource(R.drawable.baseline_visibility_off_24),
                                contentDescription = null
                            )
                        }

                    },
                    visualTransformation = if (visibility) VisualTransformation.None else PasswordVisualTransformation(),
                    shape = RoundedCornerShape(15.dp),
                    placeholder = {
                        Text("********")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Gray,
                        unfocusedContainerColor = Color.Gray,
                        focusedIndicatorColor = Color.Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )

                )

                Spacer(modifier = Modifier.height(15.dp))

                OutlinedTextField(
                    value = selectedDate,
                    onValueChange = { data ->
                        selectedDate = data
                    },
                    shape = RoundedCornerShape(15.dp),
                    placeholder = {
                        Text("dd/mm/yyyy")
                    },
                    enabled = false,
                    modifier = Modifier
                        .fillMaxWidth().clickable {
                            datepicker.show()
                        }
                        .padding(horizontal = 15.dp),
                    colors = TextFieldDefaults.colors(
                        disabledContainerColor = Color.Gray,
                        disabledIndicatorColor = Color.Transparent,
                        focusedContainerColor = Color.Blue,
                        unfocusedContainerColor = Color.Red,
                        focusedIndicatorColor = Color.Blue,
                        unfocusedIndicatorColor = Color.Transparent
                    )

                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
//                    OutlinedTextField(
//                        value = selectedOptionText,
//                        onValueChange = {},
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .onGloballyPositioned { coordinates ->
//                                // capture the size of the TextField
//                                textFieldSize = coordinates.size.toSize()
//                            }
//                            .clickable { expanded = true },
//                        placeholder = { Text("Select Option") },
//                        enabled = false, // prevent manual typing
//                        trailingIcon = {
//                            Icon(
//                                imageVector = Icons.Default.ArrowDown,
//                                contentDescription = null
//                            )
//                        }
//                    )

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier
                            .width(with(LocalDensity.current) { textFieldSize.width.toDp() })
                    ) {
                        options.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedOptionText = option
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = terms,
                        onCheckedChange = {
                            terms = it
                        },
                        colors = CheckboxDefaults.colors(
                            checkedColor = Color.Blue,
                            checkmarkColor = White
                        )
                    )
                    Text("I agree to terms & conditions")
                }

                Button(
                    onClick = {
                        if(!terms){
                            Toast.makeText(context,
                                "Please agree to terms and conditioin",
                                Toast.LENGTH_SHORT).show()
                        }else{
                            userViewModel.register(email,password){
                                success,msg,userId->
                                if(success){
                                    val model= UserModel(
                                        userId=userId,
                                        email = email,
                                        firstName = "",
                                        lastName = "",
                                        dob= selectedDate
                                    )
                                    userViewModel.addUserToDatabase(userId,model) { success, msg ->
                                        if (success) {
                                            Toast.makeText(
                                                context,
                                                msg,
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        } else {
                                            Toast.makeText(
                                                context,
                                                msg,
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                    }else{
                                        Toast.makeText(
                                            context,
                                            msg,
                                            Toast.LENGTH_SHORT
                                        ).show()

                                }
                            }



//                            editor.putString("email",email)
//                            editor.putString("password",password)
//                            editor.putString("date",selectedDate)
//                            editor.apply()
//                            Toast.makeText(context,
//                                "Registration success",
//                                Toast.LENGTH_SHORT).show()
//                            val intent = Intent(
//                                context,
//                                LoginActivity::class.java
//                            )
                        }

                    },
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp

                    ),
                    modifier = Modifier
                        .fillMaxWidth().height(60.dp)
                        .padding(horizontal = 15.dp),
                    shape = RoundedCornerShape(10.dp),

                    ) {
                    Text("Register")
                }

                Text(
                    buildAnnotatedString {
                        append("Already a member?")

                        withStyle(SpanStyle(color = Color.Blue)) {
                            append(" Sign  In")
                        }

                    }, modifier = Modifier.padding(
                        horizontal = 15.dp, vertical = 10.dp

                    )
                )



            }


        }
    }




@Preview
    @Composable
    fun RegisterPreview() {
        RegisterBody()
    }

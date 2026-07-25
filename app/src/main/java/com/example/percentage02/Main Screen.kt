package com.example.percentage02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Maximum character allowed in a marks field (e.g. "999999.99")
private const val Max_Marks_Length = 9

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreen() {

    //---------State variables---------


    var obtainedMarks by remember { mutableStateOf("") }
    var totalMarks by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    //--------ImeAction--------(Enter to next )
    val focusManager = LocalFocusManager.current
    val totalMarksFocusRequester = remember { FocusRequester() }


    //--------Logic---------

    fun calculatePercentage() {

        val obtained = obtainedMarks.toDoubleOrNull()
        val total = totalMarks.toDoubleOrNull()


        when {
            obtained == null || total == null -> {
                isError = true
                resultText = "Please enter valid numbers"
            }

            total == 0.0 -> {
                isError = true
                resultText = "Total marks can't be zero"
            }

            obtained > total -> {
                isError = true
                resultText = "your marks can't exceed total marks"
            }

            else -> {
                val percentage = (obtained / total) * 100
                isError = false
                resultText = "%.2f%%".format(percentage)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background( brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF303030),
                    Color(0xFF1f1f1f),
                    Color(0xFF121212)

                )
            ))
    ) {

        Spacer(modifier = Modifier.height(80.dp))

        Text(
            text = "Percentage Calculator",
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold,
            fontSize = 50.sp,
            lineHeight = 60.sp,
            textAlign = TextAlign.Center,
            color = colorResource(id = R.color.darker_indigo),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(80.dp))

        //-------Obtained marks field--------
        OutlinedTextField(
            value = obtainedMarks,
            onValueChange = { input ->
                // Allow only digits + single decimal point, capped at Max_Marks_Length
                if (input.length <= Max_Marks_Length &&
                    input.matches(Regex("^\\d*\\.?\\d*$"))
                ) {
                    obtainedMarks = input

                    resultText = ""

                    isError = false
                }
            },
            placeholder = {
                Text(
                    "Enter your marks",
                    color = colorResource(id = R.color.muted_gray)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(onNext = {
                totalMarksFocusRequester.requestFocus()
            }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(id = R.color.indigo),
                unfocusedBorderColor = colorResource(id = R.color.soft_gray),
                focusedTextColor = colorResource(id = R.color.near_black_slate),
                unfocusedTextColor = colorResource(id = R.color.near_black_slate),
                cursorColor = colorResource(id = R.color.deep_indigo),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        //-------Total marks field------
        OutlinedTextField(
            value = totalMarks,
            onValueChange = { input ->
                if (input.length <= Max_Marks_Length &&
                    input.matches(Regex("^\\d*\\.?\\d*$"))
                ) {
                    totalMarks = input

                    resultText = ""
                    isError = false
                }
            },
            placeholder = {
                Text(
                    "Enter total marks",
                    color = colorResource(id = R.color.muted_gray)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = {
                calculatePercentage()
                focusManager.clearFocus()
            }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(id = R.color.indigo),
                unfocusedBorderColor = colorResource(id = R.color.soft_gray),
                focusedTextColor = colorResource(id = R.color.near_black_slate),
                unfocusedTextColor = colorResource(id = R.color.near_black_slate),
                cursorColor = colorResource(id = R.color.deep_indigo),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(totalMarksFocusRequester)
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(33.dp))

        Text(
            text = "Your Result: $resultText ",
            fontSize = 19.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Left,
            color = if (isError) colorResource(id = R.color.deep_red) else colorResource(id = R.color.deep_green),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { calculatePercentage() },
            enabled = obtainedMarks.isNotBlank() && totalMarks.isNotBlank(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.darker_indigo),
                contentColor = colorResource(id = R.color.a),
                disabledContainerColor = colorResource(id = R.color.deep_indigo).copy(alpha = 0.4f),
                disabledContentColor = colorResource(id = R.color.a).copy(alpha = 0.7f)
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 2.dp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .padding(horizontal = 12.dp)
        ) {
            Text(
                text = "Calculate",
                fontSize = 23.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

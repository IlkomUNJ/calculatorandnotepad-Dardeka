package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.ui.theme.AppTheme
import androidx.compose.ui.text.AnnotatedString
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextEditor(navController: NavController, modifier: Modifier = Modifier) {
    // untuk dropdown
    var isExpanded by remember { mutableStateOf(false) }
    var plainText by remember { mutableStateOf("") }
    var spanStylings by remember { mutableStateOf(listOf<AnnotatedString.Range<SpanStyle>>()) }
    var styledText = remember(plainText, spanStylings){
        AnnotatedString(
            text = plainText,
            spanStyles = spanStylings
        )
    }
    var textFieldVal by remember { mutableStateOf(TextFieldValue(styledText)) }

    // untuk pilihan ukuran
//    val sizeList = listOf("12", "14", "16", "18", "20", "22", "24")
    var selectedSize by remember { mutableStateOf(12) }
    var isItalic by remember { mutableStateOf(false) }
    var isBold by remember { mutableStateOf(false) }
    var currentInputStyle by remember { mutableStateOf(SpanStyle()) }

//    fungsi untuk apply styling
    fun applyStyletoSelection(styles: SpanStyle) {
        val selection = textFieldVal.selection
        val text = textFieldVal.text
        if (selection.collapsed){
            return
        }
        val builder = AnnotatedString.Builder(text)

        val range = AnnotatedString.Range(
            styles, selection.start, selection.end
        )

        spanStylings = spanStylings+range

        val newAnnotated = AnnotatedString(
            text = plainText,
            spanStyles = spanStylings
        )
        textFieldVal = textFieldVal.copy(annotatedString = newAnnotated)
    }

    fun cursorState(curPos: Int, spans: List<AnnotatedString.Range<SpanStyle>>, fallback: SpanStyle): SpanStyle {
        var foundStyle = SpanStyle()
        for (range in spans){
            if (curPos in range.start until range.end){
                foundStyle = foundStyle.merge(range.item)
            }
        }
        return if (foundStyle == SpanStyle()) fallback else foundStyle
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("Not Pad", style = TextStyle(color = Color.White, fontSize = 18.sp))},
                actions = {},
                colors = TopAppBarDefaults.topAppBarColors().copy(
                    containerColor = Color.Blue
                ),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        },
                        colors = IconButtonDefaults.iconButtonColors().copy(
                            contentColor = Color.White
                        )
                    ) {
                        Icon(painter = painterResource(R.drawable.arrow_back), contentDescription = "go back")
                    }
                }
                )
        }
    ){innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
        ) {
            Column(Modifier.background(Color.Blue)) {
                Row(
                    Modifier.height(75.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Row(Modifier) {
                        // Button create
                        IconButton(
                            onClick = {
                                textFieldVal = TextFieldValue(AnnotatedString(
                                    "",
                                    spanStylings
                                ))
                            },
                            colors = IconButtonDefaults.iconButtonColors().copy(
                                contentColor = Color.Black,
                                containerColor = Color.White
                            )
                        ) {
                            Icon(painter = painterResource(R.drawable.new_page), contentDescription = "Create new")
                        }

                        // Button save
                        IconButton(
                            onClick = {},
                            colors = IconButtonDefaults.iconButtonColors().copy(
                                contentColor = Color.Black,
                                containerColor = Color.White
                            )
                        ) {
                            Icon(painter = painterResource(R.drawable.save), contentDescription = "Save")
                        }
                    }
                    Spacer(Modifier.padding(5.dp))
                    Text("Size : ", fontWeight = FontWeight.Bold, color = Color.White)
                    Row(
                        Modifier
                            .height(50.dp)
                            .width(100.dp)
                            .background(Color.White)
                            .clip(shape = RoundedCornerShape(25.dp)),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            Modifier
                                .width(110.dp).clip(shape = RoundedCornerShape(25.dp)),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Spacer(Modifier.padding(start = 10.dp))
                            IconButton(onClick = { selectedSize-- },
                                modifier = Modifier.width(20.dp)) {
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowDown,
                                    contentDescription = "Decrease",
                                    tint = Color.Black
                                )
                            }
                            Spacer(Modifier.padding(horizontal = 5.dp))
                            Text(selectedSize.toString(), color = Color.Black)
                            IconButton(onClick = { selectedSize++ }) {
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowUp,
                                    contentDescription = "Increase",
                                    tint = Color.Black
                                )
                            }
                        }
                    }
                    Spacer(Modifier.padding(3.dp))

                    // Italic button
                    Button(
                        onClick = {
                            isItalic = !isItalic
                            val italicStyling = if (isItalic)
                                SpanStyle(fontStyle = FontStyle.Italic)
                            else
                                SpanStyle(fontStyle = FontStyle.Normal)

                            applyStyletoSelection(italicStyling)
                            currentInputStyle = currentInputStyle.merge(italicStyling)

//                            val selected = textFieldVal.selection
//                            if (!selected.collapsed){
//                                applyStyletoSelection(italicStyling)
//                            }


                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if(isItalic) Color.LightGray else Color.White,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            "I",
                            style = TextStyle.Default.copy(
                                fontStyle = FontStyle.Italic,
                                fontFamily = FontFamily.Serif
                            )
                        )
                    }

                    Spacer(Modifier.padding(3.dp))

                    // Bold button
                    Button(
                        onClick = {
                            isBold = !isBold
                            val boldStyling = if (isBold)
                                SpanStyle(fontWeight = FontWeight.Bold)
                            else
                                SpanStyle(fontWeight = FontWeight.Normal)

                            applyStyletoSelection( boldStyling)
                            currentInputStyle = currentInputStyle.merge(boldStyling)
//
//                            val selected = textFieldVal.selection
//
//                            if (!selected.collapsed){
//                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if(isBold) Color.LightGray else Color.White,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            "B",
                            style = TextStyle.Default.copy(
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Serif
                            )
                        )
                    }


                }
                BasicTextField(
                    value = textFieldVal,
                    onValueChange = { newMsg ->
                        val isTyping = newMsg.text.length != textFieldVal.text.length
                        if(!isBold && !isItalic){
                            plainText = newMsg.text
                            textFieldVal = newMsg.copy(
                                annotatedString = AnnotatedString(
                                    text = plainText,
                                    spanStyles = spanStylings
                                )
                            )
                        }
                        val currValue = textFieldVal
                        val newMsgLength = newMsg.text.length

                        val newAnnot = buildAnnotatedString {
                            append(newMsg.text)

                            textFieldVal.annotatedString.spanStyles.forEach { spanStyle ->
                                val start = spanStyle.start.coerceAtMost(newMsgLength)
                                val end = spanStyle.end.coerceAtMost(newMsgLength)
                                if(start < end){
                                    addStyle(spanStyle.item, start, end)
                                }
                            }

                            if(newMsgLength > currValue.text.length){
                                addStyle(
                                    currentInputStyle,
                                    currValue.text.length,
                                    newMsgLength
                                )
                            }
                        }

                        if (!isTyping){
                            val currStyle = cursorState(newMsg.selection.start, spanStylings, currentInputStyle)
                            isBold = currStyle.fontWeight == FontWeight.Bold
                            isItalic = currStyle.fontStyle == FontStyle.Italic
                        }

                        textFieldVal = newMsg.copy(annotatedString = newAnnot)

                    },
                    Modifier
                        .fillMaxWidth()
                        .height(600.dp)
                        .padding(horizontal = 0.dp)
                        .background(Color.White).padding(16.dp),
                    textStyle = TextStyle.Default.copy(
                        fontSize = selectedSize.toInt().sp
                    )
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun TextEditorPreview() {
    AppTheme {
        TextEditor(rememberNavController())
    }
}

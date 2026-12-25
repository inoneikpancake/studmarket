package ru.studmarket.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import ru.studmarket.app.ui.components.BrutalButton
import ru.studmarket.app.ui.components.Logo
import ru.studmarket.app.ui.theme.Danger
import ru.studmarket.app.ui.theme.Indigo
import ru.studmarket.app.ui.theme.IndigoSoft
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.TextSecondary

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().background(Surface).imePadding().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Spacer(Modifier.height(16.dp))
        Logo(large = true)
        Text("С возвращением!", style = MaterialTheme.typography.headlineSmall)
        Text("Входи через Moodle СибГИУ — те же логин и пароль, что для учёбы.", style = MaterialTheme.typography.bodyLarge, color = TextSecondary)

        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(IndigoSoft)
                .border(1.5.dp, Ink, RoundedCornerShape(18.dp)).padding(14.dp)
        ) {
            Text("СДО СибГИУ · Moodle", style = MaterialTheme.typography.titleMedium)
            Text("do.sibsiu.ru/day", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }

        OutlinedTextField(
            value = login,
            onValueChange = { login = it; error = null },
            label = { Text("Логин Moodle") },
            leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors(),
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it; error = null },
            label = { Text("Пароль Moodle") },
            leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
            trailingIcon = {
                TextButton(onClick = { showPassword = !showPassword }) { Text(if (showPassword) "Скрыть" else "Показать") }
            },
            singleLine = true,
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = error != null,
            supportingText = { error?.let { Text(it, color = Danger) } },
            shape = RoundedCornerShape(14.dp),
            colors = fieldColors(),
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(8.dp))
        BrutalButton(
            text = "Войти через Moodle",
            onClick = {
                if (login.trim().length < 3 || password.length < 3) error = "Введи логин и пароль — не короче 3 символов"
                else onLogin()
            },
        )
        Row { Text("Демо-версия: подойдёт любой логин и пароль", style = MaterialTheme.typography.bodyMedium, color = TextSecondary) }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Indigo,
    unfocusedBorderColor = Ink,
    focusedLabelColor = Indigo,
)

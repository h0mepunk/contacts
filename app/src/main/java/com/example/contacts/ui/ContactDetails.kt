package com.example.contacts.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contacts.R
import com.example.contacts.data.Contact
import com.example.contacts.ui.theme.ContactsTheme

@Composable
fun ContactImage(
    initials: String = "JD",
    imageRes: Int? = null
) {
    if (imageRes == null) {
        ContactInitialsCircle(initials = initials)
    } else {
        Image(
            contentScale = ContentScale.FillBounds,
            alignment = Alignment.Center,
            painter = painterResource(imageRes),
            contentDescription = null
        )
    }
}

@Composable
fun ContactDetails(contact: Contact) {
    ContactsTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ContactImage(
                        initials = "${contact.name.take(1)}${contact.familyName.take(1)}",
                        imageRes = contact.imageRes
                    )
                    ContactName(
                        contact.name,
                        contact.surname,
                        contact.familyName,
                        contact.isFavorite
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                    ) {
                        ContactInfoAttribute(
                            label = R.string.phone,
                            value = contact.phone
                        )
                        ContactInfoAttribute(
                            label = R.string.address,
                            value = contact.address
                        )
                        if (!contact.email.isNullOrEmpty()) {
                            ContactInfoAttribute(
                                label = R.string.email,
                                value = contact.email
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ContactName(
    name: String,
    surname: String? = null,
    familyName: String,
    isFavorite: Boolean
) {
    Column(
        modifier = Modifier.padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight(500)
            ),
            text = "$name ${surname ?: ""}")
        Row {
            Text(
                style = TextStyle(
                    fontSize = 21.sp,
                    fontWeight = FontWeight(300)
                ),
                text = familyName)
            if (isFavorite) {
                Image(
                    painter = painterResource(android.R.drawable.star_big_on),
                    contentDescription = null
                )
            }
        }
    }
}

@Composable
fun ContactInfoAttribute(label: Int, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End
    ) {
        Column(
            modifier = Modifier.weight(0.4f)
        ) {
            Text(
                modifier = Modifier.align(Alignment.End),
                style = TextStyle(
                    fontSize = 11.sp,
                    fontStyle = FontStyle.Italic
                ),
                text = "${stringResource(label)}: "
            )
        }
        Column(
            modifier = Modifier.weight(0.6f)
        ) {
            Text(
                modifier = Modifier.align(Alignment.Start),
                style = TextStyle(
                    fontSize = 11.sp,
                ),
                text = value,
                maxLines = 2,
                softWrap = true)
        }
    }
}

@Composable
fun ContactInitialsCircle(initials: String) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .background(Color(0xFFADA6AD), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            style = TextStyle(
                color = Color.Black,
                fontSize = 30.sp
            ),
            text = initials
        )
    }
}

@Preview
@Composable
fun ContactNoPhotoStarredPreviewEmail(
    contact: Contact = Contact(
        name = "John",
        surname = "Doe",
        familyName = "Smith",
        phone = "+1234567890",
        address = "123 Main St, Anytown, USA",
        email = "test.email@gmail.com",
        isFavorite = true,
        imageRes = null
    )
) {
    ContactsTheme {
        ContactDetails(contact)
    }
}

@Preview
@Composable
fun ContactPhotoNotStarredPreviewNoEmail(
    contact: Contact = Contact(
        name = "John",
        surname = "Doe",
        familyName = "Smith",
        phone = "+1234567890",
        address = "123 Main St, Anytown, USA",
        email = "",
        imageRes = R.drawable.ic_launcher_foreground,
        isFavorite = false
    )
) {
    ContactsTheme {
        ContactDetails(contact)
    }
}

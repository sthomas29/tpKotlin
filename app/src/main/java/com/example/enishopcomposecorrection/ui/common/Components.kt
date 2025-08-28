package com.example.enishopcomposecorrection.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

/**
 * On se réfère ici à la librairie Matérial3, cf la doc sur leur site :
https://developer.android.com/reference/kotlin/androidx/compose/ui/package-summary

 */

// Composants d'affichage globaux à l'application

// Composant Title
@Composable
fun TitleApp(modifier: Modifier = Modifier) {

    // Définition des paramètres d'affichage
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ajout d'une icone
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Shop",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "ENI-SHOP",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 40.sp
            )
        }
    }
}

// Annotation concernant l'utilisation d'une classe expérimentale (TopAppBar)
@OptIn(ExperimentalMaterial3Api::class)
// Création du composant
@Composable
fun TopBar(navController: NavHostController) {
    TopAppBar(
        //Ajout du bouton navigation dans la TopBar
        navigationIcon = {
            // Identifie dans le navController si l'affichage provient d'une autre page
            if (navController.previousBackStackEntry != null) {
                // Détermine le bouton et son action de retour à la précédent page
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Retour")
                }
            }
        },
        title = { TitleApp() },
    )
}

// Création d'un composant générique définissant un espace spécifique pour les formulaires
// Sera utilisé pour le menu déroulant "Catégorie" et pour tous les champs du formulaire
@Composable
fun FormRowSurface(
    // Injection du Modifier pour définir le format de la forme.
    modifier: Modifier = Modifier,

    //Définition d'un  composant injectable de type @Composable
    //Permet l'injection de n'importe quel type de composant à l'utilisation de cette méthode générique
    formRow: @Composable () -> Unit
) {
    // Définition d'une surface de taille et format fixe. C'est l'encadré e
    Surface(
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
        modifier = modifier.padding(4.dp)
    ) {
        // C'est ici qu'on place le composant qui aura été 'injecté' dans la fonction.
        formRow()
    }
}


// Composant standard de type TextField (input HTML) permettant l'affichage selon l'espace défini
// dans le FormRowSurface
@Composable
fun FormTextRow(
    modifier: Modifier = Modifier,
    label: String,
    value: String = "",
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onValueChange: (String) -> Unit
) {
    FormRowSurface {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = label, Modifier.padding(top = 4.dp, bottom = 4.dp), fontSize = 24.sp
            )
            TextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .fillMaxWidth(),
                keyboardOptions = keyboardOptions
            )
        }
    }
}

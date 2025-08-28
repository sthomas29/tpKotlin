package com.example.enishopcomposecorrection.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.enishopcomposecorrection.EniShopHome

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
                //color = MaterialTheme.colorScheme.tertiary,
                //color = colorScheme.onPrimary,
                fontSize = 40.sp,
            )
        }
    }
}

// Annotation concernant l'utilisation d'une classe expérimentale (TopAppBar)
@OptIn(ExperimentalMaterial3Api::class)
// Création du composant
@Composable
fun TopBar(
    navController: NavHostController,
    // Ajout des éléments permettant de gérer le Dark Thème

    // Variable contenant le statut du Dark thème
    isDarkThemeActivated: Boolean,

    // Lambda exécuté au changement d'état du toggle button
    onDarkThemeToggle: (Boolean) -> Unit,

    colorScheme: ColorScheme,
) {
    /* Variable d'état persistante
    * rememberSaveable -> permet la persistance
    * mutableStateOf ->crée l'objet qui fera évoluer le composant à chaque changement d'état
    *
    * Pour rappel, 'by' délegue à Kotlin, la gestion des accesseurs (Get & Set), plus besoin de les
    * coder.
    * */
    var expanded by rememberSaveable { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    // Récupération de la route actuelle pour tester et afficher (ou pas) la flèche retour dans
    // la topbar
    val currentRoute = navBackStackEntry?.destination?.route

    // vérifie que la route n'est pas nulle et que l'écran est différent de Home
    // Alors affiche la flèche, sinon, ne l'affiche pas.
    val canNavigateBack = currentRoute != null && currentRoute != EniShopHome.route
    TopAppBar(

        //Ajout du bouton navigation dans la TopBar
        navigationIcon = {

            // Identifie dans le navController si l'affichage provient d'une autre page
            //if (navController.previousBackStackEntry != null) {
            if (canNavigateBack) {

                // Détermine le bouton et son action de retour à la précédent page
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Retour"
                    )
                }
            }
        },
        title = { TitleApp() },

        // Ajout du composant action définissant la zone droite du TopAppBar
        actions = {
            // Ajout icone hamburger
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu",

                // Quand on clique dessus, il change d'état (ouvert / fermé)
                modifier = Modifier.clickable {
                    expanded = !expanded
                }
            )

            // Le menu déroulant qui s'affiche selon la valeur de 'expandered
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {

                // Les items du menu déroulant

                // Ici, il s'agit du bouton toggle représenté par l'objet Switch()
                DropdownMenuItem(
                    onClick = {},
                    text = {
                        Text("Dark Theme")
                    },
                    trailingIcon = {
                        Switch(
                            checked = isDarkThemeActivated,
                            onCheckedChange = { isChecked ->
                                //checked = it
                                expanded = false
                                onDarkThemeToggle(isChecked)
                            }
                        )
                    },
                )

            }
        },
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

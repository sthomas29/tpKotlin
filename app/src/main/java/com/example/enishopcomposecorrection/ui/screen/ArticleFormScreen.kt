import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.enishopcomposecorrection.ui.common.FormRowSurface
import com.example.enishopcomposecorrection.ui.common.FormTextRow
import com.example.enishopcomposecorrection.ui.common.TopBar


//Création d'un composant de type Liste Déroulante pour les catégories
@Composable
fun DropdownCategories() {

    // Définition de la liste de valeurs du menu déroulant
    val categories = listOf("electronics", "jewelery", "men's clothing", "women's clothing")

    //Récupération des états et de tous les changement d'état du menu
    var expanded by rememberSaveable { mutableStateOf(false) }
    var selectedText by rememberSaveable { mutableStateOf("Choisir une catégorie") }

    // Utilisation du FormRowSurface contenant un élément Column()
    FormRowSurface {
        Column(modifier = Modifier.padding(8.dp)) {
            // Column contient 2 éléments 'texte' : 1 Label avec Text() & un TextField()
            Text(text = "Catégorie", Modifier.padding(top = 4.dp, bottom = 4.dp), fontSize = 24.sp)
            TextField(
                value = selectedText,
                onValueChange = {},
                enabled = false,
                //Ici, on insère l'icone ArrowDropDown qui recevra le clic du menu déroulant
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null,
                        modifier = Modifier.clickable { expanded = !expanded }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expanded = !expanded
                    }
            )
            /* Création du menu déroulant en s'appuyant sur la liste de catégories
            définies plus haut. */
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                // Chaque élément de la liste devient un DropDownMenuItem(), enfant de DropDownMEnu
                categories.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item.replaceFirstChar { it.uppercase() }) },
                        onClick = {
                            selectedText = item
                            expanded = false
                        })
                }
            }
        }
    }
}

/* Création du composants formulaire complet intégrant les 3 champs 'texte' créés à partir
de la classe générique FormTextRow() */

@Composable
fun ArticleForm(
    modifier: Modifier = Modifier
) {

    /* On stocke à nouveau les états de chaque champs pour ne pas les perdre en cas de changement
    de format d'affichage. On y définit également les valeurs par défaut */
    var name by rememberSaveable {
        mutableStateOf("")
    }
    var description by rememberSaveable {
        mutableStateOf("")
    }
    var price by rememberSaveable {
        mutableStateOf("")
    }

    // Le composant principal est une colonne contenant tous les champs input et leurs labels.
    Column {
        FormTextRow(
            label = "Titre",
            value = name,
            /* Fonction lamba a un seul paramètre représenté par it dans sa forme la plus simple
            et serait l'équivalent de :
            onValueChange = { newValue: String ->
                name = newValue
                }
            */
            onValueChange = {
                name = it
            }
        )
        FormTextRow(
            label = "Description",
            value = description,
            onValueChange = {
                description = it
            }
        )
        FormTextRow(
            label = "Prix",
            value = price,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            onValueChange = {
                price = it
            }
        )
        DropdownCategories()
    }
}

/* Composant final permettant la création complete du formulaire avec l'ajout
du bouton de validation */
@Composable
fun ArticleFormScreen(
    navController: NavHostController,

    // Paramètres de gestion du toggle DarkThème dans le menu
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier,

) {
    val contextForToast = LocalContext.current.applicationContext
    Scaffold(
        // Injection du navController dans la TopBar pour intéragir avec la navigation depuis ce composant
        topBar = { TopBar(
            navController,
            isDarkThemeActivated = isDarkThemeActivated,
            onDarkThemeToggle = onDarkThemeToggle
        ) },
        ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(it)
        ) {
            ArticleForm()
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    Toast.makeText(
                        contextForToast,
                        "L'article a été ajouté",
                        Toast.LENGTH_LONG
                    ).show()
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text(text = "Enregistrer")
            }
        }
    }
}


/* Fonction de débug, @preview permet l'affichage du composant directement dans Android Studio sans
être déployé sur le mobile ou l'émulateur.*/
@Preview
@Composable
fun ArticleFormScreenPreview() {
    ArticleForm()
}
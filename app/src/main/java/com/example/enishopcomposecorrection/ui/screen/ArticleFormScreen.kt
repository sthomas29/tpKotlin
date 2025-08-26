import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.enishopcomposecorrection.ui.common.FormRowSurface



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
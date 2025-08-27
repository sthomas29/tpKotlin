package com.example.enishopcomposecorrection

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.navArgument

/* Création d'une interface pour définir le format d'une route avec :
    - une icone pour représenter l'écran vers lequel on souhaite naviguer
    - le nom d'une route qui nous sera utile pour naviguer
 */
interface EniShopDestination {
    val icon: ImageVector
    val route: String
}

/*  Création des différentes routes
    On définit poour chaque route la surcharge des attributs de l'interface
*/

// route Home (écran d'accueil)
object EniShopHome : EniShopDestination {
    override val icon = Icons.Default.Home
    override val route = "home"
}

// route AddArticle
object EniShopAdd : EniShopDestination {
    override val icon = Icons.Default.Add
    override val route = "article_add"
}

// route AfficheDetailArticle
object EniShopDetail : EniShopDestination {
    override val icon = Icons.Default.Dashboard
    override val route = "article_detail"

    // Définit un argument qui sera utilisé dans la construction de la route
    val articleDetailArg = "article_id"

    // Définit la liste des arguments attendus en utilisant une liste - listof() - de navArgument()
    val arguments = listOf(
        navArgument(articleDetailArg) { type = NavType.LongType }
    )

    // On définit enfin l'url qui sera utilisée pour accéder à l'écran détail
    val routeWithArgs = "${route}/{${articleDetailArg}}"
}
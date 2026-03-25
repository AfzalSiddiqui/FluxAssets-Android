package com.fluxds.assets.images

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * 24 icon constants mapped to Material Icons, organized by category.
 */
object FluxImages {

    object Navigation {
        val home: ImageVector = Icons.Filled.Home
        val profile: ImageVector = Icons.Filled.Person
        val settings: ImageVector = Icons.Filled.Settings
        val notifications: ImageVector = Icons.Filled.Notifications
        val search: ImageVector = Icons.Filled.Search
        val back: ImageVector = Icons.AutoMirrored.Filled.ArrowBack
        val forward: ImageVector = Icons.AutoMirrored.Filled.ArrowForward
    }

    object Editing {
        val close: ImageVector = Icons.Filled.Close
        val check: ImageVector = Icons.Filled.Check
        val plus: ImageVector = Icons.Filled.Add
        val minus: ImageVector = Icons.Filled.Remove
        val trash: ImageVector = Icons.Filled.Delete
        val edit: ImageVector = Icons.Filled.Edit
        val share: ImageVector = Icons.Filled.Share
    }

    object Media {
        val heart: ImageVector = Icons.Filled.Favorite
        val star: ImageVector = Icons.Filled.Star
    }

    object Status {
        val warning: ImageVector = Icons.Filled.Warning
        val error: ImageVector = Icons.Filled.Cancel
        val success: ImageVector = Icons.Filled.CheckCircle
        val info: ImageVector = Icons.Filled.Info
    }

    object Financial {
        val creditCard: ImageVector = Icons.Filled.CreditCard
    }

    object Security {
        val lock: ImageVector = Icons.Filled.Lock
        val eye: ImageVector = Icons.Filled.Visibility
        val eyeSlash: ImageVector = Icons.Filled.VisibilityOff
    }
}

package com.codereader.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.codereader.app.model.AppColorPalette
import com.codereader.app.model.ReaderTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** @author long */
class ReaderNavigationDockInstrumentedTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun dockKeepsPrimaryDestinationsReachableAndReportsSelection() {
        val selected = mutableStateOf(ReaderNavigationDestination.HOME)
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.OCEAN),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                ReaderNavigationDock(selected.value) { selected.value = it }
            }
        }

        composeRule.onNodeWithTag("navigation-dock").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-home").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-recent").assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("navigation-settings").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-recent").assertIsSelected()
        composeRule.onNodeWithTag("navigation-home").assertIsNotSelected()
        composeRule.runOnIdle {
            assertEquals(ReaderNavigationDestination.RECENT, selected.value)
        }
    }
}

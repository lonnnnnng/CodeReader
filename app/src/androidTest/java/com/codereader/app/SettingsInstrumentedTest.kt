package com.codereader.app

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.lifecycle.Lifecycle
import com.codereader.app.ui.ReaderDimens
import com.codereader.app.ui.EditorIndentStyle
import com.codereader.app.ui.ReaderSettings
import com.codereader.app.ui.ReaderViewModel
import com.codereader.app.model.AppColorPalette
import com.codereader.app.model.ReaderTheme
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue

/** @author long */
class SettingsInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun editorInputPreferencesUseDedicatedPageAndPersist() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-category-editor").performClick()
        composeRule.onNodeWithTag("settings-page-editor").assertIsDisplayed()

        selectDropdown("tab-width-selector", "tab-width-2")
        selectDropdown("indent-style-selector", "indent-style-tabs")
        setToggle("auto-indent-setting", enabled = false)
        setToggle("auto-close-pairs-setting", enabled = false)
        setToggle("paste-indent-setting", enabled = false)

        lateinit var restored: ReaderSettings
        composeRule.activityRule.scenario.onActivity { activity ->
            restored = ReaderViewModel(activity.application).state.value.settings
        }
        assertEquals(2, restored.tabWidth)
        assertEquals(EditorIndentStyle.TABS, restored.indentStyle)
        assertTrue(!restored.autoIndent)
        assertTrue(!restored.autoClosePairs)
        assertTrue(!restored.optimizePasteIndentation)

        // 恢复产品默认值，避免持久化编辑偏好改变后续 Sora 行为测试。 @author long
        selectDropdown("tab-width-selector", "tab-width-4")
        selectDropdown("indent-style-selector", "indent-style-spaces")
        setToggle("auto-indent-setting", enabled = true)
        setToggle("auto-close-pairs-setting", enabled = true)
        setToggle("paste-indent-setting", enabled = true)
    }

    @Test
    fun displayPreferencesCanPersistAfterActivityRecreation() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-page-root").assertIsDisplayed()

        composeRule.onNodeWithTag("settings-category-reading").performClick()
        selectDropdown("background-selector", "background-eye_care")

        composeRule.onNodeWithContentDescription("返回").performClick()
        composeRule.onNodeWithTag("settings-category-appearance").performClick()
        selectDropdown("palette-selector", "palette-amber")
        selectDropdown("theme-selector", "theme-darcula")

        // 重新创建偏好读取者才能发现持久化失败，保留的 Activity ViewModel 不能代替磁盘恢复。 @author long
        composeRule.activityRule.scenario.onActivity { activity ->
            val restored = ReaderViewModel(activity.application).state.value
            assertEquals(AppColorPalette.AMBER, restored.settings.appPalette)
            assertEquals(ReaderTheme.DARCULA, restored.theme)
        }

        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()
        // 配置变更会保留 ViewModel，重建后仍留在当前二级页，避免用户调整到一半丢失上下文。
        composeRule.onNodeWithTag("settings-page-appearance").assertIsDisplayed()

        assertDropdownValue("palette-selector", "琥珀金")
        assertDropdownValue("theme-selector", "Darcula 暗色")

        // 结束时恢复默认显示偏好，避免持久化状态改变其他 UI 验收的视觉基线。
        composeRule.onNodeWithContentDescription("返回").performClick()
        composeRule.onNodeWithTag("settings-category-reading").performClick()
        assertDropdownValue("background-selector", "护眼绿")
        selectDropdown("background-selector", "background-follow_theme")

        composeRule.onNodeWithContentDescription("返回").performClick()
        composeRule.onNodeWithTag("settings-category-appearance").performClick()
        selectDropdown("palette-selector", "palette-ocean")
        selectDropdown("theme-selector", "theme-high_contrast_light")
    }

    @Test
    fun previewRemainsFixedAndReflectsFontSizeChanges() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-category-reading").performClick()
        val previewBeforeScroll = composeRule.onNodeWithTag("settings-preview").fetchSemanticsNode().boundsInRoot

        // 滚到列表深处仍应只移动设置项，预览的位置和尺寸必须保持不变，方便边调边看。
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag("word-wrap-setting"))
        composeRule.waitForIdle()
        val previewAfterScroll = composeRule.onNodeWithTag("settings-preview").fetchSemanticsNode().boundsInRoot
        assertEquals(previewBeforeScroll, previewAfterScroll)

        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag("font-size-slider"))
        // 测试可能运行在保留用户偏好的安装包上，先归一到 14sp，避免旧值恰好为 19sp 导致误判。
        composeRule.onNodeWithTag("font-size-slider")
            .performSemanticsAction(SemanticsActions.SetProgress) { setProgress -> setProgress(14f) }
        composeRule.waitForIdle()
        val sampleBefore = composeRule.onNodeWithText("@Serializable data class User(").fetchSemanticsNode().boundsInRoot.width
        composeRule.onNodeWithTag("font-size-slider")
            .performSemanticsAction(SemanticsActions.SetProgress) { setProgress -> setProgress(19f) }
        composeRule.waitForIdle()
        val sampleAfter = composeRule.onNodeWithText("@Serializable data class User(").fetchSemanticsNode().boundsInRoot.width
        assertTrue("实时预览应立即反映新的正文字号", sampleAfter > sampleBefore)

        // 恢复默认字号，避免持久化配置改变其他 UI 测试的视觉基线。
        composeRule.onNodeWithTag("font-size-slider")
            .performSemanticsAction(SemanticsActions.SetProgress) { setProgress -> setProgress(14f) }
    }

    @Test
    fun wordWrapSettingExposesAndUpdatesSwitchState() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-category-reading").performClick()
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag("word-wrap-setting"))

        val setting = composeRule.onNodeWithTag("word-wrap-setting")
        val before = setting.fetchSemanticsNode().config[SemanticsProperties.ToggleableState]
        setting.performClick()
        composeRule.waitForIdle()
        val after = setting.fetchSemanticsNode().config[SemanticsProperties.ToggleableState]
        assertNotEquals("自动换行设置必须向无障碍服务暴露并更新开关状态", before, after)

        // 恢复测试前状态，避免持久化配置影响后续源码阅读用例。
        setting.performClick()
    }

    @Test
    fun onlineUpdateCanCheckPublishedGitHubRelease() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-category-update").performClick()
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag("update-setting"))
        composeRule.onNodeWithTag("update-status").assertIsDisplayed()
        composeRule.onNodeWithTag("check-update-button").performClick()

        composeRule.waitUntil(timeoutMillis = 30_000) {
            composeRule.onAllNodesWithText("当前已是最新版本", substring = true).fetchSemanticsNodes().isNotEmpty() ||
                composeRule.onAllNodesWithText("发现新版本", substring = true).fetchSemanticsNodes().isNotEmpty()
        }
        assertTrue(
            "在线检查应返回最新版或可用更新",
            composeRule.onAllNodesWithText("当前已是最新版本", substring = true).fetchSemanticsNodes().isNotEmpty() ||
                composeRule.onAllNodesWithText("发现新版本", substring = true).fetchSemanticsNodes().isNotEmpty(),
        )
    }

    @Test
    fun settingsCategoriesUseTwoLevelBackNavigation() {
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-page-root").assertIsDisplayed()
        composeRule.onNodeWithTag("settings-category-reading").assertIsDisplayed()
        composeRule.onNodeWithTag("settings-category-appearance").assertIsDisplayed()
        composeRule.onNodeWithTag("settings-category-update").assertIsDisplayed()

        composeRule.onNodeWithTag("settings-category-reading").performClick()
        composeRule.onNodeWithTag("settings-page-reading").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("返回").performClick()
        composeRule.onNodeWithTag("settings-page-root").assertIsDisplayed()

        composeRule.onNodeWithTag("settings-category-appearance").performClick()
        composeRule.onNodeWithTag("settings-page-appearance").assertIsDisplayed()
        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings-page-root").assertIsDisplayed()

        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("开始阅读").assertIsDisplayed()
    }

    @Test
    fun dockRoutesBetweenPrimaryPagesAndReturnsFromSettingsDetails() {
        composeRule.onNodeWithTag("navigation-home").assertIsSelected()
        composeRule.onNodeWithTag("navigation-recent").performClick()
        composeRule.onNodeWithTag("recent-projects-page").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-recent").assertIsSelected()
        composeRule.onNodeWithTag("navigation-settings").performClick()
        composeRule.onNodeWithTag("settings-page-root").assertIsDisplayed()
        composeRule.onNodeWithTag("settings-category-reading").performClick()
        composeRule.onNodeWithTag("settings-page-reading").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-home").performClick()
        composeRule.onNodeWithText("开始阅读").assertIsDisplayed()
        composeRule.onNodeWithTag("navigation-home").assertIsSelected()
    }

    @Test
    fun recentProjectsMenuUsesStablePageNavigation() {
        // 首页在较大系统字号下会将“最近打开”推出首屏，先滚动到入口才能验证真实的跨设备导航。
        composeRule.onNodeWithTag("recent-projects-menu").performScrollTo().assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("recent-projects-page").assertIsDisplayed()
        // 页面切换动画会短暂保留首页同名入口，限定标题标识可避免误命中正在退出的节点。
        composeRule.onNode(hasTestTag("product-header-title") and hasText("最近打开")).assertIsDisplayed()

        // 模拟器可能保留手工验收记录；通过产品自己的移除入口归一为空状态，再验证空页和持久化导航。
        while (composeRule.onAllNodesWithContentDescription("移除最近项目").fetchSemanticsNodes().isNotEmpty()) {
            composeRule.onAllNodesWithContentDescription("移除最近项目")[0].performClick()
            composeRule.waitForIdle()
        }
        composeRule.onNodeWithTag("recent-projects-empty").assertIsDisplayed()
        composeRule.onNodeWithText("还没有最近项目").assertIsDisplayed()
        composeRule.onNodeWithText("打开项目").assertIsDisplayed()
        composeRule.onNodeWithText("导入 ZIP").assertIsDisplayed()

        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("开始阅读").assertIsDisplayed()
        composeRule.onNodeWithTag("recent-projects-menu").performScrollTo().assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("recent-projects-empty").assertIsDisplayed()

        composeRule.onNodeWithContentDescription("返回").performClick()
        composeRule.onNodeWithText("开始阅读").assertIsDisplayed()
        composeRule.onNodeWithTag("recent-projects-menu").assertIsDisplayed()
    }

    @Test
    fun exitApplicationRequiresConfirmation() {
        assertCompactHeader("product-header")
        composeRule.onNodeWithText("CodeReader").assertIsDisplayed()
        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
        composeRule.onNodeWithTag("exit-confirmation-dialog").assertIsDisplayed()
        composeRule.onNodeWithText("退出 CodeReader？").assertIsDisplayed()
        composeRule.onNodeWithText("未保存修改会作为草稿保留", substring = true).assertIsDisplayed()

        composeRule.onNodeWithTag("exit-cancel-button").performClick()
        composeRule.onNodeWithText("开始阅读").assertIsDisplayed()

        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
        composeRule.onNodeWithTag("exit-confirmation-dialog").assertIsDisplayed()
        composeRule.onNodeWithTag("exit-confirm-button").performClick()

        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.activityRule.scenario.state == Lifecycle.State.DESTROYED
        }
        assertEquals(Lifecycle.State.DESTROYED, composeRule.activityRule.scenario.state)
    }

    private fun assertCompactHeader(tag: String) {
        val actualHeight = composeRule.onNodeWithTag(tag).fetchSemanticsNode().boundsInRoot.height
        val expectedHeight = composeRule.activity.resources.displayMetrics.density * ReaderDimens.topBarHeight.value
        assertTrue("顶部标题栏至少保留标准高度，大字号可以自然增高", actualHeight >= expectedHeight - 1.5f)
    }

    private fun selectDropdown(selectorTag: String, optionTag: String) {
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag(selectorTag))
        composeRule.onNodeWithTag(selectorTag).performClick()
        composeRule.onNodeWithTag(optionTag).performClick()
    }

    private fun assertDropdownValue(selectorTag: String, value: String) {
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag(selectorTag))
        composeRule.onNodeWithTag(selectorTag).assertTextContains(value)
    }

    private fun setToggle(tag: String, enabled: Boolean) {
        composeRule.onNodeWithTag("settings-list").performScrollToNode(hasTestTag(tag))
        val node = composeRule.onNodeWithTag(tag)
        val current = node.fetchSemanticsNode().config[SemanticsProperties.ToggleableState]
        val expected = if (enabled) ToggleableState.On else ToggleableState.Off
        if (current != expected) node.performClick()
        composeRule.waitForIdle()
        assertEquals(expected, node.fetchSemanticsNode().config[SemanticsProperties.ToggleableState])
    }
}

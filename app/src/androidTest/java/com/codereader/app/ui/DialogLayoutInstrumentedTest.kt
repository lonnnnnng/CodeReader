package com.codereader.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.dp
import com.codereader.app.data.GitCommitSummary
import com.codereader.app.data.GitLocalChange
import com.codereader.app.data.GitLocalChangeKind
import com.codereader.app.data.GitRemoteChange
import com.codereader.app.data.GitRemoteChangeKind
import com.codereader.app.data.GitUpdatePreview
import com.codereader.app.data.GitUpdateRelation
import com.codereader.app.model.AppColorPalette
import com.codereader.app.model.EntryLocation
import com.codereader.app.model.FileType
import com.codereader.app.model.OpenDocument
import com.codereader.app.model.ProjectTreeEntry
import com.codereader.app.model.ReaderTheme
import com.codereader.app.model.SourceEntry
import com.codereader.app.domain.ProjectSearchOptions
import com.codereader.app.domain.TextSearchOptions
import com.codereader.app.update.AppRelease
import com.codereader.app.update.ReleaseApkAsset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performScrollTo
import java.io.File

/** 弹框组件必须复用应用设计系统，并保持说明、进度和操作的稳定阅读顺序。 @author long */
class DialogLayoutInstrumentedTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun gitAndUpdateDialogsFollowSharedVisualHierarchy() {
        val showUpdateDialog = mutableStateOf(false)
        val release = AppRelease(
            tagName = "v1.1.0",
            versionName = "1.1.0",
            title = "CodeReader v1.1.0",
            notes = "优化阅读体验\n统一弹框布局",
            pageUrl = "https://github.com/lonnnnnng/CodeReader/releases/tag/v1.1.0",
            apk = ReleaseApkAsset(
                name = "CodeReader-v1.1.0-arm64-v8a.apk",
                downloadUrl = "https://github.com/lonnnnnng/CodeReader/releases/download/v1.1.0/CodeReader-v1.1.0-arm64-v8a.apk",
                sizeBytes = 11_000_000,
                sha256 = "a".repeat(64),
            ),
        )

        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                if (showUpdateDialog.value) {
                    AppUpdateDialog(
                        state = AppUpdateUiState(
                            phase = AppUpdatePhase.DOWNLOADING,
                            release = release,
                            progressPercent = 42,
                            dialogVisible = true,
                        ),
                        onDismiss = {},
                        onDownload = {},
                        onInstall = {},
                    )
                } else {
                    GitCloneDialog(onDismiss = {}, onClone = {})
                }
            }
        }

        composeRule.onNodeWithTag("git-clone-dialog").assertIsDisplayed()
        composeRule.onNodeWithTag("reader-dialog-header").assertIsDisplayed()
        composeRule.onNodeWithTag("reader-dialog-content").assertIsDisplayed()
        composeRule.onNodeWithTag("reader-dialog-actions").assertIsDisplayed()
        composeRule.onNodeWithTag("git-clone-confirm").assertIsNotEnabled()
        composeRule.onNodeWithTag("git-url-input")
            .performTextInput("https://github.com/octocat/Hello-World.git")
        composeRule.onNodeWithTag("git-url-input").assertHeightIsAtLeast(150.dp)
        composeRule.onNodeWithTag("git-clone-confirm").assertIsEnabled()

        composeRule.runOnIdle { showUpdateDialog.value = true }
        composeRule.onNodeWithTag("update-available-dialog").assertIsDisplayed()

        val notesBounds = composeRule.onNodeWithTag("update-release-notes").fetchSemanticsNode().boundsInRoot
        val progressBounds = composeRule.onNodeWithTag("update-dialog-progress").fetchSemanticsNode().boundsInRoot
        val actionBounds = composeRule.onNodeWithTag("update-downloading-button").fetchSemanticsNode().boundsInRoot
        assertTrue("下载进度应位于更新说明下方", notesBounds.bottom <= progressBounds.top)
        assertTrue("下载进度应位于操作按钮上方", progressBounds.bottom <= actionBounds.top)
    }

    @Test
    fun gitUpdatePreviewShowsRemoteScopeAndDisablesApplyForLocalChanges() {
        var conflictPath: String? = null
        val preview = mutableStateOf(
            GitUpdatePreview(
                branchName = "main",
                upstreamName = "origin/main",
                upstreamRef = "refs/remotes/origin/main",
                headRevision = "1111111111111111111111111111111111111111",
                targetRevision = "2222222222222222222222222222222222222222",
                relation = GitUpdateRelation.FAST_FORWARD,
                remoteCommitCount = 1,
                remoteCommits = listOf(
                    GitCommitSummary(
                        revision = "2222222222222222222222222222222222222222",
                        title = "补充 Git 更新预览",
                        authorName = "long",
                        committedAtEpochSeconds = 1_700_000_000,
                    ),
                ),
                remoteCommitsTruncated = false,
                remoteChangeCount = 2,
                remoteChanges = listOf(
                    GitRemoteChange("app/src/main/App.kt", GitRemoteChangeKind.MODIFIED),
                    GitRemoteChange("docs/git.md", GitRemoteChangeKind.ADDED),
                ),
                remoteChangesTruncated = false,
                localChangeCount = 0,
                localChanges = emptyList(),
                localChangesTruncated = false,
            ),
        )
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                GitUpdatePreviewDialog(
                    preview.value,
                    onDismiss = {},
                    onApply = {},
                    onOpenConflictFile = { conflictPath = it },
                )
            }
        }

        composeRule.onNodeWithTag("git-update-preview-dialog").assertIsDisplayed()
        composeRule.onNodeWithText("main → origin/main").assertIsDisplayed()
        composeRule.onNodeWithText("1 个新提交 · 2 个文件变化").assertIsDisplayed()
        composeRule.onNodeWithText("补充 Git 更新预览").assertIsDisplayed()
        composeRule.onNodeWithText("app/src/main/App.kt").assertIsDisplayed()
        composeRule.onNodeWithTag("git-update-apply").assertIsEnabled()

        composeRule.runOnIdle {
            preview.value = preview.value.copy(
                localChangeCount = 1,
                localChanges = listOf(
                    GitLocalChange("app/src/main/App.kt", GitLocalChangeKind.UNSAVED),
                ),
            )
        }

        composeRule.onNodeWithText("发现 1 个本地修改，安全更新已暂停").assertIsDisplayed()
        composeRule.onNodeWithText("未保存").assertIsDisplayed()
        composeRule.onNodeWithTag("git-update-apply").assertIsNotEnabled()

        composeRule.runOnIdle {
            preview.value = preview.value.copy(
                localChanges = listOf(
                    GitLocalChange("app/src/main/App.kt", GitLocalChangeKind.CONFLICTED),
                ),
            )
        }
        composeRule.onNodeWithText("冲突文件仅支持只读查看。CodeReader 不会自动合并；请在外部 Git 工具处理冲突并保存后，再重新检查仓库。")
            .assertIsDisplayed()
        composeRule.onNodeWithTag("git-conflict-path").performClick()
        composeRule.runOnIdle { assertTrue(conflictPath == "app/src/main/App.kt") }
    }

    @Test
    fun gitOperationOverlayShowsStageProgressAndCancelAction() {
        var cancelled = false
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.DARCULA, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                ReaderOperationOverlay(
                    operation = ReaderOperationState(
                        title = "正在克隆 Git 仓库",
                        detail = "正在接收对象",
                        progressPercent = 42,
                        cancellable = true,
                    ),
                    onCancel = { cancelled = true },
                )
            }
        }

        composeRule.onNodeWithTag("operation-overlay").assertIsDisplayed()
        composeRule.onNodeWithText("正在克隆 Git 仓库").assertIsDisplayed()
        composeRule.onNodeWithText("正在接收对象").assertIsDisplayed()
        composeRule.onNodeWithText("42%").assertIsDisplayed()
        composeRule.onNodeWithTag("operation-progress").assertIsDisplayed()
        composeRule.onNodeWithTag("operation-cancel").assertIsEnabled().performClick()
        composeRule.runOnIdle { assertTrue("取消操作必须回传到 ViewModel", cancelled) }
    }

    @Test
    fun clonedProjectHeaderExposesUpdateAction() {
        var updateRequested = false
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                BrowserScreen(
                    state = ReaderUiState(
                        screen = AppScreen.BROWSER,
                        browserTitle = "Hello-World",
                        gitRepositoryRoot = "/data/user/0/app/files/projects/Hello-World",
                    ),
                    onBack = {},
                    onEntry = {},
                    onSearch = {},
                    onSearchResult = {},
                    onUpdateGit = { updateRequested = true },
                    onToggleTheme = {},
                )
            }
        }

        composeRule.onNodeWithContentDescription("获取最新代码").assertIsDisplayed().performClick()
        composeRule.runOnIdle { assertTrue("Git 项目标题栏必须触发更新动作", updateRequested) }
        composeRule.onAllNodesWithContentDescription("新增文件").assertCountEquals(0)
    }

    @Test
    fun homeExposesStandaloneCreateFileEntry() {
        var createRequested = false
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                HomeScreen(
                    state = ReaderUiState(),
                    onOpenFile = {},
                    onOpenFolder = {},
                    onOpenZip = {},
                    onCloneGit = {},
                    onCreateFile = { createRequested = true },
                    onOpenBundledProject = { _, _ -> },
                    onOpenRecentProjects = {},
                    onToggleTheme = {},
                )
            }
        }

        composeRule.onNodeWithTag("create-file-entry").assertIsDisplayed().performClick()
        composeRule.runOnIdle { assertTrue("首页一级入口必须触发新增文件动作", createRequested) }
    }

    @Test
    fun createFileDialogValidatesNameAndReturnsNormalizedFileName() {
        var createdName: String? = null
        var createdType: FileType? = null
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                CreateFileDialog(onDismiss = {}, onCreate = { name, template ->
                    createdName = name
                    createdType = template.fileType
                })
            }
        }

        composeRule.onNodeWithTag("create-file-dialog").assertIsDisplayed()
        composeRule.onNodeWithTag("create-file-confirm").assertIsEnabled()
        composeRule.onNodeWithTag("create-file-name").performTextClearance()
        composeRule.onNodeWithTag("create-file-name").performTextInput("  README.md  ")
        composeRule.onNodeWithTag("create-file-confirm").assertIsEnabled().performClick()
        composeRule.runOnIdle {
            assertTrue("README.md" == createdName)
            assertTrue(FileType.MARKDOWN == createdType)
        }
    }

    @Test
    fun createFileDialogSelectsTypeAndBuildsMatchingExtension() {
        var createdName: String? = null
        var createdType: FileType? = null
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                CreateFileDialog(onDismiss = {}, onCreate = { name, template ->
                    createdName = name
                    createdType = template.fileType
                })
            }
        }

        composeRule.onNodeWithTag("create-file-type").performClick()
        composeRule.onNodeWithText("Python").performClick()
        composeRule.onNodeWithTag("create-file-name").performTextClearance()
        composeRule.onNodeWithTag("create-file-name").performTextInput("worker")
        composeRule.onNodeWithTag("create-file-confirm").assertIsEnabled().performClick()
        composeRule.runOnIdle {
            assertEquals("worker.py", createdName)
            assertEquals(FileType.PYTHON, createdType)
        }
    }

    @Test
    fun createFileDialogReplacesDefaultNameOnFirstInput() {
        var createdName: String? = null
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                CreateFileDialog(onDismiss = {}, onCreate = { name, _ -> createdName = name })
            }
        }

        composeRule.onNodeWithTag("create-file-name").performClick()
        composeRule.onNodeWithTag("create-file-name").performTextInput("notes")
        composeRule.onNodeWithTag("create-file-confirm").assertIsEnabled().performClick()
        composeRule.runOnIdle { assertTrue("notes.md" == createdName) }
    }

    @Test
    fun createFileDialogExplainsEmptyFileName() {
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                CreateFileDialog(onDismiss = {}, onCreate = { _, _ -> })
            }
        }

        composeRule.onNodeWithTag("create-file-name").performTextClearance()
        composeRule.onNodeWithText("请输入文件名").assertIsDisplayed()
        composeRule.onNodeWithTag("create-file-confirm").assertIsNotEnabled()
    }

    @Test
    fun projectSearchOptionsUseProductSheet() {
        var appliedOptions: ProjectSearchOptions? = null
        val source = SourceEntry(
            name = "UserService.kt",
            isDirectory = false,
            size = 128,
            canWrite = true,
            location = EntryLocation.Local(File("/tmp/src/main/UserService.kt")),
        )
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                BrowserScreen(
                    state = ReaderUiState(
                        screen = AppScreen.BROWSER,
                        browserTitle = "demo",
                        projectEntries = listOf(ProjectTreeEntry(source, "src/main/UserService.kt", null, 0)),
                    ),
                    onBack = {},
                    onEntry = {},
                    onSearch = {},
                    onSearchOptionsChanged = { appliedOptions = it },
                    onSearchResult = {},
                    onUpdateGit = {},
                    onToggleTheme = {},
                )
            }
        }

        composeRule.onNodeWithContentDescription("项目全局搜索").performClick()
        composeRule.onNodeWithContentDescription("项目搜索选项").performClick()
        composeRule.onNodeWithTag("project-search-options-sheet").assertIsDisplayed()
        composeRule.onNodeWithText("区分大小写").assertIsDisplayed()
        composeRule.onNodeWithText("整词匹配").assertIsDisplayed()
        composeRule.onNodeWithText("正则表达式").assertIsDisplayed()
        composeRule.onNodeWithText("文件名或路径").assertIsDisplayed()
        composeRule.onNodeWithTag("search-case-sensitive").performClick().assertIsOn()
        composeRule.onNodeWithTag("search-path-filter").performTextInput("service")
        composeRule.onNodeWithTag("search-path-filter").performImeAction()
        // 输入框可能唤起真机键盘，先收起并滚动到应用按钮，确保点击实际送到弹层而不是 IME。 @author long
        composeRule.onNodeWithTag("apply-project-search-options").performScrollTo().assertIsDisplayed().performClick()
        composeRule.waitUntil(5_000) { appliedOptions != null }
        composeRule.runOnIdle {
            assertTrue(appliedOptions?.text?.caseSensitive == true)
            assertTrue(appliedOptions?.pathFilter == "service")
        }
    }

    @Test
    fun readerTabsAndActionsUseCompactVisualsWithFullTouchTargets() {
        val markdown = ReaderTabState(
            OpenDocument(
                name = "Markdown示例.md",
                text = "# Markdown",
                fileType = FileType.MARKDOWN,
                canWrite = true,
                location = EntryLocation.Local(File("/tmp/Markdown示例.md")),
            ),
        )
        val readme = ReaderTabState(
            OpenDocument(
                name = "README.md",
                text = "# README",
                fileType = FileType.MARKDOWN,
                canWrite = true,
                location = EntryLocation.Local(File("/tmp/README.md")),
            ),
        )

        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                Column {
                    ReaderTabs(
                        state = ReaderUiState(tabs = listOf(markdown, readme), activeTabId = markdown.document.id),
                        onSwitch = {},
                        onClose = {},
                    )
                    ReaderActionBar(
                        hasProject = true,
                        markdown = true,
                        markdownPreview = true,
                        markdownOutlineAvailable = true,
                        markdownOutlineExpanded = false,
                        editable = false,
                        dirty = false,
                        onOpenFileSwitcher = {},
                        onTogglePreview = {},
                        onToggleMarkdownOutline = {},
                        onToggleEditable = {},
                        onSave = {},
                    )
                }
            }
        }

        composeRule.onNodeWithTag("reader-active-tab-visual", useUnmergedTree = true)
            .assertHeightIsEqualTo(ReaderDimens.readerTabVisualHeight)
        composeRule.onNodeWithTag("reader-action-visual-查看源码", useUnmergedTree = true)
            .assertHeightIsEqualTo(ReaderDimens.readerActionVisualSize)
            .assertWidthIsEqualTo(ReaderDimens.readerActionVisualSize)
        composeRule.onNodeWithTag("reader-action-touch-查看源码")
            .assertHeightIsEqualTo(ReaderDimens.iconTouchTarget)
            .assertWidthIsEqualTo(ReaderDimens.iconTouchTarget)
    }

    @Test
    fun editorActionBarReflectsUndoAndRedoAvailability() {
        var undoRequested = false
        var redoRequested = false
        var editorActionsRequested = false
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                ReaderActionBar(
                    hasProject = false,
                    markdown = false,
                    markdownPreview = false,
                    markdownOutlineAvailable = false,
                    markdownOutlineExpanded = false,
                    editable = true,
                    dirty = true,
                    canUndo = true,
                    canRedo = false,
                    onOpenFileSwitcher = {},
                    onTogglePreview = {},
                    onToggleMarkdownOutline = {},
                    onToggleEditable = {},
                    onUndo = { undoRequested = true },
                    onRedo = { redoRequested = true },
                    onSave = {},
                    onOpenEditorActions = { editorActionsRequested = true },
                )
            }
        }

        composeRule.onNodeWithContentDescription("撤销").assertIsEnabled().performClick()
        composeRule.onNodeWithContentDescription("重做").assertIsNotEnabled()
        composeRule.onNodeWithContentDescription("编辑操作").assertIsEnabled().performClick()
        composeRule.runOnIdle {
            assertTrue(undoRequested)
            assertTrue(!redoRequested)
            assertTrue(editorActionsRequested)
        }
    }

    @Test
    fun narrowMarkdownEditorKeepsSaveFullyVisible() {
        var saved = false
        composeRule.setContent {
            MaterialTheme(typography = ReaderTypography, shapes = ReaderShapes) {
                Column(Modifier.width(320.dp)) {
                    ReaderActionBar(
                        hasProject = true,
                        markdown = true,
                        markdownPreview = false,
                        markdownOutlineAvailable = false,
                        markdownOutlineExpanded = false,
                        editable = true,
                        dirty = true,
                        onOpenFileSwitcher = {},
                        onTogglePreview = {},
                        onToggleMarkdownOutline = {},
                        onToggleEditable = {},
                        onSave = { saved = true },
                    )
                }
            }
        }
        val bar = composeRule.onNodeWithTag("reader-action-bar").fetchSemanticsNode().boundsInRoot
        val save = composeRule.onNodeWithContentDescription("保存")
        val bounds = save.fetchSemanticsNode().boundsInRoot
        assertTrue("保存完整保留在可见工具栏中", bounds.left >= bar.left && bounds.right <= bar.right)
        save.assertIsDisplayed().assertWidthIsEqualTo(48.dp).performClick()
        composeRule.runOnIdle { assertTrue(saved) }
    }

    @Test
    fun nonWritableDocumentOffersExportCopyAlternative() {
        var exportRequested = false
        val document = OpenDocument(
            name = "readonly-config.yaml",
            text = "server:\n  port: 8080\n",
            fileType = FileType.YAML,
            canWrite = false,
            location = EntryLocation.Local(File("/tmp/readonly-config.yaml")),
        )
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                DocumentCopyExportMenuItem(
                    document = document,
                    onExport = { exportRequested = true },
                )
            }
        }

        composeRule.onNodeWithTag("export-document-copy").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("导出原文件副本").assertIsDisplayed()
        composeRule.runOnIdle { assertTrue("导出菜单必须回传当前文件", exportRequested) }
    }

    @Test
    fun exportCopyAlternativeOnlyAppearsWhenTheSourceNeedsIt() {
        val document = mutableStateOf(
            OpenDocument(
                name = "service.log",
                text = "service started\n",
                fileType = FileType.PLAIN_TEXT,
                canWrite = true,
                location = EntryLocation.Local(File("/tmp/service.log")),
            ),
        )
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                DocumentCopyExportMenuItem(document = document.value, onExport = {})
            }
        }

        assertTrue(
            "普通可写文件不应增加导出替代入口",
            composeRule.onAllNodesWithTag("export-document-copy").fetchSemanticsNodes().isEmpty(),
        )
        composeRule.runOnIdle {
            // 可写文件一旦进入分段大文件模式，也只能通过完整原始字节副本继续后续修改。 @author long
            document.value = document.value.copy(canWrite = false, largeFile = true, hasMore = true)
        }
        composeRule.onNodeWithTag("export-document-copy").assertIsDisplayed()
    }

    @Test
    fun editorActionsSheetKeepsReadOnlyCommandsAvailableAndProtectsMutations() {
        val editable = mutableStateOf(false)
        var requestedCommand: ReaderCommandType? = null
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                EditorActionsSheet(
                    editable = editable.value,
                    onDismiss = {},
                    onCommand = { requestedCommand = it },
                )
            }
        }

        composeRule.onNodeWithTag("editor-action-select-line").assertIsEnabled()
        composeRule.onNodeWithTag("editor-action-copy").assertIsEnabled().performClick()
        composeRule.onNodeWithTag("editor-action-cut").assertIsNotEnabled()
        composeRule.onNodeWithTag("editor-action-paste").assertIsNotEnabled()
        composeRule.runOnIdle { assertTrue(requestedCommand == ReaderCommandType.COPY) }

        composeRule.runOnIdle { editable.value = true }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("editor-action-cut").assertIsEnabled()
        composeRule.onNodeWithTag("editor-action-paste").assertIsEnabled()
        composeRule.onNodeWithTag("editor-actions-list")
            .performScrollToNode(hasTestTag("editor-action-unindent"))
        composeRule.onNodeWithTag("editor-action-delete-line").assertIsEnabled()
        composeRule.onNodeWithTag("editor-action-indent").assertIsEnabled()
        composeRule.onNodeWithTag("editor-action-unindent").assertIsEnabled().performClick()
        composeRule.runOnIdle { assertTrue(requestedCommand == ReaderCommandType.UNINDENT) }
    }

    @Test
    fun fileSearchBarProvidesProductReplaceControls() {
        var currentReplacement: String? = null
        var allReplacement: String? = null
        composeRule.setContent {
            MaterialTheme(
                colorScheme = appColorScheme(ReaderTheme.HIGH_CONTRAST_LIGHT, AppColorPalette.EMERALD),
                typography = ReaderTypography,
                shapes = ReaderShapes,
            ) {
                FileSearchBar(
                    text = "user(\\d)",
                    onTextChanged = {},
                    options = TextSearchOptions(regularExpression = true),
                    matchCount = 2,
                    currentMatchIndex = 0,
                    storedMatchCount = 2,
                    searching = false,
                    error = null,
                    truncated = false,
                    scannedLines = 2,
                    optionsEnabled = true,
                    replaceSupported = true,
                    replaceAvailable = true,
                    onPrevious = {},
                    onNext = {},
                    onCancel = {},
                    onOptionsApplied = {},
                    onReplaceCurrent = { currentReplacement = it },
                    onReplaceAll = { allReplacement = it },
                    onClose = {},
                )
            }
        }

        composeRule.onNodeWithContentDescription("展开替换").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("file-replace-input").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.mainClock.advanceTimeBy(500)
        composeRule.onNodeWithText("替换为（正则支持 $1）").assertIsDisplayed()
        composeRule.onNodeWithTag("file-replace-input").performTextInput("account$1")
        composeRule.onNodeWithTag("replace-current-match").assertIsEnabled().performClick()
        composeRule.onNodeWithTag("replace-all-matches").assertIsEnabled().performClick()
        composeRule.runOnIdle {
            assertTrue(currentReplacement == "account$1")
            assertTrue(allReplacement == "account$1")
        }
    }
}

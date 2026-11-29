package com.codereader.app.ui

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.net.Uri
import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import com.codereader.app.R
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.FormatIndentDecrease
import androidx.compose.material.icons.automirrored.outlined.FormatIndentIncrease
import androidx.compose.material.icons.automirrored.outlined.InsertDriveFile
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.automirrored.outlined.ManageSearch
import androidx.compose.material.icons.automirrored.outlined.NavigateBefore
import androidx.compose.material.icons.automirrored.outlined.NavigateNext
import androidx.compose.material.icons.automirrored.outlined.NoteAdd
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.automirrored.outlined.Redo
import androidx.compose.material.icons.automirrored.outlined.Undo
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Archive
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.BookmarkRemove
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ContentCut
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.FindInPage
import androidx.compose.material.icons.outlined.FindReplace
import androidx.compose.material.icons.outlined.FileCopy
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.HourglassTop
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SelectAll
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material.icons.outlined.UnfoldMore
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.core.view.WindowCompat
import com.codereader.app.BuildConfig
import com.codereader.app.data.GitRepositoryAddress
import com.codereader.app.data.ReadingDocumentState
import com.codereader.app.data.RecentProjectRecord
import com.codereader.app.data.normalizeNewFileName
import com.codereader.app.domain.ProjectSearchOptions
import com.codereader.app.domain.ProjectSearchScope
import com.codereader.app.domain.MarkdownHeading
import com.codereader.app.domain.TextSearchMatcher
import com.codereader.app.domain.TextSearchOptions
import com.codereader.app.model.AppColorPalette
import com.codereader.app.model.BinaryFileInfo
import com.codereader.app.model.EntryLocation
import com.codereader.app.model.FileType
import com.codereader.app.model.OpenDocument
import com.codereader.app.model.NewFileTemplate
import com.codereader.app.model.ProjectSearchResult
import com.codereader.app.model.ProjectTreeEntry
import com.codereader.app.model.ReaderBackground
import com.codereader.app.model.ReaderTheme
import com.codereader.app.model.SourceEntry
import com.codereader.app.model.TextEncoding
import com.codereader.app.share.ReaderFileOpener
import com.codereader.app.share.MarkdownExportActions
import com.codereader.app.update.AppUpdateInstaller
import java.io.File

/** @author long */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderApp(viewModel: ReaderViewModel) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val view = LocalView.current
    val snackbar = remember { SnackbarHostState() }
    val colors = appColorScheme(state.theme, state.settings.appPalette)
    var showGitDialog by remember { mutableStateOf(false) }
    var showCreateFileDialog by remember { mutableStateOf(false) }
    var pendingCreateFileAfterFolder by rememberSaveable { mutableStateOf(false) }
    var showExitConfirmation by rememberSaveable { mutableStateOf(false) }
    var pendingHtmlExportPath by rememberSaveable { mutableStateOf<String?>(null) }
    var pendingDocumentExportId by rememberSaveable { mutableStateOf<String?>(null) }

    val createHtmlDocument = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/html"),
    ) { uri ->
        val source = pendingHtmlExportPath?.let(::File)
        pendingHtmlExportPath = null
        if (uri == null || source == null) {
            source?.delete()
            return@rememberLauncherForActivityResult
        }
        runCatching {
            context.contentResolver.openOutputStream(uri)?.use { output ->
                source.inputStream().use { input -> input.copyTo(output) }
            } ?: error("无法写入目标文件")
            viewModel.reportMessage("HTML 已保存")
        }.onFailure { error ->
            viewModel.reportMessage("保存 HTML 失败：${error.message ?: error.javaClass.simpleName}")
        }.also {
            // 系统文件创建器回调后立即清理内部中转文件，避免多次导出长期占用缓存空间。 @author long
            source.delete()
        }
    }

    val createDocumentCopy = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/octet-stream"),
    ) { uri ->
        val documentId = pendingDocumentExportId
        pendingDocumentExportId = null
        when {
            uri == null -> Unit
            documentId == null -> viewModel.reportMessage("导出请求已经失效，请重新选择文件")
            else -> viewModel.exportDocumentCopy(documentId, uri)
        }
    }

    val openFile = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            persistUri(context, it)
            viewModel.openUri(it)
        }
    }
    val openFolder = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri == null) {
            pendingCreateFileAfterFolder = false
        } else {
            persistUri(context, uri)
            viewModel.openSafTree(uri)
        }
    }
    val openZip = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { viewModel.importZip(it) }
    }
    val startUpdateInstaller: (File) -> Unit = { file ->
        context.startActivity(AppUpdateInstaller.createInstallIntent(context, file))
    }
    val installSourcePermission = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        val apk = state.appUpdate.downloadedApk
        if (apk != null && AppUpdateInstaller.canRequestPackageInstalls(context)) {
            runCatching { startUpdateInstaller(apk) }
                .onFailure { viewModel.reportUpdateMessage("无法打开系统安装器：${it.message ?: it.javaClass.simpleName}") }
        } else {
            viewModel.reportUpdateMessage("需要允许 CodeReader 安装更新")
        }
    }
    val installUpdate: () -> Unit = {
        val apk = state.appUpdate.downloadedApk
        if (apk == null) {
            viewModel.reportUpdateMessage("更新安装包尚未下载完成")
        } else if (AppUpdateInstaller.canRequestPackageInstalls(context)) {
            runCatching { startUpdateInstaller(apk) }
                .onFailure { viewModel.reportUpdateMessage("无法打开系统安装器：${it.message ?: it.javaClass.simpleName}") }
        } else {
            runCatching { installSourcePermission.launch(AppUpdateInstaller.createUnknownSourcesIntent(context)) }
                .onFailure { viewModel.reportUpdateMessage("无法打开安装来源设置：${it.message ?: it.javaClass.simpleName}") }
        }
    }
    val copyFullPath: (String) -> Unit = { value ->
        val clipboard = context.getSystemService(ClipboardManager::class.java)
        clipboard.setPrimaryClip(ClipData.newPlainText("CodeReader 文件路径", value))
        viewModel.reportMessage("已复制完整路径")
    }

    // 系统侧边手势与返回键共用现有页面栈，只有首页没有可返回页面时才进入退出确认。
    BackHandler {
        val operation = state.operation
        if (operation != null) {
            if (operation.cancellable) viewModel.cancelOperation()
        } else if (state.draftConflict != null) {
            // 冲突必须明确选择文件版本或草稿版本，系统返回不能把决定隐藏到后台。 @author long
        } else if (showExitConfirmation) {
            showExitConfirmation = false
        } else if (showGitDialog) {
            showGitDialog = false
        } else if (!viewModel.navigateBack()) {
            showExitConfirmation = true
        }
    }

    LaunchedEffect(state.message) {
        state.message?.let {
            snackbar.showSnackbar(it)
            viewModel.dismissMessage()
        }
    }

    LaunchedEffect(state.screen, state.projectCanCreateFile, pendingCreateFileAfterFolder) {
        if (pendingCreateFileAfterFolder && state.screen == AppScreen.BROWSER) {
            pendingCreateFileAfterFolder = false
            if (state.projectCanCreateFile) {
                showCreateFileDialog = true
            } else {
                viewModel.reportMessage("当前目录不可写，请选择可写项目目录")
            }
        }
    }

    SideEffect {
        if (!view.isInEditMode) {
            val window = (view.context as Activity).window
            val systemBarColor = colors.background.toArgb()
            window.statusBarColor = systemBarColor
            window.navigationBarColor = systemBarColor
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !state.theme.isDark
                isAppearanceLightNavigationBars = !state.theme.isDark
            }
        }
    }

    MaterialTheme(colorScheme = colors, typography = ReaderTypography, shapes = ReaderShapes) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                containerColor = colors.background,
                snackbarHost = { SnackbarHost(snackbar) },
                bottomBar = {
                    if (state.screen == AppScreen.HOME || state.screen == AppScreen.RECENT || state.screen == AppScreen.SETTINGS) {
                        val destination = when (state.screen) {
                            AppScreen.RECENT -> ReaderNavigationDestination.RECENT
                            AppScreen.SETTINGS -> ReaderNavigationDestination.SETTINGS
                            else -> ReaderNavigationDestination.HOME
                        }
                        // 导入或索引还在运行时，导航也受同一个忙态约束，防止任务结果覆盖另一个页面。 @author long
                        ReaderNavigationDock(selected = destination, enabled = state.operation == null) { selected ->
                            when (selected) {
                                ReaderNavigationDestination.HOME -> viewModel.openHome()
                                ReaderNavigationDestination.RECENT -> viewModel.openRecentProjects()
                                ReaderNavigationDestination.SETTINGS -> viewModel.openSettings()
                            }
                        }
                    }
                },
            ) { padding ->
                Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                    AnimatedContent(
                        targetState = state.screen,
                        transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(120)) },
                        label = "app-screen",
                    ) { screen ->
                        when (screen) {
                            AppScreen.HOME -> HomeScreen(
                            state = state,
                            onOpenFile = { openFile.launch(arrayOf("*/*")) },
                            onOpenFolder = { openFolder.launch(null) },
                            onOpenZip = { openZip.launch(arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream")) },
                            onCloneGit = { showGitDialog = true },
                            onCreateFile = {
                                if (state.projectRoot != null && state.projectCanCreateFile) {
                                    showCreateFileDialog = true
                                } else {
                                    pendingCreateFileAfterFolder = true
                                    openFolder.launch(null)
                                }
                            },
                            onOpenBundledProject = viewModel::openBundledProject,
                            onOpenRecentProjects = viewModel::openRecentProjects,
                            onToggleTheme = viewModel::toggleTheme,
                        )
                            AppScreen.RECENT -> RecentProjectsScreen(
                            state = state,
                            onBack = viewModel::navigateBack,
                            onOpenRecent = viewModel::openRecentProject,
                            onRemoveRecent = viewModel::removeRecentProject,
                            onOpenFolder = { openFolder.launch(null) },
                            onOpenZip = { openZip.launch(arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream")) },
                        )
                            AppScreen.SETTINGS -> SettingsScreen(
                            state = state,
                            onBack = viewModel::navigateBack,
                            onSetFontSize = viewModel::setFontSize,
                            onSetReaderBackground = viewModel::setReaderBackground,
                            onSetAppPalette = viewModel::setAppPalette,
                            onSetTheme = viewModel::setTheme,
                            onSetWordWrap = viewModel::setWordWrap,
                            onSetEditorTabWidth = viewModel::setEditorTabWidth,
                            onSetEditorIndentStyle = viewModel::setEditorIndentStyle,
                            onSetEditorAutoIndent = viewModel::setEditorAutoIndent,
                            onSetEditorAutoClosePairs = viewModel::setEditorAutoClosePairs,
                            onSetEditorOptimizePasteIndentation = viewModel::setEditorOptimizePasteIndentation,
                            onOpenSettingsPage = viewModel::openSettingsPage,
                            onCheckUpdate = viewModel::checkForUpdate,
                            onShowUpdateDetails = viewModel::showUpdateDetails,
                            onDownloadUpdate = viewModel::downloadUpdate,
                            onDismissUpdate = viewModel::dismissUpdateDetails,
                            onInstallUpdate = installUpdate,
                        )
                            AppScreen.BROWSER -> BrowserScreen(
                            state = state,
                            onBack = viewModel::navigateBack,
                            onEntry = viewModel::openEntry,
                            onSearch = viewModel::searchProject,
                            onSearchWithOptions = viewModel::searchProject,
                            onSearchOptionsChanged = viewModel::updateProjectSearchOptions,
                            onSearchResult = viewModel::openSearchResult,
                            onPreviousSearchResult = { viewModel.openAdjacentProjectSearchResult(false) },
                            onNextSearchResult = { viewModel.openAdjacentProjectSearchResult(true) },
                            onUpdateGit = viewModel::updateGitRepository,
                            onRefresh = viewModel::refreshProject,
                            onToggleTheme = viewModel::toggleTheme,
                        )
                            AppScreen.READER -> ReaderScreen(
                            state = state,
                            onBack = viewModel::navigateBack,
                            onEditable = viewModel::setEditable,
                            onTextChanged = viewModel::updateDraft,
                            onSave = viewModel::save,
                            onUndo = viewModel::undo,
                            onRedo = viewModel::redo,
                            onEditorCommand = viewModel::runEditorCommand,
                            onReplaceCurrent = viewModel::replaceCurrent,
                            onReplaceAll = viewModel::replaceAll,
                            onTogglePreview = viewModel::toggleMarkdownPreview,
                            onSwitchTab = viewModel::switchTab,
                            onCloseTab = viewModel::closeTab,
                            onOpenEntry = viewModel::openEntry,
                            onSearchInFile = viewModel::searchInFile,
                            onClearFileSearch = viewModel::clearFileSearch,
                            onCancelFileSearch = viewModel::cancelFileSearch,
                            onGotoLine = viewModel::gotoLine,
                            onGotoHeading = viewModel::gotoMarkdownHeading,
                            onReadingPositionChanged = viewModel::updateReadingPosition,
                            onCursorPositionChanged = viewModel::updateCursorPosition,
                            onEditorHistoryChanged = viewModel::updateEditorHistory,
                            onEditorReplacementCompleted = viewModel::handleEditorReplacement,
                            onToggleFileBookmark = viewModel::toggleFileBookmark,
                            onToggleLineBookmark = viewModel::toggleLineBookmark,
                            onOpenReadingBookmark = viewModel::openReadingBookmark,
                            onRemoveFileBookmark = viewModel::removeFileBookmark,
                            onRemoveLineBookmark = viewModel::removeLineBookmark,
                            onSetFontSize = viewModel::setFontSize,
                            onSetWordWrap = viewModel::setWordWrap,
                            onLoadMore = viewModel::loadMore,
                            onSetEncoding = viewModel::setDocumentEncoding,
                            onToggleTheme = viewModel::toggleTheme,
                            onLocateCurrentFile = viewModel::locateCurrentFileInProject,
                            onCopyFullPath = copyFullPath,
                            onReportMessage = viewModel::reportMessage,
                            onExportDocumentCopy = { documentId, documentName ->
                                pendingDocumentExportId = documentId
                                runCatching { createDocumentCopy.launch(documentName) }
                                    .onFailure { error ->
                                        pendingDocumentExportId = null
                                        viewModel.reportMessage(
                                            "无法打开系统文件创建器：${error.message ?: error.javaClass.simpleName}",
                                        )
                                    }
                            },
                            onExportHtml = { title, html ->
                                var preparedFile: File? = null
                                runCatching {
                                    pendingHtmlExportPath?.let(::File)?.delete()
                                    val target = MarkdownExportActions.createPreparedHtmlFile(context, html, title)
                                    preparedFile = target
                                    pendingHtmlExportPath = target.absolutePath
                                    createHtmlDocument.launch("${title.substringBeforeLast('.', title)}.html")
                                }.onFailure { error ->
                                    // 文件创建器未能启动时不会收到 ActivityResult 回调，必须在当前分支清理中转文件。 @author long
                                    preparedFile?.delete()
                                    pendingHtmlExportPath = null
                                    viewModel.reportMessage("准备 HTML 失败：${error.message ?: error.javaClass.simpleName}")
                                }
                            },
                        )
                            AppScreen.BINARY -> state.binaryFile?.let { binaryFile ->
                                BinaryFileScreen(
                                    fileInfo = binaryFile,
                                    onBack = viewModel::navigateBack,
                                    onOpenExternal = {
                                        runCatching {
                                            context.startActivity(ReaderFileOpener.createChooserIntent(context, binaryFile))
                                        }.onFailure { error ->
                                            viewModel.reportMessage(
                                                "无法交给其他应用打开：${error.message ?: error.javaClass.simpleName}",
                                            )
                                        }
                                    },
                                )
                            }
                            AppScreen.ERROR -> state.failure?.let { failure ->
                                ReaderFailureScreen(
                                    failure = failure,
                                    onBack = viewModel::navigateBack,
                                    onRetry = viewModel::retryLastFailure,
                                )
                            }
                        }
                    }

                    state.operation?.let { operation ->
                        ReaderOperationOverlay(operation, viewModel::cancelOperation)
                    }
                }
            }
        }

        if (showExitConfirmation) {
            ReaderDialog(
                onDismissRequest = { showExitConfirmation = false },
                modifier = Modifier.testTag("exit-confirmation-dialog"),
                title = "退出 CodeReader？",
                icon = Icons.Outlined.Close,
                actions = {
                    TextButton(
                        onClick = { showExitConfirmation = false },
                        modifier = Modifier.testTag("exit-cancel-button"),
                    ) {
                        Text("取消")
                    }
                    Button(
                        onClick = {
                            showExitConfirmation = false
                            (context as? Activity)?.finish()
                        },
                        modifier = Modifier.testTag("exit-confirm-button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError,
                        ),
                    ) {
                        Text("退出应用")
                    }
                },
            ) {
                Text(
                    "未保存修改会作为草稿保留，并在下次打开文件时恢复。确定要退出应用吗？",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        state.draftConflict?.let { conflict ->
            ReaderDialog(
                onDismissRequest = {},
                modifier = Modifier.testTag("draft-conflict-dialog"),
                title = "发现未保存草稿",
                icon = Icons.Outlined.History,
                actions = {
                    TextButton(
                        onClick = viewModel::discardConflictingDraft,
                        modifier = Modifier.testTag("discard-conflicting-draft-button"),
                    ) {
                        Text("放弃草稿")
                    }
                    Button(
                        onClick = viewModel::restoreConflictingDraft,
                        modifier = Modifier.testTag("restore-conflicting-draft-button"),
                    ) {
                        Text("恢复草稿")
                    }
                },
            ) {
                Text(
                    "${conflict.documentName} 在草稿生成后已被其他操作修改。为避免覆盖新内容，CodeReader 没有自动恢复，请选择要继续使用的版本。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        state.gitUpdatePreview?.let { preview ->
            GitUpdatePreviewDialog(
                preview = preview,
                onDismiss = viewModel::dismissGitUpdatePreview,
                onApply = viewModel::applyGitUpdatePreview,
                onOpenConflictFile = viewModel::openGitConflictFile,
            )
        }

        if (showCreateFileDialog) {
            CreateFileDialog(
                onDismiss = { showCreateFileDialog = false },
                onCreate = { name, template ->
                    showCreateFileDialog = false
                    viewModel.createFile(name, template)
                },
            )
        }

        // Git 弹窗必须留在应用主题树中，否则暗色模式会回退到 Material 默认亮色方案。 @author long
        if (showGitDialog) {
            GitCloneDialog(
                onDismiss = { showGitDialog = false },
                onClone = { url ->
                    showGitDialog = false
                    viewModel.cloneGit(url)
                },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreen(
    state: ReaderUiState,
    onOpenFile: () -> Unit,
    onOpenFolder: () -> Unit,
    onOpenZip: () -> Unit,
    onCloneGit: () -> Unit,
    onCreateFile: () -> Unit,
    onOpenBundledProject: (String, String) -> Unit,
    onOpenRecentProjects: () -> Unit,
    onToggleTheme: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        ProductHeader(
            title = "CodeReader",
            subtitle = "源码 · 文档 · 项目",
            actions = {
                ThemeToggleButton(state.theme.isDark, onToggleTheme)
            },
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = ReaderDimens.pageHorizontal,
                top = ReaderDimens.pageVertical,
                end = ReaderDimens.pageHorizontal,
                bottom = 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(ReaderDimens.sectionGap),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(ReaderDimens.itemGap)) {
                    HomeSectionHeader("开始阅读", "选择内容来源")
                    HomeSourceGrid(
                        onOpenFile = onOpenFile,
                        onOpenFolder = onOpenFolder,
                        onOpenZip = onOpenZip,
                        onCloneGit = onCloneGit,
                    )
                    HomeCreateFileCard(
                        summary = if (state.projectRoot != null && state.projectCanCreateFile) {
                            "在当前项目根目录创建并打开"
                        } else {
                            "选择项目目录后立即创建"
                        },
                        onClick = onCreateFile,
                    )
                    HomeFeatureRow(
                        title = "最近打开",
                        summary = when {
                            state.recentProjects.isEmpty() -> "打开过的项目会显示在这里"
                            state.recentProjects.size == 1 -> state.recentProjects.first().title
                            else -> "${state.recentProjects.first().title} 等 ${state.recentProjects.size} 个项目"
                        },
                        icon = Icons.Outlined.History,
                        modifier = Modifier.testTag("recent-projects-menu"),
                        onClick = onOpenRecentProjects,
                    )
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(ReaderDimens.itemGap)) {
                    HomeSectionHeader("示例", "离线可用")
                    HomeFeatureRow(
                        title = "Markdown 功能示例",
                        summary = "代码块、数学公式与 Mermaid",
                        icon = Icons.Outlined.Code,
                        filled = false,
                    ) { onOpenBundledProject("examples", "markdown-example") }
                }
            }

            if (BuildConfig.DEBUG) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(ReaderDimens.itemGap)) {
                        HomeSectionHeader("开发工具", "Debug")
                        HomeFeatureRow(
                            title = "内置测试项目",
                            summary = "多语言源码与语法覆盖样例",
                            icon = Icons.Outlined.Code,
                            filled = false,
                        ) { onOpenBundledProject("samples", "sample-project") }
                    }
                }
            }
        }
    }
}

/** 首页一级操作直接承载“新增文件”，让偶发编辑入口不必先进入项目树寻找。 @author long */
@Composable
private fun HomeCreateFileCard(
    summary: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().testTag("create-file-entry"),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 76.dp).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ReaderIconBadge(Icons.AutoMirrored.Outlined.NoteAdd, ReaderBadgeTone.SECONDARY)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "新增文件",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RecentProjectsScreen(
    state: ReaderUiState,
    onBack: () -> Unit,
    onOpenRecent: (RecentProjectRecord) -> Unit,
    onRemoveRecent: (RecentProjectRecord) -> Unit,
    onOpenFolder: () -> Unit,
    onOpenZip: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("recent-projects-page"),
    ) {
        ProductHeader(
            title = "最近打开",
            subtitle = if (state.recentProjects.isEmpty()) "暂无项目" else "${state.recentProjects.size} 个项目",
            onBack = onBack,
        )
        if (state.recentProjects.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(24.dp).testTag("recent-projects-empty"),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ReaderIconBadge(Icons.Outlined.History, ReaderBadgeTone.SECONDARY)
                    Text(
                        "还没有最近项目",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        "打开目录或导入 ZIP 后，可从这里快速继续阅读。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(onClick = onOpenFolder, modifier = Modifier.padding(top = 8.dp)) {
                        Icon(Icons.Outlined.FolderOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("打开项目")
                    }
                    TextButton(onClick = onOpenZip) {
                        Icon(Icons.Outlined.Archive, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("导入 ZIP")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("recent-projects-list"),
                contentPadding = PaddingValues(
                    start = ReaderDimens.pageHorizontal,
                    top = 12.dp,
                    end = ReaderDimens.pageHorizontal,
                    bottom = 28.dp,
                ),
            ) {
                items(
                    items = state.recentProjects,
                    key = { project -> "${project.kind}:${project.value}" },
                ) { project ->
                    RecentProjectRow(
                        project = project,
                        onOpen = { onOpenRecent(project) },
                        onRemove = { onRemoveRecent(project) },
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(start = 60.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                    )
                }
            }
        }
    }
}

@Composable
internal fun BinaryFileScreen(
    fileInfo: BinaryFileInfo,
    onBack: () -> Unit,
    onOpenExternal: () -> Unit,
) {
    val source = when (val location = fileInfo.location) {
        is EntryLocation.Local -> "本地项目 · ${location.file.parentFile?.name ?: "应用文件"}"
        is EntryLocation.Saf -> "文档提供方 · ${location.uri.authority ?: "外部来源"}"
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("binary-file-page"),
    ) {
        ProductHeader(
            title = "无法作为源码打开",
            subtitle = "二进制文件",
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = ReaderDimens.pageHorizontal, vertical = 24.dp),
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    ReaderIconBadge(Icons.Outlined.Description, ReaderBadgeTone.TERTIARY)
                    Text(
                        fileInfo.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                    Text(
                        "文件包含非文本内容，CodeReader 不会尝试解码或编辑。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 5.dp),
                    )
                }
            }
            item { BinaryFileInfoRow("类型", fileInfo.mimeType) }
            item { BinaryFileInfoRow("大小", if (fileInfo.size >= 0) formatBytes(fileInfo.size) else "未知") }
            item { BinaryFileInfoRow("来源", source) }
            item {
                Button(
                    onClick = onOpenExternal,
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp).testTag("binary-open-external"),
                ) {
                    Icon(Icons.AutoMirrored.Outlined.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("使用其他应用打开")
                }
            }
        }
    }
}

@Composable
private fun BinaryFileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).padding(horizontal = 4.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(58.dp),
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            fontFamily = FontFamily.Monospace,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
}

@Composable
internal fun ReaderFailureScreen(
    failure: ReaderFailureState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("reader-failure-page"),
    ) {
        ProductHeader(
            title = failure.title,
            subtitle = "可以返回或重新尝试",
            onBack = onBack,
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            ReaderIconBadge(Icons.Outlined.ErrorOutline, ReaderBadgeTone.TERTIARY)
            Text(
                failure.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 14.dp),
            )
            Text(
                failure.detail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 7.dp),
            )
            Button(
                onClick = onRetry,
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp).testTag("reader-failure-retry"),
            ) {
                Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("重新尝试")
            }
            TextButton(onClick = onBack, modifier = Modifier.padding(top = 4.dp)) {
                Text("返回")
            }
        }
    }
}

@Composable
private fun ProductHeader(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Surface(
        color = MaterialTheme.colorScheme.background,
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = ReaderDimens.topBarHeight)
                    .padding(horizontal = 4.dp)
                    .testTag("product-header"),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(ReaderDimens.iconTouchTarget),
                    contentAlignment = Alignment.Center,
                ) {
                    if (onBack != null) {
                        HeaderIconButton(
                            icon = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "返回",
                            onClick = onBack,
                        )
                    } else {
                        // 首页与桌面共用同一前景，按 72dp 可见窗口展示，避免品牌标识与安装图标分离。 @author long
                        Box(
                            modifier = Modifier.size(ReaderDimens.iconBadge)
                                .clip(MaterialTheme.shapes.small)
                                .background(colorResource(R.color.ic_launcher_background)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_launcher_foreground),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().graphicsLayer {
                                    scaleX = 1.5f
                                    scaleY = 1.5f
                                },
                            )
                        }
                    }
                }
                Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                    Text(
                        text = title,
                        modifier = Modifier.testTag("product-header-title"),
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (subtitle != null) {
                        Text(
                            subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(0.dp), content = actions)
            }
        }
    }
}

@Composable
private fun HeaderIconButton(icon: ImageVector, contentDescription: String, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(ReaderDimens.iconTouchTarget),
        colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.onSurfaceVariant),
    ) {
        Icon(icon, contentDescription = contentDescription)
    }
}

@Composable
private fun HomeSectionHeader(title: String, meta: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f).padding(end = 8.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            meta,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.widthIn(max = 144.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun HomeSourceGrid(
    onOpenFile: () -> Unit,
    onOpenFolder: () -> Unit,
    onOpenZip: () -> Unit,
    onCloneGit: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f)),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            SourceActionTile(
                title = "打开文件",
                summary = "选择源码或文档",
                icon = Icons.Outlined.Description,
                onClick = onOpenFile,
            )
            HomeSourceDivider()
            SourceActionTile(
                title = "打开项目",
                summary = "浏览一个目录",
                icon = Icons.Outlined.FolderOpen,
                onClick = onOpenFolder,
            )
            HomeSourceDivider()
            SourceActionTile(
                title = "导入 ZIP",
                summary = "解压后直接阅读",
                icon = Icons.Outlined.Archive,
                onClick = onOpenZip,
            )
            HomeSourceDivider()
            SourceActionTile(
                title = "从 Git 克隆",
                summary = "公开 HTTPS 仓库",
                icon = Icons.Outlined.CloudDownload,
                onClick = onCloneGit,
            )
        }
    }
}

@Composable
private fun HomeSourceDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 60.dp, end = 14.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
    )
}

@Composable
private fun SourceActionTile(
    title: String,
    summary: String,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = ReaderDimens.homePrimarySourceHeight),
        color = ComposeColor.Transparent,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ReaderIconBadge(icon = icon, tone = ReaderBadgeTone.PRIMARY, compact = true)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(
                Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RecentProjectRow(project: RecentProjectRecord, onOpen: () -> Unit, onRemove: () -> Unit) {
    ReaderListRow(
        title = project.title,
        summary = if (project.kind == "saf") "系统目录" else "本地导入",
        icon = if (project.kind == "saf") Icons.Outlined.FolderOpen else Icons.Outlined.Archive,
        tone = ReaderBadgeTone.SECONDARY,
        filled = false,
        onClick = onOpen,
        trailing = {
            IconButton(onClick = onRemove, modifier = Modifier.size(ReaderDimens.iconTouchTarget)) {
                Icon(Icons.Outlined.DeleteOutline, contentDescription = "移除最近项目", modifier = Modifier.size(20.dp))
            }
        },
    )
}

@Composable
private fun HomeFeatureRow(
    title: String,
    summary: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    filled: Boolean = true,
    onClick: () -> Unit,
) {
    ReaderListRow(
        title = title,
        summary = summary,
        icon = icon,
        tone = ReaderBadgeTone.TERTIARY,
        filled = filled,
        onClick = onClick,
        modifier = modifier,
        trailing = {
            Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        },
    )
}

internal enum class ReaderBadgeTone { PRIMARY, SECONDARY, TERTIARY }

@Composable
internal fun ReaderIconBadge(
    icon: ImageVector,
    tone: ReaderBadgeTone,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val container = when (tone) {
        ReaderBadgeTone.PRIMARY -> MaterialTheme.colorScheme.primaryContainer
        ReaderBadgeTone.SECONDARY -> MaterialTheme.colorScheme.secondaryContainer
        ReaderBadgeTone.TERTIARY -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val content = when (tone) {
        ReaderBadgeTone.PRIMARY -> MaterialTheme.colorScheme.onPrimaryContainer
        ReaderBadgeTone.SECONDARY -> MaterialTheme.colorScheme.onSecondaryContainer
        ReaderBadgeTone.TERTIARY -> MaterialTheme.colorScheme.onTertiaryContainer
    }
    Box(
        modifier = modifier
            .size(if (compact) ReaderDimens.compactIconBadge else ReaderDimens.iconBadge)
            .background(container, MaterialTheme.shapes.small),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = content,
            modifier = Modifier.size(if (compact) 18.dp else 20.dp),
        )
    }
}

@Composable
private fun ReaderListRow(
    title: String,
    summary: String,
    icon: ImageVector,
    tone: ReaderBadgeTone,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    filled: Boolean = true,
    trailing: @Composable (() -> Unit)? = null,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        color = if (filled) MaterialTheme.colorScheme.surfaceContainerLow else ComposeColor.Transparent,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = ReaderDimens.listRowMinHeight).padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ReaderIconBadge(icon = icon, tone = tone)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            trailing?.invoke()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsScreen(
    state: ReaderUiState,
    onBack: () -> Unit,
    onSetFontSize: (Float) -> Unit,
    onSetReaderBackground: (ReaderBackground) -> Unit,
    onSetAppPalette: (AppColorPalette) -> Unit,
    onSetTheme: (ReaderTheme) -> Unit,
    onSetWordWrap: (Boolean) -> Unit,
    onSetEditorTabWidth: (Int) -> Unit,
    onSetEditorIndentStyle: (EditorIndentStyle) -> Unit,
    onSetEditorAutoIndent: (Boolean) -> Unit,
    onSetEditorAutoClosePairs: (Boolean) -> Unit,
    onSetEditorOptimizePasteIndentation: (Boolean) -> Unit,
    onOpenSettingsPage: (SettingsPage) -> Unit,
    onCheckUpdate: () -> Unit,
    onShowUpdateDetails: () -> Unit,
    onDownloadUpdate: () -> Unit,
    onDismissUpdate: () -> Unit,
    onInstallUpdate: () -> Unit,
) {
    val (title, subtitle) = when (state.settingsPage) {
        SettingsPage.ROOT -> "设置" to "按类型管理应用偏好"
        SettingsPage.READING -> "阅读与显示" to "源码与 Markdown"
        SettingsPage.EDITOR -> "编辑器" to "输入辅助与缩进"
        SettingsPage.APPEARANCE -> "应用外观" to "配色与明暗模式"
        SettingsPage.UPDATE -> "关于与更新" to "版本与在线更新"
    }
    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        ProductHeader(title = title, subtitle = subtitle, onBack = onBack)
        when (state.settingsPage) {
            SettingsPage.ROOT -> SettingsCategoryList(
                state = state,
                onOpenPage = onOpenSettingsPage,
            )
            SettingsPage.READING -> SettingsWithPreview(
                state = state,
                pageTag = "settings-page-reading",
            ) { modifier ->
                ReadingSettingsList(
                    state = state,
                    onSetFontSize = onSetFontSize,
                    onSetReaderBackground = onSetReaderBackground,
                    onSetWordWrap = onSetWordWrap,
                    modifier = modifier,
                )
            }
            SettingsPage.EDITOR -> EditorSettingsList(
                settings = state.settings,
                onSetTabWidth = onSetEditorTabWidth,
                onSetIndentStyle = onSetEditorIndentStyle,
                onSetAutoIndent = onSetEditorAutoIndent,
                onSetAutoClosePairs = onSetEditorAutoClosePairs,
                onSetOptimizePasteIndentation = onSetEditorOptimizePasteIndentation,
            )
            SettingsPage.APPEARANCE -> SettingsWithPreview(
                state = state,
                pageTag = "settings-page-appearance",
            ) { modifier ->
                AppearanceSettingsList(
                    state = state,
                    onSetAppPalette = onSetAppPalette,
                    onSetTheme = onSetTheme,
                    modifier = modifier,
                )
            }
            SettingsPage.UPDATE -> UpdateSettingsList(
                state = state,
                onCheckUpdate = onCheckUpdate,
                onShowUpdateDetails = onShowUpdateDetails,
                onInstallUpdate = onInstallUpdate,
            )
        }
    }
    AppUpdateDialog(
        state = state.appUpdate,
        onDismiss = onDismissUpdate,
        onDownload = onDownloadUpdate,
        onInstall = onInstallUpdate,
    )
}

@Composable
private fun SettingsCategoryList(
    state: ReaderUiState,
    onOpenPage: (SettingsPage) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().testTag("settings-page-root")) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().testTag("settings-root-list"),
            contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        ) {
            item { SettingsSectionHeader("设置分类", "选择要调整的内容") }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = MaterialTheme.shapes.large,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f)),
                ) {
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        SettingsCategoryRow(
                            title = "阅读与显示",
                            summary = "${state.settings.fontSizeSp.toInt()} sp · ${state.settings.background.displayName} · ${if (state.settings.wordWrap) "自动换行" else "保持长行"}",
                            icon = Icons.Outlined.Visibility,
                            testTag = "settings-category-reading",
                            onClick = { onOpenPage(SettingsPage.READING) },
                        )
                        SettingsNavigationDivider()
                        SettingsCategoryRow(
                            title = "编辑器",
                            summary = "Tab ${state.settings.tabWidth} · ${state.settings.indentStyle.displayName}缩进 · ${if (state.settings.autoIndent) "自动缩进" else "手动缩进"}",
                            icon = Icons.Outlined.EditNote,
                            testTag = "settings-category-editor",
                            onClick = { onOpenPage(SettingsPage.EDITOR) },
                        )
                        SettingsNavigationDivider()
                        SettingsCategoryRow(
                            title = "应用外观",
                            summary = "${state.settings.appPalette.displayName} · ${if (state.theme.isDark) "Darcula 暗色" else "高对比亮色"}",
                            icon = Icons.Outlined.DarkMode,
                            testTag = "settings-category-appearance",
                            onClick = { onOpenPage(SettingsPage.APPEARANCE) },
                        )
                        SettingsNavigationDivider()
                        SettingsCategoryRow(
                            title = "关于与更新",
                            summary = "当前版本 v${BuildConfig.VERSION_NAME} · 在线检查与安装",
                            icon = Icons.Outlined.CloudDownload,
                            testTag = "settings-category-update",
                            onClick = { onOpenPage(SettingsPage.UPDATE) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsCategoryRow(
    title: String,
    summary: String,
    icon: ImageVector,
    testTag: String,
    onClick: () -> Unit,
) {
    ReaderListRow(
        title = title,
        summary = summary,
        icon = icon,
        tone = ReaderBadgeTone.SECONDARY,
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp).testTag(testTag),
        filled = false,
        trailing = {
            Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        },
    )
}

@Composable
private fun SettingsNavigationDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 68.dp, end = 16.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
    )
}

@Composable
private fun SettingsWithPreview(
    state: ReaderUiState,
    pageTag: String,
    settingsContent: @Composable (Modifier) -> Unit,
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize().testTag(pageTag)) {
        // 二级设置只保留与预览相关的选项；横屏采用左右分栏，竖屏固定预览并让下方选项独立滚动。
        if (maxWidth > maxHeight) {
            Row(modifier = Modifier.fillMaxSize()) {
                SettingsPreview(
                    settings = state.settings,
                    darkTheme = state.theme.isDark,
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                )
                settingsContent(Modifier.weight(1.1f).fillMaxHeight())
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                SettingsPreview(
                    settings = state.settings,
                    darkTheme = state.theme.isDark,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = ReaderDimens.settingsPreviewMaxHeight),
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
                settingsContent(Modifier.fillMaxWidth().weight(1f))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReadingSettingsList(
    state: ReaderUiState,
    onSetFontSize: (Float) -> Unit,
    onSetReaderBackground: (ReaderBackground) -> Unit,
    onSetWordWrap: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val settings = state.settings
    LazyColumn(
        modifier = modifier.testTag("settings-list"),
        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
    ) {
            item { SettingsSectionHeader("阅读体验", "源码和 Markdown 统一使用手机系统字体") }
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("字体大小", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                            Text(
                                "${settings.fontSizeSp.toInt()} sp",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontFamily = FontFamily.Monospace,
                            )
                        }
                        Text(
                            "源码和 Markdown 正文同步缩放",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Slider(
                            value = settings.fontSizeSp,
                            onValueChange = onSetFontSize,
                            valueRange = 11f..24f,
                            steps = 12,
                            thumb = { ReaderSliderThumb() },
                            modifier = Modifier.testTag("font-size-slider"),
                        )
                    }
                }
            }

            item {
                SettingsDropdownField(
                    label = "阅读背景",
                    selected = settings.background,
                    options = ReaderBackground.entries,
                    optionKey = ReaderBackground::preferenceValue,
                    optionTitle = ReaderBackground::displayName,
                    optionSummary = ReaderBackground::description,
                    selectorTag = "background-selector",
                    optionTagPrefix = "background",
                    onSelected = onSetReaderBackground,
                    leading = { background ->
                        ColorSwatch(
                            color = ComposeColor(background.colorArgb(state.theme.isDark)),
                            borderColor = MaterialTheme.colorScheme.outline,
                        )
                    },
                )
            }

            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 5.dp)
                        .toggleable(
                            value = settings.wordWrap,
                            role = Role.Switch,
                            onValueChange = onSetWordWrap,
                        )
                        .semantics {
                            stateDescription = if (settings.wordWrap) "已开启自动换行" else "已关闭自动换行"
                        }
                        .testTag("word-wrap-setting"),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("源码自动换行", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            Text("长行不再需要横向滚动", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.wordWrap,
                            onCheckedChange = null,
                            modifier = Modifier.clearAndSetSemantics {},
                        )
                    }
                }
            }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditorSettingsList(
    settings: ReaderSettings,
    onSetTabWidth: (Int) -> Unit,
    onSetIndentStyle: (EditorIndentStyle) -> Unit,
    onSetAutoIndent: (Boolean) -> Unit,
    onSetAutoClosePairs: (Boolean) -> Unit,
    onSetOptimizePasteIndentation: (Boolean) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().testTag("settings-page-editor")) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().testTag("settings-list"),
            contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
        ) {
            item { SettingsSectionHeader("输入与缩进", "修改后立即应用到当前源码标签，无需重新打开文件") }
            item {
                SettingsDropdownField(
                    label = "Tab 宽度",
                    selected = settings.tabWidth,
                    options = listOf(2, 4, 8),
                    optionKey = { it.toString() },
                    optionTitle = { "$it 个字符" },
                    optionSummary = { "Tab 展示和每一级缩进按 $it 列计算" },
                    selectorTag = "tab-width-selector",
                    optionTagPrefix = "tab-width",
                    onSelected = onSetTabWidth,
                    leading = { width ->
                        Text(
                            width.toString(),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontFamily = FontFamily.Monospace,
                        )
                    },
                )
            }
            item {
                SettingsDropdownField(
                    label = "缩进方式",
                    selected = settings.indentStyle,
                    options = EditorIndentStyle.entries,
                    optionKey = EditorIndentStyle::preferenceValue,
                    optionTitle = EditorIndentStyle::displayName,
                    optionSummary = EditorIndentStyle::description,
                    selectorTag = "indent-style-selector",
                    optionTagPrefix = "indent-style",
                    onSelected = onSetIndentStyle,
                    leading = { style ->
                        Text(
                            if (style.usesTabs) "→" else "··",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontFamily = FontFamily.Monospace,
                        )
                    },
                )
            }
            item {
                SettingsToggleRow(
                    title = "自动缩进",
                    summary = "换行时沿用当前层级，并识别常见代码块起始符",
                    checked = settings.autoIndent,
                    onCheckedChange = onSetAutoIndent,
                    tag = "auto-indent-setting",
                )
            }
            item {
                SettingsToggleRow(
                    title = "括号与引号补全",
                    summary = "输入起始符时自动插入匹配的结束符",
                    checked = settings.autoClosePairs,
                    onCheckedChange = onSetAutoClosePairs,
                    tag = "auto-close-pairs-setting",
                )
            }
            item {
                SettingsToggleRow(
                    title = "优化多行粘贴缩进",
                    summary = "移除公共外层缩进，再对齐当前代码行并保留内部层级",
                    checked = settings.optimizePasteIndentation,
                    onCheckedChange = onSetOptimizePasteIndentation,
                    tag = "paste-indent-setting",
                )
            }
        }
    }
}

@Composable
private fun SettingsToggleRow(
    title: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange)
            .semantics { stateDescription = if (checked) "已开启$title" else "已关闭$title" }
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = checked, onCheckedChange = null, modifier = Modifier.clearAndSetSemantics {})
        }
    }
}

@Composable
private fun AppearanceSettingsList(
    state: ReaderUiState,
    onSetAppPalette: (AppColorPalette) -> Unit,
    onSetTheme: (ReaderTheme) -> Unit,
    modifier: Modifier = Modifier,
) {
    val settings = state.settings
    LazyColumn(
        modifier = modifier.testTag("settings-list"),
        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
    ) {
            item { SettingsSectionHeader("外观偏好", "集中选择应用强调色和明暗模式") }
            item {
                SettingsDropdownField(
                    label = "整体配色",
                    selected = settings.appPalette,
                    options = AppColorPalette.entries,
                    optionKey = AppColorPalette::preferenceValue,
                    optionTitle = AppColorPalette::displayName,
                    optionSummary = AppColorPalette::description,
                    selectorTag = "palette-selector",
                    optionTagPrefix = "palette",
                    onSelected = onSetAppPalette,
                    leading = { palette ->
                        ColorSwatch(
                            color = paletteSwatch(palette, state.theme.isDark),
                            borderColor = MaterialTheme.colorScheme.outline,
                        )
                    },
                )
            }

            item {
                SettingsDropdownField(
                    label = "明暗模式",
                    selected = state.theme,
                    options = ReaderTheme.entries,
                    optionKey = ReaderTheme::preferenceValue,
                    optionTitle = { theme -> if (theme.isDark) "Darcula 暗色" else "高对比亮色" },
                    optionSummary = { theme -> if (theme.isDark) "适合夜间和低亮度环境" else "适合白天和明亮环境" },
                    selectorTag = "theme-selector",
                    optionTagPrefix = "theme",
                    onSelected = onSetTheme,
                    leading = { theme ->
                        Icon(
                            if (theme.isDark) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                )
            }
    }
}

@Composable
private fun UpdateSettingsList(
    state: ReaderUiState,
    onCheckUpdate: () -> Unit,
    onShowUpdateDetails: () -> Unit,
    onInstallUpdate: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().testTag("settings-page-update")) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().testTag("settings-list"),
            contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
        ) {
            item { SettingsSectionHeader("版本管理", "从 GitHub Releases 检查已签名版本") }
            item {
                AppUpdateSettingRow(
                    state = state.appUpdate,
                    onCheck = onCheckUpdate,
                    onShowDetails = onShowUpdateDetails,
                    onInstall = onInstallUpdate,
                )
            }
        }
    }
}

@Composable
private fun SettingsPreview(
    settings: ReaderSettings,
    darkTheme: Boolean,
    modifier: Modifier = Modifier,
) {
    val background = ComposeColor(settings.background.colorArgb(darkTheme))
    val foreground = MaterialTheme.colorScheme.onSurface
    val keyword = MaterialTheme.colorScheme.primary
    val type = MaterialTheme.colorScheme.secondary
    val literal = MaterialTheme.colorScheme.tertiary
    val syntaxLines = listOf(
        buildAnnotatedString {
            withStyle(SpanStyle(color = literal)) { append("@Serializable") }
            append(" ")
            withStyle(SpanStyle(color = keyword, fontWeight = FontWeight.SemiBold)) { append("data class") }
            append(" User(")
        },
        buildAnnotatedString {
            append("  ")
            withStyle(SpanStyle(color = keyword)) { append("val") }
            append(" id: ")
            withStyle(SpanStyle(color = type)) { append("Long") }
            append(",")
        },
        buildAnnotatedString {
            append("  ")
            withStyle(SpanStyle(color = keyword)) { append("val") }
            append(" name: ")
            withStyle(SpanStyle(color = type)) { append("String") }
            append(" = ")
            withStyle(SpanStyle(color = literal)) { append("\"guest\"") }
            append(",")
        },
        buildAnnotatedString { append(")") },
        buildAnnotatedString {
            withStyle(SpanStyle(color = keyword, fontWeight = FontWeight.SemiBold)) { append("fun") }
            append(" findUser(id: ")
            withStyle(SpanStyle(color = type)) { append("Long") }
            append("): ")
            withStyle(SpanStyle(color = type)) { append("User?") }
            append(" =")
        },
        buildAnnotatedString {
            append("  cache[id]?.")
            withStyle(SpanStyle(color = type)) { append("takeIf") }
            append(" { it.active }")
        },
    )
    Surface(
        modifier = modifier.testTag("settings-preview"),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(start = 14.dp, top = 8.dp, end = 14.dp, bottom = 10.dp)) {
            HomeSectionHeader("实时预览", "Reader.kt")
            Spacer(Modifier.height(7.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerHigh).padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(modifier = Modifier.size(7.dp).background(MaterialTheme.colorScheme.primary, CircleShape))
                        Text(
                            "Reader.kt",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.padding(start = 7.dp),
                        )
                    }
                    Column(modifier = Modifier.fillMaxWidth().background(background).padding(horizontal = 10.dp, vertical = 8.dp)) {
                        syntaxLines.forEachIndexed { index, line ->
                            Row {
                                Text(
                                    "${index + 1}",
                                    color = foreground.copy(alpha = 0.42f),
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = (settings.fontSizeSp - 2f).coerceAtLeast(9f).sp,
                                    modifier = Modifier.width(24.dp),
                                )
                                Text(
                                    line,
                                    color = foreground,
                                    fontSize = settings.fontSizeSp.sp,
                                    lineHeight = (settings.fontSizeSp + 3f).sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Clip,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsSectionHeader(title: String, summary: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 7.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(
            summary,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> SettingsDropdownField(
    label: String,
    selected: T,
    options: List<T>,
    optionKey: (T) -> String,
    optionTitle: (T) -> String,
    optionSummary: (T) -> String,
    selectorTag: String,
    optionTagPrefix: String,
    onSelected: (T) -> Unit,
    leading: @Composable (T) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp),
    ) {
        OutlinedTextField(
            value = optionTitle(selected),
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(label) },
            supportingText = {
                Text(
                    optionSummary(selected),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            leadingIcon = {
                Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) { leading(selected) }
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = MaterialTheme.shapes.medium,
            colors = readerOverlayTextFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .testTag(selectorTag),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .readerMenuSurface()
                .testTag("$selectorTag-menu"),
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(
                                optionTitle(option),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (option == selected) FontWeight.SemiBold else FontWeight.Medium,
                            )
                            Text(
                                optionSummary(option),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    },
                    leadingIcon = {
                        Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) { leading(option) }
                    },
                    onClick = {
                        expanded = false
                        if (option != selected) onSelected(option)
                    },
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier
                        .heightIn(min = ReaderDimens.compactRowMinHeight)
                        .testTag("$optionTagPrefix-${optionKey(option)}"),
                )
            }
        }
    }
}

@Composable
private fun ColorSwatch(color: ComposeColor, borderColor: ComposeColor) {
    Box(
        modifier = Modifier
            .size(30.dp)
            .background(color, CircleShape)
            .border(1.dp, borderColor.copy(alpha = 0.7f), CircleShape),
    )
}

@Composable
private fun ReaderSliderThumb() {
    Surface(
        modifier = Modifier.size(18.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primary,
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.surface),
        shadowElevation = 1.dp,
    ) {}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BrowserScreen(
    state: ReaderUiState,
    onBack: () -> Unit,
    onEntry: (SourceEntry) -> Unit,
    onSearch: (String) -> Unit,
    onSearchWithOptions: (String, ProjectSearchOptions) -> Unit = { query, _ -> onSearch(query) },
    onSearchOptionsChanged: (ProjectSearchOptions) -> Unit = {},
    onSearchResult: (ProjectSearchResult) -> Unit,
    onPreviousSearchResult: () -> Unit = {},
    onNextSearchResult: () -> Unit = {},
    onUpdateGit: () -> Unit,
    onToggleTheme: () -> Unit,
    onRefresh: () -> Unit = {},
) {
    val browserTitle = state.browserTitle ?: return
    var searchVisible by rememberSaveable(browserTitle) { mutableStateOf(state.projectSearchQuery.isNotBlank()) }
    var searchText by rememberSaveable(browserTitle) { mutableStateOf(state.projectSearchQuery) }
    var showSearchOptions by remember { mutableStateOf(false) }
    val searchFocusRequester = remember(browserTitle) { FocusRequester() }
    val projectListState = rememberLazyListState()

    LaunchedEffect(searchVisible) {
        if (searchVisible) searchFocusRequester.requestFocus()
    }

    val clearSearch = {
        searchText = ""
        onSearchWithOptions("", state.projectSearchOptions)
    }
    val submitSearch = {
        val query = searchText.trim()
        if (query.isNotEmpty()) onSearchWithOptions(query, state.projectSearchOptions)
    }

    // 搜索是当前项目的局部状态，返回先退出搜索，保留目录位置以便继续浏览。 @author long
    BackHandler(enabled = searchVisible && !showSearchOptions && state.operation == null) {
        searchVisible = false
        clearSearch()
    }

    LaunchedEffect(state.projectRevealEntryId, state.visibleProjectEntries.size) {
        val revealId = state.projectRevealEntryId ?: return@LaunchedEffect
        val index = state.visibleProjectEntries.indexOfFirst { it.source.id == revealId }
        if (index >= 0) projectListState.animateScrollToItem(index)
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        ProductHeader(
            title = browserTitle,
            subtitle = when {
                state.projectSearchInProgress -> "正在搜索项目内容"
                state.projectSearchError != null -> "项目搜索失败"
                state.projectSearchQuery.isNotBlank() && state.projectSearchResults.isEmpty() -> "没有匹配结果"
                state.projectSearchQuery.isNotBlank() -> "命中 ${state.projectSearchTotalMatches} 处 · ${state.projectSearchMatchedFiles} 个文件"
                else -> "${state.projectEntries.count { !it.source.isDirectory }} 个文件"
            },
            onBack = onBack,
            actions = {
                HeaderIconButton(
                    icon = if (searchVisible) Icons.Outlined.Close else Icons.AutoMirrored.Outlined.ManageSearch,
                    contentDescription = if (searchVisible) "关闭项目搜索" else "项目全局搜索",
                    onClick = {
                        searchVisible = !searchVisible
                        if (!searchVisible) clearSearch()
                    },
                )
                // 搜索模式只保留关闭入口，避免窄屏标题栏同时堆放四组操作。 @author long
                if (!searchVisible) {
                    HeaderIconButton(
                        icon = Icons.Outlined.Refresh,
                        contentDescription = "刷新项目目录",
                        onClick = onRefresh,
                    )
                    if (state.gitRepositoryRoot != null) {
                        HeaderIconButton(
                            icon = Icons.Outlined.Sync,
                            contentDescription = "获取最新代码",
                            onClick = onUpdateGit,
                        )
                    }
                    ThemeToggleButton(state.theme.isDark, onToggleTheme)
                }
            },
        )
        if (searchVisible) {
            Column {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { value ->
                        searchText = value
                        if (state.projectSearchQuery.isNotBlank() && value.trim() != state.projectSearchQuery) {
                            onSearchWithOptions("", state.projectSearchOptions)
                        }
                    },
                    label = { Text("搜索项目内容") },
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    trailingIcon = {
                        val normalizedText = searchText.trim()
                        val querySubmitted = normalizedText.isNotEmpty() && normalizedText == state.projectSearchQuery
                        Row {
                            IconButton(onClick = { showSearchOptions = true }) {
                                Icon(
                                    Icons.Outlined.FilterAlt,
                                    contentDescription = "项目搜索选项",
                                    tint = if (state.projectSearchOptions.activeCount > 0) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                )
                            }
                            IconButton(
                                onClick = if (querySubmitted) clearSearch else submitSearch,
                                enabled = normalizedText.isNotEmpty(),
                            ) {
                                Icon(
                                    if (querySubmitted) Icons.Outlined.Close else Icons.Outlined.Search,
                                    contentDescription = if (querySubmitted) "清除项目搜索" else "开始搜索",
                                )
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { submitSearch() }),
                    shape = CircleShape,
                    colors = readerOverlayTextFieldColors(),
                    modifier = Modifier
                        .focusRequester(searchFocusRequester)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                )
                if (state.projectSearchOptions.activeCount > 0) {
                    Text(
                        projectSearchOptionsSummary(state.projectSearchOptions),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 7.dp),
                    )
                }
                if (state.projectSearchInProgress) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    )
                }
            }
        }

        if (state.projectSearchQuery.isNotBlank()) {
            ProjectSearchResults(
                query = state.projectSearchQuery,
                results = state.projectSearchResults,
                searching = state.projectSearchInProgress,
                error = state.projectSearchError,
                options = state.projectSearchOptions,
                totalMatches = state.projectSearchTotalMatches,
                matchedFiles = state.projectSearchMatchedFiles,
                truncated = state.projectSearchResultsTruncated,
                activeResultIndex = state.projectSearchActiveResultIndex,
                onRetry = { onSearchWithOptions(state.projectSearchQuery, state.projectSearchOptions) },
                onClear = clearSearch,
                onOpen = onSearchResult,
                onPrevious = onPreviousSearchResult,
                onNext = onNextSearchResult,
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("project-list"),
                state = projectListState,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                items(state.visibleProjectEntries, key = { it.source.id }) { indexed ->
                    ProjectTreeRow(
                        indexed = indexed,
                        expandedIds = state.expandedDirectoryIds,
                        revealed = indexed.source.id == state.projectRevealEntryId,
                        onEntry = onEntry,
                    )
                }
            }
        }
    }

    if (showSearchOptions) {
        ProjectSearchOptionsSheet(
            options = state.projectSearchOptions,
            fileTypes = state.projectFileTypes,
            currentDirectoryPath = state.currentProjectDirectoryPath,
            onDismiss = { showSearchOptions = false },
            onApply = {
                showSearchOptions = false
                onSearchOptionsChanged(it)
            },
        )
    }
}

@Composable
private fun ProjectTreeRow(
    indexed: ProjectTreeEntry,
    expandedIds: Set<String>,
    revealed: Boolean = false,
    onEntry: (SourceEntry) -> Unit,
) {
    val entry = indexed.source
    val type = FileType.detect(entry.name)
    val expanded = entry.isDirectory && entry.id in expandedIds
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button) { onEntry(entry) }
            .semantics(mergeDescendants = true) {
                contentDescription = if (entry.isDirectory) "${indexed.path}，目录" else "${indexed.path}，${type.displayName}"
                if (entry.isDirectory) stateDescription = if (expanded) "已展开" else "已折叠"
            },
        color = when {
            revealed -> MaterialTheme.colorScheme.secondaryContainer
            expanded -> MaterialTheme.colorScheme.surfaceContainerLow
            else -> MaterialTheme.colorScheme.surfaceContainerLow
        },
        shape = MaterialTheme.shapes.small,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = ReaderDimens.compactRowMinHeight)
                .padding(start = 6.dp, end = 10.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 深层工程只压缩视觉缩进，完整相对路径仍通过无障碍描述保留。 @author long
            Spacer(Modifier.width((indexed.depth.coerceAtMost(5) * 12).dp))
            if (entry.isDirectory) {
                Icon(
                    if (expanded) Icons.Outlined.ExpandMore else Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            } else {
                Spacer(Modifier.width(20.dp))
            }
            FileGlyph(isDirectory = entry.isDirectory, fileType = type, modifier = Modifier.padding(horizontal = 8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(entry.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (!entry.isDirectory) {
                    Text(
                        "${type.displayName} · ${formatBytes(entry.size)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun FileGlyph(isDirectory: Boolean, fileType: FileType, modifier: Modifier = Modifier) {
    val tone = when {
        isDirectory -> ReaderBadgeTone.TERTIARY
        fileType.markdown -> ReaderBadgeTone.SECONDARY
        else -> ReaderBadgeTone.PRIMARY
    }
    ReaderIconBadge(
        icon = if (isDirectory) Icons.Outlined.Folder else Icons.AutoMirrored.Outlined.InsertDriveFile,
        tone = tone,
        modifier = modifier,
        compact = true,
    )
}

@Composable
private fun ProjectSearchResults(
    query: String,
    results: List<ProjectSearchResult>,
    searching: Boolean,
    error: String?,
    options: ProjectSearchOptions,
    totalMatches: Int,
    matchedFiles: Int,
    truncated: Boolean,
    activeResultIndex: Int,
    onRetry: () -> Unit,
    onClear: () -> Unit,
    onOpen: (ProjectSearchResult) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
) {
    when {
        searching -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(modifier = Modifier.size(28.dp), strokeWidth = 2.dp)
                    Text(
                        "正在搜索“$query”",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }
            return
        }
        error != null -> {
            ProjectSearchEmptyState(
                title = "搜索失败",
                summary = error,
                actionLabel = "重试",
                onAction = onRetry,
            )
            return
        }
        results.isEmpty() -> {
            ProjectSearchEmptyState(
                title = "没有找到“$query”",
                summary = "换一个关键词，或返回项目目录继续浏览",
                actionLabel = "返回目录",
                onAction = onClear,
            )
            return
        }
    }

    val highlightBackground = MaterialTheme.colorScheme.secondaryContainer
    val highlightForeground = MaterialTheme.colorScheme.onSecondaryContainer
    LazyColumn(
        modifier = Modifier.fillMaxSize().testTag("project-search-results"),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
    ) {
        item(key = "search-summary") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        buildString {
                            append("$totalMatches 个命中 · $matchedFiles 个文件")
                            if (truncated) append(" · 仅显示前 ${results.size} 个位置")
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (options.activeCount > 0) {
                        Text(
                            projectSearchOptionsSummary(options),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                if (results.isNotEmpty()) {
                    Text(
                        if (activeResultIndex >= 0) "${activeResultIndex + 1}/${results.size}" else "未定位",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    IconButton(onClick = onPrevious, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.AutoMirrored.Outlined.NavigateBefore, contentDescription = "上一个搜索结果")
                    }
                    IconButton(onClick = onNext, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.AutoMirrored.Outlined.NavigateNext, contentDescription = "下一个搜索结果")
                    }
                }
            }
        }
        items(results, key = { "${it.source.id}:${it.line}" }) { result ->
            val fileName = result.path.substringAfterLast('/')
            val parentPath = result.path.substringBeforeLast('/', missingDelimiterValue = "")
            Surface(
                onClick = { onOpen(result) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 72.dp)
                    .semantics(mergeDescendants = true) {
                        contentDescription = "${result.path}，第 ${result.line} 行，${result.excerpt}"
                    },
                color = ComposeColor.Transparent,
                shape = MaterialTheme.shapes.small,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    ReaderIconBadge(Icons.Outlined.FindInPage, ReaderBadgeTone.SECONDARY, compact = true)
                    Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                        Text(
                            "$fileName · 第 ${result.line} 行",
                            style = MaterialTheme.typography.labelLarge,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (parentPath.isNotEmpty()) {
                            Text(
                                parentPath,
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                        Text(
                            highlightedSearchExcerpt(
                                text = result.excerpt,
                                query = query,
                                options = options.text,
                                background = highlightBackground,
                                foreground = highlightForeground,
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
        }
    }
}

private fun projectSearchOptionsSummary(options: ProjectSearchOptions): String = buildList {
    if (options.text.caseSensitive) add("区分大小写")
    if (options.text.wholeWord) add("整词")
    if (options.text.regularExpression) add("正则")
    options.fileType?.let { add(it.displayName) }
    if (options.scope == ProjectSearchScope.CURRENT_DIRECTORY) add("当前目录")
    if (options.pathFilter.isNotBlank()) add("路径：${options.pathFilter.trim()}")
}.joinToString(" · ")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProjectSearchOptionsSheet(
    options: ProjectSearchOptions,
    fileTypes: List<com.codereader.app.model.FileType>,
    currentDirectoryPath: String?,
    onDismiss: () -> Unit,
    onApply: (ProjectSearchOptions) -> Unit,
) {
    var draft by remember(options) { mutableStateOf(options) }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val fileTypeChoices = remember(fileTypes) { listOf<FileType?>(null) + fileTypes }
    val scopeChoices = remember(currentDirectoryPath) {
        buildList {
            add(ProjectSearchScope.PROJECT)
            if (currentDirectoryPath != null) add(ProjectSearchScope.CURRENT_DIRECTORY)
        }
    }
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("project-search-options-sheet"),
    ) {
        ReaderSheetHeader(title = "项目搜索选项", icon = Icons.Outlined.FilterAlt)
        LazyColumn(
            modifier = Modifier.fillMaxWidth().heightIn(max = 620.dp),
            contentPadding = PaddingValues(bottom = 20.dp),
        ) {
            item {
                SearchToggleRow(
                    title = "区分大小写",
                    summary = "只匹配与关键词大小写完全一致的文本",
                    checked = draft.text.caseSensitive,
                    onCheckedChange = { draft = draft.copy(text = draft.text.copy(caseSensitive = it)) },
                    tag = "search-case-sensitive",
                )
                SearchToggleRow(
                    title = "整词匹配",
                    summary = "忽略嵌在其他标识符中的部分文本",
                    checked = draft.text.wholeWord,
                    onCheckedChange = { draft = draft.copy(text = draft.text.copy(wholeWord = it)) },
                    tag = "search-whole-word",
                )
                SearchToggleRow(
                    title = "正则表达式",
                    summary = "使用 Java/Sora 正则语法进行匹配",
                    checked = draft.text.regularExpression,
                    onCheckedChange = { draft = draft.copy(text = draft.text.copy(regularExpression = it)) },
                    tag = "search-regular-expression",
                )
            }
            item {
                SearchSelectionField(
                    label = "文件类型",
                    selected = draft.fileType,
                    options = fileTypeChoices,
                    optionTitle = { it?.displayName ?: "全部文件类型" },
                    onSelected = { draft = draft.copy(fileType = it) },
                    tag = "search-file-type",
                )
            }
            item {
                SearchSelectionField(
                    label = "搜索范围",
                    selected = draft.scope,
                    options = scopeChoices,
                    optionTitle = {
                        if (it == ProjectSearchScope.CURRENT_DIRECTORY) {
                            "当前目录 · ${currentDirectoryPath?.ifEmpty { "项目根目录" } ?: "不可用"}"
                        } else {
                            "整个项目"
                        }
                    },
                    onSelected = {
                        draft = draft.copy(
                            scope = it,
                            directoryPath = if (it == ProjectSearchScope.CURRENT_DIRECTORY) currentDirectoryPath else null,
                        )
                    },
                    tag = "search-scope",
                )
            }
            item {
                OutlinedTextField(
                    value = draft.pathFilter,
                    onValueChange = { draft = draft.copy(pathFilter = it) },
                    label = { Text("文件名或路径") },
                    supportingText = { Text("只扫描路径中包含这段文字的文件") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = {
                        // 路径输入完成后收起键盘，让搜索范围与应用按钮重新可见，筛选仍由用户确认后生效。 @author long
                        focusManager.clearFocus()
                        keyboardController?.hide()
                    }),
                    shape = MaterialTheme.shapes.medium,
                    colors = readerOverlayTextFieldColors(),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).testTag("search-path-filter"),
                )
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TextButton(
                        onClick = { draft = ProjectSearchOptions(directoryPath = currentDirectoryPath) },
                        modifier = Modifier.weight(1f),
                    ) { Text("恢复默认") }
                    Button(
                        onClick = { onApply(draft) },
                        modifier = Modifier.weight(1f).testTag("apply-project-search-options"),
                    ) { Text("应用搜索选项") }
                }
            }
        }
    }
}

@Composable
private fun SearchToggleRow(
    title: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange)
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = checked, onCheckedChange = null, modifier = Modifier.clearAndSetSemantics {})
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> SearchSelectionField(
    label: String,
    selected: T,
    options: List<T>,
    optionTitle: (T) -> String,
    onSelected: (T) -> Unit,
    tag: String,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
    ) {
        OutlinedTextField(
            value = optionTitle(selected),
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            shape = MaterialTheme.shapes.medium,
            colors = readerOverlayTextFieldColors(),
            modifier = Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable).testTag(tag),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.readerMenuSurface(),
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(optionTitle(option), fontWeight = if (option == selected) FontWeight.SemiBold else FontWeight.Normal) },
                    onClick = {
                        expanded = false
                        onSelected(option)
                    },
                    modifier = Modifier.heightIn(min = ReaderDimens.compactRowMinHeight),
                )
            }
        }
    }
}

@Composable
private fun ProjectSearchEmptyState(
    title: String,
    summary: String,
    actionLabel: String,
    onAction: () -> Unit,
) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier.padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(Icons.Outlined.FindInPage, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 10.dp))
            Text(
                summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp),
            )
            TextButton(onClick = onAction, modifier = Modifier.padding(top = 4.dp)) {
                Text(actionLabel)
            }
        }
    }
}

private fun highlightedSearchExcerpt(
    text: String,
    query: String,
    options: TextSearchOptions = TextSearchOptions(),
    background: ComposeColor,
    foreground: ComposeColor,
) = buildAnnotatedString {
    if (query.isEmpty()) {
        append(text)
        return@buildAnnotatedString
    }
    val matches = runCatching {
        TextSearchMatcher.compile(query, options).scan(text, maxStoredMatches = 100)
    }.getOrNull()?.matches.orEmpty()
    if (matches.isEmpty()) {
        append(text)
        return@buildAnnotatedString
    }
    var cursor = 0
    matches.forEach { match ->
        if (match.start > cursor) append(text.substring(cursor, match.start))
        withStyle(SpanStyle(background = background, color = foreground, fontWeight = FontWeight.SemiBold)) {
            append(text.substring(match.start, match.endExclusive))
        }
        cursor = match.endExclusive
    }
    if (cursor < text.length) append(text.substring(cursor))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReaderScreen(
    state: ReaderUiState,
    onBack: () -> Unit,
    onEditable: (Boolean) -> Unit,
    onTextChanged: (String) -> Unit,
    onSave: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onEditorCommand: (ReaderCommandType) -> Unit,
    onReplaceCurrent: (String) -> Unit,
    onReplaceAll: (String) -> Unit,
    onTogglePreview: () -> Unit,
    onSwitchTab: (String) -> Unit,
    onCloseTab: (String) -> Unit,
    onOpenEntry: (SourceEntry) -> Unit,
    onSearchInFile: (String, Boolean, TextSearchOptions) -> Unit,
    onClearFileSearch: () -> Unit,
    onCancelFileSearch: () -> Unit,
    onGotoLine: (Int) -> Unit,
    onGotoHeading: (Int) -> Unit,
    onReadingPositionChanged: (String, Int) -> Unit,
    onCursorPositionChanged: (String, Int) -> Unit,
    onEditorHistoryChanged: (String, EditorHistoryState) -> Unit,
    onEditorReplacementCompleted: (EditorReplacementResult) -> Unit,
    onToggleFileBookmark: () -> Unit,
    onToggleLineBookmark: (Int) -> Unit,
    onOpenReadingBookmark: (ReadingDocumentState) -> Unit,
    onRemoveFileBookmark: (String) -> Unit,
    onRemoveLineBookmark: (String, Int) -> Unit,
    onSetFontSize: (Float) -> Unit,
    onSetWordWrap: (Boolean) -> Unit,
    onLoadMore: () -> Unit,
    onSetEncoding: (TextEncoding) -> Unit,
    onToggleTheme: () -> Unit,
    onLocateCurrentFile: () -> Unit,
    onCopyFullPath: (String) -> Unit,
    onReportMessage: (String) -> Unit,
    onExportDocumentCopy: (String, String) -> Unit,
    onExportHtml: (String, String) -> Unit,
) {
    val document = state.document ?: return
    var searchVisible by remember(document.id) { mutableStateOf(state.fileSearchQuery.isNotBlank()) }
    var fileSearchText by remember(document.id) { mutableStateOf(state.fileSearchQuery) }
    var showFileSwitcher by remember { mutableStateOf(false) }
    var outlineExpanded by remember(document.id) { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var showGotoLine by remember { mutableStateOf(false) }
    var showEncoding by remember { mutableStateOf(false) }
    var showBookmarks by remember { mutableStateOf(false) }
    var showEditorActions by remember { mutableStateOf(false) }
    var menuExpanded by remember { mutableStateOf(false) }
    var pendingCloseTabId by remember { mutableStateOf<String?>(null) }
    val projectPath = state.projectEntries.firstOrNull { it.source.id == document.id }?.path
    val documentStatus = when {
        document.largeFile && document.totalBytes >= 0 -> "分段读取 · ${formatBytes(document.totalBytes)}"
        document.largeFile -> "分段读取 · 大小未知"
        state.dirty -> "未保存"
        state.editable -> "编辑中"
        else -> "只读"
    }
    val displayPath = projectPath?.takeUnless { it == document.name }
    val markdownSurfaceVisible = document.fileType.markdown && state.markdownPreview
    val markdownHeadings = state.markdownHeadings
    var markdownWebView by remember(document.id) { mutableStateOf<WebView?>(null) }

    // 文件内搜索关闭后仍留在当前文档，避免一次返回同时丢失查询上下文和阅读位置。 @author long
    BackHandler(enabled = searchVisible && state.operation == null) {
        searchVisible = false
        onClearFileSearch()
    }

    LaunchedEffect(document.id, markdownSurfaceVisible) {
        // 源码模式没有目录锚点可跳转，返回预览时从紧凑状态开始，避免目录意外挤占正文。 @author long
        if (!markdownSurfaceVisible) outlineExpanded = false
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Surface(color = MaterialTheme.colorScheme.background) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = ReaderDimens.topBarHeight)
                        .padding(horizontal = 4.dp)
                        .testTag("reader-header"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    HeaderIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "返回", onBack)
                    FileGlyph(isDirectory = false, fileType = document.fileType)
                    Column(modifier = Modifier.weight(1f).padding(start = 8.dp, end = 2.dp)) {
                        Text(
                            text = document.name,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Row(
                            modifier = Modifier.padding(top = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                "${document.fileType.displayName} · ${document.encoding.displayName}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontFamily = FontFamily.Monospace,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 168.dp),
                            )
                            ReaderStatusBadge(documentStatus, emphasized = state.dirty || state.editable)
                            if (displayPath != null) {
                                Text(
                                    text = displayPath,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f).padding(start = 6.dp),
                                )
                            }
                        }
                    }
                    HeaderIconButton(
                        Icons.Outlined.Search,
                        if (searchVisible) "关闭文件内搜索" else "文件内搜索",
                    ) {
                        searchVisible = !searchVisible
                        if (!searchVisible) onClearFileSearch()
                    }
                    Box {
                        HeaderIconButton(Icons.Outlined.MoreVert, "更多") { menuExpanded = true }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false },
                            modifier = Modifier.readerMenuSurface().testTag("reader-more-menu"),
                        ) {
                            if (!state.markdownPreview) {
                                DropdownMenuItem(
                                    text = { Text("跳转到行") },
                                    leadingIcon = { Icon(Icons.Outlined.UnfoldMore, contentDescription = null) },
                                    onClick = { menuExpanded = false; showGotoLine = true },
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
                                )
                            }
                            DropdownMenuItem(
                                text = { Text(if (state.activeReadingState?.fileBookmarked == true) "取消文件书签" else "添加文件书签") },
                                leadingIcon = {
                                    Icon(
                                        if (state.activeReadingState?.fileBookmarked == true) Icons.Outlined.BookmarkRemove else Icons.Outlined.BookmarkAdd,
                                        contentDescription = null,
                                    )
                                },
                                onClick = { menuExpanded = false; onToggleFileBookmark() },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget).testTag("toggle-file-bookmark"),
                            )
                            if (!state.markdownPreview) {
                                val lineBookmarked = state.cursorLine in state.activeReadingState?.lineBookmarks.orEmpty()
                                DropdownMenuItem(
                                    text = { Text(if (lineBookmarked) "移除第 ${state.cursorLine} 行书签" else "添加第 ${state.cursorLine} 行书签") },
                                    leadingIcon = {
                                        Icon(if (lineBookmarked) Icons.Outlined.BookmarkRemove else Icons.Outlined.BookmarkAdd, contentDescription = null)
                                    },
                                    onClick = { menuExpanded = false; onToggleLineBookmark(state.cursorLine) },
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget).testTag("toggle-line-bookmark"),
                                )
                            }
                            DropdownMenuItem(
                                text = { Text("书签列表") },
                                leadingIcon = { Icon(Icons.Outlined.Bookmarks, contentDescription = null) },
                                onClick = { menuExpanded = false; showBookmarks = true },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget).testTag("open-bookmarks"),
                            )
                            if (projectPath != null) {
                                DropdownMenuItem(
                                    text = { Text("在项目中定位") },
                                    leadingIcon = { Icon(Icons.Outlined.FolderOpen, contentDescription = null) },
                                    onClick = { menuExpanded = false; onLocateCurrentFile() },
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget).testTag("locate-current-file"),
                                )
                            }
                            DropdownMenuItem(
                                text = { Text("复制完整路径") },
                                leadingIcon = { Icon(Icons.Outlined.ContentCopy, contentDescription = null) },
                                onClick = { menuExpanded = false; onCopyFullPath(document.location.stableId) },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget).testTag("copy-full-path"),
                            )
                            DocumentCopyExportMenuItem(document) {
                                menuExpanded = false
                                onExportDocumentCopy(document.id, document.name)
                            }
                            if (document.fileType.markdown && state.markdownPreview && state.markdownHeadings.isNotEmpty()) {
                                DropdownMenuItem(
                                    text = { Text(if (outlineExpanded) "收起 Markdown 目录" else "展开 Markdown 目录") },
                                    leadingIcon = { Icon(Icons.AutoMirrored.Outlined.List, contentDescription = null) },
                                    onClick = { menuExpanded = false; outlineExpanded = !outlineExpanded },
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
                                )
                            }
                            if (document.fileType.markdown && state.markdownPreview) {
                                MarkdownExportMenuItems(
                                    preview = markdownWebView,
                                    documentName = document.name,
                                    onDismiss = { menuExpanded = false },
                                    onReportMessage = onReportMessage,
                                    onExportHtml = onExportHtml,
                                )
                            }
                            DropdownMenuItem(
                                text = { Text("文件编码：${document.encoding.displayName}") },
                                leadingIcon = { Icon(Icons.Outlined.Description, contentDescription = null) },
                                onClick = { menuExpanded = false; showEncoding = true },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
                            )
                            DropdownMenuItem(
                                text = { Text("阅读设置") },
                                leadingIcon = { Icon(Icons.Outlined.Settings, contentDescription = null) },
                                onClick = { menuExpanded = false; showSettings = true },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
                            )
                            DropdownMenuItem(
                                text = { Text(if (state.theme.isDark) "切换为亮色" else "切换为暗色") },
                                leadingIcon = {
                                    Icon(if (state.theme.isDark) Icons.Outlined.LightMode else Icons.Outlined.DarkMode, contentDescription = null)
                                },
                                onClick = { menuExpanded = false; onToggleTheme() },
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
                            )
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
            }
        }

        if (state.tabs.size > 1) {
            ReaderTabs(
                state = state,
                onSwitch = onSwitchTab,
                onClose = { tab ->
                    if (tab.dirty) pendingCloseTabId = tab.document.id else onCloseTab(tab.document.id)
                },
            )
        }

        AnimatedContent(
            targetState = searchVisible,
            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(120)) },
            label = "reader-toolbar",
        ) { searching ->
            if (searching) {
                FileSearchBar(
                    text = fileSearchText,
                    onTextChanged = { value ->
                        fileSearchText = value
                        if (value != state.fileSearchQuery &&
                            (state.fileSearchQuery.isNotEmpty() || state.fileSearchInProgress)
                        ) {
                            onClearFileSearch()
                        }
                    },
                    options = state.fileSearchOptions,
                    matchCount = if (fileSearchText == state.fileSearchQuery) state.fileSearchMatchCount else 0,
                    currentMatchIndex = if (fileSearchText == state.fileSearchQuery) state.fileSearchCurrentIndex else -1,
                    storedMatchCount = if (fileSearchText == state.fileSearchQuery) state.fileSearchMatches.size else 0,
                    searching = fileSearchText == state.fileSearchQuery && state.fileSearchInProgress,
                    error = state.fileSearchError.takeIf { fileSearchText == state.fileSearchQuery },
                    truncated = fileSearchText == state.fileSearchQuery && state.fileSearchCountTruncated,
                    scannedLines = if (fileSearchText == state.fileSearchQuery) state.fileSearchScannedLines else 0,
                    optionsEnabled = !state.markdownPreview,
                    replaceSupported = state.editable && !state.markdownPreview,
                    replaceAvailable = fileSearchText == state.fileSearchQuery &&
                        !state.fileSearchInProgress &&
                        state.fileSearchError == null &&
                        state.fileSearchMatches.isNotEmpty(),
                    onPrevious = { onSearchInFile(fileSearchText, false, state.fileSearchOptions) },
                    onNext = { onSearchInFile(fileSearchText, true, state.fileSearchOptions) },
                    onCancel = onCancelFileSearch,
                    onOptionsApplied = { options ->
                        if (fileSearchText.isNotEmpty()) onSearchInFile(fileSearchText, true, options)
                    },
                    onReplaceCurrent = onReplaceCurrent,
                    onReplaceAll = onReplaceAll,
                    onClose = { searchVisible = false; onClearFileSearch() },
                )
            } else {
                ReaderActionBar(
                    hasProject = state.projectEntries.isNotEmpty(),
                    markdown = document.fileType.markdown,
                    markdownPreview = state.markdownPreview,
                    markdownOutlineAvailable = markdownHeadings.isNotEmpty(),
                    markdownOutlineExpanded = outlineExpanded,
                    editable = state.editable,
                    dirty = state.dirty,
                    canUndo = state.canUndo,
                    canRedo = state.canRedo,
                    onOpenFileSwitcher = { showFileSwitcher = true },
                    onTogglePreview = { outlineExpanded = false; onTogglePreview() },
                    onToggleMarkdownOutline = { outlineExpanded = !outlineExpanded },
                    onToggleEditable = { onEditable(!state.editable) },
                    onUndo = onUndo,
                    onRedo = onRedo,
                    onSave = onSave,
                    onOpenEditorActions = { showEditorActions = true },
                )
            }
        }

        AnimatedVisibility(
            visible = markdownSurfaceVisible && outlineExpanded && markdownHeadings.isNotEmpty(),
            enter = expandVertically(animationSpec = tween(180)) + fadeIn(animationSpec = tween(120)),
            exit = shrinkVertically(animationSpec = tween(150)) + fadeOut(animationSpec = tween(100)),
        ) {
            MarkdownOutlinePanel(
                headings = markdownHeadings,
                onCollapse = { outlineExpanded = false },
                onHeading = { headingIndex ->
                    // 跳转后收起目录，把屏幕空间立即还给正文，同时保留工具栏入口供下一次导航。 @author long
                    outlineExpanded = false
                    onGotoHeading(headingIndex)
                },
            )
        }

        Box(modifier = Modifier.fillMaxWidth().weight(1f).testTag("reader-content-surface")) {
            // 跨文件标签切换时继续保留 Markdown WebView，避免从源码文件回到 Markdown 时白屏重建。
            MarkdownPreview(
                documentId = document.id,
                markdownText = state.draftText,
                darkTheme = state.theme.isDark,
                fontSizeSp = state.settings.fontSizeSp,
                backgroundColorArgb = state.settings.background.colorArgb(state.theme.isDark),
                sourceLine = state.currentLine,
                documentPath = projectPath ?: document.name,
                projectEntries = state.projectEntries,
                onOpenResource = onOpenEntry,
                onRequestSource = onTogglePreview,
                onReadingPositionChanged = onReadingPositionChanged,
                onWebViewReady = { markdownWebView = it },
                command = state.readerCommand,
                active = markdownSurfaceVisible,
                modifier = readerSurfaceLayer(markdownSurfaceVisible),
            )
            CodeEditorView(
                documentId = document.id,
                text = state.draftText,
                fileType = document.fileType,
                editable = state.editable,
                fontSizeSp = state.settings.fontSizeSp,
                backgroundColorArgb = state.settings.background.colorArgb(state.theme.isDark),
                wordWrap = state.settings.wordWrap,
                autoIndent = state.settings.autoIndent,
                autoClosePairs = state.settings.autoClosePairs,
                tabWidth = state.settings.tabWidth,
                indentWithTabs = state.settings.indentStyle.usesTabs,
                optimizePasteIndentation = state.settings.optimizePasteIndentation,
                command = state.readerCommand,
                onTextChanged = onTextChanged,
                onHistoryChanged = onEditorHistoryChanged,
                onReplacementCompleted = onEditorReplacementCompleted,
                onReadingPositionChanged = onReadingPositionChanged,
                onCursorPositionChanged = onCursorPositionChanged,
                modifier = if (document.fileType.markdown) {
                    readerSurfaceLayer(!state.markdownPreview)
                } else {
                    Modifier.fillMaxSize()
                },
            )
            if (document.hasMore) {
                Button(
                    onClick = onLoadMore,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(12.dp),
                ) {
                    Text("继续加载")
                }
            }
        }
    }

    if (showFileSwitcher) {
        FileSwitcherSheet(
            entries = state.projectEntries.filterNot { it.source.isDirectory },
            onDismiss = { showFileSwitcher = false },
            onOpen = { showFileSwitcher = false; onOpenEntry(it) },
        )
    }
    if (showSettings) {
        ReaderSettingsSheet(
            settings = state.settings,
            onDismiss = { showSettings = false },
            onSetFontSize = onSetFontSize,
            onSetWordWrap = onSetWordWrap,
        )
    }
    if (showGotoLine) {
        GotoLineDialog(
            onDismiss = { showGotoLine = false },
            onGoto = { showGotoLine = false; onGotoLine(it) },
        )
    }
    if (showEncoding) {
        FileEncodingSheet(
            current = document.encoding,
            onDismiss = { showEncoding = false },
            onSelected = {
                showEncoding = false
                onSetEncoding(it)
            },
        )
    }
    if (showBookmarks) {
        BookmarksSheet(
            state = state,
            onDismiss = { showBookmarks = false },
            onOpenFile = {
                showBookmarks = false
                onOpenReadingBookmark(it)
            },
            onGotoLine = {
                showBookmarks = false
                onGotoLine(it)
            },
            onRemoveFile = onRemoveFileBookmark,
            onRemoveLine = { line -> onRemoveLineBookmark(document.id, line) },
        )
    }
    if (showEditorActions) {
        EditorActionsSheet(
            editable = state.editable,
            onDismiss = { showEditorActions = false },
            onCommand = { command ->
                showEditorActions = false
                onEditorCommand(command)
            },
        )
    }
    pendingCloseTabId?.let { tabId ->
        val tab = state.tabs.firstOrNull { it.document.id == tabId }
        if (tab != null) {
            ReaderDialog(
                onDismissRequest = { pendingCloseTabId = null },
                title = "放弃未保存修改？",
                icon = Icons.Outlined.DeleteOutline,
                modifier = Modifier.testTag("unsaved-close-dialog"),
                actions = {
                    TextButton(onClick = { pendingCloseTabId = null }) { Text("继续编辑") }
                    Button(
                        onClick = { pendingCloseTabId = null; onCloseTab(tabId) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError,
                        ),
                        modifier = Modifier.testTag("discard-tab-button"),
                    ) {
                        Text("放弃并关闭")
                    }
                },
            ) {
                Text(
                    "${tab.document.name} 还有未保存内容；放弃并关闭后，对应自动草稿也会删除且无法恢复。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** 不可写来源和分段大文件只展示“另存副本”，避免用户误以为可以覆盖当前原文件。 @author long */
@Composable
internal fun DocumentCopyExportMenuItem(
    document: OpenDocument,
    onExport: () -> Unit,
) {
    if (document.canWrite && !document.largeFile) return
    DropdownMenuItem(
        text = { Text("导出原文件副本") },
        leadingIcon = { Icon(Icons.Outlined.FileCopy, contentDescription = null) },
        onClick = onExport,
        contentPadding = PaddingValues(horizontal = 12.dp),
        modifier = Modifier
            .heightIn(min = ReaderDimens.iconTouchTarget)
            .testTag("export-document-copy"),
    )
}

/** Markdown 导出动作集中在同一菜单片段，避免阅读页继续承担系统分享与打印细节。 @author long */
@Composable
private fun MarkdownExportMenuItems(
    preview: WebView?,
    documentName: String,
    onDismiss: () -> Unit,
    onReportMessage: (String) -> Unit,
    onExportHtml: (String, String) -> Unit,
) {
    DropdownMenuItem(
        text = { Text("复制渲染文本") },
        leadingIcon = { Icon(Icons.Outlined.ContentCopy, contentDescription = null) },
        enabled = preview != null,
        onClick = {
            onDismiss()
            preview?.let {
                MarkdownExportActions.copyRenderedText(it.context, it, onReportMessage)
            }
        },
        contentPadding = PaddingValues(horizontal = 12.dp),
        modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
    )
    DropdownMenuItem(
        text = { Text("导出 HTML") },
        leadingIcon = { Icon(Icons.Outlined.Description, contentDescription = null) },
        enabled = preview != null,
        onClick = {
            onDismiss()
            preview?.let {
                MarkdownExportActions.renderedHtml(it) { html ->
                    if (html.isBlank()) {
                        onReportMessage("当前预览还没有完成，暂时无法导出")
                    } else {
                        onExportHtml(documentName, html)
                    }
                }
            }
        },
        contentPadding = PaddingValues(horizontal = 12.dp),
        modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
    )
    DropdownMenuItem(
        text = { Text("分享渲染结果") },
        leadingIcon = { Icon(Icons.Outlined.Share, contentDescription = null) },
        enabled = preview != null,
        onClick = {
            onDismiss()
            preview?.let {
                MarkdownExportActions.shareRenderedHtml(it.context, it, documentName, onReportMessage)
            }
        },
        contentPadding = PaddingValues(horizontal = 12.dp),
        modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
    )
    DropdownMenuItem(
        text = { Text("导出 PDF") },
        leadingIcon = { Icon(Icons.Outlined.PictureAsPdf, contentDescription = null) },
        enabled = preview != null,
        onClick = {
            onDismiss()
            preview?.let {
                MarkdownExportActions.printRenderedMarkdown(it.context, it, documentName, onReportMessage)
            }
        },
        contentPadding = PaddingValues(horizontal = 12.dp),
        modifier = Modifier.heightIn(min = ReaderDimens.iconTouchTarget),
    )
}

/** Markdown 的两个原生阅读内核保持在同一个层叠容器中，切换时只改变可见层。 @author long */
private fun readerSurfaceLayer(visible: Boolean): Modifier = Modifier
    .fillMaxSize()
    .zIndex(if (visible) 1f else 0f)
    .alpha(if (visible) 1f else 0f)
    .then(
        if (visible) Modifier else Modifier.clearAndSetSemantics { hideFromAccessibility() },
    )

@Composable
private fun ReaderStatusBadge(text: String, emphasized: Boolean) {
    Surface(
        modifier = Modifier.padding(start = 6.dp),
        color = if (emphasized) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceContainerHighest,
        shape = CircleShape,
    ) {
        Text(
            text,
            style = MaterialTheme.typography.labelSmall,
            color = if (emphasized) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
            maxLines = 1,
        )
    }
}

@Composable
internal fun ReaderTabs(state: ReaderUiState, onSwitch: (String) -> Unit, onClose: (ReaderTabState) -> Unit) {
    val listState = rememberLazyListState()
    val activeIndex = state.tabs.indexOfFirst { it.document.id == state.activeTabId }
    LaunchedEffect(state.activeTabId, state.tabs.size) {
        // 新文件通常追加在标签栏末尾，主动滚动可避免标题已切换但活动标签仍在屏幕外。
        if (activeIndex >= 0) listState.animateScrollToItem(activeIndex)
    }
    Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(ReaderDimens.iconTouchTarget)
                .testTag("reader-tab-strip"),
            contentPadding = PaddingValues(horizontal = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            state = listState,
        ) {
            items(state.tabs, key = { it.document.id }) { tab ->
                val active = tab.document.id == state.activeTabId
                Box(
                    modifier = Modifier
                        .height(ReaderDimens.iconTouchTarget)
                        .widthIn(min = 112.dp, max = 196.dp)
                        .selectable(
                            selected = active,
                            role = Role.Tab,
                            onClick = { onSwitch(tab.document.id) },
                        )
                        .semantics {
                            stateDescription = if (active) "当前文件" else "未选中文件"
                        },
                ) {
                    // 标签的可见底板独立于 48dp 点击区域，降低阅读页占用感但不牺牲触控命中率。 @author long
                    Box(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .fillMaxWidth()
                            .height(ReaderDimens.readerTabVisualHeight)
                            .testTag(if (active) "reader-active-tab-visual" else "reader-inactive-tab-visual"),
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = if (active) MaterialTheme.colorScheme.primaryContainer else ComposeColor.Transparent,
                            shape = MaterialTheme.shapes.large,
                        ) {}
                        if (active) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .width(24.dp)
                                    .height(2.dp)
                                    .background(
                                        MaterialTheme.colorScheme.primary,
                                        RoundedCornerShape(topStart = 2.dp, topEnd = 2.dp),
                                    ),
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxSize().padding(start = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = tab.document.name,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (active) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        if (tab.dirty) {
                            Box(
                                modifier = Modifier
                                    .padding(start = 6.dp)
                                    .size(5.dp)
                                    .background(MaterialTheme.colorScheme.tertiary, CircleShape),
                            )
                        }
                        IconButton(
                            onClick = { onClose(tab) },
                            modifier = Modifier.size(ReaderDimens.iconTouchTarget),
                        ) {
                            Icon(
                                Icons.Outlined.Close,
                                contentDescription = "关闭 ${tab.document.name}",
                                tint = if (active) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(15.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun FileSearchBar(
    text: String,
    onTextChanged: (String) -> Unit,
    options: TextSearchOptions,
    matchCount: Int,
    currentMatchIndex: Int,
    storedMatchCount: Int,
    searching: Boolean,
    error: String?,
    truncated: Boolean,
    scannedLines: Int,
    optionsEnabled: Boolean,
    replaceSupported: Boolean = false,
    replaceAvailable: Boolean = false,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onCancel: () -> Unit,
    onOptionsApplied: (TextSearchOptions) -> Unit,
    onReplaceCurrent: (String) -> Unit = {},
    onReplaceAll: (String) -> Unit = {},
    onClose: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    var showOptions by remember { mutableStateOf(false) }
    var replaceVisible by remember { mutableStateOf(false) }
    var replacementText by remember { mutableStateOf("") }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }
    LaunchedEffect(replaceSupported) {
        if (!replaceSupported) replaceVisible = false
    }
    Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth().height(48.dp).padding(start = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BasicTextField(
                    value = text,
                    onValueChange = onTextChanged,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { if (text.isNotBlank() && !searching) onNext() }),
                    decorationBox = { innerTextField ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, MaterialTheme.shapes.small)
                                .background(MaterialTheme.colorScheme.surface, MaterialTheme.shapes.small)
                                .padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                Icons.Outlined.FindInPage,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.62f),
                            )
                            Box(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                                if (text.isBlank()) {
                                    Text(
                                        "文件内查找",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.52f),
                                    )
                                }
                                innerTextField()
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp)
                        .focusRequester(focusRequester)
                        .testTag("file-search-input"),
                )
                if (!searching && error == null && matchCount > 0) {
                    Text(
                        "${currentMatchIndex + 1}/$matchCount",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                } else if (!searching && error == null && text.isNotBlank() && matchCount == 0) {
                    Text(
                        "0",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }
                IconButton(
                    onClick = { showOptions = true },
                    enabled = optionsEnabled && !searching,
                ) {
                    Icon(
                        Icons.Outlined.FilterAlt,
                        contentDescription = if (optionsEnabled) "文件搜索选项" else "预览模式不支持高级搜索选项",
                        tint = if (options.activeCount > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (replaceSupported) {
                    IconButton(
                        onClick = { replaceVisible = !replaceVisible },
                        enabled = !searching,
                    ) {
                        Icon(
                            Icons.Outlined.FindReplace,
                            contentDescription = if (replaceVisible) "收起替换" else "展开替换",
                            tint = if (replaceVisible) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                IconButton(onClick = onPrevious, enabled = text.isNotBlank() && !searching) {
                    Icon(Icons.AutoMirrored.Outlined.NavigateBefore, contentDescription = "上一个")
                }
                IconButton(onClick = onNext, enabled = text.isNotBlank() && !searching) {
                    Icon(Icons.AutoMirrored.Outlined.NavigateNext, contentDescription = "下一个")
                }
                IconButton(onClick = onClose) {
                    Icon(Icons.Outlined.Close, contentDescription = "关闭搜索")
                }
            }
            AnimatedVisibility(visible = replaceSupported && replaceVisible) {
                Column(modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp, bottom = 7.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BasicTextField(
                            value = replacementText,
                            onValueChange = { replacementText = it },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                            decorationBox = { innerTextField ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .height(38.dp)
                                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, MaterialTheme.shapes.small)
                                        .background(MaterialTheme.colorScheme.surface, MaterialTheme.shapes.small)
                                        .padding(horizontal = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    if (replacementText.isEmpty()) {
                                        Text(
                                            if (options.regularExpression) "替换为（正则支持 $1）" else "替换为（留空可删除）",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.52f),
                                        )
                                    }
                                    innerTextField()
                                }
                            },
                            modifier = Modifier.weight(1f).height(38.dp).testTag("file-replace-input"),
                        )
                        TextButton(
                            onClick = { onReplaceCurrent(replacementText) },
                            enabled = replaceAvailable,
                            modifier = Modifier.testTag("replace-current-match"),
                        ) {
                            Text("替换")
                        }
                        TextButton(
                            onClick = { onReplaceAll(replacementText) },
                            enabled = replaceAvailable,
                            modifier = Modifier.testTag("replace-all-matches"),
                        ) {
                            Text("全部")
                        }
                    }
                }
            }
            if (searching || error != null || truncated) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 8.dp, bottom = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (searching) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp).testTag("file-search-progress"),
                            strokeWidth = 2.dp,
                        )
                    }
                    Text(
                        text = when {
                            error != null -> "搜索失败：$error"
                            searching && storedMatchCount > 0 -> "正在加载第 ${currentMatchIndex + 1} 个命中位置"
                            searching -> "正在扫描完整文件 · 已扫描 $scannedLines 行 · 已找到 $matchCount 处"
                            else -> "共命中 $matchCount 处，仅保留前 $storedMatchCount 个可跳转位置"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = if (searching) 7.dp else 0.dp)
                            .testTag(
                                when {
                                    error != null -> "file-search-error"
                                    searching -> "file-search-progress-text"
                                    else -> "file-search-truncated"
                                },
                            ),
                    )
                    if (searching) {
                        TextButton(onClick = onCancel, modifier = Modifier.testTag("cancel-file-search")) {
                            Text("取消")
                        }
                    }
                }
            }
        }
    }
    if (showOptions) {
        TextSearchOptionsSheet(
            options = options,
            onDismiss = { showOptions = false },
            onApply = {
                showOptions = false
                onOptionsApplied(it)
            },
        )
    }
}

@Composable
private fun TextSearchOptionsSheet(
    options: TextSearchOptions,
    onDismiss: () -> Unit,
    onApply: (TextSearchOptions) -> Unit,
) {
    var draft by remember(options) { mutableStateOf(options) }
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("file-search-options-sheet"),
    ) {
        ReaderSheetHeader(title = "文件搜索选项", icon = Icons.Outlined.FilterAlt)
        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            SearchToggleRow(
                title = "区分大小写",
                summary = "只匹配大小写完全一致的文本",
                checked = draft.caseSensitive,
                onCheckedChange = { draft = draft.copy(caseSensitive = it) },
                tag = "file-search-case-sensitive",
            )
            SearchToggleRow(
                title = "整词匹配",
                summary = "忽略嵌在其他标识符中的部分文本",
                checked = draft.wholeWord,
                onCheckedChange = { draft = draft.copy(wholeWord = it) },
                tag = "file-search-whole-word",
            )
            SearchToggleRow(
                title = "正则表达式",
                summary = "使用正则表达式匹配当前源码",
                checked = draft.regularExpression,
                onCheckedChange = { draft = draft.copy(regularExpression = it) },
                tag = "file-search-regular-expression",
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TextButton(onClick = { draft = TextSearchOptions() }, modifier = Modifier.weight(1f)) { Text("恢复默认") }
                Button(onClick = { onApply(draft) }, modifier = Modifier.weight(1f).testTag("apply-file-search-options")) {
                    Text("应用搜索选项")
                }
            }
        }
    }
}

@Composable
internal fun ReaderActionBar(
    hasProject: Boolean,
    markdown: Boolean,
    markdownPreview: Boolean,
    markdownOutlineAvailable: Boolean,
    markdownOutlineExpanded: Boolean,
    editable: Boolean,
    dirty: Boolean,
    canUndo: Boolean = false,
    canRedo: Boolean = false,
    onOpenFileSwitcher: () -> Unit,
    onTogglePreview: () -> Unit,
    onToggleMarkdownOutline: () -> Unit,
    onToggleEditable: () -> Unit,
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {},
    onSave: () -> Unit,
    onOpenEditorActions: () -> Unit = {},
) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(ReaderDimens.iconTouchTarget)
                .padding(horizontal = 2.dp)
                .testTag("reader-action-bar"),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 保存固定在最右侧；其余动作在窄屏可滚动，未保存内容始终有一个立即可达的提交入口。 @author long
            Row(
                modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (hasProject) {
                    ReaderActionButton(
                        icon = Icons.Outlined.FolderOpen,
                        contentDescription = "快速切换文件",
                        onClick = onOpenFileSwitcher,
                    )
                }
                if (markdown) {
                    ReaderActionButton(
                        icon = if (markdownPreview) Icons.Outlined.Code else Icons.Outlined.Visibility,
                        contentDescription = if (markdownPreview) "查看源码" else "预览 Markdown",
                        selected = markdownPreview,
                        stateDescription = if (markdownPreview) "当前为 Markdown 预览" else "当前为 Markdown 源码",
                        onClick = onTogglePreview,
                    )
                }
                if (markdownPreview && markdownOutlineAvailable) {
                    ReaderActionButton(
                        icon = Icons.AutoMirrored.Outlined.List,
                        contentDescription = if (markdownOutlineExpanded) "折叠 Markdown 目录" else "展开 Markdown 目录",
                        selected = markdownOutlineExpanded,
                        stateDescription = if (markdownOutlineExpanded) "目录已展开" else "目录已折叠",
                        onClick = onToggleMarkdownOutline,
                    )
                }
                ReaderActionButton(
                    icon = if (editable) Icons.Outlined.Lock else Icons.Outlined.Edit,
                    contentDescription = if (editable) "退出编辑" else "编辑",
                    selected = editable,
                    stateDescription = if (editable) "编辑已开启" else "当前为只读模式",
                    onClick = onToggleEditable,
                )
                if (!markdownPreview) {
                    ReaderActionButton(
                        icon = Icons.Outlined.EditNote,
                        contentDescription = "编辑操作",
                        stateDescription = if (editable) "可执行全部编辑操作" else "只读状态仅可选中和复制",
                        onClick = onOpenEditorActions,
                    )
                }
                if (editable && !markdownPreview) {
                    ReaderActionButton(
                        icon = Icons.AutoMirrored.Outlined.Undo,
                        contentDescription = "撤销",
                        enabled = canUndo,
                        onClick = onUndo,
                    )
                    ReaderActionButton(
                        icon = Icons.AutoMirrored.Outlined.Redo,
                        contentDescription = "重做",
                        enabled = canRedo,
                        onClick = onRedo,
                    )
                }
            }
            if (dirty) {
                ReaderActionButton(
                    icon = Icons.Outlined.Save,
                    contentDescription = "保存",
                    emphasized = true,
                    stateDescription = "存在未保存修改",
                    onClick = onSave,
                )
            }
        }
    }
}

@Composable
private fun ReaderActionButton(
    icon: ImageVector,
    contentDescription: String,
    selected: Boolean = false,
    emphasized: Boolean = false,
    enabled: Boolean = true,
    stateDescription: String? = null,
    onClick: () -> Unit,
) {
    val containerColor = when {
        emphasized -> MaterialTheme.colorScheme.primaryContainer
        selected -> MaterialTheme.colorScheme.secondaryContainer
        else -> ComposeColor.Transparent
    }
    val contentColor = when {
        emphasized -> MaterialTheme.colorScheme.onPrimaryContainer
        selected -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.76f)
    }
    IconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .size(ReaderDimens.iconTouchTarget)
            .testTag("reader-action-touch-$contentDescription")
            .semantics {
                if (stateDescription != null) this.stateDescription = stateDescription
            },
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = ComposeColor.Transparent,
            contentColor = contentColor,
            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.32f),
        ),
    ) {
        Box(
            modifier = Modifier
                .size(ReaderDimens.readerActionVisualSize)
                .background(containerColor, MaterialTheme.shapes.small)
                .testTag("reader-action-visual-$contentDescription"),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(ReaderDimens.readerActionIconSize),
            )
        }
    }
}

/** 常用编辑命令集中到一个底部面板，工具栏只保留单一入口以维持小屏信息密度。 @author long */
@Composable
internal fun EditorActionsSheet(
    editable: Boolean,
    onDismiss: () -> Unit,
    onCommand: (ReaderCommandType) -> Unit,
) {
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("editor-actions-sheet"),
    ) {
        ReaderSheetHeader(title = "编辑操作", icon = Icons.Outlined.EditNote)
        LazyColumn(
            modifier = Modifier.fillMaxWidth().heightIn(max = 520.dp).testTag("editor-actions-list"),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 24.dp),
        ) {
            item { SettingsSectionHeader("选择与剪贴板", "只读源码也可以选中当前行和复制内容") }
            item {
                EditorActionSheetRow(
                    title = "选中当前行",
                    summary = "从行首选到行尾，便于继续复制或剪切",
                    icon = Icons.Outlined.SelectAll,
                    enabled = true,
                    tag = "editor-action-select-line",
                    onClick = { onCommand(ReaderCommandType.SELECT_LINE) },
                )
            }
            item {
                EditorActionSheetRow(
                    title = "复制",
                    summary = "复制选中内容；未选择时复制当前行",
                    icon = Icons.Outlined.ContentCopy,
                    enabled = true,
                    tag = "editor-action-copy",
                    onClick = { onCommand(ReaderCommandType.COPY) },
                )
            }
            item {
                EditorActionSheetRow(
                    title = "剪切",
                    summary = if (editable) "剪切选中内容到系统剪贴板" else "进入编辑模式后可用",
                    icon = Icons.Outlined.ContentCut,
                    enabled = editable,
                    tag = "editor-action-cut",
                    onClick = { onCommand(ReaderCommandType.CUT) },
                )
            }
            item {
                EditorActionSheetRow(
                    title = "粘贴",
                    summary = if (editable) "在光标位置粘贴，并按设置优化多行缩进" else "进入编辑模式后可用",
                    icon = Icons.Outlined.ContentPaste,
                    enabled = editable,
                    tag = "editor-action-paste",
                    onClick = { onCommand(ReaderCommandType.PASTE) },
                )
            }
            item { SettingsSectionHeader("行与缩进", "修改操作会进入同一份撤销历史") }
            item {
                EditorActionSheetRow(
                    title = "删除当前行",
                    summary = if (editable) "删除完整一行，不覆盖系统剪贴板" else "进入编辑模式后可用",
                    icon = Icons.Outlined.DeleteOutline,
                    enabled = editable,
                    tag = "editor-action-delete-line",
                    onClick = { onCommand(ReaderCommandType.DELETE_LINE) },
                )
            }
            item {
                EditorActionSheetRow(
                    title = "增加缩进",
                    summary = if (editable) "按当前 Tab 宽度和缩进方式调整当前行或选中行" else "进入编辑模式后可用",
                    icon = Icons.AutoMirrored.Outlined.FormatIndentIncrease,
                    enabled = editable,
                    tag = "editor-action-indent",
                    onClick = { onCommand(ReaderCommandType.INDENT) },
                )
            }
            item {
                EditorActionSheetRow(
                    title = "减少缩进",
                    summary = if (editable) "移除选中行或当前行的一级缩进" else "进入编辑模式后可用",
                    icon = Icons.AutoMirrored.Outlined.FormatIndentDecrease,
                    enabled = editable,
                    tag = "editor-action-unindent",
                    onClick = { onCommand(ReaderCommandType.UNINDENT) },
                )
            }
        }
    }
}

@Composable
private fun EditorActionSheetRow(
    title: String,
    summary: String,
    icon: ImageVector,
    enabled: Boolean,
    tag: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
            .alpha(if (enabled) 1f else 0.5f)
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = ReaderDimens.compactRowMinHeight).padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ReaderIconBadge(icon = icon, tone = ReaderBadgeTone.SECONDARY, compact = true)
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (!enabled) Icon(Icons.Outlined.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FileSwitcherSheet(
    entries: List<ProjectTreeEntry>,
    onDismiss: () -> Unit,
    onOpen: (SourceEntry) -> Unit,
) {
    var filter by remember { mutableStateOf("") }
    val visible = entries.filter { filter.isBlank() || it.path.contains(filter, ignoreCase = true) }
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("file-switcher-sheet"),
    ) {
        ReaderSheetHeader(title = "快速切换文件", icon = Icons.Outlined.FolderOpen) {
            Text("${visible.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = FontFamily.Monospace)
        }
        OutlinedTextField(
            value = filter,
            onValueChange = { filter = it },
            label = { Text("按路径过滤") },
            singleLine = true,
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
            shape = MaterialTheme.shapes.medium,
            colors = readerOverlayTextFieldColors(),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
        )
        LazyColumn(
            modifier = Modifier.fillMaxWidth().height(440.dp),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            items(visible, key = { it.source.id }) { indexed ->
                Surface(
                    onClick = { onOpen(indexed.source) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = ReaderDimens.compactRowMinHeight)
                        .semantics(mergeDescendants = true) {
                            contentDescription = "打开 ${indexed.path}"
                        },
                    color = ComposeColor.Transparent,
                    shape = MaterialTheme.shapes.small,
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        FileGlyph(isDirectory = false, fileType = FileType.detect(indexed.source.name))
                        Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                            Text(indexed.source.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(indexed.path, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarkdownOutlinePanel(
    headings: List<MarkdownHeading>,
    onCollapse: () -> Unit,
    onHeading: (Int) -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth().testTag("markdown-outline-panel"),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        tonalElevation = 1.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(ReaderDimens.iconTouchTarget)
                    .padding(start = 12.dp, end = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    Icons.AutoMirrored.Outlined.List,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    "Markdown 目录",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 9.dp),
                )
                Text(
                    "${headings.size} 个标题",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.padding(start = 8.dp),
                )
                Spacer(Modifier.weight(1f))
                IconButton(
                    onClick = onCollapse,
                    modifier = Modifier.size(ReaderDimens.iconTouchTarget),
                ) {
                    Icon(
                        Icons.Outlined.ExpandMore,
                        contentDescription = "收起目录面板",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 220.dp)
                    .testTag("markdown-outline-list"),
                contentPadding = PaddingValues(vertical = 4.dp),
            ) {
                items(headings, key = { it.index }) { heading ->
                    val horizontalIndent = (12 + (heading.level - 1) * 12).coerceAtMost(60).dp
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = ReaderDimens.iconTouchTarget)
                            .clickable { onHeading(heading.index) }
                            .testTag("markdown-outline-heading-${heading.index}")
                            .semantics(mergeDescendants = true) {
                                contentDescription = "跳转到 H${heading.level} ${heading.title}"
                            }
                            .padding(start = horizontalIndent, end = 12.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            "H${heading.level}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.width(28.dp),
                        )
                        Text(
                            heading.title,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarksSheet(
    state: ReaderUiState,
    onDismiss: () -> Unit,
    onOpenFile: (ReadingDocumentState) -> Unit,
    onGotoLine: (Int) -> Unit,
    onRemoveFile: (String) -> Unit,
    onRemoveLine: (Int) -> Unit,
) {
    val fileBookmarks = state.fileBookmarks
    val lineBookmarks = state.activeReadingState?.lineBookmarks.orEmpty()
    val totalBookmarks = fileBookmarks.size + lineBookmarks.size
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("bookmarks-sheet"),
    ) {
        ReaderSheetHeader(title = "书签", icon = Icons.Outlined.Bookmarks) {
            Text(
                "$totalBookmarks",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = FontFamily.Monospace,
            )
        }
        LazyColumn(
            modifier = Modifier.fillMaxWidth().heightIn(max = 500.dp),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            if (totalBookmarks == 0) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 36.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(Icons.Outlined.Bookmarks, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "还没有书签",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 10.dp),
                        )
                    }
                }
            }
            if (fileBookmarks.isNotEmpty()) {
                item { BookmarkSectionTitle("文件书签") }
                items(fileBookmarks, key = { "file-${it.documentId}" }) { bookmark ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = ReaderDimens.compactRowMinHeight),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onOpenFile(bookmark) }
                                .testTag("file-bookmark-${bookmark.documentId}")
                                .semantics(mergeDescendants = true) {
                                    contentDescription = "打开文件书签 ${bookmark.documentName}"
                                }
                                .padding(horizontal = 8.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            FileGlyph(isDirectory = false, fileType = FileType.detect(bookmark.documentName))
                            Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
                                Text(
                                    bookmark.documentName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    "上次阅读到第 ${bookmark.lastViewedLine} 行",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                )
                            }
                        }
                        IconButton(
                            onClick = { onRemoveFile(bookmark.documentId) },
                            modifier = Modifier.testTag("remove-file-bookmark-${bookmark.documentId}"),
                        ) {
                            Icon(Icons.Outlined.BookmarkRemove, contentDescription = "移除 ${bookmark.documentName} 文件书签")
                        }
                    }
                }
            }
            if (lineBookmarks.isNotEmpty()) {
                item { BookmarkSectionTitle("当前文件行书签") }
                items(lineBookmarks, key = { "line-$it" }) { line ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = ReaderDimens.compactRowMinHeight),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onGotoLine(line) }
                                .testTag("line-bookmark-$line")
                                .semantics(mergeDescendants = true) {
                                    contentDescription = "跳转到第 $line 行书签"
                                }
                                .padding(horizontal = 10.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Outlined.UnfoldMore, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                "第 $line 行",
                                style = MaterialTheme.typography.bodyMedium,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.padding(start = 12.dp),
                            )
                        }
                        IconButton(
                            onClick = { onRemoveLine(line) },
                            modifier = Modifier.testTag("remove-line-bookmark-$line"),
                        ) {
                            Icon(Icons.Outlined.BookmarkRemove, contentDescription = "移除第 $line 行书签")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarkSectionTitle(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 16.dp, bottom = 6.dp),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReaderSettingsSheet(
    settings: ReaderSettings,
    onDismiss: () -> Unit,
    onSetFontSize: (Float) -> Unit,
    onSetWordWrap: (Boolean) -> Unit,
) {
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("reader-settings-sheet"),
    ) {
        ReaderSheetHeader(title = "阅读设置", icon = Icons.Outlined.Settings)
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp)) {
            Row(modifier = Modifier.fillMaxWidth().padding(top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("字体大小", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                Text("${settings.fontSizeSp.toInt()} sp", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontFamily = FontFamily.Monospace)
            }
            Slider(
                value = settings.fontSizeSp,
                onValueChange = onSetFontSize,
                valueRange = 11f..24f,
                steps = 12,
                thumb = { ReaderSliderThumb() },
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text("源码自动换行", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    Text("长行不再需要横向滚动", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = settings.wordWrap, onCheckedChange = onSetWordWrap)
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FileEncodingSheet(
    current: TextEncoding,
    onDismiss: () -> Unit,
    onSelected: (TextEncoding) -> Unit,
) {
    ReaderBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("file-encoding-sheet"),
    ) {
        ReaderSheetHeader(title = "文件编码", icon = Icons.Outlined.Description) {
            Text(
                current.displayName,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontFamily = FontFamily.Monospace,
            )
        }
        LazyColumn(
            modifier = Modifier.fillMaxWidth().heightIn(max = 460.dp),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 24.dp),
        ) {
            items(TextEncoding.entries, key = TextEncoding::name) { encoding ->
                Surface(
                    onClick = { onSelected(encoding) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = ReaderDimens.compactRowMinHeight)
                        .testTag("encoding-${encoding.name}"),
                    color = if (encoding == current) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        ComposeColor.Transparent
                    },
                    shape = MaterialTheme.shapes.small,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            encoding.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = if (encoding == current) FontWeight.SemiBold else FontWeight.Normal,
                            modifier = Modifier.weight(1f),
                        )
                        if (encoding == current) {
                            Text(
                                "当前",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GotoLineDialog(onDismiss: () -> Unit, onGoto: (Int) -> Unit) {
    var lineText by remember { mutableStateOf("") }
    val line = lineText.toIntOrNull()
    ReaderDialog(
        onDismissRequest = onDismiss,
        title = "跳转到行",
        icon = Icons.Outlined.UnfoldMore,
        modifier = Modifier.testTag("goto-line-dialog"),
        actions = {
            TextButton(onClick = onDismiss) { Text("取消") }
            Button(onClick = { onGoto(requireNotNull(line)) }, enabled = line != null && line > 0) { Text("跳转") }
        },
    ) {
        OutlinedTextField(
            value = lineText,
            onValueChange = { lineText = it.filter(Char::isDigit).take(8) },
            label = { Text("行号") },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            colors = readerOverlayTextFieldColors(),
            modifier = Modifier.fillMaxWidth().testTag("goto-line-input"),
        )
    }
}

@Composable
private fun ThemeToggleButton(darkTheme: Boolean, onToggleTheme: () -> Unit) {
    HeaderIconButton(
        icon = if (darkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
        contentDescription = if (darkTheme) "切换为亮色主题" else "切换为暗色主题",
        onClick = onToggleTheme,
    )
}

@Composable
internal fun ReaderOperationOverlay(operation: ReaderOperationState, onCancel: () -> Unit) {
    Surface(
        color = ComposeColor.Black.copy(alpha = 0.48f),
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) awaitPointerEvent()
                }
            }
            .testTag("operation-overlay"),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = MaterialTheme.shapes.large,
                tonalElevation = 6.dp,
                modifier = Modifier.padding(horizontal = 28.dp).widthIn(max = 380.dp).fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ReaderIconBadge(
                            icon = when (operation.kind) {
                                ReaderOperationKind.GIT -> Icons.Outlined.Sync
                                ReaderOperationKind.EXPORT -> Icons.Outlined.FileCopy
                                ReaderOperationKind.GENERAL, ReaderOperationKind.INDEX -> Icons.Outlined.HourglassTop
                            },
                            tone = ReaderBadgeTone.PRIMARY,
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                operation.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.testTag("operation-title"),
                            )
                            operation.detail?.let { detail ->
                                Text(
                                    detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 2.dp).testTag("operation-detail"),
                                )
                            }
                        }
                    }

                    if (operation.progressPercent != null) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("当前阶段", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(
                                "${operation.progressPercent}%",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        LinearProgressIndicator(
                            progress = { operation.progressPercent / 100f },
                            modifier = Modifier.fillMaxWidth().testTag("operation-progress"),
                        )
                    } else {
                        LinearProgressIndicator(
                            modifier = Modifier.fillMaxWidth().testTag("operation-progress"),
                        )
                    }

                    if (operation.cancellable) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = onCancel, modifier = Modifier.testTag("operation-cancel")) {
                                Text("取消")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun GitCloneDialog(onDismiss: () -> Unit, onClone: (String) -> Unit) {
    var url by remember { mutableStateOf("") }
    val normalizedUrl = url.trim()
    val validUrl = remember(normalizedUrl) { GitRepositoryAddress.isValid(normalizedUrl) }
    val invalidUrl = normalizedUrl.isNotEmpty() && !validUrl
    ReaderDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("git-clone-dialog"),
        title = "克隆 Git 仓库",
        icon = Icons.Outlined.CloudDownload,
        actions = {
            TextButton(onClick = onDismiss, modifier = Modifier.testTag("git-clone-cancel")) {
                Text("取消")
            }
            Button(
                onClick = { onClone(normalizedUrl) },
                enabled = validUrl,
                modifier = Modifier.testTag("git-clone-confirm"),
            ) {
                Icon(Icons.Outlined.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("开始克隆")
            }
        },
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                "输入公开仓库的 HTTPS 地址。克隆完成后会以仓库名称保存，并可在项目页获取最新代码。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            OutlinedTextField(
                value = url,
                onValueChange = { url = it },
                label = { Text("仓库地址") },
                placeholder = { Text("https://github.com/owner/repository.git") },
                supportingText = {
                    Text(if (invalidUrl) "请输入完整的公开 HTTPS Git 地址" else "固定显示 5 行，长地址会自动换行")
                },
                isError = invalidUrl,
                minLines = 5,
                maxLines = 5,
                textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                shape = MaterialTheme.shapes.medium,
                colors = readerOverlayTextFieldColors(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { if (validUrl) onClone(normalizedUrl) }),
                modifier = Modifier.fillMaxWidth().testTag("git-url-input"),
            )
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun CreateFileDialog(
    onDismiss: () -> Unit,
    onCreate: (String, NewFileTemplate) -> Unit,
) {
    var selectedTemplate by remember { mutableStateOf(NewFileTemplate.default) }
    var name by remember { mutableStateOf(TextFieldValue(NewFileTemplate.default.defaultName)) }
    var nameTouched by remember { mutableStateOf(false) }
    var typeMenuExpanded by remember { mutableStateOf(false) }
    val normalizedName = name.text.trim()
    val completedName = if (normalizedName.isBlank()) {
        ""
    } else {
        selectedTemplate.ensureExtension(normalizedName)
    }
    val validationError = if (normalizedName.isBlank()) {
        "请输入文件名"
    } else {
        runCatching { normalizeNewFileName(completedName, selectedTemplate) }.exceptionOrNull()?.message
    }
    val validName = completedName.isNotBlank() && validationError == null
    ReaderDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.testTag("create-file-dialog"),
        title = "新增文件",
        icon = Icons.Outlined.Add,
        actions = {
            TextButton(onClick = onDismiss, modifier = Modifier.testTag("create-file-cancel")) {
                Text("取消")
            }
            Button(
                onClick = { onCreate(completedName, selectedTemplate) },
                enabled = validName,
                modifier = Modifier.testTag("create-file-confirm"),
            ) {
                Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("创建并打开")
            }
        },
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                "选择一个起点，CodeReader 会把文件名、语法高亮和初始模板一起准备好。",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            CreateFileStepHeader(
                step = "1",
                title = "选择文件类型",
                summary = "决定扩展名、语法高亮和初始模板",
            )
            ExposedDropdownMenuBox(
                expanded = typeMenuExpanded,
                onExpandedChange = { typeMenuExpanded = !typeMenuExpanded },
                modifier = Modifier.fillMaxWidth(),
            ) {
                OutlinedTextField(
                    value = selectedTemplate.displayName,
                    onValueChange = {},
                    readOnly = true,
                    singleLine = true,
                    label = { Text("文件类型") },
                    supportingText = { Text("将生成：${selectedTemplate.defaultName}") },
                    leadingIcon = { Icon(Icons.Outlined.Code, contentDescription = null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(typeMenuExpanded) },
                    shape = MaterialTheme.shapes.medium,
                    colors = readerOverlayTextFieldColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = ReaderDimens.dialogFieldMinHeight)
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        .testTag("create-file-type"),
                )
                ExposedDropdownMenu(
                    expanded = typeMenuExpanded,
                    onDismissRequest = { typeMenuExpanded = false },
                    modifier = Modifier.readerMenuSurface().heightIn(max = 380.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .heightIn(max = 380.dp)
                            .verticalScroll(rememberScrollState()),
                    ) {
                        var previousCategory: String? = null
                        NewFileTemplate.options.forEach { option ->
                            if (previousCategory != option.category) {
                                previousCategory = option.category
                                Text(
                                    option.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                )
                            }
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(
                                            option.displayName,
                                            fontWeight = if (option == selectedTemplate) FontWeight.SemiBold else FontWeight.Normal,
                                        )
                                        Text(
                                            option.defaultName,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                },
                                onClick = {
                                    typeMenuExpanded = false
                                    selectedTemplate = option
                                    val current = name.text.trim()
                                    val nextName = if (!nameTouched || current.isBlank()) {
                                        option.defaultName
                                    } else {
                                        option.ensureExtension(current.substringBeforeLast('.', current))
                                    }
                                    name = TextFieldValue(nextName)
                                },
                                modifier = Modifier.heightIn(min = ReaderDimens.compactRowMinHeight),
                            )
                        }
                    }
                }
            }
            CreateFileStepHeader(
                step = "2",
                title = "确认文件名",
            )
            OutlinedTextField(
                value = name,
                onValueChange = { value ->
                    // 首次编辑默认文件名时兼容不同输入法的插入策略，避免把新文本拼接到 README.md 前后。 @author long
                    val defaultName = selectedTemplate.defaultName
                    val nextText = if (!nameTouched && name.text == defaultName) {
                        when {
                            value.text.startsWith(defaultName) -> value.text.removePrefix(defaultName)
                            value.text.endsWith(defaultName) -> value.text.removeSuffix(defaultName)
                            else -> value.text
                        }
                    } else {
                        value.text
                    }
                    nameTouched = true
                    name = value.copy(text = nextText, selection = TextRange(nextText.length))
                },
                label = { Text("文件名") },
                placeholder = { Text(selectedTemplate.defaultName) },
                supportingText = {
                    Text(validationError ?: "最终文件名：$completedName")
                },
                isError = validationError != null,
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                colors = readerOverlayTextFieldColors(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (validName) onCreate(completedName, selectedTemplate)
                }),
                leadingIcon = { Icon(Icons.Outlined.Description, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = ReaderDimens.dialogFieldMinHeight)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused && !nameTouched && name.text.isNotBlank()) {
                            name = name.copy(selection = TextRange(0, name.text.length))
                        }
                    }
                    .testTag("create-file-name"),
            )
            CreateFileStepHeader(
                step = "3",
                title = "模板预览",
            )
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth().testTag("create-file-template-preview"),
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            completedName.ifBlank { selectedTemplate.defaultName },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            selectedTemplate.fileType.displayName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 12.dp),
                        )
                    }
                    Text(
                        selectedTemplate.content.ifBlank { "（纯文本文件，正文为空）" },
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 6,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun CreateFileStepHeader(step: String, title: String, summary: String? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            shape = CircleShape,
            modifier = Modifier.size(24.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(step, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.labelLarge)
            summary?.let {
                Text(
                    it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun readerOverlayTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    errorContainerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.32f),
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
)

private fun persistUri(context: android.content.Context, uri: Uri) {
    runCatching {
        context.contentResolver.takePersistableUriPermission(
            uri,
            Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
        )
    }
}

private fun formatBytes(bytes: Long): String = when {
    bytes >= 1024 * 1024 -> "%.1f MB".format(bytes / (1024.0 * 1024.0))
    bytes >= 1024 -> "%.1f KB".format(bytes / 1024.0)
    else -> "$bytes B"
}

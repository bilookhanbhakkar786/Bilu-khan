package com.example.ui.screens.principal

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AcademicCalculators
import com.example.data.model.TeacherInvitation
import com.example.data.model.TeacherInviteLinks
import com.example.data.model.TeacherPermissions
import com.example.data.model.TeacherProfile
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.SectionCard
import com.example.ui.components.StatusPill
import com.example.ui.theme.AbsentRed
import com.example.ui.theme.AbsentRedBg
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PresentGreen
import com.example.ui.theme.PresentGreenBg
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SkySoft
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberBg
import com.example.ui.viewmodel.HubUiState
import com.example.ui.viewmodel.HubViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TeachersAndApprovalsScreen(
    state: HubUiState,
    viewModel: HubViewModel
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var showInviteDialog by remember { mutableStateOf(false) }
    var editingTeacher by remember { mutableStateOf<TeacherProfile?>(null) }
    var assigningTeacher by remember { mutableStateOf<TeacherProfile?>(null) }
    var removingTeacher by remember { mutableStateOf<TeacherProfile?>(null) }
    var deletingInvite by remember { mutableStateOf<TeacherInvitation?>(null) }
    var copiedNotice by remember { mutableStateOf<String?>(null) }

    val schoolName = state.school?.name ?: "BL School Hub"
    val schoolCode = state.school?.schoolCode.orEmpty()

    fun shareCredentials(inv: TeacherInvitation) {
        val shareText = TeacherInviteLinks.buildCredentialShareMessage(
            schoolName,
            schoolCode,
            inv.username.orEmpty().ifBlank { inv.inviteCode },
            inv.accessPassword.orEmpty().ifBlank { inv.inviteCode }
        )
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Teacher Login Credentials — $schoolName")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Share Teacher Credentials"))
    }

    fun copyCredentials(inv: TeacherInvitation) {
        val usernameVal = inv.username.orEmpty().ifBlank { inv.inviteCode }
        val shareText = TeacherInviteLinks.buildCredentialShareMessage(
            schoolName,
            schoolCode,
            usernameVal,
            inv.accessPassword.orEmpty().ifBlank { inv.inviteCode }
        )
        clipboard.setText(AnnotatedString(shareText))
        copiedNotice = "Teacher credentials copied ($usernameVal)! Paste it on WhatsApp or any messaging app."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.widthIn(max = 880.dp)) {
            Button(
                onClick = {
                    copiedNotice = null
                    showInviteDialog = true
                },
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("invite_teacher_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Add Teacher (Username & Password)")
            }

            if (copiedNotice != null) {
                Spacer(Modifier.height(10.dp))
                Surface(
                    color = PresentGreenBg,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = copiedNotice!!,
                        color = PresentGreen,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            val createdInvite = state.lastCreatedTeacherInvite
            if (createdInvite != null) {
                Spacer(Modifier.height(12.dp))
                SectionCard(
                    title = "Teacher Login Credentials Ready",
                    trailing = {
                        TextButton(onClick = { viewModel.clearLastCreatedTeacherInvite() }) {
                            Text("Dismiss")
                        }
                    }
                ) {
                    Text(
                        text = "Give this Teacher Username and Password to your teacher. When they select Teacher in BL School Hub, they sign in with these credentials and Gmail to join $schoolName.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = SkySoft,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Username: ${createdInvite.username.orEmpty().ifBlank { createdInvite.inviteCode }}",
                                style = MaterialTheme.typography.titleMedium,
                                color = NavyPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Password: ${createdInvite.accessPassword.orEmpty().ifBlank { createdInvite.inviteCode }}",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { shareCredentials(createdInvite) },
                            modifier = Modifier.weight(1f).testTag("share_teacher_invite_whatsapp")
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Share on WhatsApp / Apps")
                        }
                        OutlinedButton(
                            onClick = { copyCredentials(createdInvite) },
                            modifier = Modifier.testTag("copy_teacher_invite_link")
                        ) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Copy Credentials")
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            val visibleInvitations = state.teacherInvitations.filter {
                (it.status == "pending" || it.status == "accepted") &&
                    (it.authType == "credentials" || !it.username.isNullOrBlank())
            }
            if (visibleInvitations.isNotEmpty()) {
                SectionCard(title = "Teacher Login Credentials (${visibleInvitations.size})") {
                    visibleInvitations.forEach { inv ->
                        val isPending = inv.status == "pending"
                        val displayName = when {
                            inv.fullName.isNotBlank() && !inv.fullName.startsWith("Teacher (") -> "${inv.fullName} (@${inv.username})"
                            else -> "Teacher: @${inv.username}"
                        }
                        val subtitleParts = "Username: ${inv.username} • Password: ${inv.accessPassword ?: inv.inviteCode}"

                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(displayName, style = MaterialTheme.typography.titleSmall)
                                Text(subtitleParts, style = MaterialTheme.typography.bodySmall)
                            }
                            StatusPill(
                                label = if (isPending) "READY" else "JOINED",
                                textColor = if (isPending) WarningAmber else PresentGreen,
                                backgroundColor = if (isPending) WarningAmberBg else PresentGreenBg
                            )
                            if (isPending) {
                                IconButton(
                                    onClick = { shareCredentials(inv) },
                                    modifier = Modifier.testTag("share_invite_${inv.inviteCode}")
                                ) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share Credentials", tint = RoyalBlue)
                                }
                                IconButton(
                                    onClick = { copyCredentials(inv) },
                                    modifier = Modifier.testTag("copy_invite_${inv.inviteCode}")
                                ) {
                                    Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy Credentials", tint = NavyPrimary)
                                }
                            }
                            IconButton(
                                onClick = { deletingInvite = inv },
                                modifier = Modifier.testTag("delete_teacher_invite_${inv.inviteCode}")
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete Teacher Credentials", tint = AbsentRed)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
            }

            Text(
                text = "School Teachers (${state.teachers.size})",
                style = MaterialTheme.typography.titleMedium,
                color = NavyPrimary
            )
            Spacer(Modifier.height(8.dp))

            if (state.teachers.isEmpty()) {
                EmptyStateCard(
                    icon = Icons.Rounded.Badge,
                    title = "No teachers joined yet",
                    description = "Tap 'Add Teacher (Username & Password)' above to create login credentials for your teachers."
                )
            } else {
                state.teachers.forEach { teacher ->
                    val assignments = state.teacherAssignments.filter { it.teacherProfileId == teacher.id }
                    SectionCard(modifier = Modifier.padding(vertical = 5.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(teacher.fullName, style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                                Text("${teacher.email} • ${teacher.phone.ifBlank { "No phone" }}", style = MaterialTheme.typography.bodySmall)
                                Text("Joined: ${AcademicCalculators.formatDisplayDate(teacher.joiningDate)}", style = MaterialTheme.typography.labelSmall)
                            }
                            StatusPill(
                                label = if (teacher.isActive) "Active" else "Deactivated",
                                textColor = if (teacher.isActive) PresentGreen else AbsentRed,
                                backgroundColor = if (teacher.isActive) PresentGreenBg else AbsentRedBg
                            )
                        }
                        if (assignments.isNotEmpty()) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Assigned: " + assignments.joinToString { a ->
                                    val sec = state.sections.find { it.id == a.sectionId }
                                    val cls = state.classes.find { it.id == sec?.classId }
                                    "${cls?.name.orEmpty()}-${sec?.name.orEmpty()} (${a.subject})"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = RoyalBlue
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedButton(onClick = { assigningTeacher = teacher }) {
                                Text("Assign Class")
                            }
                            Button(onClick = { editingTeacher = teacher }) {
                                Text("Permissions")
                            }
                            OutlinedButton(
                                onClick = { removingTeacher = teacher },
                                modifier = Modifier.testTag("remove_teacher_${teacher.id}")
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = null, tint = AbsentRed)
                                Spacer(Modifier.width(4.dp))
                                Text("Remove", color = AbsentRed)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showInviteDialog) {
        CreateTeacherCredentialsDialog(
            onDismiss = { showInviteDialog = false },
            onCreateCredentials = { name, email, phone, username, password, perms ->
                viewModel.inviteTeacherWithCredentials(name, email, phone, username, password, perms)
                showInviteDialog = false
            }
        )
    }

    if (editingTeacher != null) {
        EditTeacherPermissionsDialog(
            teacher = editingTeacher!!,
            onDismiss = { editingTeacher = null },
            onSave = { isActive, perms ->
                viewModel.updateTeacherPermissions(editingTeacher!!, isActive, perms)
                editingTeacher = null
            }
        )
    }

    if (assigningTeacher != null) {
        AssignTeacherSectionDialog(
            state = state,
            teacher = assigningTeacher!!,
            onDismiss = { assigningTeacher = null },
            onAssign = { secId, subject ->
                viewModel.assignTeacherToSection(assigningTeacher!!.id, secId, subject)
                assigningTeacher = null
            }
        )
    }

    if (removingTeacher != null) {
        val t = removingTeacher!!
        AlertDialog(
            onDismissRequest = { removingTeacher = null },
            title = { Text("Remove Teacher?") },
            text = {
                Text("Removing ${t.fullName} will delete their teacher profile, clear their class assignments, and immediately revoke their school access.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.removeTeacher(t)
                        removingTeacher = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AbsentRed)
                ) {
                    Text("Remove Teacher")
                }
            },
            dismissButton = { TextButton(onClick = { removingTeacher = null }) { Text("Cancel") } }
        )
    }

    if (deletingInvite != null) {
        val inv = deletingInvite!!
        AlertDialog(
            onDismissRequest = { deletingInvite = null },
            title = { Text("Delete Teacher Credentials?") },
            text = {
                Text(
                    if (inv.status == "accepted") {
                        "These credentials for ${inv.fullName} (@${inv.username}) were already used to join. Deleting them will also remove that teacher's profile and revoke their school access."
                    } else {
                        "Delete teacher login credentials for @${inv.username}?"
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteTeacherInvitation(inv)
                        deletingInvite = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AbsentRed)
                ) {
                    Text("Delete")
                }
            },
            dismissButton = { TextButton(onClick = { deletingInvite = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun CreateTeacherCredentialsDialog(
    onDismiss: () -> Unit,
    onCreateCredentials: (String, String, String, String, String, TeacherPermissions) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("teacher.${(100..999).random()}") }
    var password by remember { mutableStateOf("Pass${(1000..9999).random()}") }
    var validationError by remember { mutableStateOf<String?>(null) }
    var perms by remember { mutableStateOf(TeacherPermissions()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create Teacher Username & Password") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    text = "Create a dedicated Teacher Username and Password. Teachers cannot create accounts on their own — they sign in using only the credentials you provide.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it.filter { c -> c.isLetterOrDigit() || c == '.' || c == '_' || c == '-' }.take(40)
                            validationError = null
                        },
                        label = { Text("Teacher Username (e.g. ali.science)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("dialog_teacher_username_input")
                    )
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(
                        onClick = { username = "teacher.${(100..999).random()}" }
                    ) {
                        Text("New")
                    }
                }
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it.take(100)
                            validationError = null
                        },
                        label = { Text("Teacher Password") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("dialog_teacher_password_input")
                    )
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(
                        onClick = { password = "Pass${(1000..9999).random()}" }
                    ) {
                        Text("New")
                    }
                }

                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(120) },
                    label = { Text("Teacher Full Name (Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("dialog_teacher_name_input")
                )
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it.take(160) },
                    label = { Text("Restrict to Email (Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("dialog_teacher_email_input")
                )
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it.take(40) },
                    label = { Text("Phone Number (Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("dialog_teacher_phone_input")
                )

                if (validationError != null) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = validationError!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(Modifier.height(10.dp))
                PermissionSwitches(perms) { perms = it }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val cleanUser = username.trim().removePrefix("@").trim().lowercase()
                    val cleanPass = password.trim()
                    if (cleanUser.length < 3) {
                        validationError = "Username must be at least 3 characters."
                        return@Button
                    }
                    if (cleanUser.length > 40) {
                        validationError = "Username must be 40 characters or fewer."
                        return@Button
                    }
                    if (cleanPass.length < 4) {
                        validationError = "Password must be at least 4 characters."
                        return@Button
                    }
                    if (cleanPass.length > 100) {
                        validationError = "Password must be 100 characters or fewer."
                        return@Button
                    }
                    onCreateCredentials(name.trim(), email.trim(), phone.trim(), cleanUser, cleanPass, perms)
                },
                modifier = Modifier.testTag("confirm_create_teacher_invite")
            ) {
                Text("Create Teacher Login")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun EditTeacherPermissionsDialog(
    teacher: TeacherProfile,
    onDismiss: () -> Unit,
    onSave: (Boolean, TeacherPermissions) -> Unit
) {
    var isActive by remember { mutableStateOf(teacher.isActive) }
    var perms by remember { mutableStateOf(teacher.permissions) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("${teacher.fullName} Permissions") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Account Active", style = MaterialTheme.typography.titleSmall)
                    Switch(checked = isActive, onCheckedChange = { isActive = it })
                }
                Spacer(Modifier.height(8.dp))
                PermissionSwitches(perms) { perms = it }
            }
        },
        confirmButton = { Button(onClick = { onSave(isActive, perms) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun PermissionSwitches(perms: TeacherPermissions, onChange: (TeacherPermissions) -> Unit) {
    val rows = listOf(
        Triple("View Students", perms.viewStudents) { v: Boolean -> perms.copy(viewStudents = v) },
        Triple("Add / Edit Students", perms.editStudents) { v: Boolean -> perms.copy(editStudents = v) },
        Triple("Mark Attendance", perms.markAttendance) { v: Boolean -> perms.copy(markAttendance = v) },
        Triple("Edit Attendance", perms.editAttendance) { v: Boolean -> perms.copy(editAttendance = v) },
        Triple("Create Tests", perms.createTests) { v: Boolean -> perms.copy(createTests = v) },
        Triple("Enter Marks", perms.enterMarks) { v: Boolean -> perms.copy(enterMarks = v) },
        Triple("Publish Class Announcements", perms.publishAnnouncements) { v: Boolean -> perms.copy(publishAnnouncements = v) },
        Triple("View Reports", perms.viewReports) { v: Boolean -> perms.copy(viewReports = v) }
    )
    rows.forEach { (label, checked, updater) ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Checkbox(checked = checked, onCheckedChange = { onChange(updater(it)) })
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AssignTeacherSectionDialog(
    state: HubUiState,
    teacher: TeacherProfile,
    onDismiss: () -> Unit,
    onAssign: (String, String) -> Unit
) {
    var selectedSectionId by remember { mutableStateOf(state.sessionSections.firstOrNull()?.id.orEmpty()) }
    var subject by remember { mutableStateOf("Mathematics") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Assign ${teacher.fullName}") },
        text = {
            Column {
                Text("Select Class & Section", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    state.sessionSections.forEach { sec ->
                        val cls = state.classes.find { it.id == sec.classId }?.name.orEmpty()
                        FilterChip(
                            selected = selectedSectionId == sec.id,
                            onClick = { selectedSectionId = sec.id },
                            label = { Text("$cls ${sec.name}") }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(onClick = { if (selectedSectionId.isNotBlank()) onAssign(selectedSectionId, subject) }) { Text("Assign") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

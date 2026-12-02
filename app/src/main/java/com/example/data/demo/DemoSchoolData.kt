package com.example.data.demo

import com.example.data.model.AcademicCalculators
import com.example.data.model.AcademicSession
import com.example.data.model.AdminDashboardStats
import com.example.data.model.AnnouncementComment
import com.example.data.model.AnnouncementPost
import com.example.data.model.AppNotification
import com.example.data.model.AppVisit
import com.example.data.model.AttendanceEditEntry
import com.example.data.model.AttendanceRecord
import com.example.data.model.AttendanceSession
import com.example.data.model.ClassFeeDrive
import com.example.data.model.ClassSection
import com.example.data.model.DailyTrafficBucket
import com.example.data.model.HomeworkItem
import com.example.data.model.School
import com.example.data.model.SchoolAdminSummary
import com.example.data.model.SchoolClass
import com.example.data.model.StudentCredential
import com.example.data.model.StudentRecord
import com.example.data.model.TeacherAssignment
import com.example.data.model.TeacherInvitation
import com.example.data.model.TeacherPermissions
import com.example.data.model.TeacherProfile
import com.example.data.model.TestExam
import com.example.data.model.TestResult
import com.example.data.model.TimetableSlot
import com.example.data.model.UserProfile
import com.example.data.model.UserRole
import com.example.data.repository.SchoolWorkspaceBundle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

object DemoSchoolData {
    const val DEMO_USER_ID = "demo_admin_uid"
    const val DEMO_SCHOOL_ID = "demo_school_01"
    const val DEMO_USERNAME = "admin"
    const val DEMO_PASSWORD = "admin"
    const val DEMO_USER_EMAIL = "admin@blschoolhub.demo"

    val demoUser = UserProfile(
        id = DEMO_USER_ID,
        userId = DEMO_USER_ID,
        fullName = "Administrator (Demo Principal)",
        email = DEMO_USER_EMAIL,
        phone = "+92 300 1234567",
        accountIntent = UserRole.PRINCIPAL.dbValue,
        activeSchoolId = DEMO_SCHOOL_ID,
        pinnedSchoolIds = listOf(DEMO_SCHOOL_ID)
    )

    var demoSchool = School(
        id = DEMO_SCHOOL_ID,
        schoolCode = "BL-DEMO-01",
        ownerId = DEMO_USER_ID,
        name = "Beacon Light Model Academy (Demo)",
        schoolType = "Private",
        address = "Jinnah Campus, Model Town",
        city = "Lahore",
        contactNumber = "+92 300 1234567",
        email = "info@blschoolhub.demo",
        description = "Complete school management demo environment for Google Play Console review and testing all modules.",
        establishedYear = 2012,
        website = "https://beaconlight.edu.pk",
        isPublic = true,
        memberUids = listOf(DEMO_USER_ID, "demo_t1", "demo_t2", "demo_t3"),
        staffUids = listOf(DEMO_USER_ID, "demo_t1", "demo_t2", "demo_t3")
    )

    private val sessionsList = mutableListOf(
        AcademicSession(
            id = "demo_sess_curr",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            name = "2025-2026",
            startDate = "01-04-2025",
            endDate = "31-03-2026",
            isCurrent = true,
            staffUids = listOf(DEMO_USER_ID),
            memberUids = listOf(DEMO_USER_ID)
        ),
        AcademicSession(
            id = "demo_sess_prev",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            name = "2024-2025",
            startDate = "01-04-2024",
            endDate = "31-03-2025",
            isCurrent = false,
            staffUids = listOf(DEMO_USER_ID),
            memberUids = listOf(DEMO_USER_ID)
        )
    )

    private val classesList = mutableListOf(
        SchoolClass(id = "demo_cls_pg", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "Playgroup", description = "Early Childhood"),
        SchoolClass(id = "demo_cls_nur", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "Nursery", description = "Kindergarten Prep"),
        SchoolClass(id = "demo_cls_kg", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "KG", description = "Senior Kindergarten"),
        SchoolClass(id = "demo_cls_1", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "1st", description = "Primary School"),
        SchoolClass(id = "demo_cls_9", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "9th", description = "Matric Part 1"),
        SchoolClass(id = "demo_cls_10", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", name = "10th", description = "Matric Part 2")
    )

    private val sectionsList = mutableListOf(
        ClassSection(id = "demo_sec_10a", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", classId = "demo_cls_10", name = "A", description = "Science Group"),
        ClassSection(id = "demo_sec_10b", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", classId = "demo_cls_10", name = "B", description = "Computer Science Group"),
        ClassSection(id = "demo_sec_9a", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", classId = "demo_cls_9", name = "A", description = "Biology & Chemistry"),
        ClassSection(id = "demo_sec_9b", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", classId = "demo_cls_9", name = "B", description = "General Arts")
    )

    private val teachersList = mutableListOf(
        TeacherProfile(
            id = "demo_t1",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            userId = "demo_t1",
            fullName = "Sir Muhammad Tariq",
            email = "tariq.math@blschoolhub.demo",
            phone = "0300-1112233",
            joiningDate = "15-08-2020",
            isActive = true,
            permissions = TeacherPermissions()
        ),
        TeacherProfile(
            id = "demo_t2",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            userId = "demo_t2",
            fullName = "Ms. Sana Khan",
            email = "sana.english@blschoolhub.demo",
            phone = "0300-2223344",
            joiningDate = "10-01-2021",
            isActive = true,
            permissions = TeacherPermissions()
        ),
        TeacherProfile(
            id = "demo_t3",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            userId = "demo_t3",
            fullName = "Sir Bilal Ahmed",
            email = "bilal.science@blschoolhub.demo",
            phone = "0300-3334455",
            joiningDate = "05-03-2022",
            isActive = true,
            permissions = TeacherPermissions()
        )
    )

    private val teacherAssignmentsList = mutableListOf(
        TeacherAssignment(id = "demo_asgn_1", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", teacherProfileId = "demo_t1", sectionId = "demo_sec_10a", subject = "Mathematics"),
        TeacherAssignment(id = "demo_asgn_2", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", teacherProfileId = "demo_t2", sectionId = "demo_sec_10a", subject = "English"),
        TeacherAssignment(id = "demo_asgn_3", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", teacherProfileId = "demo_t3", sectionId = "demo_sec_9a", subject = "Physics")
    )

    private val teacherInvitationsList = mutableListOf(
        TeacherInvitation(
            id = "TCH-992201",
            schoolId = DEMO_SCHOOL_ID,
            schoolName = "Beacon Light Model Academy (Demo)",
            schoolOwnerId = DEMO_USER_ID,
            inviteCode = "TCH-992201",
            fullName = "Mr. Asad Ali",
            email = "asad.urdu@demo.pk",
            phone = "0300-4445566",
            status = "pending",
            invitedBy = DEMO_USER_ID,
            authType = "credentials",
            username = "asad.urdu",
            usernameLower = "asad.urdu",
            accessPassword = "Pass2026"
        )
    )

    private val studentCredentialsList = mutableListOf(
        StudentCredential(
            id = "demo.students",
            username = "demo.students",
            usernameLower = "demo.students",
            accessPassword = "Stu2026",
            schoolId = DEMO_SCHOOL_ID,
            schoolName = "Beacon Light Model Academy (Demo)",
            schoolOwnerId = DEMO_USER_ID,
            status = "active",
            createdBy = DEMO_USER_ID
        )
    )

    private val studentsList = mutableListOf(
        StudentRecord(
            id = "demo_stu_1",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            studentCode = "STU-1001",
            rollNumber = "1",
            fullName = "Zain Ali",
            fatherName = "Tariq Ali",
            gender = "Male",
            parentName = "Tariq Ali",
            parentContact = "0300-9876541",
            address = "House 14, Street 2, Model Town, Lahore",
            admissionDate = "01-04-2024",
            status = "active"
        ),
        StudentRecord(
            id = "demo_stu_2",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            studentCode = "STU-1002",
            rollNumber = "2",
            fullName = "Hamza Raza",
            fatherName = "Raza Khan",
            gender = "Male",
            parentName = "Raza Khan",
            parentContact = "0300-9876542",
            address = "Block C, Faisal Town, Lahore",
            admissionDate = "01-04-2024",
            status = "active"
        ),
        StudentRecord(
            id = "demo_stu_3",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            studentCode = "STU-1003",
            rollNumber = "3",
            fullName = "Usman Tariq",
            fatherName = "Tariq Mahmood",
            gender = "Male",
            parentName = "Tariq Mahmood",
            parentContact = "0300-9876543",
            address = "Johar Town, Lahore",
            admissionDate = "02-04-2024",
            status = "active"
        ),
        StudentRecord(
            id = "demo_stu_4",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_9",
            sectionId = "demo_sec_9a",
            studentCode = "STU-0901",
            rollNumber = "1",
            fullName = "Amina Bibi",
            fatherName = "Muhammad Amin",
            gender = "Female",
            parentName = "Muhammad Amin",
            parentContact = "0300-9876544",
            address = "Gulberg III, Lahore",
            admissionDate = "01-04-2025",
            status = "active"
        ),
        StudentRecord(
            id = "demo_stu_5",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_9",
            sectionId = "demo_sec_9a",
            studentCode = "STU-0902",
            rollNumber = "2",
            fullName = "Fatima Noor",
            fatherName = "Noor Hassan",
            gender = "Female",
            parentName = "Noor Hassan",
            parentContact = "0300-9876545",
            address = "Garden Town, Lahore",
            admissionDate = "01-04-2025",
            status = "active"
        ),
        StudentRecord(
            id = "demo_stu_6",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_9",
            sectionId = "demo_sec_9a",
            studentCode = "STU-0903",
            rollNumber = "3",
            fullName = "Muhammad Bilal",
            fatherName = "Bilal Hussain",
            gender = "Male",
            parentName = "Bilal Hussain",
            parentContact = "0300-9876546",
            address = "Wapda Town, Lahore",
            admissionDate = "03-04-2025",
            status = "active"
        )
    )

    private val todayFormatted = SimpleDateFormat("dd-MM-yyyy", Locale.US).format(Date())

    private val attendanceSessionsList = mutableListOf(
        AttendanceSession(
            id = "demo_att_sess_1",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            attendanceDate = todayFormatted,
            subject = "Morning",
            sessionSlot = "Morning",
            teacherId = DEMO_USER_ID,
            teacherName = "Principal"
        ),
        AttendanceSession(
            id = "demo_att_sess_2",
            schoolId = DEMO_SCHOOL_ID,
            schoolOwnerId = DEMO_USER_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            attendanceDate = todayFormatted,
            subject = "Mathematics",
            sessionSlot = "Lecture 1",
            teacherId = "demo_t1",
            teacherName = "Sir Muhammad Tariq"
        )
    )

    private val attendanceRecordsList = mutableListOf(
        AttendanceRecord(id = "demo_att_sess_1_demo_stu_1", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_1", studentId = "demo_stu_1", status = "present"),
        AttendanceRecord(id = "demo_att_sess_1_demo_stu_2", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_1", studentId = "demo_stu_2", status = "present"),
        AttendanceRecord(id = "demo_att_sess_1_demo_stu_3", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_1", studentId = "demo_stu_3", status = "absent"),
        AttendanceRecord(id = "demo_att_sess_2_demo_stu_1", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_2", studentId = "demo_stu_1", status = "present"),
        AttendanceRecord(id = "demo_att_sess_2_demo_stu_2", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_2", studentId = "demo_stu_2", status = "leave", note = "Application submitted"),
        AttendanceRecord(id = "demo_att_sess_2_demo_stu_3", schoolId = DEMO_SCHOOL_ID, attendanceSessionId = "demo_att_sess_2", studentId = "demo_stu_3", status = "absent")
    )

    private val testsList = mutableListOf(
        TestExam(
            id = "demo_test_1",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            name = "Midterm Mathematics Examination",
            subject = "Mathematics",
            testDate = todayFormatted,
            totalMarks = 100.0,
            passingMarks = 40.0,
            description = "Algebra, Quadratic Equations, and Geometry",
            status = "submitted",
            createdBy = DEMO_USER_ID
        ),
        TestExam(
            id = "demo_test_2",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_9",
            sectionId = "demo_sec_9a",
            name = "Monthly Physics Quiz",
            subject = "Physics",
            testDate = todayFormatted,
            totalMarks = 50.0,
            passingMarks = 20.0,
            description = "Kinematics & Dynamics",
            status = "submitted",
            createdBy = "demo_t3"
        )
    )

    private val testResultsList = mutableListOf(
        TestResult(id = "demo_test_1_demo_stu_1", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_1", studentId = "demo_stu_1", obtainedMarks = 94.0, percentage = 94.0, grade = "A+", passed = true, rank = 1),
        TestResult(id = "demo_test_1_demo_stu_2", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_1", studentId = "demo_stu_2", obtainedMarks = 82.0, percentage = 82.0, grade = "A", passed = true, rank = 2),
        TestResult(id = "demo_test_1_demo_stu_3", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_1", studentId = "demo_stu_3", obtainedMarks = 65.0, percentage = 65.0, grade = "B", passed = true, rank = 3),
        TestResult(id = "demo_test_2_demo_stu_4", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_2", studentId = "demo_stu_4", obtainedMarks = 46.0, percentage = 92.0, grade = "A+", passed = true, rank = 1),
        TestResult(id = "demo_test_2_demo_stu_5", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_2", studentId = "demo_stu_5", obtainedMarks = 38.0, percentage = 76.0, grade = "B", passed = true, rank = 2),
        TestResult(id = "demo_test_2_demo_stu_6", schoolId = DEMO_SCHOOL_ID, testId = "demo_test_2", studentId = "demo_stu_6", obtainedMarks = 18.0, percentage = 36.0, grade = "F", passed = false, rank = 3)
    )

    private val announcementsList = mutableListOf(
        AnnouncementPost(
            id = "demo_ann_1",
            schoolId = DEMO_SCHOOL_ID,
            scope = "school",
            category = "Announcement",
            title = "Welcome to Academic Session 2025-2026",
            body = "Classes will commence on Monday according to the revised timetable. All students are advised to wear clean uniforms and bring textbooks.",
            allowComments = true,
            likesCount = 18,
            publisherId = DEMO_USER_ID,
            publisherName = "Principal Office"
        ),
        AnnouncementPost(
            id = "demo_ann_2",
            schoolId = DEMO_SCHOOL_ID,
            scope = "school",
            category = "Event",
            title = "Annual Sports Gala & Awards Ceremony",
            body = "Inter-house cricket, football, and athletic competitions will be held next Friday. Students interested in participation should register with their class teachers.",
            allowComments = true,
            likesCount = 25,
            publisherId = DEMO_USER_ID,
            publisherName = "Principal Office"
        )
    )

    private val timetablesList = mutableListOf(
        TimetableSlot(id = "demo_tt_1", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", sectionId = "demo_sec_10a", dayOfWeek = "Monday", startTime = "08:00", endTime = "08:45", subject = "Mathematics", teacherName = "Sir Muhammad Tariq", roomNumber = "Room 101"),
        TimetableSlot(id = "demo_tt_2", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", sectionId = "demo_sec_10a", dayOfWeek = "Monday", startTime = "08:45", endTime = "09:30", subject = "English", teacherName = "Ms. Sana Khan", roomNumber = "Room 101"),
        TimetableSlot(id = "demo_tt_3", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", sectionId = "demo_sec_10a", dayOfWeek = "Monday", startTime = "09:30", endTime = "10:15", subject = "Physics", teacherName = "Sir Bilal Ahmed", roomNumber = "Lab 1"),
        TimetableSlot(id = "demo_tt_4", schoolId = DEMO_SCHOOL_ID, sessionId = "demo_sess_curr", sectionId = "demo_sec_9a", dayOfWeek = "Monday", startTime = "08:00", endTime = "08:45", subject = "Biology", teacherName = "Sir Bilal Ahmed", roomNumber = "Room 91")
    )

    private val homeworkList = mutableListOf(
        HomeworkItem(
            id = "demo_hw_1",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            sectionId = "demo_sec_10a",
            subject = "Mathematics",
            title = "Exercise 4.2 - Quadratic Equations",
            instructions = "Solve Questions 1 through 8 in neat homework notebooks.",
            dueDate = todayFormatted,
            teacherName = "Sir Muhammad Tariq"
        ),
        HomeworkItem(
            id = "demo_hw_2",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            sectionId = "demo_sec_10a",
            subject = "English",
            title = "Essay: Benefits of Science & Technology",
            instructions = "Write a 250-word essay covering introduction, advantages, and conclusion.",
            dueDate = todayFormatted,
            teacherName = "Ms. Sana Khan"
        )
    )

    private val classFeesList = mutableListOf(
        ClassFeeDrive(
            id = "demo_fee_1",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            title = "Annual Function & Sports Gala Contribution",
            description = "Participation contribution for ceremony stage, awards, and sports kit",
            amountText = "Rs. 500",
            feeDate = todayFormatted,
            paidStudentIds = listOf("demo_stu_1", "demo_stu_3"),
            paidDetails = mapOf("demo_stu_1" to "Cash - Paid on $todayFormatted", "demo_stu_3" to "Online - Paid on $todayFormatted"),
            createdByName = "Principal"
        ),
        ClassFeeDrive(
            id = "demo_fee_2",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = "demo_sess_curr",
            classId = "demo_cls_10",
            sectionId = "demo_sec_10a",
            title = "Monthly Tuition Fee - Current Month",
            description = "Standard academic monthly tuition fee",
            amountText = "Rs. 2,500",
            feeDate = todayFormatted,
            paidStudentIds = listOf("demo_stu_1"),
            paidDetails = mapOf("demo_stu_1" to "Paid via Bank Challan"),
            createdByName = "Principal"
        )
    )

    private val notificationsList = mutableListOf(
        AppNotification(
            id = "demo_notif_1",
            schoolId = DEMO_SCHOOL_ID,
            title = "Welcome to Demo Mode",
            message = "All school modules (Classes, Students, Teachers, Attendance, Exams, Fees, Timetables) are fully unlocked for review.",
            category = "notice",
            isRead = false
        ),
        AppNotification(
            id = "demo_notif_2",
            schoolId = DEMO_SCHOOL_ID,
            title = "Annual Sports Gala Announced",
            message = "Annual Sports Gala schedule has been published.",
            category = "notice",
            isRead = false
        )
    )

    fun getBundle(): SchoolWorkspaceBundle {
        return SchoolWorkspaceBundle(
            school = demoSchool,
            sessions = sessionsList.toList(),
            classes = classesList.toList(),
            sections = sectionsList.toList(),
            teachers = teachersList.toList(),
            teacherInvitations = teacherInvitationsList.toList(),
            studentCredentials = studentCredentialsList.toList(),
            principalInvitations = emptyList(),
            teacherRequests = emptyList(),
            teacherAssignments = teacherAssignmentsList.toList(),
            students = studentsList.toList(),
            studentRequests = emptyList(),
            attendanceSessions = attendanceSessionsList.toList(),
            attendanceRecords = attendanceRecordsList.toList(),
            tests = testsList.toList(),
            testResults = testResultsList.toList(),
            announcements = announcementsList.toList(),
            timetables = timetablesList.toList(),
            homework = homeworkList.toList(),
            classFees = classFeesList.toList(),
            notifications = notificationsList.toList()
        )
    }

    fun addAcademicSession(name: String, startDate: String, endDate: String, isCurrent: Boolean): AcademicSession {
        if (isCurrent) {
            for (i in sessionsList.indices) {
                sessionsList[i] = sessionsList[i].copy(isCurrent = false)
            }
        }
        val newSession = AcademicSession(
            id = "demo_sess_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            name = name.trim(),
            startDate = startDate.trim(),
            endDate = endDate.trim(),
            isCurrent = isCurrent
        )
        sessionsList.add(newSession)
        return newSession
    }

    fun addClassWithSection(sessionId: String, className: String, sectionName: String, description: String?): ClassSection {
        var cls = classesList.find { it.sessionId == sessionId && it.name.equals(className.trim(), ignoreCase = true) }
        if (cls == null) {
            cls = SchoolClass(
                id = "demo_cls_${UUID.randomUUID().toString().take(6)}",
                schoolId = DEMO_SCHOOL_ID,
                sessionId = sessionId,
                name = className.trim()
            )
            classesList.add(cls)
        }
        val sec = ClassSection(
            id = "demo_sec_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            classId = cls.id,
            name = sectionName.trim(),
            description = description.orEmpty()
        )
        sectionsList.add(sec)
        return sec
    }

    fun saveStudent(
        existingId: String?,
        sessionId: String,
        classId: String,
        sectionId: String,
        rollNumber: String,
        fullName: String,
        fatherName: String,
        parentContact: String,
        address: String,
        gender: String
    ): StudentRecord {
        if (existingId != null) {
            val idx = studentsList.indexOfFirst { it.id == existingId }
            if (idx != -1) {
                val updated = studentsList[idx].copy(
                    sessionId = sessionId,
                    classId = classId,
                    sectionId = sectionId,
                    rollNumber = rollNumber.trim(),
                    fullName = fullName.trim(),
                    fatherName = fatherName.trim(),
                    parentContact = parentContact.trim(),
                    address = address.trim(),
                    gender = gender
                )
                studentsList[idx] = updated
                return updated
            }
        }
        val newStu = StudentRecord(
            id = "demo_stu_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            classId = classId,
            sectionId = sectionId,
            studentCode = "STU-${(1000..9999).random()}",
            rollNumber = rollNumber.trim(),
            fullName = fullName.trim(),
            fatherName = fatherName.trim(),
            parentContact = parentContact.trim(),
            address = address.trim(),
            admissionDate = todayFormatted,
            gender = gender,
            status = "active"
        )
        studentsList.add(newStu)
        return newStu
    }

    fun deleteStudent(studentId: String) {
        studentsList.removeAll { it.id == studentId }
        attendanceRecordsList.removeAll { it.studentId == studentId }
        testResultsList.removeAll { it.studentId == studentId }
    }

    fun saveAttendance(
        existingSessionId: String?,
        sessionId: String,
        classId: String,
        sectionId: String,
        date: String,
        subject: String,
        slot: String,
        statusByStudentId: Map<String, String>
    ): AttendanceSession {
        val targetSession = if (existingSessionId != null) {
            val idx = attendanceSessionsList.indexOfFirst { it.id == existingSessionId }
            if (idx != -1) {
                val updated = attendanceSessionsList[idx].copy(
                    attendanceDate = date,
                    subject = subject,
                    sessionSlot = slot
                )
                attendanceSessionsList[idx] = updated
                updated
            } else {
                AttendanceSession(
                    id = existingSessionId,
                    schoolId = DEMO_SCHOOL_ID,
                    sessionId = sessionId,
                    classId = classId,
                    sectionId = sectionId,
                    attendanceDate = date,
                    subject = subject,
                    sessionSlot = slot,
                    teacherName = "Principal"
                ).also { attendanceSessionsList.add(it) }
            }
        } else {
            val newSess = AttendanceSession(
                id = "demo_att_${UUID.randomUUID().toString().take(6)}",
                schoolId = DEMO_SCHOOL_ID,
                sessionId = sessionId,
                classId = classId,
                sectionId = sectionId,
                attendanceDate = date,
                subject = subject,
                sessionSlot = slot,
                teacherName = "Principal"
            )
            attendanceSessionsList.add(newSess)
            newSess
        }

        statusByStudentId.forEach { (stuId, status) ->
            val recId = "${targetSession.id}_$stuId"
            val idx = attendanceRecordsList.indexOfFirst { it.id == recId || (it.attendanceSessionId == targetSession.id && it.studentId == stuId) }
            if (idx != -1) {
                attendanceRecordsList[idx] = attendanceRecordsList[idx].copy(status = status)
            } else {
                attendanceRecordsList.add(
                    AttendanceRecord(
                        id = recId,
                        schoolId = DEMO_SCHOOL_ID,
                        attendanceSessionId = targetSession.id,
                        studentId = stuId,
                        status = status
                    )
                )
            }
        }
        return targetSession
    }

    fun saveClassFeeDrive(
        existingFeeId: String?,
        sessionId: String,
        classId: String,
        sectionId: String,
        title: String,
        description: String,
        amountText: String,
        feeDate: String
    ): ClassFeeDrive {
        if (existingFeeId != null) {
            val idx = classFeesList.indexOfFirst { it.id == existingFeeId }
            if (idx != -1) {
                val updated = classFeesList[idx].copy(
                    sessionId = sessionId,
                    classId = classId,
                    sectionId = sectionId,
                    title = title.trim(),
                    description = description.trim(),
                    amountText = amountText.trim(),
                    feeDate = feeDate.trim()
                )
                classFeesList[idx] = updated
                return updated
            }
        }
        val newFee = ClassFeeDrive(
            id = "demo_fee_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            classId = classId,
            sectionId = sectionId,
            title = title.trim(),
            description = description.trim(),
            amountText = amountText.trim(),
            feeDate = feeDate.trim(),
            createdByName = "Principal"
        )
        classFeesList.add(newFee)
        return newFee
    }

    fun toggleFeePaid(feeId: String, studentId: String, markPaid: Boolean): ClassFeeDrive? {
        val idx = classFeesList.indexOfFirst { it.id == feeId }
        if (idx == -1) return null
        val cur = classFeesList[idx]
        val newPaidList = if (markPaid) {
            (cur.paidStudentIds + studentId).distinct()
        } else {
            cur.paidStudentIds.filter { it != studentId }
        }
        val newDetails = cur.paidDetails.toMutableMap()
        if (markPaid) {
            newDetails[studentId] = "Marked paid on $todayFormatted"
        } else {
            newDetails.remove(studentId)
        }
        val updated = cur.copy(paidStudentIds = newPaidList, paidDetails = newDetails)
        classFeesList[idx] = updated
        return updated
    }

    fun createTest(
        sessionId: String,
        classId: String,
        sectionId: String,
        name: String,
        subject: String,
        testDate: String,
        totalMarks: Double,
        passingMarks: Double,
        description: String
    ): TestExam {
        val test = TestExam(
            id = "demo_test_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            classId = classId,
            sectionId = sectionId,
            name = name.trim(),
            subject = subject.trim(),
            testDate = testDate.trim(),
            totalMarks = totalMarks,
            passingMarks = passingMarks,
            description = description.trim(),
            status = "submitted",
            createdBy = DEMO_USER_ID
        )
        testsList.add(test)
        return test
    }

    fun saveTestResults(test: TestExam, marksByStudentId: Map<String, Double>): List<TestResult> {
        val ranked = AcademicCalculators.buildRankedResults(test, marksByStudentId, DEMO_USER_ID)
        ranked.forEach { res ->
            val docId = "${test.id}_${res.studentId}"
            val idx = testResultsList.indexOfFirst { it.id == docId || (it.testId == test.id && it.studentId == res.studentId) }
            val item = res.copy(id = docId, schoolId = DEMO_SCHOOL_ID)
            if (idx != -1) {
                testResultsList[idx] = item
            } else {
                testResultsList.add(item)
            }
        }
        return ranked
    }

    fun createAnnouncement(title: String, body: String, category: String): AnnouncementPost {
        val post = AnnouncementPost(
            id = "demo_ann_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            scope = "school",
            category = category.trim().ifBlank { "Announcement" },
            title = title.trim(),
            body = body.trim(),
            likesCount = 0,
            allowComments = true,
            publisherId = DEMO_USER_ID,
            publisherName = "Principal Office"
        )
        announcementsList.add(0, post)
        return post
    }

    fun toggleLike(announcementId: String): Int {
        val idx = announcementsList.indexOfFirst { it.id == announcementId }
        if (idx == -1) return 0
        val cur = announcementsList[idx]
        val updated = cur.copy(likesCount = cur.likesCount + 1)
        announcementsList[idx] = updated
        return updated.likesCount
    }

    fun createTimetableSlot(
        sessionId: String,
        sectionId: String,
        dayOfWeek: String,
        subject: String,
        startTime: String,
        endTime: String,
        teacherName: String,
        roomNumber: String
    ): TimetableSlot {
        val slot = TimetableSlot(
            id = "demo_tt_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            sectionId = sectionId,
            dayOfWeek = dayOfWeek,
            subject = subject.trim(),
            startTime = startTime.trim(),
            endTime = endTime.trim(),
            teacherName = teacherName.trim(),
            roomNumber = roomNumber.trim()
        )
        timetablesList.add(slot)
        return slot
    }

    fun deleteTimetableSlot(slotId: String) {
        timetablesList.removeAll { it.id == slotId }
    }

    fun createHomework(
        sessionId: String,
        sectionId: String,
        subject: String,
        title: String,
        instructions: String,
        dueDate: String
    ): HomeworkItem {
        val hw = HomeworkItem(
            id = "demo_hw_${UUID.randomUUID().toString().take(6)}",
            schoolId = DEMO_SCHOOL_ID,
            sessionId = sessionId,
            sectionId = sectionId,
            subject = subject.trim(),
            title = title.trim(),
            instructions = instructions.trim(),
            dueDate = dueDate.trim(),
            teacherName = "Principal"
        )
        homeworkList.add(0, hw)
        return hw
    }

    fun deleteHomework(homeworkId: String) {
        homeworkList.removeAll { it.id == homeworkId }
    }

    fun inviteTeacher(fullName: String, email: String, phone: String, perms: TeacherPermissions): TeacherInvitation {
        val code = "TCH-${(100000..999999).random()}"
        val inv = TeacherInvitation(
            id = code,
            schoolId = DEMO_SCHOOL_ID,
            schoolName = demoSchool.name,
            schoolOwnerId = DEMO_USER_ID,
            email = email.trim(),
            emailLower = email.trim().lowercase(),
            fullName = fullName.trim().ifBlank { "Teacher ($code)" },
            phone = phone.trim(),
            inviteCode = code,
            permissions = perms,
            status = "pending",
            invitedBy = DEMO_USER_ID
        )
        teacherInvitationsList.add(inv)
        return inv
    }

    fun inviteTeacherWithCredentials(
        fullName: String,
        email: String,
        phone: String,
        username: String,
        accessPassword: String,
        perms: TeacherPermissions
    ): TeacherInvitation {
        val code = "TCH-${(100000..999999).random()}"
        val inv = TeacherInvitation(
            id = code,
            schoolId = DEMO_SCHOOL_ID,
            schoolName = demoSchool.name,
            schoolOwnerId = DEMO_USER_ID,
            email = email.trim(),
            emailLower = email.trim().lowercase(),
            fullName = fullName.trim().ifBlank { "Teacher ($username)" },
            phone = phone.trim(),
            inviteCode = code,
            permissions = perms,
            status = "pending",
            invitedBy = DEMO_USER_ID,
            authType = "credentials",
            username = username.trim().removePrefix("@"),
            usernameLower = username.trim().removePrefix("@").lowercase(),
            accessPassword = accessPassword.trim()
        )
        teacherInvitationsList.add(inv)
        return inv
    }

    fun saveStudentCredential(
        existingUsernameLower: String?,
        newUsername: String,
        accessPassword: String
    ): StudentCredential {
        val cleanUser = newUsername.trim().removePrefix("@")
        val lower = cleanUser.lowercase()
        val cred = StudentCredential(
            id = lower,
            username = cleanUser,
            usernameLower = lower,
            accessPassword = accessPassword.trim(),
            schoolId = DEMO_SCHOOL_ID,
            schoolName = demoSchool.name,
            schoolOwnerId = DEMO_USER_ID,
            status = "active",
            createdBy = DEMO_USER_ID
        )
        if (!existingUsernameLower.isNullOrBlank()) {
            studentCredentialsList.removeAll { it.usernameLower == existingUsernameLower }
        }
        studentCredentialsList.removeAll { it.usernameLower == lower }
        studentCredentialsList.add(0, cred)
        return cred
    }

    fun deleteStudentCredential(usernameLower: String) {
        studentCredentialsList.removeAll { it.usernameLower == usernameLower }
    }

    fun updateSchoolProfile(name: String, schoolType: String, address: String, city: String, phone: String, email: String, desc: String, year: Int?): School {
        demoSchool = demoSchool.copy(
            name = name.trim().ifBlank { demoSchool.name },
            schoolType = schoolType,
            address = address.trim(),
            city = city.trim(),
            contactNumber = phone.trim(),
            email = email.trim(),
            description = desc.trim(),
            establishedYear = year ?: demoSchool.establishedYear
        )
        return demoSchool
    }

    fun toggleSchoolVisibility(isPublic: Boolean): School {
        demoSchool = demoSchool.copy(isPublic = isPublic)
        return demoSchool
    }

    fun getAdminDashboardStats(): AdminDashboardStats {
        return AdminDashboardStats(
            lastSyncedDisplay = "Just now (Demo Live Mode)",
            totalVisits = 1485,
            uniqueVisitors = 342,
            todayVisits = 68,
            last7DaysVisits = 430,
            last30DaysVisits = 1485,
            todayDateLabel = todayFormatted,
            peakHourLabel = "10:00 AM - 11:00 AM",
            dailyTraffic = listOf(
                DailyTrafficBucket("12-11", "20261112", 54, 28),
                DailyTrafficBucket("13-11", "20261113", 62, 33),
                DailyTrafficBucket("14-11", "20261114", 48, 26),
                DailyTrafficBucket("15-11", "20261115", 39, 21),
                DailyTrafficBucket("16-11", "20261116", 75, 41),
                DailyTrafficBucket("17-11", "20261117", 84, 46),
                DailyTrafficBucket("18-11", "20261118", 68, 38)
            ),
            totalUsers = 124,
            principalUsersCount = 28,
            teacherUsersCount = 42,
            studentUsersCount = 54,
            visitsByRole = mapOf("principal" to 580, "teacher" to 420, "student" to 485),
            totalSchools = 1,
            publicSchoolsCount = 1,
            schoolsByType = mapOf("Private" to 1),
            totalTeachers = teachersList.size,
            totalStudents = studentsList.size,
            totalClasses = classesList.size,
            totalSections = sectionsList.size,
            totalAttendanceSessions = attendanceSessionsList.size,
            totalTests = testsList.size,
            totalAnnouncements = announcementsList.size,
            totalPendingRequests = 0,
            totalTeacherInvites = teacherInvitationsList.size,
            totalPrincipalInvites = 0,
            schoolSummaries = listOf(
                SchoolAdminSummary(
                    school = demoSchool,
                    isPublicListed = true,
                    ownerName = "Administrator (Demo Principal)",
                    ownerEmail = DEMO_USER_EMAIL,
                    teachersCount = teachersList.size,
                    studentsCount = studentsList.size,
                    classesCount = classesList.size,
                    sectionsCount = sectionsList.size,
                    attendanceSessionsCount = attendanceSessionsList.size,
                    testsCount = testsList.size,
                    announcementsCount = announcementsList.size,
                    pendingTeacherRequestsCount = 0,
                    pendingStudentRequestsCount = 0
                )
            ),
            users = listOf(demoUser)
        )
    }
}

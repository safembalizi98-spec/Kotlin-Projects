fun main() {
    // 1. Create the database object
    val database = SchoolDatabase()
    try {
        // 2. Create a class
        val classId = database.addClass("Grade 5 Blue")

        // 3. Register a subject
        val mathematicsId = database.addSubject("Mathematics")
        val englishId = database.addSubject("English")

        // 4. Register a learner
        database.addStudent(101, "Amina", classId)
        database.addStudent(102, "Brian", classId)
        database.addStudent(103, "Carol", classId)

        // 5. Create an academic term
        val termId = database.addTerm("Term 1", 2026)

        // 6. Create an assessment
        val mathematicsAssessmentId = database.createAssessment(
            classId, mathematicsId, termId, "Midterm", 100, "2026-11-02"
        )
        val englishAssessmentId = database.createAssessment(
            classId, englishId, termId, "Midterm", 100, "2026-11-02"
        )

        // 7. Record the learner's marks
        database.recordMark(mathematicsAssessmentId, 101, 80.0)
        database.recordMark(mathematicsAssessmentId, 102, 45.0)
        database.recordMark(mathematicsAssessmentId, 103, 65.0)

        database.recordMark(englishAssessmentId, 101, 75.0)
        database.recordMark(englishAssessmentId, 102, 55.0)
        database.recordMark(englishAssessmentId, 103, 90.0)

        // 8. Display registered learners
        println("\nREGISTERED LEARNERS")
        database.displayStudents()

        // 9. Display subjects
        println("\nREGISTERED SUBJECTS")
        database.displaySubjects()

        // 10. Display Mathematics report
        println("\n========== MATHEMATICS REPORT ==========")
        database.displayAssessmentReport(mathematicsAssessmentId)

        // 11. Display English report
        println("\n========== ENGLISH REPORT ==========")
        database.displayAssessmentReport(englishAssessmentId)

        val assessmentIds = listOf(mathematicsAssessmentId, englishAssessmentId)

        val performances = database.getStudentPerformance(
            classId = classId,
            assessmentIds = assessmentIds
        )
        displayClassRanking(performances)

        val subjectAverages = database.getSubjectAverages(
            classId = classId,
            assessmentIds = assessmentIds
        )
        displaySubjectAverages(subjectAverages)

        displayLearnersNeedingSupport(performances)

        // ==========================================
        // 12. NEW: Apply Weights & View Weighted Report
        // ==========================================
        println("\n========== APPLYING ASSESSMENT WEIGHTS ==========")
        // Let's say Mathematics is weighted heavier (1.5) than English (1.0)
        database.setAssessmentWeight(mathematicsAssessmentId, 1.5)
        database.setAssessmentWeight(englishAssessmentId, 1.0)
        println("Weights updated: Mathematics (1.5), English (1.0)")

        // 13. Display Weighted Performance Report
        val weightedPerformances = database.getWeightedPerformance(
            classId = classId,
            assessmentIds = assessmentIds
        )
        displayWeightedReport(weightedPerformances)

    } finally {
        // 14. Close the database connection
        database.close()
    }
}
data class StudentPerformance (
    val admissionNumber: Int,
    val name: String,
    val average: Double,
    val grade: String,
    val subjectsRecorded: Int
)

fun calculateGrade(average: Double): String {
    return when {
        average >= 80 -> "A"
        average >= 70 -> "B"
        average >= 60 -> "C"
        average >= 50 -> "D"
        else -> "E"
    }
}

fun displayClassRanking (
    performance: List<StudentPerformance>
){
    if (performance.isEmpty()) {
        println("No recorded marks are available for this report.")
        return
    }

    println(" \n=================== CLASS RANKING =================")
    println("%-6s %-25s %-12s %-8s".format(
        "RANK", "STUDENT", "AVERAGE", "GRADE"
    ))
    println("----------------------------------------------------")

    performance
        .sortedByDescending { it.average }
        .forEachIndexed { index, student ->
            println(
                "%-6d %-25s %-12.2f %-8s".format(
                    index+1,
                    student.name.take (25),
                    student.average,
                    student.grade
                )
            )
        }
    println("=======================================================")

}

fun displaySubjectAverages (
    averages: Map<String, Double>
){
    if (averages.isEmpty()) {
        println("No subject marks are avaliable.")
        return
    }

    println("\n======================== SUBJECT PERFORMANCE ====================")

    for ((subject, average) in averages) {
        println("$subject: ${"%.2f".format(average)}%")
    }

    println("=".repeat(25))
}

fun displayLearnersNeedingSupport(
    performances: List<StudentPerformance>,
    threshold: Double = 50.0
){
    require(threshold in 0.0..100.0)
    val learners = performances
        .filter { it.average < threshold}
        .sortedBy { it.average }
    println("\n=========== LEARNER SUPPORT LIST ============")
    println("Support threshold: $threshold%")

    if (learners.isEmpty()) {
        println("No students fall below this threshold.")
        return
    }

    for (student in learners) {
        println(
            "${student.name}: ${"%.2f".format(student.average)}%" +
                "-Review learning needs"
        )
    }
}
class StudentAnalytics {

}
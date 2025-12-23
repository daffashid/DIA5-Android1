package model

class Job(
    private val id: Int,
    private val jobName: String,
    private val jobPosition: JobPosition
) {

    fun printJobData() {
        println("\n--- Data Job Berhasil Disimpan ---")
        println("ID Job: $id")
        println("Nama Job: $jobName")
        println("Job Position: $jobPosition")
    }
    fun getId(): Int {
        return id
    }
}
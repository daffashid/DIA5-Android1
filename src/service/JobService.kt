package service

import model.Job
import model.JobPosition

object JobService {
    private val jobList = arrayListOf<Job>()

    fun addNewJob() {
        println("\n== INPUT DATA JOB BARU ==")

        print("1. ID Job: ")
        val jobId = readlnOrNull()?.toIntOrNull() ?: 0

        print("2. Job Name: ")
        val jobName = readlnOrNull() ?: ""

        print("3. Job Position Id: ")
        val jobPositionId = readlnOrNull()?.toIntOrNull() ?: 0

        print("4. Job Position Name: ")
        val positionName = readlnOrNull() ?: ""

        val jobPosition = JobPosition(jobPositionId, positionName)
        val newJob = Job(jobId, jobName, jobPosition)

        jobList.add(newJob)
        println("\n-> Job '$jobName' berhasil ditambahkan ke daftar.")
    }

    fun printAllJobs() {
        println("\n== DAFTAR SEMUA JOB ==")
        if (jobList.isEmpty()) {
            println("Tidak ada data yang tersimpan")
            return
        }

        jobList.forEachIndexed { index, job ->
            println("--- JOB #${index + 1} ---")
            job.printJobData()
        }
        println("------------------------")
    }

    fun delete() {
        if (jobList.isEmpty()) {
            println("Tidak ada data yang tersimpan")
            return
        }

        print("\nMasukkan ID Job yang ingin dihapus: ")
        val idToDelete = readlnOrNull()?.toIntOrNull()

        if (idToDelete != null) {
            val removed = jobList.removeIf { it.getId() == idToDelete }
            if (removed) {
                println("-> Job dengan ID $idToDelete berhasil dihapus.")
            } else {
                println("-> Error: Job dengan ID $idToDelete tidak ditemukan.")
            }
        } else {
            println("Invalid input. Harap masukkan ID berupa angka.")
        }
    }
}
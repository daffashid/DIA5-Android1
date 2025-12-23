import service.JobService
fun main() {
    var command = 0

    while (command != 4) {
        println("\n--- Please choose the following command ---")
        println("1. Add New Job")
        println("2. Print All Job")
        println("3. Delete Job")
        println("4. Exit")

        val input = readlnOrNull()
        val choice = input?.toIntOrNull()

        if (choice != null) {
            command = choice
        } else {
            println("Invalid input. Please enter a number from 1 to 4.")
            continue
        }

        when (command) {
            1 -> JobService.addNewJob()
            2 -> JobService.printAllJobs()
            3 -> JobService.delete()
            4 -> println("Bye")
            else -> println("Error: Command is not recognized.")
        }
    }
}
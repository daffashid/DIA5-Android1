package model

data class JobPosition(
    private val positionId: Int,
    private val positionName: String
) {
    override fun toString(): String {
        return "Job position id: $positionId \n Job Position: $positionName"
    }
}

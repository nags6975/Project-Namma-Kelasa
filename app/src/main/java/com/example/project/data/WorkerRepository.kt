package com.example.project.data

class WorkerRepository {
    private val workers = listOf(
        Worker(
            name = "Ramesh Kumar",
            skill = Skill.ELECTRICIAN,
            experienceYears = 10,
            dailyWage = 800.0,
            location = "Bangalore",
            rating = 4.5f,
            reviewCount = 25,
            contactNumber = "9876543210",
        ),
        Worker(
            name = "Suresh Singh",
            skill = Skill.PLUMBER,
            experienceYears = 8,
            dailyWage = 700.0,
            location = "Bangalore",
            rating = 4.2f,
            reviewCount = 18,
            contactNumber = "9876543211",
        ),
        Worker(
            name = "Manoj Kumar",
            skill = Skill.PAINTER,
            experienceYears = 12,
            dailyWage = 600.0,
            location = "Bangalore",
            rating = 4.8f,
            reviewCount = 40,
            contactNumber = "9876543212",
        ),
        Worker(
            name = "Anil Verma",
            skill = Skill.GARDENER,
            experienceYears = 5,
            dailyWage = 500.0,
            location = "Bangalore",
            rating = 4.0f,
            reviewCount = 12,
            contactNumber = "9876543213",
        ),
        Worker(
            name = "Deepak Sharma",
            skill = Skill.TILER,
            experienceYears = 15,
            dailyWage = 900.0,
            location = "Bangalore",
            rating = 4.9f,
            reviewCount = 55,
            contactNumber = "9876543214",
        )
    )

    fun getAllWorkers(): List<Worker> = workers

    fun getWorkersBySkill(skill: Skill): List<Worker> {
        return workers.filter { it.skill == skill }
    }

    fun getWorkerById(id: String): Worker? {
        return workers.find { it.id == id }
    }
}

package com.example.quizapp

object LocalDataSource {


    val questions = mutableListOf<Quiz>(
        Quiz(
            "What is the Industrial Capital of Bangladesh?",
            listOf("Noakhali", "Chittagong", "Dhaka", "Rajshahi"),
            1
        ),
        Quiz(
            "What is the National Fruit of Bangladesh?",
            listOf("Banana", "Jackfruit", "Mango", "Litchi"),
            1
        ),
        Quiz(
            "Which river is known as the Padma in Bangladesh?",
            listOf("Brahmaputra", "Jamuna", "Ganges", "Meghna"),
            2
        ),
        Quiz(
            "Who is the Father of the Nation of Bangladesh?",
            listOf("Sheikh Mujibur Rahman", "Ziaur Rahman", "Tajuddin Ahmad", "M. A. G. Osmani"),
            0
        ),
        Quiz(
            "What is the capital of Bangladesh?",
            listOf("Khulna", "Sylhet", "Dhaka", "Barishal"),
            2
        ),
        Quiz(
            "Which district is famous for Hilsa fish?",
            listOf("Barishal", "Pabna", "Chandpur", "Bogra"),
            2
        ),
        Quiz(
            "What is the national animal of Bangladesh?",
            listOf("Tiger", "Elephant", "Cow", "Leopard"),
            0
        ),
        Quiz(
            "What is the currency of Bangladesh?",
            listOf("Taka", "Rupee", "Dollar", "Pound"),
            0
        ),
        Quiz(
            "When did Bangladesh become independent?",
            listOf("1971", "1972", "1975", "1969"),
            0
        )
    )
}
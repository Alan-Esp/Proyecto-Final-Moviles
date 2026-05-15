package com.example.proyecto_final.ui.exercises

data class Exercise(
    val id: Int,
    val name: String,
    val description: String,
    val defaultDurationSeconds: Int,
    val iconRes: Int
)

object ExerciseData {
    val list = listOf(
        Exercise(1, "Sentadillas", "Ejercicio de piernas que trabaja cuádriceps, glúteos y femorales.", 60, android.R.drawable.ic_menu_compass),
        Exercise(2, "Lagartijas", "Ejercicio de empuje que trabaja pecho, hombros y tríceps.", 45, android.R.drawable.ic_menu_compass),
        Exercise(3, "Abdominales", "Ejercicio abdominal que fortalece el core y los músculos del abdomen.", 60, android.R.drawable.ic_menu_compass),
        Exercise(4, "Burpees", "Ejercicio de cuerpo completo de alta intensidad cardiovascular.", 30, android.R.drawable.ic_menu_compass),
        Exercise(5, "Saltar cuerda", "Cardio de alta intensidad que mejora coordinación y resistencia.", 120, android.R.drawable.ic_menu_compass),
        Exercise(6, "Plancha", "Ejercicio isométrico que fortalece core, espalda y hombros.", 60, android.R.drawable.ic_menu_compass),
        Exercise(7, "Flexiones", "Variación de lagartijas que trabaja el tren superior completo.", 45, android.R.drawable.ic_menu_compass),
        Exercise(8, "Correr", "Cardio fundamental para resistencia cardiovascular y quema de calorías.", 300, android.R.drawable.ic_menu_compass),
        Exercise(9, "Bicicleta", "Cardio de bajo impacto que trabaja piernas y glúteos.", 600, android.R.drawable.ic_menu_compass),
        Exercise(10, "Jumping Jacks", "Ejercicio cardio que trabaja cuerpo completo y mejora resistencia.", 60, android.R.drawable.ic_menu_compass),
        Exercise(11, "Zancadas", "Ejercicio unilateral para piernas que mejora equilibrio y fuerza.", 60, android.R.drawable.ic_menu_compass),
        Exercise(12, "Fondos de tríceps", "Ejercicio para tríceps usando una silla o banco.", 45, android.R.drawable.ic_menu_compass),
        Exercise(13, "Superman", "Ejercicio para la zona lumbar y glúteos en posición prona.", 40, android.R.drawable.ic_menu_compass),
        Exercise(14, "Mountain Climbers", "Ejercicio de core y cardio en posición de plancha.", 45, android.R.drawable.ic_menu_compass),
        Exercise(15, "Estocadas laterales", "Ejercicio de piernas que trabaja aductores y abductores.", 60, android.R.drawable.ic_menu_compass)
    )
}

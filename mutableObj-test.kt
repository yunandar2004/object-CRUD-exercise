// data class Student(val id: Int, val name: String, val score: Int)

// fun main(){
//     val studentMapList = mutableMapOf<Int, Student>()
//     var input : String
//     do {
//         println("Student Management using MapOf")
//         println("1. Display Students")
//         println("2. Add Student")
//         println("3. Update Student")
//         println("4. Delete Student")
//         println("0. Exit")
//         print("Enter choice: ")
//         input = readLine()?.trim()?.orEmpty()

//         when(input){
//             "1" -> {
//                 if(studentMapList.isEmpty()){
//                     println("No students available.")
//                 }else{
//                     println("\n--- Student List ---")
//                     studentMapList.forEach { (id, student) ->
//                         println("ID: $id | Name: ${student.name} | Score: ${student.score}")
//                     }
//                 }
//             }
//             "2" ->{
//                 print("Enter student ID: ")
//                 val id = readLine()?.toIntOrNull() ?: 0
//                if(studentMapList.containsKey(id)){
//                    println("Student with ID $id already exists.")
//                }else{
//                 print("Enter student name: ")
//                 val name = readLine()?.trim().orEmpty()
//                 print("Enter student score: ")
//                 val score = readLine()?.toIntOrNull() ?: 0
//                 val student = Student(id, name, score)
//                 studentMapList[id] = student
//                 println("Student added successfully.")
//                 println(studentMapList)
//                }
               
//             }
//             "3" ->{
//                 println("Enter student ID to update: ")
//                 val id = readLine()?.toIntOrNull() ?: -1
//                 val existingStudent = studentMapList[id]

//                 if(existingStudent != null){
//                     print("Enter new student name: ")
//                     val name = readLine()?.trim().orEmpty()
//                     print("Enter new student score: ")
//                     val score = readLine()?.toIntOrNull() ?: 0
//                     val updatedStudent = Student(id, name, score)
//                     studentMapList[id] = updatedStudent
//                     println("Student updated successfully.")
//                     println(studentMapList)
//                 }else{
//                     println("Student with ID $id not found.")
//                 }
//             }
//             "4" ->{
//                 println("Enter student ID to delete: ")
//                 val id = readLine()?.toIntOrNull() ?: -1
//                 val existingStudent = studentMapList[id]
//                 if(existingStudent != null){
//                     studentMapList.remove(id)
//                     println("Student deleted successfully.")
//                     println(studentMapList)
//                 }else{
//                     println("Student with ID $id not found.")
//                 }
//             }
//             "0" ->{
//                 println("Exiting...")
//                 println("Program ended.")
//                 break
//             }
//             else ->{
//                 println("Invalid choice. Please try again.")
//             }
//         }
//     println("Do you want to continue? (yes/ no): ")
//     if(input == "yes" || input == "y"){
//         break
//     }while(true)
// }

data class Student(val id: Int, val name: String, val score: Int)

fun main() {

    val studentMap = mutableMapOf<Int, Student>()  // ID → Student

    var choice: Int

    do {
        println("\n--- Student Management (Map Only) ---")
        println("1. Display Students")
        println("2. Add Student")
        println("3. Update Student")
        println("4. Delete Student")
        println("0. Exit")

        print("Enter choice: ")
        choice = readLine()?.trim()?.toIntOrNull() ?: 0

        when (choice) {

            // Display students (sorted by ID)
            1 -> {
                if (studentMap.isEmpty()) {
                    println("No students found.")
                } else {
                    println("\n--- Students Sorted by ID ---")
                    studentMap.values
                        .sortedBy { it.id }
                        .forEach { s ->
                            println("ID: ${s.id} | Name: ${s.name} | Score: ${s.score}")
                        }
                }
            }

            // Add student
            2 -> {
                print("Enter ID: ")
                val id = readLine()?.trim()?.toIntOrNull() ?: -1

                if (studentMap.containsKey(id)) {
                    println("Student with ID $id already exists!")
                } else {
                    print("Enter Name: ")
                    val name = readLine()?.trim().orEmpty()

                    print("Enter Score: ")
                    val score = readLine()?.trim()?.toIntOrNull() ?: 0

                    studentMap[id] = Student(id, name, score)

                    println("Student added.")
                }
            }

            // Update student
            3 -> {
                print("Enter ID to update: ")
                val id = readLine()?.trim()?.toIntOrNull() ?: -1

                val existing = studentMap[id]
                if (existing == null) {
                    println("Student not found!")
                } else {
                    print("Enter new name: ")
                    val newName = readLine()?.trim().orEmpty()

                    print("Enter new score: ")
                    val newScore = readLine()?.trim()?.toIntOrNull() ?: 0

                    studentMap[id] = existing.copy(name = newName, score = newScore)

                    println("Student updated.")
                }
            }

            // Delete student
            4 -> {
                print("Enter ID to delete: ")
                val id = readLine()?.trim()?.toIntOrNull() ?: -1

                if (studentMap.remove(id) != null) {
                    println("Student deleted.")
                } else {
                    println("Student not found.")
                }
            }
        }

    } while (choice != 0)

    println("Program ended.")
}

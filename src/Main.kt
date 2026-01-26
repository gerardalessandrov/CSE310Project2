// Import statement to handle dates and times - used to track when tasks are created or completed
import java.time.LocalDateTime

// Import to format dates in a readable way (e.g., "25/01/2026 14:30")
import java.time.format.DateTimeFormatter

// Import utilities for reading user input from the console
import java.util.*

// ==========================
// ENUMS AND DATA CLASSES
// ==========================

/**
 * Priority Enum - Defines the four possible priority levels for tasks
 * Using enums ensures only these specific values can be assigned
 * This prevents typos and invalid priority values
 */
enum class Priority {
    LOW,      // 🟢 Lowest priority
    MEDIUM,   // 🟡 Normal priority (default)
    HIGH,     // 🟠 Important tasks
    URGENT    // 🔴 Critical tasks that need immediate attention
}

/**
 * Status Enum - Represents the current state of a task
 * Tasks can transition between these states throughout their lifecycle
 */
enum class Status {
    PENDING,      // ⏳ Task created but not started
    IN_PROGRESS,  // 🔄 Currently being worked on
    COMPLETED,    // ✅ Task finished successfully
    CANCELLED     // ❌ Task was cancelled/abandoned
}

/**
 * Task Data Class - The core model representing a single task
 * Data classes in Kotlin automatically generate:
 * - Constructor
 * - Getters/Setters
 * - toString()
 * - equals() and hashCode()
 * - copy() function
 */
data class Task(
    val id: Int,                                    // Unique identifier (val = immutable, can't be changed)
    var title: String,                              // Task title (var = mutable, can be updated)
    var description: String,                        // Detailed task description
    var priority: Priority,                         // Priority level (LOW, MEDIUM, HIGH, URGENT)
    var status: Status,                             // Current status
    val createdAt: LocalDateTime = LocalDateTime.now(), // Timestamp when task was created (auto-set)
    var completedAt: LocalDateTime? = null,         // When completed (nullable - ? means can be null)
    var dueDate: LocalDateTime? = null,             // Optional deadline for the task
    var tags: MutableList<String> = mutableListOf() // List of tags for categorization (e.g., "work", "urgent")
) {
    /**
     * Custom toString() method - Defines how tasks are displayed when printed
     * This overrides the default data class toString to create a formatted, user-friendly output
     */
    override fun toString(): String {
        // Create a formatter to display dates in DD/MM/YYYY HH:MM format
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

        // Map priority levels to colored emoji icons for visual clarity
        val priorityIcon = when (priority) {
            Priority.LOW -> "🟢"      // Green circle for low priority
            Priority.MEDIUM -> "🟡"   // Yellow circle for medium
            Priority.HIGH -> "🟠"     // Orange circle for high
            Priority.URGENT -> "🔴"   // Red circle for urgent
        }

        // Map status to emoji icons to quickly identify task state
        val statusIcon = when (status) {
            Status.PENDING -> "⏳"       // Hourglass for pending
            Status.IN_PROGRESS -> "🔄"  // Circular arrows for in progress
            Status.COMPLETED -> "✅"     // Check mark for completed
            Status.CANCELLED -> "❌"     // X mark for cancelled
        }

        // Format due date if it exists, otherwise show empty string
        // The ?. operator (safe call) only executes if dueDate is not null
        // The ?: operator (Elvis) provides a default value if the left side is null
        val dueDateStr = dueDate?.let { "| Vence: ${it.format(formatter)}" } ?: ""

        // Display tags if any exist, otherwise show nothing
        val tagsStr = if (tags.isNotEmpty()) "| Tags: ${tags.joinToString(", ")}" else ""

        // Return a multi-line formatted string with all task details
        // trimMargin() removes the leading | characters for cleaner formatting
        return """
            |━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            |ID: $id | $statusIcon $status | $priorityIcon $priority
            |━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            |📌 $title
            |📝 $description
            |📅 Creado: ${createdAt.format(formatter)} $dueDateStr
            |$tagsStr
            |━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        """.trimMargin()
    }
}

// ==========================
// TASK MANAGER CLASS - THE BRAIN OF THE APPLICATION
// ==========================

/**
 * TaskManager Class - Manages all task operations (CRUD operations)
 * This is the main business logic class that handles:
 * - Creating tasks
 * - Reading/Listing tasks
 * - Updating tasks
 * - Deleting tasks
 * - Filtering and searching
 * - Statistics and analytics
 */
class TaskManager {
    // Private list to store all tasks - only accessible within this class
    private val tasks = mutableListOf<Task>()

    // Counter for generating unique IDs - increments with each new task
    private var nextId = 1

    /**
     * Create a new task and add it to the task list
     * @param title - Task title (required)
     * @param description - Task description (required)
     * @param priority - Priority level (defaults to MEDIUM if not specified)
     * @param dueDate - Optional deadline
     * @param tags - List of tags for categorization (defaults to empty list)
     * @return The newly created Task object
     */
    fun createTask(
        title: String,
        description: String,
        priority: Priority = Priority.MEDIUM,
        dueDate: LocalDateTime? = null,
        tags: List<String> = emptyList()
    ): Task {
        // Create a new task with auto-incremented ID and PENDING status
        val task = Task(
            id = nextId++,  // Use current nextId, then increment for next task
            title = title,
            description = description,
            priority = priority,
            status = Status.PENDING,  // All new tasks start as PENDING
            dueDate = dueDate,
            tags = tags.toMutableList()  // Convert immutable list to mutable for future modifications
        )

        // Add the task to our tasks list
        tasks.add(task)

        // Provide user feedback
        println("\n✅ Tarea creada exitosamente!")
        println(task)

        return task
    }

    /**
     * List all tasks with optional filtering
     * @param filterStatus - If provided, only show tasks with this status
     * @param filterPriority - If provided, only show tasks with this priority
     */
    fun listTasks(filterStatus: Status? = null, filterPriority: Priority? = null) {
        // Filter tasks based on provided criteria
        // The filter function returns only tasks that meet both conditions
        val filteredTasks = tasks.filter { task ->
            // Show task if: (no status filter OR status matches) AND (no priority filter OR priority matches)
            (filterStatus == null || task.status == filterStatus) &&
                    (filterPriority == null || task.priority == filterPriority)
        }

        // Check if there are any tasks to display
        if (filteredTasks.isEmpty()) {
            println("\n📭 No hay tareas que mostrar.")
            return
        }

        // Display header with task count
        println("\n╔════════════════════════════════════════╗")
        println("║       📋 LISTA DE TAREAS (${filteredTasks.size})         ║")
        println("╚════════════════════════════════════════╝")

        // Print each task using its toString() method
        filteredTasks.forEach { println(it) }
    }

    /**
     * Find a specific task by its unique ID
     * @param id - The task ID to search for
     * @return The Task if found, null otherwise
     */
    fun findTaskById(id: Int): Task? {
        // Use the find function to locate the first task with matching ID
        return tasks.find { it.id == id }
    }

    /**
     * Update an existing task's properties
     * Only non-null parameters will update the task
     * @param id - ID of the task to update
     * @param title - New title (optional)
     * @param description - New description (optional)
     * @param priority - New priority (optional)
     * @param status - New status (optional)
     * @param dueDate - New due date (optional)
     * @return true if successful, false if task not found
     */
    fun updateTask(
        id: Int,
        title: String? = null,
        description: String? = null,
        priority: Priority? = null,
        status: Status? = null,
        dueDate: LocalDateTime? = null
    ): Boolean {
        // Find the task or return false if not found
        // The ?: run { } is an Elvis operator with a run block
        val task = findTaskById(id) ?: run {
            println("\n❌ Tarea con ID $id no encontrada.")
            return false
        }

        // Update only the properties that were provided (not null)
        // The let function only executes if the value is not null
        title?.let { task.title = it }
        description?.let { task.description = it }
        priority?.let { task.priority = it }
        status?.let {
            task.status = it
            // If marking as completed, record the completion timestamp
            if (it == Status.COMPLETED) {
                task.completedAt = LocalDateTime.now()
            }
        }
        dueDate?.let { task.dueDate = it }

        // Provide feedback and show updated task
        println("\n✅ Tarea actualizada exitosamente!")
        println(task)
        return true
    }

    /**
     * Delete a task from the list
     * @param id - ID of the task to delete
     * @return true if deleted successfully, false if not found
     */
    fun deleteTask(id: Int): Boolean {
        // Find the task first
        val task = findTaskById(id) ?: run {
            println("\n❌ Tarea con ID $id no encontrada.")
            return false
        }

        // Remove the task from the list
        tasks.remove(task)
        println("\n🗑️ Tarea eliminada: ${task.title}")
        return true
    }

    /**
     * Mark a task as completed
     * This is a convenience function that calls updateTask with COMPLETED status
     * @param id - ID of the task to complete
     * @return true if successful, false otherwise
     */
    fun completeTask(id: Int): Boolean {
        return updateTask(id, status = Status.COMPLETED)
    }

    /**
     * Add a tag to a task for better organization
     * @param id - ID of the task
     * @param tag - Tag to add
     * @return true if added successfully, false if task not found or tag already exists
     */
    fun addTagToTask(id: Int, tag: String): Boolean {
        val task = findTaskById(id) ?: run {
            println("\n❌ Tarea con ID $id no encontrada.")
            return false
        }

        // Check if tag already exists to prevent duplicates
        if (tag in task.tags) {
            println("\n⚠️ El tag '$tag' ya existe en esta tarea.")
            return false
        }

        // Add the tag to the task's tag list
        task.tags.add(tag)
        println("\n🏷️ Tag '$tag' agregado a la tarea: ${task.title}")
        return true
    }

    /**
     * Find all tasks that have a specific tag
     * @param tag - The tag to search for
     * @return List of tasks containing this tag
     */
    fun findTasksByTag(tag: String): List<Task> {
        // Filter tasks where the tag is in the task's tag list
        return tasks.filter { tag in it.tags }
    }

    /**
     * Display comprehensive statistics about all tasks
     * Shows counts by status and priority
     */
    fun showStatistics() {
        // Count total tasks
        val total = tasks.size

        // Count tasks by status
        val pending = tasks.count { it.status == Status.PENDING }
        val inProgress = tasks.count { it.status == Status.IN_PROGRESS }
        val completed = tasks.count { it.status == Status.COMPLETED }
        val cancelled = tasks.count { it.status == Status.CANCELLED }

        // Count high-priority tasks
        val urgent = tasks.count { it.priority == Priority.URGENT }
        val high = tasks.count { it.priority == Priority.HIGH }

        // Display formatted statistics
        println("""
            |
            |╔════════════════════════════════════════╗
            |║         📊 ESTADÍSTICAS                ║
            |╚════════════════════════════════════════╝
            |
            |📋 Total de tareas: $total
            |
            |Por Estado:
            |  ⏳ Pendientes: $pending
            |  🔄 En Progreso: $inProgress
            |  ✅ Completadas: $completed
            |  ❌ Canceladas: $cancelled
            |
            |Por Prioridad:
            |  🔴 Urgentes: $urgent
            |  🟠 Altas: $high
            |
            |━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        """.trimMargin())
    }

    /**
     * Get tasks that are due within the next 48 hours
     * Useful for identifying tasks that need immediate attention
     * @return List of tasks due soon, sorted by due date
     */
    fun getUpcomingTasks(): List<Task> {
        val now = LocalDateTime.now()
        val upcoming = now.plusHours(48)  // 48 hours from now

        // Filter and sort tasks that:
        // 1. Are not completed or cancelled
        // 2. Have a due date
        // 3. Due date is between now and 48 hours from now
        return tasks.filter { task ->
            task.status != Status.COMPLETED &&
                    task.status != Status.CANCELLED &&
                    task.dueDate != null &&
                    task.dueDate!! in now..upcoming  // !! asserts dueDate is not null (we already checked)
        }.sortedBy { it.dueDate }  // Sort by due date (earliest first)
    }

    /**
     * Display tasks that are due within the next 48 hours
     */
    fun showUpcomingTasks() {
        val upcoming = getUpcomingTasks()

        // Check if there are any upcoming tasks
        if (upcoming.isEmpty()) {
            println("\n📅 No hay tareas próximas a vencer en las próximas 48 horas.")
            return
        }

        println("\n╔════════════════════════════════════════╗")
        println("║   ⚠️  TAREAS PRÓXIMAS A VENCER         ║")
        println("╚════════════════════════════════════════╝")

        // Display each upcoming task
        upcoming.forEach { println(it) }
    }
}

// ==========================
// INTERACTIVE CLI (Command Line Interface)
// ==========================

/**
 * TaskManagerCLI Class - Provides an interactive menu-based interface
 * This class handles all user interaction and input/output
 * It acts as the "View" layer in MVC architecture
 */
class TaskManagerCLI(private val manager: TaskManager) {
    // Scanner to read user input from the console
    private val scanner = Scanner(System.`in`)

    /**
     * Start the interactive CLI application
     * This is the main entry point for user interaction
     */
    fun start() {
        // Display welcome banner
        println("""
            |
            |╔═══════════════════════════════════════════════╗
            |║                                               ║
            |║    📝 TASK MANAGER - GESTOR DE TAREAS 📝     ║
            |║                                               ║
            |║         Desarrollado en Kotlin                ║
            |║         IntelliJ IDEA                         ║
            |║                                               ║
            |╚═══════════════════════════════════════════════╝
            |
        """.trimMargin())

        // Main application loop - continues until user chooses to exit
        while (true) {
            showMenu()

            print("\n🔹 Seleccione una opción: ")

            // Read user input and execute corresponding action
            when (scanner.nextLine().trim()) {
                "1" -> createTaskInteractive()      // Create new task
                "2" -> manager.listTasks()          // List all tasks
                "3" -> listByStatus()               // Filter by status
                "4" -> listByPriority()             // Filter by priority
                "5" -> updateTaskInteractive()      // Update existing task
                "6" -> completeTaskInteractive()    // Mark task as complete
                "7" -> deleteTaskInteractive()      // Delete a task
                "8" -> addTagInteractive()          // Add tag to task
                "9" -> searchByTagInteractive()     // Search by tag
                "10" -> manager.showUpcomingTasks() // Show upcoming deadlines
                "11" -> manager.showStatistics()    // Display statistics
                "0" -> {
                    // Exit the application
                    println("\n👋 ¡Hasta luego! Gracias por usar Task Manager.")
                    break  // Exit the while loop
                }
                else -> println("\n❌ Opción inválida. Intente nuevamente.")
            }

            // Pause and wait for user to press ENTER before showing menu again
            println("\n⏸️  Presione ENTER para continuar...")
            scanner.nextLine()
        }
    }

    /**
     * Display the main menu with all available options
     */
    private fun showMenu() {
        println("""
            |
            |╔════════════════════════════════════════╗
            |║            MENÚ PRINCIPAL              ║
            |╠════════════════════════════════════════╣
            |║  1.  ➕ Crear nueva tarea              ║
            |║  2.  📋 Listar todas las tareas        ║
            |║  3.  🔍 Filtrar por estado             ║
            |║  4.  🔍 Filtrar por prioridad          ║
            |║  5.  ✏️  Actualizar tarea              ║
            |║  6.  ✅ Marcar como completada         ║
            |║  7.  🗑️  Eliminar tarea                ║
            |║  8.  🏷️  Agregar tag                   ║
            |║  9.  🔎 Buscar por tag                 ║
            |║  10. ⚠️  Tareas próximas a vencer      ║
            |║  11. 📊 Estadísticas                   ║
            |║  0.  🚪 Salir                          ║
            |╚════════════════════════════════════════╝
        """.trimMargin())
    }

    /**
     * Interactive process to create a new task
     * Prompts user for all task details step by step
     */
    private fun createTaskInteractive() {
        println("\n╔════════════════════════════════════════╗")
        println("║       ➕ CREAR NUEVA TAREA             ║")
        println("╚════════════════════════════════════════╝")

        // Get task title
        print("📌 Título: ")
        val title = scanner.nextLine()

        // Get task description
        print("📝 Descripción: ")
        val description = scanner.nextLine()

        // Let user choose priority level
        println("\nPrioridad:")
        println("  1. 🟢 Baja")
        println("  2. 🟡 Media")
        println("  3. 🟠 Alta")
        println("  4. 🔴 Urgente")
        print("Seleccione (1-4, default 2): ")

        // Parse input as integer, default to 2 if invalid
        val priorityInput = scanner.nextLine().toIntOrNull() ?: 2

        // Map number to Priority enum
        val priority = when (priorityInput) {
            1 -> Priority.LOW
            3 -> Priority.HIGH
            4 -> Priority.URGENT
            else -> Priority.MEDIUM
        }

        // Ask if user wants to add a due date
        print("\n📅 ¿Agregar fecha de vencimiento? (s/n): ")
        val dueDate = if (scanner.nextLine().lowercase() == "s") {
            print("Ingrese fecha (formato: dd/MM/yyyy HH:mm): ")
            try {
                // Try to parse the date
                val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                LocalDateTime.parse(scanner.nextLine(), formatter)
            } catch (e: Exception) {
                // If parsing fails, skip the due date
                println("⚠️ Formato inválido, se omitirá la fecha.")
                null
            }
        } else null

        // Get optional tags
        print("\n🏷️ Tags (separados por coma, o ENTER para omitir): ")
        val tagsInput = scanner.nextLine()

        // Split comma-separated tags and trim whitespace
        val tags = if (tagsInput.isNotBlank()) {
            tagsInput.split(",").map { it.trim() }
        } else emptyList()

        // Create the task with all collected information
        manager.createTask(title, description, priority, dueDate, tags)
    }

    /**
     * Interactive filtering by task status
     */
    private fun listByStatus() {
        println("\n╔════════════════════════════════════════╗")
        println("║       🔍 FILTRAR POR ESTADO            ║")
        println("╚════════════════════════════════════════╝")
        println("  1. ⏳ Pendientes")
        println("  2. 🔄 En Progreso")
        println("  3. ✅ Completadas")
        println("  4. ❌ Canceladas")
        print("Seleccione (1-4): ")

        // Map user selection to Status enum
        val status = when (scanner.nextLine().toIntOrNull()) {
            1 -> Status.PENDING
            2 -> Status.IN_PROGRESS
            3 -> Status.COMPLETED
            4 -> Status.CANCELLED
            else -> {
                println("❌ Opción inválida.")
                return  // Exit function early if invalid
            }
        }

        // List tasks with the selected status filter
        manager.listTasks(filterStatus = status)
    }

    /**
     * Interactive filtering by task priority
     */
    private fun listByPriority() {
        println("\n╔════════════════════════════════════════╗")
        println("║     🔍 FILTRAR POR PRIORIDAD           ║")
        println("╚════════════════════════════════════════╝")
        println("  1. 🟢 Baja")
        println("  2. 🟡 Media")
        println("  3. 🟠 Alta")
        println("  4. 🔴 Urgente")
        print("Seleccione (1-4): ")

        // Map user selection to Priority enum
        val priority = when (scanner.nextLine().toIntOrNull()) {
            1 -> Priority.LOW
            2 -> Priority.MEDIUM
            3 -> Priority.HIGH
            4 -> Priority.URGENT
            else -> {
                println("❌ Opción inválida.")
                return
            }
        }

        // List tasks with the selected priority filter
        manager.listTasks(filterPriority = priority)
    }

    /**
     * Interactive process to update an existing task
     * Shows current task and allows selective updates
     */
    private fun updateTaskInteractive() {
        print("\n🔹 Ingrese ID de la tarea a actualizar: ")

        // Parse task ID
        val id = scanner.nextLine().toIntOrNull() ?: run {
            println("❌ ID inválido.")
            return
        }

        // Find and display the task
        val task = manager.findTaskById(id) ?: run {
            println("❌ Tarea no encontrada.")
            return
        }

        println("\nTarea actual:")
        println(task)

        // Get new title (or keep current)
        print("\n📌 Nuevo título (ENTER para mantener): ")
        val title = scanner.nextLine().takeIf { it.isNotBlank() }

        // Get new description (or keep current)
        print("📝 Nueva descripción (ENTER para mantener): ")
        val description = scanner.nextLine().takeIf { it.isNotBlank() }

        // Ask if user wants to change status
        print("Cambiar estado? (s/n): ")
        val status = if (scanner.nextLine().lowercase() == "s") {
            println("  1. ⏳ Pendiente")
            println("  2. 🔄 En Progreso")
            println("  3. ✅ Completada")
            println("  4. ❌ Cancelada")
            print("Seleccione: ")
            when (scanner.nextLine().toIntOrNull()) {
                1 -> Status.PENDING
                2 -> Status.IN_PROGRESS
                3 -> Status.COMPLETED
                4 -> Status.CANCELLED
                else -> null
            }
        } else null

        // Update task with new values (only non-null values will be updated)
        manager.updateTask(id, title, description, status = status)
    }

    /**
     * Interactive process to mark a task as completed
     */
    private fun completeTaskInteractive() {
        print("\n🔹 Ingrese ID de la tarea a completar: ")
        val id = scanner.nextLine().toIntOrNull() ?: run {
            println("❌ ID inválido.")
            return
        }

        manager.completeTask(id)
    }

    /**
     * Interactive process to delete a task
     * Includes confirmation prompt to prevent accidental deletion
     */
    private fun deleteTaskInteractive() {
        print("\n🔹 Ingrese ID de la tarea a eliminar: ")
        val id = scanner.nextLine().toIntOrNull() ?: run {
            println("❌ ID inválido.")
            return
        }

        // Confirmation prompt
        print("⚠️ ¿Está seguro? (s/n): ")
        if (scanner.nextLine().lowercase() == "s") {
            manager.deleteTask(id)
        } else {
            println("❌ Operación cancelada.")
        }
    }

    /**
     * Interactive process to add a tag to a task
     */
    private fun addTagInteractive() {
        print("\n🔹 Ingrese ID de la tarea: ")
        val id = scanner.nextLine().toIntOrNull() ?: run {
            println("❌ ID inválido.")
            return
        }

        print("🏷️ Ingrese el tag: ")
        val tag = scanner.nextLine()

        manager.addTagToTask(id, tag)
    }

    /**
     * Interactive search for tasks by tag
     */
    private fun searchByTagInteractive() {
        print("\n🔹 Ingrese el tag a buscar: ")
        val tag = scanner.nextLine()

        val tasks = manager.findTasksByTag(tag)

        // Check if any tasks were found
        if (tasks.isEmpty()) {
            println("\n📭 No se encontraron tareas con el tag '$tag'.")
            return
        }

        println("\n╔════════════════════════════════════════╗")
        println("║   🏷️  TAREAS CON TAG: $tag")
        println("╚════════════════════════════════════════╝")

        tasks.forEach { println(it) }
    }
}

// ==========================
// MAIN FUNCTION - APPLICATION ENTRY POINT
// ==========================

/**
 * Main function - The starting point of the application
 * This is where the program execution begins
 */
fun main() {
    // Create an instance of TaskManager
    val manager = TaskManager()

    // Create some sample tasks for demonstration
    // These will be visible when the app starts
    manager.createTask(
        "Completar proyecto Kotlin",
        "Finalizar el Task Manager en IntelliJ IDEA",
        Priority.HIGH,
        LocalDateTime.now().plusDays(2),  // Due in 2 days
        listOf("kotlin", "proyecto", "urgent")
    )

    manager.createTask(
        "Revisar documentación",
        "Leer la documentación oficial de Kotlin",
        Priority.MEDIUM,
        tags = listOf("estudio", "kotlin")
    )

    manager.createTask(
        "Hacer ejercicio",
        "Salir a correr 30 minutos",
        Priority.LOW,
        LocalDateTime.now().plusHours(5),  // Due in 5 hours
        listOf("salud", "deporte")
    )

    // Create the CLI interface and start the interactive session
    val cli = TaskManagerCLI(manager)
    cli.start()
}
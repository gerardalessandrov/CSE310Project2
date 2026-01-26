# 📝 Task Manager - Kotlin CLI Application

A powerful and user-friendly command-line task management system built with Kotlin. This application helps you organize, track, and manage your daily tasks with an intuitive interface and robust features.
## 🌟 Features

### Core Functionality
- ✅ **Create Tasks** - Add new tasks with title, description, and priority
- 📋 **List Tasks** - View all your tasks in a formatted, easy-to-read layout
- ✏️ **Update Tasks** - Modify task details, status, and priorities
- 🗑️ **Delete Tasks** - Remove completed or unnecessary tasks
- ✅ **Complete Tasks** - Mark tasks as finished with automatic timestamp

### Advanced Features
- 🔍 **Filter by Status** - View tasks by: Pending, In Progress, Completed, or Cancelled
- 🎯 **Filter by Priority** - Sort tasks by: Low, Medium, High, or Urgent
- 🏷️ **Tag System** - Categorize tasks with custom tags
- 🔎 **Search by Tag** - Quickly find related tasks
- ⚠️ **Upcoming Deadlines** - See tasks due within 48 hours
- 📊 **Statistics Dashboard** - View comprehensive task analytics
- 📅 **Due Dates** - Set and track task deadlines
- 🕐 **Timestamps** - Automatic creation and completion time tracking

### Visual Enhancements
- 🟢🟡🟠🔴 **Color-coded Priorities** - Visual priority indicators
- ⏳🔄✅❌ **Status Icons** - Easy-to-recognize status symbols
- 📦 **Formatted Output** - Clean, organized display with borders and sections

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Kotlin compiler (or IntelliJ IDEA)
- Terminal/Command Prompt

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/task-manager-kotlin.git
cd task-manager-kotlin
```

2. **Compile the Kotlin file** (if not using IDE)
```bash
kotlinc TaskManager.kt -include-runtime -d TaskManager.jar
```

3. **Run the application**
```bash
java -jar TaskManager.jar
```

Or simply run directly in IntelliJ IDEA by pressing the ▶️ Run button.

## 📖 How to Use

### Main Menu Options

```
╔════════════════════════════════════════╗
║            MENÚ PRINCIPAL              ║
╠════════════════════════════════════════╣
║  1.  ➕ Crear nueva tarea              ║
║  2.  📋 Listar todas las tareas        ║
║  3.  🔍 Filtrar por estado             ║
║  4.  🔍 Filtrar por prioridad          ║
║  5.  ✏️  Actualizar tarea              ║
║  6.  ✅ Marcar como completada         ║
║  7.  🗑️  Eliminar tarea                ║
║  8.  🏷️  Agregar tag                   ║
║  9.  🔎 Buscar por tag                 ║
║  10. ⚠️  Tareas próximas a vencer      ║
║  11. 📊 Estadísticas                   ║
║  0.  🚪 Salir                          ║
╚════════════════════════════════════════╝
```

### Creating a Task

1. Select option `1` from the main menu
2. Enter the task title
3. Enter the task description
4. Choose priority level (1-4):
   - 🟢 Low
   - 🟡 Medium (default)
   - 🟠 High
   - 🔴 Urgent
5. Optionally add a due date (format: `dd/MM/yyyy HH:mm`)
6. Optionally add tags (comma-separated)

### Example Task Output
```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ID: 1 | ⏳ PENDING | 🟠 HIGH
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📌 Complete Kotlin Project
📝 Finish the Task Manager in IntelliJ IDEA
📅 Created: 26/01/2026 10:30 | Due: 28/01/2026 10:30
| Tags: kotlin, project, urgent
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## 🏗️ Project Structure

```
task-manager-kotlin/
│
├── TaskManager.kt          # Main application file
├── README.md              # Project documentation
└── .gitignore            # Git ignore file
```

## 💻 Code Architecture

### Core Components

#### 1. **Enums**
- `Priority` - Task priority levels (LOW, MEDIUM, HIGH, URGENT)
- `Status` - Task states (PENDING, IN_PROGRESS, COMPLETED, CANCELLED)

#### 2. **Data Class**
- `Task` - Represents a single task with all properties
  - Immutable ID
  - Mutable properties (title, description, status, etc.)
  - Optional due date and completion timestamp
  - Tag system for categorization

#### 3. **TaskManager Class**
- Main business logic handler
- CRUD operations (Create, Read, Update, Delete)
- Filtering and searching capabilities
- Statistics and analytics
- Upcoming task tracking

#### 4. **TaskManagerCLI Class**
- User interface layer
- Interactive menu system
- Input validation
- Formatted output

## 🔧 Technical Details

### Technologies Used
- **Language**: Kotlin 1.9+
- **Date/Time**: Java Time API (`LocalDateTime`)
- **Input**: Java Scanner
- **Design Pattern**: MVC (Model-View-Controller)

### Key Kotlin Features Demonstrated
- ✨ Data Classes
- ✨ Enums
- ✨ Null Safety (`?`, `?.`, `?:`, `!!`)
- ✨ Extension Functions
- ✨ Lambda Expressions
- ✨ When Expressions
- ✨ Collection Operations (filter, map, find, etc.)
- ✨ String Templates
- ✨ Default Parameters
- ✨ Named Arguments

## 📊 Sample Data

The application comes with three sample tasks:

1. **Complete Kotlin Project** (High Priority, due in 2 days)
2. **Review Documentation** (Medium Priority)
3. **Exercise** (Low Priority, due in 5 hours)

You can delete these or keep them as examples.

## 🎯 Use Cases

Perfect for:
- 👨‍💻 **Students** - Track assignments and projects
- 💼 **Professionals** - Manage work tasks and deadlines
- 📚 **Personal Projects** - Organize hobby projects
- 📋 **Daily Planning** - Plan daily activities

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Ideas for Contributions
- 🌐 Multi-language support
- 💾 Data persistence (save to file/database)
- 🎨 Color terminal output
- 📧 Email reminders for due tasks
- 🔄 Task recurrence (daily, weekly tasks)
- 📁 Task categories/projects
- 👥 Multi-user support
- 🌙 Dark/Light theme

## 📝 Future Enhancements

- [ ] Export tasks to CSV/JSON
- [ ] Import tasks from file
- [ ] Subtasks support
- [ ] Task dependencies
- [ ] Calendar integration
- [ ] GUI version (JavaFX/Compose Desktop)
- [ ] Mobile app version
- [ ] Cloud sync
- [ ] Collaboration features

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Gerard Vigo Rodrigues**
- Email: vigogerard2025@gmail.com
- LinkedIn: [gerard-vigo-5328b3268](https://www.linkedin.com/in/gerard-vigo-5328b3268/)
- GitHub: [@gerardvigo](https://github.com/gerardvigo)

## 🙏 Acknowledgments

- Built as part of Software Development coursework at BYU-Idaho
- Inspired by modern task management applications
- Thanks to the Kotlin community for excellent documentation

## 📞 Support

If you encounter any issues or have questions:
- 📧 Email: vigogerard2025@gmail.com
- 🐛 Open an issue on GitHub
- 💬 Connect on LinkedIn

---

⭐ **If you found this project helpful, please give it a star!** ⭐

---

## 📸 Screenshots

### Main Menu
```
╔════════════════════════════════════════╗
║            MENÚ PRINCIPAL              ║
╠════════════════════════════════════════╣
║  1.  ➕ Crear nueva tarea              ║
...
```

### Task List View
```
╔════════════════════════════════════════╗
║       📋 LISTA DE TAREAS (3)           ║
╚════════════════════════════════════════╝
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ID: 1 | ⏳ PENDING | 🟠 HIGH
...
```

### Statistics Dashboard
```
╔════════════════════════════════════════╗
║         📊 ESTADÍSTICAS                ║
╚════════════════════════════════════════╝

📋 Total de tareas: 15

Por Estado:
  ⏳ Pendientes: 5
  🔄 En Progreso: 3
  ✅ Completadas: 6
  ❌ Canceladas: 1
...
```

## 🔗 Related Projects

- [Todo CLI](https://github.com/example/todo-cli)
- [Task Warrior](https://taskwarrior.org/)
- [Todoist](https://todoist.com/)

---

Made with ❤️ and ☕ by Gerard Vigo Rodrigues

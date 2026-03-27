data class Book(val id: Int, val name: String, var isIssued: Boolean)

class Library {
    private val books = mutableListOf<Book>()

    fun addBook(id: Int, name: String) {
        books.add(Book(id, name, false))
        println("Book added successfully!")
    }

    fun viewBooks() {
        if (books.isEmpty()) {
            println("No books available.")
            return
        }

        println("\n--- Book List ---")
        for (b in books) {
            val status = if (b.isIssued) "Issued" else "Available"
            println("ID: ${b.id}, Name: ${b.name}, Status: $status")
        }
    }

    fun issueBook(id: Int) {
        val book = books.find { it.id == id }
        if (book != null) {
            if (!book.isIssued) {
                book.isIssued = true
                println("Book issued successfully!")
            } else {
                println("Book already issued!")
            }
        } else {
            println("Book not found!")
        }
    }

    fun returnBook(id: Int) {
        val book = books.find { it.id == id }
        if (book != null) {
            if (book.isIssued) {
                book.isIssued = false
                println("Book returned successfully!")
            } else {
                println("Book was not issued!")
            }
        } else {
            println("Book not found!")
        }
    }
}

fun main() {
    val library = Library()

    while (true) {
        println(
            """
            
===== Library Menu =====
1. Add Book
2. View Books
3. Issue Book
4. Return Book
5. Exit
Choose option:
""".trimIndent()
        )

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Enter Book ID: ")
                val id = readLine()!!.toInt()
                print("Enter Book Name: ")
                val name = readLine()!!
                library.addBook(id, name)
            }

            2 -> library.viewBooks()

            3 -> {
                print("Enter Book ID to issue: ")
                val id = readLine()!!.toInt()
                library.issueBook(id)
            }

            4 -> {
                print("Enter Book ID to return: ")
                val id = readLine()!!.toInt()
                library.returnBook(id)
            }

            5 -> {
                println("Exiting...")
                return
            }

            else -> println("Invalid choice!")
        }
    }
}
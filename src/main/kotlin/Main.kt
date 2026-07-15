// Kotlin wiki application (build variant 4)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Wiki(val id: Int, val name: String, val owner: String? = null)

fun main() {
    val items = mutableListOf<Wiki>()
    items.add(Wiki(1, "first"))

    val first: Wiki? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}

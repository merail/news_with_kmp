package merail.life.newswithkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
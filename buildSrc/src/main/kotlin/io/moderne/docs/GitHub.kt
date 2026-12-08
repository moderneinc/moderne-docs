package io.moderne.docs

/// Whether anyone can open [repository] on GitHub, as GitHub answers anonymous requests for a private repository with a 404.
internal fun isPublicRepository(repository: String): Boolean = when (val status = httpHead(repository).statusCode()) {
    200 -> true
    404 -> false
    else -> error("HEAD $repository returned $status")
}

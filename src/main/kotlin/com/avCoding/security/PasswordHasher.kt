package com.avCoding.security

object PasswordHasher {
    // TODO: add bcrypt dependency (e.g. at.favre.lib:bcrypt) and implement
    fun hash(password: String): String = TODO("bcrypt hash not yet implemented")
    fun verify(password: String, hash: String): Boolean = TODO("bcrypt verify not yet implemented")
}

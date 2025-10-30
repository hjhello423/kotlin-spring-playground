package com.hjhello423.playground.user

interface UserAccountRepository {
    fun save(entity: UserAccount): UserAccount
    fun findAll(): List<UserAccount>
    fun findByEmail(email: String): UserAccount?
}

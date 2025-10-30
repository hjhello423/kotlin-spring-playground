package com.hjhello423.playground.persistence.user

import com.hjhello423.playground.user.UserAccount
import com.hjhello423.playground.user.UserAccountRepository
import org.springframework.stereotype.Repository

@Repository
class UserAccountRepositoryImpl(
    private val jpa: SpringDataUserAccountJpaRepository
) : UserAccountRepository {

    override fun save(entity: UserAccount): UserAccount = jpa.save(entity)
    override fun findAll(): List<UserAccount> = jpa.findAll()

    override fun findByEmail(email: String): UserAccount? = jpa.findByEmail(email)
}

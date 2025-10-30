package com.hjhello423.playground.persistence.user

import com.hjhello423.demo.user.UserAccount
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataUserAccountJpaRepository : JpaRepository<UserAccount, Long> {
    fun findByEmail(email: String): UserAccount?
}

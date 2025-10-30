package com.hjhello423.playground.user

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "user_account",
    uniqueConstraints = [UniqueConstraint(name = "uk_user_account_email", columnNames = ["email"])]
)
class UserAccount(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, length = 100)
    var email: String,

    @Column(nullable = false)
    var name: String,

    @Column(nullable = false)
    var createdAt: LocalDateTime? = LocalDateTime.now()
) {

    @PrePersist
    fun onCreate() {
        if (createdAt == null) createdAt == LocalDateTime.now()
    }
}

package com.hjhello423.playground.user

import com.hjhello423.demo.user.UserAccount
import com.hjhello423.demo.user.UserAccountRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserAccountService(
    private val userRepository: UserAccountRepository,
) {

    @Transactional
    fun createUser(email: String, name: String): UserAccount {
        require(email.isNotBlank()) { "이메일은 필수값입니다." }
        require(name.isNotBlank()) { "이름은 필수값입니다." }
        check(userRepository.findByEmail(email) == null) { "이미 존재하는 이메일입니다." }

        return userRepository.save(UserAccount(email = email, name = name))
    }

    @Transactional(readOnly = true)
    fun listUsers(): List<UserAccount> = userRepository.findAll()

}

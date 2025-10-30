package com.hjhello423.playground.user.controller

import com.hjhello423.playground.user.UserAccount
import com.hjhello423.playground.user.UserAccountService
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
@Validated
class UserAccountController(
    private val service: UserAccountService,
) {

    data class CreateUserRequest(
        @field:Email
        val email: String,

        @field:NotBlank
        val name: String,
    )

    data class UserResponse(
        val id: Long?,
        val email: String,
        val name: String,
    )

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: CreateUserRequest): UserResponse {
        return service.createUser(request.email, request.name).toResponse()
    }

    @GetMapping
    fun list(): List<UserResponse> = service.listUsers().map { it.toResponse() }

    private fun UserAccount.toResponse() = UserResponse(
        id = id,
        email = this.email,
        name = this.name,
    )
}

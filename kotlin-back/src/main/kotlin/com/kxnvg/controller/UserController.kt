package com.kxnvg.controller

import com.kxnvg.dto.UserDto
import com.kxnvg.service.UserService
import lombok.extern.slf4j.Slf4j
import org.springframework.web.bind.annotation.*

@Slf4j
@RestController
@RequestMapping("/api/v1/users")
class UserController(private val userService: UserService) {

    @GetMapping("/hello")
    fun testHello(): String {
        return "Hello from Kotlin App"
    }

    @GetMapping
    fun getAllUsers(): List<UserDto> {
        return userService.getAllUsers()
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): UserDto {
        return userService.getUser(id)
    }

    @PostMapping
    fun createUser(@RequestBody dto: UserDto) {
        userService.createUser(dto)
    }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody dto: UserDto) {
        userService.updateUser(id, dto)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long) {
        userService.remove(id)
    }
}
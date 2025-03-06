package com.kxnvg.service

import com.kxnvg.dto.UserDto
import com.kxnvg.entity.User
import com.kxnvg.mapper.UserMapper
import com.kxnvg.repository.UserRepository
import jakarta.persistence.EntityNotFoundException
import lombok.extern.slf4j.Slf4j
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Slf4j
@Service
class UserService(private val userRepository: UserRepository, private val userMapper: UserMapper) {

    @Transactional(readOnly = true)
    fun getAllUsers() : List<UserDto> {
        return userRepository.findAll()
            .map { u -> userMapper.toDto(u) }
    }
    
    @Transactional(readOnly = true)
    fun getUser(id: Long) : UserDto {
        val user = findUserOrThrow(id)
        return userMapper.toDto(user)
    }

    @Transactional
    fun createUser(dto: UserDto) {
        userRepository.save(userMapper.toEntity(dto))
    }

    @Transactional
    fun updateUser(id: Long, dto: UserDto) {
        val user = findUserOrThrow(id)
        user.firstname = dto.firstname
        user.lastname = dto.lastname
        user.email = dto.email
        user.birthday = dto.birthday
    }

    @Transactional
    fun remove(id: Long) {
        userRepository.deleteById(id)
    }

    private fun findUserOrThrow(id: Long) : User {
        return userRepository.findById(id)
            .orElseThrow { EntityNotFoundException("User with id = $id not found") }
    }
}
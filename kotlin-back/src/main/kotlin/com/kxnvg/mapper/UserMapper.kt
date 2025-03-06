package com.kxnvg.mapper

import com.kxnvg.dto.UserDto
import com.kxnvg.entity.User
import org.springframework.stereotype.Component

@Component
class UserMapper {

    fun toDto(entity: User) : UserDto {
        val dto = UserDto()
        dto.id = entity.id
        dto.firstname = entity.firstname
        dto.lastname = entity.lastname
        dto.email =  entity.lastname
        dto.birthday = entity.birthday

        return dto
    }

    fun toEntity(dto: UserDto) : User {
        val entity = User()
        entity.id = dto.id
        entity.firstname = dto.firstname
        entity.lastname = dto.lastname
        entity.email = dto.email
        entity.birthday = dto.birthday

        return entity
    }
}
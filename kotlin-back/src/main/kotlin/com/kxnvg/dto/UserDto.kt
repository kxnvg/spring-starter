package com.kxnvg.dto

import lombok.AllArgsConstructor
import lombok.Builder
import lombok.Data
import lombok.NoArgsConstructor
import java.time.LocalDate

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
class UserDto {

    var id: Long? = null;

    var firstname: String? = null

    var lastname: String? = null

    var email: String? = null

    var birthday: LocalDate? = null
}
package com.kxnvg.entity

import jakarta.persistence.*
import lombok.AllArgsConstructor
import lombok.Builder
import lombok.Data
import lombok.NoArgsConstructor
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.LocalDate
import java.time.LocalDateTime

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(name = "firstname", nullable = false)
    var firstname: String? = null

    @Column(name = "lastname", nullable = false)
    var lastname: String? = null

    @Column(name = "enail", nullable = false, unique = true)
    var email: String? = null

    @Column(name = "birthday", nullable = false)
    var birthday: LocalDate? = null;

    @CreationTimestamp
    @Column(name = "createdAt")
    var createdAt: LocalDateTime? = null

    @UpdateTimestamp
    @Column(name = "updatedAt")
    var updatedAt: LocalDateTime? = null
}
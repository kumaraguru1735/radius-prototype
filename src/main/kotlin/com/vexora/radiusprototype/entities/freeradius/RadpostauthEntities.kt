package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*
import org.hibernate.annotations.UpdateTimestamp
import java.time.LocalDateTime

@Entity
@Table(
    name = "radpostauth",
    indexes = [
        Index(name = "username", columnList = "username"),
        Index(name = "class", columnList = "class")
    ]
)
class RadpostauthEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null

    @Column(name = "username", length = 64, nullable = false)
    var username: String = ""

    @Column(name = "pass", length = 64, nullable = false)
    var pass: String = ""

    @Column(name = "reply", length = 32, nullable = false)
    var reply: String = ""

    @UpdateTimestamp
    @Column(name = "authdate", nullable = false, columnDefinition = "TIMESTAMP(6) DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6)")
    var authdate: LocalDateTime = LocalDateTime.now()

    @Column(name = "class", length = 64)
    var classValue: String? = null
}
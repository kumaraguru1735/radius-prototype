package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*

@Entity
@Table(
    name = "radcheck",
    indexes = [
        Index(name = "username", columnList = "username")
    ]
)
class RadcheckEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null

    @Column(name = "username", length = 64, nullable = false)
    var username: String = ""

    @Column(name = "attribute", length = 64, nullable = false)
    var attribute: String = ""

    @Column(name = "op", length = 2, nullable = false)
    var op: String = "=="

    @Column(name = "value", length = 253, nullable = false)
    var value: String = ""
}
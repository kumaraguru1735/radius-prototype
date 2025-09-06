package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*

@Entity
@Table(
    name = "radusergroup",
    indexes = [
        Index(name = "username", columnList = "username")
    ]
)
class RadusergroupEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null

    @Column(name = "username", length = 64, nullable = false)
    var username: String = ""

    @Column(name = "groupname", length = 64, nullable = false)
    var groupname: String = ""

    @Column(name = "priority", nullable = false)
    var priority: Int = 1
}
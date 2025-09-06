package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*

@Entity
@Table(
    name = "nas",
    indexes = [
        Index(name = "nasname", columnList = "nasname")
    ]
)
class NasEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null

    @Column(name = "nasname", length = 128, nullable = false)
    var nasname: String = ""

    @Column(name = "shortname", length = 32)
    var shortname: String? = null

    @Column(name = "type", length = 30)
    var type: String? = "other"

    @Column(name = "ports")
    var ports: Int? = null

    @Column(name = "secret", length = 60, nullable = false)
    var secret: String = "secret"

    @Column(name = "server", length = 64)
    var server: String? = null

    @Column(name = "community", length = 50)
    var community: String? = null

    @Column(name = "description", length = 200)
    var description: String? = "RADIUS Client"
}
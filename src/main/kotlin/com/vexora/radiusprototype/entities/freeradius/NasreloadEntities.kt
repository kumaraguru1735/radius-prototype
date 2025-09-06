package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "nasreload")
class NasreloadEntities {

    @Id
    @Column(name = "nasipaddress", length = 15, nullable = false)
    var nasipaddress: String = ""

    @Column(name = "reloadtime", nullable = false)
    var reloadtime: LocalDateTime = LocalDateTime.now()
}
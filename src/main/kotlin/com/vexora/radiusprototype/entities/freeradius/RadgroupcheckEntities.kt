package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*

@Entity
@Table(
    name = "radgroupcheck",
    indexes = [
        Index(name = "groupname", columnList = "groupname")
    ]
)
class RadgroupcheckEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Int? = null

    @Column(name = "groupname", length = 64, nullable = false)
    var groupname: String = ""

    @Column(name = "attribute", length = 64, nullable = false)
    var attribute: String = ""

    @Column(name = "op", length = 2, nullable = false)
    var op: String = "=="

    @Column(name = "value", length = 253, nullable = false)
    var value: String = ""
}
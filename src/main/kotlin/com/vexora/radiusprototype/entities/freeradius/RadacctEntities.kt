package com.vexora.radiusprototype.entities.freeradius

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(
    name = "radacct",
    indexes = [
        Index(name = "acctuniqueid", columnList = "acctuniqueid", unique = true),
        Index(name = "username", columnList = "username"),
        Index(name = "framedipaddress", columnList = "framedipaddress"),
        Index(name = "framedipv6address", columnList = "framedipv6address"),
        Index(name = "framedipv6prefix", columnList = "framedipv6prefix"),
        Index(name = "framedinterfaceid", columnList = "framedinterfaceid"),
        Index(name = "delegatedipv6prefix", columnList = "delegatedipv6prefix"),
        Index(name = "acctsessionid", columnList = "acctsessionid"),
        Index(name = "acctsessiontime", columnList = "acctsessiontime"),
        Index(name = "acctstarttime", columnList = "acctstarttime"),
        Index(name = "acctinterval", columnList = "acctinterval"),
        Index(name = "acctstoptime", columnList = "acctstoptime"),
        Index(name = "nasipaddress", columnList = "nasipaddress"),
        Index(name = "class", columnList = "class")
    ]
)
class RadacctEntities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "radacctid")
    var radacctid: Long? = null

    @Column(name = "acctsessionid", length = 64, nullable = false)
    var acctsessionid: String = ""

    @Column(name = "acctuniqueid", length = 32, nullable = false)
    var acctuniqueid: String = ""

    @Column(name = "username", length = 64, nullable = false)
    var username: String = ""

    @Column(name = "realm", length = 64)
    var realm: String? = null

    @Column(name = "nasipaddress", length = 15, nullable = false)
    var nasipaddress: String = ""

    @Column(name = "nasportid", length = 32)
    var nasportid: String? = null

    @Column(name = "nasporttype", length = 32)
    var nasporttype: String? = null

    @Column(name = "acctstarttime")
    var acctstarttime: LocalDateTime? = null

    @Column(name = "acctupdatetime")
    var acctupdatetime: LocalDateTime? = null

    @Column(name = "acctstoptime")
    var acctstoptime: LocalDateTime? = null

    @Column(name = "acctinterval")
    var acctinterval: Int? = null

    @Column(name = "acctsessiontime")
    var acctsessiontime: Long? = null

    @Column(name = "acctauthentic", length = 32)
    var acctauthentic: String? = null

    @Column(name = "connectinfo_start", length = 128)
    var connectinfoStart: String? = null

    @Column(name = "connectinfo_stop", length = 128)
    var connectinfoStop: String? = null

    @Column(name = "acctinputoctets")
    var acctinputoctets: Long? = null

    @Column(name = "acctoutputoctets")
    var acctoutputoctets: Long? = null

    @Column(name = "calledstationid", length = 50, nullable = false)
    var calledstationid: String = ""

    @Column(name = "callingstationid", length = 50, nullable = false)
    var callingstationid: String = ""

    @Column(name = "acctterminatecause", length = 32, nullable = false)
    var acctterminatecause: String = ""

    @Column(name = "servicetype", length = 32)
    var servicetype: String? = null

    @Column(name = "framedprotocol", length = 32)
    var framedprotocol: String? = null

    @Column(name = "framedipaddress", length = 15, nullable = false)
    var framedipaddress: String = ""

    @Column(name = "framedipv6address", length = 45, nullable = false)
    var framedipv6address: String = ""

    @Column(name = "framedipv6prefix", length = 45, nullable = false)
    var framedipv6prefix: String = ""

    @Column(name = "framedinterfaceid", length = 44, nullable = false)
    var framedinterfaceid: String = ""

    @Column(name = "delegatedipv6prefix", length = 45, nullable = false)
    var delegatedipv6prefix: String = ""

    @Column(name = "class", length = 64)
    var userClass: String? = null
}
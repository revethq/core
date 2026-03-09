package com.revethq.core.repository.entity

import io.quarkus.hibernate.orm.panache.kotlin.PanacheCompanion
import io.quarkus.hibernate.orm.panache.kotlin.PanacheEntityBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "revet_tags")
class TagEntity : PanacheEntityBase {
    companion object : PanacheCompanion<TagEntity>

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null

    @Column(nullable = false, length = 100)
    var name: String = ""

    @Column(nullable = false, length = 100)
    var slug: String = ""

    @Column(name = "organization_id", nullable = false)
    var organizationId: Long = 0
}

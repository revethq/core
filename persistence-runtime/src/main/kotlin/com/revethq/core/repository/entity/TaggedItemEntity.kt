package com.revethq.core.repository.entity

import io.quarkus.hibernate.orm.panache.kotlin.PanacheCompanion
import io.quarkus.hibernate.orm.panache.kotlin.PanacheEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "revet_tagged_items")
class TaggedItemEntity : PanacheEntity() {
    companion object : PanacheCompanion<TaggedItemEntity>

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id", nullable = false)
    var tag: TagEntity? = null

    @Column(name = "resource_urn", nullable = false, length = 512)
    var resourceUrn: String = ""
}

package com.example.waterintake.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Placeholder entity to satisfy Room's requirement for at least one entity.
 *
 * This entity should be REMOVED when real application entities are added.
 * Room requires at least one entity in the @Database annotation, so this
 * serves as a temporary placeholder during initial setup.
 *
 * When adding your first real entity:
 * 1. Create your entity class (e.g., UserEntity)
 * 2. Add it to @Database(entities = [UserEntity::class, ...])
 * 3. Remove PlaceholderEntity from the entities list
 * 4. Delete this file
 * 5. Add auto-migration if needed: autoMigrations = [AutoMigration(from = 1, to = 2)]
 */
@Entity(tableName = "_placeholder")
internal data class PlaceholderEntity(
    @PrimaryKey
    val id: Int = 0
)

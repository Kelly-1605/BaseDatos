package mx.edu.utng.kacc.basedatos.data.local.dao

import androidx.room.*
import mx.edu.utng.kacc.basedatos.data.local.entity.Post

@Dao
interface PostDao {
    @Query ("SELECT * FROM posts ORDER BY id DESC")
    suspend fun getAll(): List<Post>

    @Insert
    suspend fun insert (post:Post)

    @Delete
    suspend fun delete (post:Post)
}
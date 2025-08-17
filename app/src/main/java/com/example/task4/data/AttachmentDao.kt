package com.example.task4.data

import androidx.room.Insert

interface AttachmentDao {

    @Insert
    suspend fun insertAttachments(attachment: Attachment)
}
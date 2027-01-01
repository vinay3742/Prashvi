package com.vnay.prashvi.model

data class RoomDetail(
    val roomId:Int,
    val roomPassword:Int,
    val questionSet: QuestionSet,
    val teacherName: String
)
package com.vnay.prashvi.model

data class QuestionSet(
    val subject:String,
    val topic:String,
    val time: Int,
    val questions:List<Question>,
    val maxQuestion:Int = questions.size,
    val result: Result
)
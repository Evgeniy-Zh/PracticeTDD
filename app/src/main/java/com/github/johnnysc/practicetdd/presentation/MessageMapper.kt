package com.github.johnnysc.practicetdd.presentation

import com.github.johnnysc.practicetdd.domain.Mapper
import com.github.johnnysc.practicetdd.domain.MessageDomain

class MessageMapper : Mapper<List<MessageDomain>, List<MessageUi>> {
    override fun map(data: List<MessageDomain>): List<MessageUi> {
        return data.map { model ->
            when (model) {
                is MessageDomain.Base -> MessageUi.Base(model.id, model.text)
                MessageDomain.LoadMore -> MessageUi.LoadMore
                MessageDomain.LoadPrevious -> MessageUi.LoadPrevious
            }

        }
    }
}
package ru.ikom.adapterdelegates.example

import ru.ikom.adapterdelegates.adapter_delegate.DelegateItem

data class HeaderUi(
    val id: Int
) : DelegateItem {

    override fun id(item: DelegateItem): Boolean {
        val cast = item as? HeaderUi ?: return false
        return id == cast.id
    }

    override fun compareTo(item: DelegateItem): Boolean {
        val cast = item as? HeaderUi ?: return false
        return this == cast
    }

    override fun changePayload(item: DelegateItem): Any? = null
}

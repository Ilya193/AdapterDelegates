package ru.ikom.adapterdelegates.example

import ru.ikom.adapterdelegates.adapter_delegate.DelegateItem

sealed interface ColorUi : DelegateItem {

    override fun changePayload(item: DelegateItem): Any? = null

    data class Red(
        val id: Int
    ) : ColorUi {

        override fun id(item: DelegateItem): Boolean {
            val cast = item as? Red ?: return false
            return id == cast.id
        }

        override fun compareTo(item: DelegateItem): Boolean {
            val cast = item as? Red ?: return false
            return this == cast
        }
    }

    data class Green(
        val id: Int
    ) : ColorUi {

        override fun id(item: DelegateItem): Boolean {
            val cast = item as? Green ?: return false
            return id == cast.id
        }

        override fun compareTo(item: DelegateItem): Boolean {
            val cast = item as? Green ?: return false
            return this == cast
        }
    }

    data class Blue(
        val id: Int
    ) : ColorUi {

        override fun id(item: DelegateItem): Boolean {
            val cast = item as? Blue ?: return false
            return id == cast.id
        }

        override fun compareTo(item: DelegateItem): Boolean {
            val cast = item as? Blue ?: return false
            return this == cast
        }
    }
}
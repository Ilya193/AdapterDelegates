package ru.ikom.adapterdelegates.adapter_delegate

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

interface AdapterDelegate {
    fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder

    fun onBindViewHolder(holder: RecyclerView.ViewHolder, item: DelegateItem)
    fun onBindViewHolder(holder: RecyclerView.ViewHolder, item: DelegateItem, payloads: List<Any?>)

    fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder)
    fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder)

    fun onViewRecycled(holder: RecyclerView.ViewHolder)

    fun isOfViewType(item: DelegateItem): Boolean
}

abstract class BaseListAdapter(
    private val delegates: List<AdapterDelegate>
) : ListAdapter<DelegateItem, RecyclerView.ViewHolder>(BaseDiffUtil()) {

    abstract class BaseViewHolder<T: DelegateItem>(
        val view: View
    ) : RecyclerView.ViewHolder(view) {

        var onBind: ((item: T) -> Unit)? = null
            private set

        var onBindWithPayloads: ((item: T, payloads: List<Any?>) -> Unit)? = null
            private set

        var onViewAttachedToWindow: (() -> Unit)? = null
            private set

        var onViewDetachedFromWindow: (() -> Unit)? = null
            private set

        var onViewRecycled: (() -> Unit)? = null
            private set

        fun bind(block: (item: T) -> Unit) {
            onBind = block
        }

        fun bindWithPayloads(block: (item: T, payloads: List<Any?>) -> Unit) {
            onBindWithPayloads = block
        }

        fun viewAttachedToWindow(block: () -> Unit) {
            onViewAttachedToWindow = block
        }

        fun viewDetachedFromWindow(block: () -> Unit) {
            onViewDetachedFromWindow = block
        }

        fun viewRecycled(block: () -> Unit) {
            onViewRecycled = block
        }
    }

    override fun getItemViewType(position: Int): Int {
        val item = currentList[position]
        return delegates.indexOfFirst { it.isOfViewType(item) }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return delegates[viewType].onCreateViewHolder(parent)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        delegates[getItemViewType(position)].onBindViewHolder(holder, getItem(position))
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int,
        payloads: List<Any?>
    ) {
        if (payloads.isEmpty()) {
            delegates[getItemViewType(position)].onBindViewHolder(holder, getItem(position))
        }
        else {
            delegates[getItemViewType(position)].onBindViewHolder(holder, getItem(position), payloads)
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)

        val position = holder.bindingAdapterPosition
        if (position != RecyclerView.NO_POSITION) {
            delegates[getItemViewType(position)].onViewAttachedToWindow(holder)
        }
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)

        val position = holder.bindingAdapterPosition
        if (position != RecyclerView.NO_POSITION) {
            delegates[getItemViewType(position)].onViewDetachedFromWindow(holder)
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)

        val position = holder.bindingAdapterPosition
        if (position != RecyclerView.NO_POSITION) {
            delegates[getItemViewType(position)].onViewRecycled(holder)
        }
    }
}

private class BaseDiffUtil : DiffUtil.ItemCallback<DelegateItem>() {

    override fun areItemsTheSame(oldItem: DelegateItem, newItem: DelegateItem): Boolean =
        oldItem.id(newItem)

    override fun areContentsTheSame(oldItem: DelegateItem, newItem: DelegateItem): Boolean =
        oldItem.compareTo(newItem)

    override fun getChangePayload(oldItem: DelegateItem, newItem: DelegateItem): Any? =
        oldItem.changePayload(newItem)
}

inline fun <reified Item: DelegateItem> adapterDelegate(
    @LayoutRes layout: Int,
    crossinline init: BaseListAdapter.BaseViewHolder<Item>.() -> Unit,
): AdapterDelegate =
    object : AdapterDelegate {
        override fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(layout, parent, false)

            val viewHolder = object : BaseListAdapter.BaseViewHolder<Item>(view) {}

            init(viewHolder)

            return viewHolder
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, item: DelegateItem) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onBind?.invoke(item as Item)
        }

        override fun onBindViewHolder(
            holder: RecyclerView.ViewHolder,
            item: DelegateItem,
            payloads: List<Any?>
        ) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onBindWithPayloads?.invoke(item as Item, payloads)
        }

        override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewAttachedToWindow?.invoke()
        }

        override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewDetachedFromWindow?.invoke()
        }

        override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewRecycled?.invoke()
        }

        override fun isOfViewType(item: DelegateItem): Boolean = item is Item
    }

inline fun <reified Base: DelegateItem, reified Item: Base> multipleAdapterDelegate(
    @LayoutRes layout: Int,
    crossinline init: BaseListAdapter.BaseViewHolder<Item>.() -> Unit,
): AdapterDelegate =
    object : AdapterDelegate {
        override fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(layout, parent, false)

            val viewHolder = object : BaseListAdapter.BaseViewHolder<Item>(view) {}

            init(viewHolder)

            return viewHolder
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, item: DelegateItem) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onBind?.invoke(item as Item)
        }

        override fun onBindViewHolder(
            holder: RecyclerView.ViewHolder,
            item: DelegateItem,
            payloads: List<Any?>
        ) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onBindWithPayloads?.invoke(item as Item, payloads)
        }

        override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewAttachedToWindow?.invoke()
        }

        override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewDetachedFromWindow?.invoke()
        }

        override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
            @Suppress("UNCHECKED_CAST")
            (holder as BaseListAdapter.BaseViewHolder<Item>).onViewRecycled?.invoke()
        }

        override fun isOfViewType(item: DelegateItem): Boolean = item is Item
    }
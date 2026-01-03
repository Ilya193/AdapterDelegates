package ru.ikom.adapterdelegates.example

import androidx.recyclerview.widget.RecyclerView
import ru.ikom.adapterdelegates.R
import ru.ikom.adapterdelegates.adapter_delegate.adapterDelegate

fun headerType(
    onClick: (position: Int) -> Unit
) =
    adapterDelegate<HeaderUi>(
        layout = R.layout.header_content,
        init = {
            val rootView = view

            rootView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onClick(position)
            }

            bind { item: HeaderUi ->

            }

            bindWithPayloads { item: HeaderUi, payloads: List<Any?> ->

            }

            viewAttachedToWindow {

            }

            viewDetachedFromWindow {

            }

            viewRecycled {

            }
        }
    )
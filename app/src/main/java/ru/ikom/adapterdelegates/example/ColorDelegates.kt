package ru.ikom.adapterdelegates.example

import androidx.recyclerview.widget.RecyclerView
import ru.ikom.adapterdelegates.R
import ru.ikom.adapterdelegates.adapter_delegate.multipleAdapterDelegate

fun redType(
    onClick: (position: Int) -> Unit
) =
    multipleAdapterDelegate<ColorUi, ColorUi.Red>(
        layout = R.layout.red_content,
        init = {
            val rootView = view

            rootView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onClick(position)
            }

            bind { item: ColorUi.Red ->

            }

            bindWithPayloads { item: ColorUi.Red, payloads: List<Any?> ->

            }

            viewAttachedToWindow {

            }

            viewDetachedFromWindow {

            }

            viewRecycled {

            }
        }
    )

fun greenType(
    onClick: (position: Int) -> Unit
) =
    multipleAdapterDelegate<ColorUi, ColorUi.Green>(
        layout = R.layout.green_content,
        init = {
            val rootView = view

            rootView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onClick(position)
            }

            bind { item: ColorUi.Green ->

            }

            bindWithPayloads { item: ColorUi.Green, payloads: List<Any?> ->

            }

            viewAttachedToWindow {

            }

            viewDetachedFromWindow {

            }

            viewRecycled {

            }
        }
    )

fun blueType(
    onClick: (position: Int) -> Unit
) =
    multipleAdapterDelegate<ColorUi, ColorUi.Blue>(
        layout = R.layout.blue_content,
        init = {
            val rootView = view

            rootView.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onClick(position)
            }

            bind { item: ColorUi.Blue ->

            }

            bindWithPayloads { item: ColorUi.Blue, payloads: List<Any?> ->

            }

            viewAttachedToWindow {

            }

            viewDetachedFromWindow {

            }

            viewRecycled {

            }
        }
    )
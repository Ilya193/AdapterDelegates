package ru.ikom.adapterdelegates.example

import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.ikom.adapterdelegates.adapter_delegate.DelegatesAdapter
import kotlin.random.Random

class ExampleComponent : ViewModel() {

    fun onClickHeader(position: Int) {
        println("onClickHeader $position")
    }

    fun onClickRed(position: Int) {
        println("onClickRed $position")
    }

    fun onClickGreen(position: Int) {
        println("onClickGreen $position")
    }

    fun onClickBlue(position: Int) {
        println("onClickBlue $position")
    }
}

class ExampleView(
    private val recyclerView: RecyclerView,
    private val exampleComponent: ExampleComponent,
) {

    private val headerData = generateHeader()

    private val data = generateColors()

    private val headerAdapter =
        DelegatesAdapter(
            delegates =
                listOf(
                    headerType(onClick = exampleComponent::onClickHeader)
                )
        )

    private val adapter =
        DelegatesAdapter(
            delegates =
                listOf(
                    redType(onClick = exampleComponent::onClickRed),
                    greenType(onClick = exampleComponent::onClickGreen),
                    blueType(onClick = exampleComponent::onClickBlue)
                )
        )

    private val concatAdapter = ConcatAdapter(headerAdapter, adapter)

    init {
        headerAdapter.submitList(headerData)
        adapter.submitList(data)

        recyclerView.adapter = concatAdapter
        recyclerView.setHasFixedSize(true)
    }
}

private fun generateHeader() = listOf(HeaderUi(Random.nextInt()))

private fun generateColors() =
    listOf(
        ColorUi.Red(Random.nextInt()),
        ColorUi.Blue(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Blue(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Blue(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Blue(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
        ColorUi.Blue(Random.nextInt()),
        ColorUi.Green(Random.nextInt()),
        ColorUi.Red(Random.nextInt()),
    )
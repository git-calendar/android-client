package dev.jotalac.layout

import dev.jotalac.core.Event
import java.text.Collator

/** Deterministic tie-breaker for concurrent events, matching web-client utils/eventOrder.ts. */
object EventOrder {
    private fun compareText(a: String, b: String): Int {
        val collator = Collator.getInstance().apply { strength = Collator.PRIMARY }
        val base = collator.compare(a, b)
        return if (base != 0) base else a.compareTo(b)
    }

    private fun compareCodeUnits(a: String?, b: String?): Int = (a ?: "").compareTo(b ?: "")

    val tieBreak: Comparator<Event> = Comparator { a, b ->
        var diff = compareText(a.calendar, b.calendar)
        if (diff != 0) return@Comparator diff
        diff = compareText(a.title, b.title)
        if (diff != 0) return@Comparator diff
        diff = compareCodeUnits(a.id, b.id)
        if (diff != 0) return@Comparator diff
        compareCodeUnits(a.parentId, b.parentId)
    }
}

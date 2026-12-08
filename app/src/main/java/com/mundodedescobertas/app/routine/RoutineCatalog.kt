package com.mundodedescobertas.app.routine

data class RoutinePage(val picture: String, val phrase: String)
data class Routine(val id: String, val title: String, val pages: List<RoutinePage>)
enum class PainRegion { GENERAL, HEAD, BELLY, TOOTH, THROAT, EAR, ARM, LEG }
data class Feeling(val phrase: String, val picture: String = "", val pain: PainRegion? = null)

object RoutineCatalog {
    const val MEDICINE = "medicine"

    val routines = listOf(
        routine("wake", "Hora de acordar", "🌤️" to "Bom dia! Vamos acordar devagar.",
            "🛏️" to "Sente-se na cama.", "🙆" to "Estique os braços se quiser.", "🦶" to "Coloque os pés no chão."),
        routine("brush_morning", "Escovar os dentes pela manhã", "🪥" to "Vamos cuidar dos dentes para começar o dia.",
            "🪥" to "Pegue sua escova.", "🦷" to "Escove os dentes por fora e por dentro.", "🚰" to "Cuspa na pia e guarde a escova."),
        routine("breakfast", "Café da manhã", "🍌" to "Vamos fazer a primeira refeição do dia.",
            "🧼" to "Lave as mãos.", "🪑" to "Sente-se à mesa.", "🍞" to "Coma no seu ritmo."),
        routine(MEDICINE, "Hora do remédio", "🧑‍🧒" to "Nesta rotina, um adulto cuida de você.",
            "💬" to "Chame seu responsável.", "🪑" to "Espere com o adulto. Você pode contar como se sente."),
        routine("lunch", "Hora do almoço", "🍛" to "Vamos fazer uma pausa para almoçar.",
            "🧼" to "Lave as mãos.", "🍽️" to "Sente-se perto do seu prato.", "🥄" to "Coma com calma."),
        routine("snack", "Café da tarde", "🍎" to "Que tal uma pausa para o lanche?",
            "🧼" to "Lave as mãos.", "🍎" to "Sente-se para comer seu lanche.", "🥛" to "Se estiver com sede, peça água."),
        routine("toys", "Guardar os brinquedos", "🧸" to "Vamos dar um lugar para os brinquedos descansarem.",
            "🧩" to "Pegue um brinquedo de cada vez.", "📦" to "Coloque o brinquedo na caixa ou na prateleira.", "🤝" to "Peça ajuda se quiser."),
        routine("bath", "Hora do banho", "🛁" to "Vamos tomar banho com calma.",
            "🧺" to "Separe a toalha e a roupa, com ajuda se precisar.", "🫧" to "Lave o corpo e enxágue a espuma.", "🧴" to "Seque-se com a toalha e vista a roupa."),
        routine("dinner", "Hora do jantar", "🍲" to "Vamos fazer a refeição da noite.",
            "🧼" to "Lave as mãos.", "🪑" to "Sente-se à mesa.", "🍲" to "Jante no seu ritmo."),
        routine("brush_night", "Escovar os dentes antes de dormir", "🪥" to "Vamos cuidar dos dentes antes de descansar.",
            "🪥" to "Pegue sua escova.", "🦷" to "Escove os dentes por fora e por dentro.", "🚰" to "Cuspa na pia e guarde a escova."),
        routine("sleep", "Hora de dormir", "🌙" to "O dia está acabando. Vamos descansar.",
            "👕" to "Vista seu pijama.", "🛏️" to "Deite na cama e ajeite o cobertor.", "🌙" to "Apague a luz ou peça ajuda. Boa noite!")
    )
    private val ids = routines.map { it.id }

    fun normalizeOrder(order: List<String>) = (order.filter { it in ids } + ids).distinct()

    fun move(order: List<String>, id: String, offset: Int): List<String> {
        val normalized = normalizeOrder(order)
        val index = normalized.indexOf(id)
        val target = index + offset
        if (index < 0 || target !in normalized.indices) return normalized
        return normalized.toMutableList().apply { add(target, removeAt(index)) }
    }

    val feelings = listOf(
        Feeling("Estou feliz", "😊"), Feeling("Estou triste", "😢"), Feeling("Estou com raiva", "😠"),
        Feeling("Estou com medo", "😨"), Feeling("Estou preocupado", "😟"), Feeling("Estou tranquilo", "😌"),
        Feeling("Não sei como estou", "🤔"), Feeling("Estou com fome", "🍽️"), Feeling("Estou com sede", "💧"),
        Feeling("Estou com sono", "😴"), Feeling("Preciso ir ao banheiro", "🚽"), Feeling("Quero uma pausa", "⏸️"),
        Feeling("Quero silêncio", "🤫"), Feeling("Quero um abraço", "🫂"), Feeling("Preciso de ajuda", "🙋"),
        Feeling("Não quero", "✋"), Feeling("Estou com dor", pain = PainRegion.GENERAL),
        Feeling("Minha cabeça dói", pain = PainRegion.HEAD), Feeling("Minha barriga dói", pain = PainRegion.BELLY),
        Feeling("Meu dente dói", pain = PainRegion.TOOTH), Feeling("Minha garganta dói", pain = PainRegion.THROAT),
        Feeling("Meu ouvido dói", pain = PainRegion.EAR), Feeling("Meu braço dói", pain = PainRegion.ARM),
        Feeling("Minha perna dói", pain = PainRegion.LEG),
    )

    private fun routine(id: String, title: String, vararg pages: Pair<String, String>) =
        Routine(id, title, pages.map { (picture, phrase) -> RoutinePage(picture, phrase) })
}

package su.afk.yummy.tv.core.model.anime.utils

import su.afk.yummy.tv.core.model.settings.YaniContentLanguage

// Отдельный файл: статическая инициализация AnimeTitleUtils.kt падает на части устройств Android
// (ExceptionInInitializerError), и вместе с ней падал бы выбор названия.
private val UKRAINIAN_ONLY_LETTERS = Regex("[іїєґІЇЄҐ]")
private val RUSSIAN_ONLY_LETTERS = Regex("[ыэъёЫЭЪЁ]")

private fun String.looksUkrainian(): Boolean =
    UKRAINIAN_ONLY_LETTERS.containsMatchIn(this) && !RUSSIAN_ONLY_LETTERS.containsMatchIn(this)

/**
 * Украинское название тайтла: сам [title], если он украинский, иначе первое из [otherTitles]. Язык определяется
 * по буквам, которых нет в русском (`і ї є ґ`) и нет в украинском (`ы э ъ ё`): отдельного поля с украинским
 * названием сервер не отдаёт. Если подходящего нет, возвращается [title].
 */
fun ukrainianAnimeTitle(title: String, otherTitles: List<String>): String {
    if (title.looksUkrainian()) return title
    return otherTitles.asSequence().map(String::trim).firstOrNull { it.looksUkrainian() } ?: title
}

/** Название тайтла для языка контента: для украинского ищет украинский вариант, для остальных остаётся [title]. */
fun localizedAnimeTitle(title: String, otherTitles: List<String>, language: YaniContentLanguage): String =
    if (language == YaniContentLanguage.UKRAINIAN) ukrainianAnimeTitle(title, otherTitles) else title

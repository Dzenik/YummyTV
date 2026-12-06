package su.afk.yummy.tv.data.account.utils

import su.afk.yummy.tv.domain.account.model.ProfileNotification

/** Пустые кавычки вместо названия: так сервер присылает заголовок «Новая серия в аниме «»!». */
private val EMPTY_QUOTES_REGEX = Regex("«\\s*»")

/** У уведомления о новой серии в заголовке нет названия тайтла. */
internal fun ProfileNotification.needsAnimeTitle(): Boolean =
    isNewEpisode && EMPTY_QUOTES_REGEX.containsMatchIn(title)

/**
 * Подставляет название тайтла в пустые кавычки заголовка. Порядок: [animeTitle] (из кэша карточки, на языке
 * контента), затем название из данных уведомления, затем подпись ссылки из текста. Если названия нет, заголовок
 * остаётся прежним.
 */
internal fun ProfileNotification.withAnimeTitle(animeTitle: String?): ProfileNotification {
    if (!needsAnimeTitle()) return this
    val name = animeTitle?.takeIf(String::isNotBlank)
        ?: subjectTitle?.takeIf(String::isNotBlank)
        ?: links.firstOrNull()?.label?.takeIf(String::isNotBlank)
        ?: return this
    return copy(title = title.replace(EMPTY_QUOTES_REGEX) { "«$name»" })
}

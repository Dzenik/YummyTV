package su.afk.yummy.tv.data.account.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import su.afk.yummy.tv.domain.account.model.NotificationLink
import su.afk.yummy.tv.domain.account.model.ProfileNotification

class NotificationTitleUtilsTest {

    private fun notification(
        title: String = "Нова серія в аниме «»!",
        isNewEpisode: Boolean = true,
        subjectTitle: String? = null,
        links: List<NotificationLink> = emptyList(),
    ) = ProfileNotification(
        id = 1,
        dateSeconds = 0L,
        title = title,
        text = "",
        clickUri = "",
        type = "anime_episode",
        subType = "new_episode",
        viewed = false,
        objectId = null,
        isNewEpisode = isNewEpisode,
        subjectTitle = subjectTitle,
        links = links,
    )

    @Test
    fun `cached title wins over subject and link label`() {
        val result = notification(
            subjectTitle = "Субъект",
            links = listOf(NotificationLink(label = "Link", slug = "s")),
        ).withAnimeTitle("Кеш")

        assertEquals("Нова серія в аниме «Кеш»!", result.title)
    }

    @Test
    fun `subject then link label are used when nothing is cached`() {
        val link = listOf(NotificationLink(label = "Link", slug = "s"))

        assertEquals("Нова серія в аниме «Субъект»!", notification(subjectTitle = "Субъект", links = link).withAnimeTitle(null).title)
        assertEquals("Нова серія в аниме «Link»!", notification(links = link).withAnimeTitle(null).title)
    }

    @Test
    fun `title stays as is without any name`() {
        assertEquals("Нова серія в аниме «»!", notification().withAnimeTitle(null).title)
        assertEquals("Нова серія в аниме «»!", notification().withAnimeTitle("  ").title)
    }

    @Test
    fun `filled titles and other notification kinds are not touched`() {
        assertFalse(notification(title = "Нова серія в аниме «Фрирен»!").needsAnimeTitle())
        assertFalse(notification(isNewEpisode = false).needsAnimeTitle())
        assertEquals("Нова серія в аниме «Фрирен»!", notification(title = "Нова серія в аниме «Фрирен»!").withAnimeTitle("Другое").title)
        assertTrue(notification(title = "Нова серія в аниме «  »!").needsAnimeTitle())
    }

    @Test
    fun `names with regex special characters are inserted literally`() {
        assertEquals("Нова серія в аниме «Re:Zero $1 \\d»!", notification().withAnimeTitle("Re:Zero $1 \\d").title)
    }
}

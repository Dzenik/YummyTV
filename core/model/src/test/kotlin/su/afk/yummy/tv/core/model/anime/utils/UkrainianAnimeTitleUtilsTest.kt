package su.afk.yummy.tv.core.model.anime.utils

import org.junit.Assert.assertEquals
import org.junit.Test
import su.afk.yummy.tv.core.model.settings.YaniContentLanguage
import su.afk.yummy.tv.core.testing.BaseUnitTest

class UkrainianAnimeTitleUtilsTest : BaseUnitTest() {

    @Test
    fun `ukrainian title is picked from other titles by ukrainian letters`() {
        val others = listOf("Tensei Goblin", "Я перевоплотился в гоблина, вопросы есть?", "Я перевтілився в гобліна, питання?")

        assertEquals(
            "Я перевтілився в гобліна, питання?",
            ukrainianAnimeTitle("Я перевоплотился в гоблина, вопросы есть?", others),
        )
    }

    @Test
    fun `main title is kept when it is already ukrainian or nothing ukrainian exists`() {
        assertEquals("У пошуках зомбі", ukrainianAnimeTitle("У пошуках зомбі", listOf("Я перевтілився", "Zombie")))
        assertEquals("Мами-экстрасенс", ukrainianAnimeTitle("Мами-экстрасенс", listOf("Mami", "Мамы")))
    }

    @Test
    fun `localized title falls back to the main title for non ukrainian content`() {
        val others = listOf("Я перевтілився в гобліна, питання?")

        assertEquals("Основное", localizedAnimeTitle("Основное", others, YaniContentLanguage.RUSSIAN))
        assertEquals(others.single(), localizedAnimeTitle("Основное", others, YaniContentLanguage.UKRAINIAN))
    }
}

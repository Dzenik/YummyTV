package su.afk.yummy.tv.feature.details.utils

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AnimeSiteLinkUtilsTest {

    @Test
    fun `regular slugs are accepted`() {
        assertTrue("naruto-1234".isSafeAnimeSlug())
        assertTrue("one_piece.v2~x".isSafeAnimeSlug())
    }

    @Test
    fun `slugs that could change the api path are rejected`() {
        listOf("..", ".", "a/b", "../profile", "x?y=1", "x#f", "a b", "", "%2e%2e").forEach {
            assertFalse("'$it' must be rejected", it.isSafeAnimeSlug())
        }
    }
}

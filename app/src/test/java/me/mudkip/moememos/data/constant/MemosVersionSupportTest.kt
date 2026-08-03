package me.mudkip.moememos.data.constant

import net.swiftzer.semver.SemVer
import org.junit.Assert.assertEquals
import org.junit.Test

class MemosVersionSupportTest {
    @Test
    fun supportsMemos0300() {
        assertEquals("0.30.0", MemosVersionSupport.MEMOS_V1_MAX_VERSION_NAME)
        assertEquals(SemVer(0, 30, 0), MemosVersionSupport.MEMOS_V1_MAX_VERSION)
    }
}

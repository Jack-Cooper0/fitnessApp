package org.insbaixcamp.fitnessapp

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.insbaixcamp.fitnessapp.data.SharedPreferencesManager
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class PreferencesIntegrationTest {
    @Test
    fun guardarIRecuperarPes() {
        val context = InstrumentationRegistry
            .getInstrumentation().targetContext
        val manager = SharedPreferencesManager.getInstance(context)
        val clau = "test_pes_${UUID.randomUUID()}"
        try {
            manager.putFloat(clau, 72.5f)
            assertEquals(72.5f, manager.getFloat(clau), 0.001f)
        } finally {
            context.getSharedPreferences("fitness_app_prefs", 0)
                .edit().remove(clau).commit()
        }
    }
}

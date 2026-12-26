
package com.nuvio.app.features.settings

import com.nuvio.app.features.player.DeviceLanguagePreferences
import nuvio.composeapp.generated.resources.Res
import nuvio.composeapp.generated.resources.lang_english
import nuvio.composeapp.generated.resources.lang_german
import nuvio.composeapp.generated.resources.lang_turkish
import nuvio.composeapp.generated.resources.settings_appearance_app_language_device
import org.jetbrains.compose.resources.StringResource

enum class AppLanguage(
    val code: String,
    val labelRes: StringResource,
) {
    DEVICE("device", Res.string.settings_appearance_app_language_device),
    ENGLISH("en", Res.string.lang_english),
    GERMAN("de", Res.string.lang_german),
    TURKISH("tr", Res.string.lang_turkish),
    ;

    fun isRightToLeft(): Boolean {
        val languageCode =
            if (this == DEVICE) DeviceLanguagePreferences.preferredLanguageCodes().firstOrNull()
            else code

        return normalizedCode(languageCode)?.substringBefore('-') in setOf("ar", "he", "ur")
    }

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull {
                it.code.equals(normalizedCode(code), ignoreCase = true)
            } ?: DEVICE

        fun availableForAppearance(
            notflix: Boolean,
            selected: AppLanguage,
        ): List<AppLanguage> = entries

        private fun normalizedCode(code: String?): String? =
            code?.trim()?.replace('_', '-')?.lowercase()
    }
}

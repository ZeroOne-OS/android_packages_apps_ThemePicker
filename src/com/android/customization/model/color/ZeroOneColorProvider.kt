/*
 * SPDX-FileCopyrightText: DerpFest AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.customization.model.color

import android.content.Context
import android.content.theming.ThemeStyle
import com.android.customization.model.ResourceConstants
import com.android.customization.model.color.ColorProviderUtil.COLOR_SOURCE_PRESET
import com.android.customization.picker.color.shared.model.ColorType
import com.android.systemui.monet.ColorScheme
import com.android.themepicker.R

class ZeroOneColorProvider(private val context: Context) {
    fun getZeroOneColors(): List<ColorOptionImpl> {
        val colors = mutableListOf<ColorOptionImpl>()

        // Get ZeroOne colors from resources
        val colorMap =
            listOf(
                Pair(R.color.zeroone_vader_red, "Vader Red"),
                Pair(R.color.zeroone_ocean_blue, "Ocean Blue"),
                Pair(R.color.zeroone_forest_green, "Forest Green"),
                Pair(R.color.zeroone_sunset_orange, "Sunset Orange"),
                Pair(R.color.zeroone_purple_haze, "Purple Haze"),
                Pair(R.color.zeroone_teal_dream, "Teal Dream"),
                Pair(R.color.zeroone_golden_hour, "Golden Hour"),
                Pair(R.color.zeroone_midnight_blue, "Midnight Blue"),
                Pair(R.color.zeroone_rose_gold, "Rose Gold"),
                Pair(R.color.zeroone_emerald_city, "Emerald City"),
                Pair(R.color.zeroone_crimson_tide, "Crimson Tide"),
                Pair(R.color.zeroone_azure_sky, "Azure Sky"),
            )

        // Create color options for each ZeroOne color
        colorMap.forEachIndexed { index, (colorRes, name) ->
            val color = context.resources.getColor(colorRes, context.theme)
            val builder = ColorOptionImpl.Builder()
            builder.title = name
            builder.seedColors = listOf(color)
            builder.source = COLOR_SOURCE_PRESET
            builder.type = ColorType.ZEROONE_COLOR
            builder.style = ThemeStyle.VIBRANT
            builder.index = index + 1

            // Set light and dark theme colors
            val lightColorScheme = ColorScheme(color, /* darkTheme= */ false, ThemeStyle.VIBRANT)
            val darkColorScheme = ColorScheme(color, /* darkTheme= */ true, ThemeStyle.VIBRANT)

            builder.lightColors = getLightColorPreview(lightColorScheme)
            builder.darkColors = getDarkColorPreview(darkColorScheme)

            // Add overlay packages
            builder.addOverlayPackage(ResourceConstants.OVERLAY_CATEGORY_COLOR, toColorString(color))
            builder.addOverlayPackage(
                ResourceConstants.OVERLAY_CATEGORY_SYSTEM_PALETTE,
                toColorString(color),
            )

            colors.add(builder.build())
        }

        return colors
    }

    private fun getLightColorPreview(colorScheme: ColorScheme): IntArray {
        return intArrayOf(
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
        )
    }

    private fun getDarkColorPreview(colorScheme: ColorScheme): IntArray {
        return intArrayOf(
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
        )
    }

    private fun toColorString(color: Int): String {
        return String.format("#%08X", color)
    }
}

/*
 * Copyright 2026 Evergreenpro
 * Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0
 */

package com.evergreenpro.mornyeprovider.xposed

/** 模块常量。 */
object Constants {
    const val PROVIDER_PACKAGE_NAME: String = "com.evergreenpro.mornyeprovider"

    /** Mornye 正式版与 debug 版（applicationIdSuffix = ".debug"）。 */
    const val MORNYE_PACKAGE_NAME: String = "com.zarz.mornye"
    const val MORNYE_DEBUG_PACKAGE_NAME: String = "com.zarz.mornye.debug"

    const val LOG_TAG: String = "MornyeProvider"

    /** audio_service 把 Dart `MediaItem.extras` 原样放进 MediaMetadata，这两个 key 来自 Mornye。 */
    const val EXTRA_SOURCE: String = "source"
    const val EXTRA_RESOLVED_SOURCE: String = "resolvedSource"

    /** 简单的音符图标。 */
    const val ICON: String =
        "<svg viewBox=\"0 0 24 24\" width=\"64\" height=\"64\" xmlns=\"http://www.w3.org/2000/svg\">" +
                "<path fill=\"#444444\" d=\"M12 3v10.55A4 4 0 1 0 14 17V7h4V3h-6z\"/></svg>"
}

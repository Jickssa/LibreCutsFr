package com.tharunbirla.librecuts.utils

import com.tharunbirla.librecuts.R

enum class ErrorCode(val code: String, val descriptionRes: Int) {
    FFMPEG_EXECUTION_FAILED("LC-101", R.string.error_ffmpeg_failed),
    FONT_MISSING("LC-102", R.string.error_font_missing),
    FILE_NOT_FOUND("LC-201", R.string.error_file_missing),
    GALLERY_SAVE_FAILED("LC-202", R.string.error_gallery_save),
    OUT_OF_MEMORY("LC-301", R.string.error_out_of_memory),
    UNEXPECTED_CRASH("LC-500", R.string.error_unexpected_crash)
}

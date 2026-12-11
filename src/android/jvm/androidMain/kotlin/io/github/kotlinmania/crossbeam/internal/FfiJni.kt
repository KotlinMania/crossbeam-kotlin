package io.github.kotlinmania.crossbeam.internal

import java.io.File

/** JNI backend for the same OS primitives used by the Kotlin/Native port. */
internal object FfiJni {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val mapped = System.mapLibraryName("ffi_jni")
        val pathSep = System.getProperty("path.separator") ?: ":"
        val libPathProp = System.getProperty("java.library.path") ?: ""
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) {
                continue
            }
            val candidate = File(dirEntry, mapped)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        System.loadLibrary("ffi_jni")
    }

    @JvmStatic external fun threadId(): Long

    @JvmStatic external fun spinLoop()

    @JvmStatic external fun yieldThread()
}

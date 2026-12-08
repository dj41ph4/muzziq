package com.metrolist.desktop.storage

import com.metrolist.shared.utils.OsUtil
import java.nio.file.FileSystemException
import java.nio.file.Files
import java.nio.file.Path

internal fun createTestSymlink(link: Path, target: Path): Boolean =
    try {
        Files.createSymbolicLink(link, target)
        true
    } catch (error: FileSystemException) {
        // Windows only grants symbolic link creation to specific users and configurations.
        if (!OsUtil.isWindows) throw error
        false
    }

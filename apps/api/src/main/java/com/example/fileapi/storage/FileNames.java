package com.example.fileapi.storage;

import java.util.UUID;

final class FileNames
{
    private FileNames() {};

    static String newKey(String originalName)
    {
        return UUID.randomUUID() + "-" + safeName(originalName);
    }

    /*
     * Cleans names and shortens names from anything that could potentially be harmful
     */
    static String safeName(String originalName)
    {
        if (originalName == null || originalName.isBlank()) return "file";

        String safe = originalName.replace('\\', '/');
        safe = safe.substring(safe.lastIndexOf('/') + 1);
        safe.replaceAll("[^a-zA-Z0-9._-]", "_");
        if (safe.length() > 100) safe = safe.substring(safe.length() - 100);

        return (safe.isBlank() || safe.equals(".") || safe.equals("..")) ? "file" : safe;
    }
}

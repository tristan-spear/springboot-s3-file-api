package com.example.fileapi.storage;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface FileStorage
{
    /*
     * Stores the file bytes and returns the key that they can be fetched with.
     */
    String save(String originalName, String contentType, long size, InputStream data) throws IOException;

    /*
     * Opens a stored file specified by the key. Throws StoredFileNotFound Exception if it does not exist.
     */
    StoredObject load(String key) throws IOException;

    /*
     * Returns a list of the keys for every stored file.
     */
    List<String> list() throws IOException;

    /*
     * Deletes stored file specified by the key. Throws StoredFileNotFound Exception if it does not exist.
     */
    void delete(String key);
}

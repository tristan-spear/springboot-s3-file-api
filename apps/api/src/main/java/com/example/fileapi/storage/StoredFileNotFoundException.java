package com.example.fileapi.storage;

public class StoredFileNotFoundException extends RuntimeException
{
    public StoredFileNotFoundException(String key)
    {
        super("No stored file found with key: " + key);
    }
}

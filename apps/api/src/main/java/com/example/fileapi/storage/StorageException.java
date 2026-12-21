package com.example.fileapi.storage;

/*
 * Storage backend itself failed
 * (disk error, S3 outage, bad permissions)
 */
public class StorageException extends RuntimeException
{
    public StorageException(String message, Throwable cause){
        super(message, cause);
    }
}

package com.example.fileapi.storage;

import java.io.InputStream;

public record StoredObject(InputStream stream, String contentType, long size) {}

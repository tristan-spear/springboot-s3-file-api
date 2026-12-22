package com.example.fileapi.storage;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class LocalFileStorage implements FileStorage
{
    private final Path root;

    public LocalFileStorage(@Value("${app.storage.local-dir}") String dir) throws IOException
    {
        this.root = Path.of(dir).toAbsolutePath().normalize();
        Files.createDirectories(root);
    }

    @Override
    public String save(String originalName, String contentType, long size, InputStream data) throws IOException
    {
        String key = FileNames.newKey(originalName);
        Files.copy(data, resolve(key));
        return key;
    }

    @Override
    public StoredObject load(String key) throws IOException
    {
        Path file = resolve(key);
        if (!Files.isRegularFile(file)) throw new StoredFileNotFoundException(key);
        String type = Files.probeContentType(file);
        return new StoredObject(
                Files.newInputStream(file),
                type != null ? type : "application/octet-stream",
                Files.size(file)
        );
    }

    @Override
    public List<String> list() throws IOException
    {
        try (Stream<Path> files = Files.list(root))
        {
            return files.filter(Files::isRegularFile)
                    .map(p -> p.getFileName().toString())
                    .sorted()
                    .toList();
        }
    }

    @Override
    public void delete(String key) throws IOException
    {}


    private Path resolve(String key){}
}
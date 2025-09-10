package com.example.sitemesh.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


@Service
public class FileStorageService {


private final Path rootLocation;


public FileStorageService(@Value("${app.upload.dir:uploads}") String uploadDir) {
this.rootLocation = Paths.get(uploadDir);
try { Files.createDirectories(rootLocation); } catch (IOException e) { throw new RuntimeException(e); }
}


public String store(MultipartFile file, String filename) {
try {
if (file == null || file.isEmpty()) return null;
Path dest = this.rootLocation.resolve(filename);
Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
return dest.toString();
} catch (IOException e) {
throw new RuntimeException("Failed to store file", e);
}
}
}
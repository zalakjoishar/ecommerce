package com.learn.ecommerce.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

public class FileServiceImpl implements FileService {

	@Override
	public String uploadFile(MultipartFile file, String path) throws IOException {
		String originalFileName=file.getOriginalFilename();
		String fileName=UUID.randomUUID().toString();
		String extension=originalFileName.substring(originalFileName.lastIndexOf("."));
		String fileNameWithExtension=fileName+extension;
		String fullPathWithFileName=path+fileName;
		if (extension.equalsIgnoreCase(".png") || extension.equalsIgnoreCase(".jpeg")||extension.equalsIgnoreCase(".jpg")) {
			File folder=new File(path);
			if(!folder.exists()) {
				folder.mkdir();
			}
		} else {

		}
		return null;
	}

	@Override
	public InputStream getResource(String path, String name) throws FileNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

}

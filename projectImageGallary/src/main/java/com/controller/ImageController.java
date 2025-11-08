package com.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.model.Image;
import com.service.ImageService;

import jakarta.annotation.Resource;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ImageController {
	
	@Autowired
	private ImageService imgService;
	
	@PostMapping("/addimg")
	public ResponseEntity<String> addImage(@RequestParam("file") MultipartFile file)
	{
		Image img = imgService.addImage(file);
		
		return ResponseEntity.ok("Image Add"+ img.getName());
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Image>> getAllImage()
	{
		List<Image> listimage = imgService.getAllImage();
		
		return ResponseEntity.status(HttpStatus.OK).body(listimage);
	}
	
	@GetMapping("/getOne/{id}")
	public ResponseEntity<ByteArrayResource> getOneImage(@PathVariable Long id)
	{
		Optional<Image> img = imgService.getOneImage(id);
		
		Image image = img.get();
		
		return ResponseEntity.status(HttpStatus.OK).body(new ByteArrayResource(image.getImageData()));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteImage(@PathVariable Long id)
	{
		imgService.deleteImageFile(id);
		return ResponseEntity.ok("Image deleted successfully with ID: "+ id);
	}

}

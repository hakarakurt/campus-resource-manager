/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import exception.ResourceNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.LibraryResource;

/**
 *
 * @author Huseyin
 */
public class ResourceRepository {
    private final Map<String, LibraryResource> resources = new HashMap<>();
    
    public void save(LibraryResource resource){
        if(resource == null){
            throw new IllegalArgumentException("Resource cannot be null");
        }
        resources.put(resource.getResourceId(), resource);
    }
    
    public LibraryResource findById(String id){
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Resource ID cannot be null or blank");
        }
        LibraryResource resource = resources.get(id);
        if (resource == null) {
            throw new ResourceNotFoundException("Resource not found with ID: " + id);
        }
        return resource;
    }
    
    public List<LibraryResource> findAll() {
        return new ArrayList<>(resources.values());
    }
}

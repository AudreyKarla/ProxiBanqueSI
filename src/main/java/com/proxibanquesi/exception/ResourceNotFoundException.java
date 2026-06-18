package com.proxibanquesi.exception;

// Exception métier personnalisée : lancée quand une ressource n'est pas trouvée
// On étend RuntimeException pour ne pas être obligé de la déclarer dans les signatures de méthode
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

package tn.esprit.autoloc.autolocapi.exception;

public class ResourceNotFoundException extends RuntimeException {

    // Nouveau constructeur générique
    public ResourceNotFoundException(String resourceName, Object fieldValue) {
        super(resourceName + " introuvable avec la valeur : " + fieldValue);
    }

    // Constructeur simple (si vous n'avez qu'un message)
    public ResourceNotFoundException(String message) {
        super(message);
    }
}


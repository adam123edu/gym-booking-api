package se.edugrade.java25.enterprise.gym.exception;

public class GymClassNotFoundException extends RuntimeException {

    public GymClassNotFoundException(Long id) {
        super("Gymclass with id " + id + "not found");
    }
}

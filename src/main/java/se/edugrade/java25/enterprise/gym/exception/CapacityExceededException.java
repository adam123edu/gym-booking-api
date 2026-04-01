package se.edugrade.java25.enterprise.gym.exception;

public class CapacityExceededException extends RuntimeException {

    public CapacityExceededException(String className, int maxParticipants) {
        super("GymClass " + className + " is full (max " + maxParticipants + " participants)");
    }
}

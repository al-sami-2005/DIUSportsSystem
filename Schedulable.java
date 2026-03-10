// FILE: Schedulable.java

public interface Schedulable {
    // Any class implementing this MUST define how to schedule an event
    void scheduleEvent(String date, String time, String venue);
}
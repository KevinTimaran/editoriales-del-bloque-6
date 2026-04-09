package Ejercicio5;

public class Disc extends Publication {
    private float durationMinutes;

    public Disc() {
        super();
        this.durationMinutes = 0.0f;
    }

    public Disc(float durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Disc(float durationMinutes, String title, double price) {
        super(title, price);
        this.durationMinutes = durationMinutes;
    }

    public float getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(float durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        return "Disc [title=" + getTitle() +
               ", price=" + getPrice() +
               ", durationMinutes=" + durationMinutes + "]";
    }
}


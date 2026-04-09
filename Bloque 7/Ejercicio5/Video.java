package Ejercicio5;


public class Video extends Publication {
    private float durationHours;
    private LanguageType language;

    public Video() {
        super();
        this.durationHours = 0.0f;
        this.language = LanguageType.SPANISH;
    }

    public Video(float durationHours, LanguageType language) {
        this.durationHours = durationHours;
        this.language = language;
    }

    public Video(float durationHours, LanguageType language, String title, double price) {
        super(title, price);
        this.durationHours = durationHours;
        this.language = language;
    }

    public void operation() {
    }

    public float getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(float durationHours) {
        this.durationHours = durationHours;
    }

    public LanguageType getLanguage() {
        return language;
    }

    public void setLanguage(LanguageType language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "Video [title=" + getTitle() + ", price=" + getPrice() +
               ", durationHours=" + durationHours + ", language=" + language + "]";
    }
}
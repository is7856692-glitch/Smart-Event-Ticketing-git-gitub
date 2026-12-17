public class hjh {

    String title;
    String author;
    private boolean isAvailable;

    hjh(String title, String author, boolean isAvailable) {

        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;

    }

    boolean getIsAvailable() {
        return isAvailable;
    }

    void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;

    }

    public static void main(String[] args) {

        hjh book1 = new hjh("java", "HEMA", true);

        System.out.println("isAvailable: " + book1.getIsAvailable());

        book1.setIsAvailable(false);
        System.out.println("isAvailable: " + book1.getIsAvailable());

    }

}

package COLLECTIONPROJECT;
import java.util.*;

class Box {
    private Double length;
    private Double width;
    private Double height;

    public Box(Double length, Double width, Double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public Double getLength() {
        return length;
    }

    public Double getWidth() {
        return width;
    }

    public Double getHeight() {
        return height;
    }

    public Double getVolume() {
        return length * width * height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Box)) return false;
        Box other = (Box) obj;
        return Math.abs(this.getVolume() - other.getVolume()) < 0.001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Math.round(getVolume() * 1000)); 
    }

    @Override
    public String toString() {
        return String.format("Length = %.1f Width = %.1f Height = %.1f Volume = %.2f",
                length, width, height, getVolume());
    }
}

public class SetOfBoxes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Box> boxSet = new LinkedHashSet<>();

        System.out.println("Enter the number of Box");
        int n = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter the Box " + i + " details");
            System.out.println("Enter Length");
            Double length = Double.parseDouble(scanner.nextLine().trim());
            System.out.println("Enter Width");
            Double width = Double.parseDouble(scanner.nextLine().trim());
            System.out.println("Enter Height");
            Double height = Double.parseDouble(scanner.nextLine().trim());

            Box box = new Box(length, width, height);
            boxSet.add(box);
        }

        System.out.println("Unique Boxes in the Set are");
        for (Box box : boxSet) {
            System.out.println(box);
        }
    }
}
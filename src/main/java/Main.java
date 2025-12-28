import java.io.File;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static int getTotalNumberOfContentions(File file) {
        int totalNumberOfContentions = 0;
        HashMap<Integer, Boolean> forksStatus = new HashMap<>();

        for (int i = 1; i < 5; i++) {
            forksStatus.put(i, true);
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (!line.isBlank()) {
                    String[] parts = line.split(",");
                    String action = parts[1];
                    int forkNumber = Integer.parseInt(parts[2]);

                    switch (action) {
                        case "pick" -> {
                            if (forksStatus.get(forkNumber).equals(true)) {
                                forksStatus.put(forkNumber, false);
                            } else {
                                totalNumberOfContentions++;
                            }
                        }
                        case "release" -> forksStatus.put(forkNumber, true);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return totalNumberOfContentions;
    }

    public static void main(String[] args) {
        File file  = new File("src/main/resources/hyperskill-dataset-119035569.txt");
        System.out.println(getTotalNumberOfContentions(file));
    }
}

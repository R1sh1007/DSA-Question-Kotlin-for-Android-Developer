package com.example.dsainkotlin.array.javaCode;


import java.util.*;
        import java.util.concurrent.*;
        import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Created by Rishi Porwal
 */
class UserModel {
    private final String name;
    private final int age;

    public UserModel(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return "UserModel{name='" + name + "', age=" + age + "}";
    }
}

public class StreamExample {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        List<UserModel> userList = Arrays.asList(
                new UserModel("Rishi", 18),
                new UserModel("Porwal", 28),
                new UserModel("Gopal", 22),
                new UserModel("Abishek", 35),
                new UserModel("Shubham", 29)
        );

        // 🔹 Basic Level

        // map -> transform each element
        List<String> names = userList.stream()
                .map(UserModel::getName)
                .collect(Collectors.toList());
        System.out.println("map -> names: " + names);

        // flatMap example
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        // Each number mapped to a list of its square and cube
        List<Integer> result = numbers.stream()
                .flatMap(num -> Stream.of(num * num, num * num * num))
                .collect(Collectors.toList());
        System.out.println("flatMap result: " + result);

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5)
        );
        List<Integer> flatList = nestedList.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("flatMap nested: " + flatList);

        // 🔹 Example 2: filter + map
        List<String> filteredNames = userList.stream()
                .filter(user -> user.getAge() > 25)
                .map(UserModel::getName)
                .collect(Collectors.toList());
        System.out.println("filter + map -> names with age > 25: " + filteredNames);

        // 🔹 Example 3: Simulating mapLatest with CompletableFuture (simplified)
        System.out.println("mapLatest simulation -> start");
        List<String> flowValues = Arrays.asList("A", "B", "C");
        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (String value : flowValues) {
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Processing " + value + " ...");
                try {
                    Thread.sleep(200); // pretend it's heavy work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "Done with " + value;
            }, executor).thenAccept(System.out::println);
            Thread.sleep(100); // delay between emissions
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.SECONDS);

        // Q1. Difference between Arrays.asList() and ArrayList?
        List<String> readOnly = Arrays.asList("A", "B");
        List<String> modifiable = new ArrayList<>(Arrays.asList("X", "Y"));
        modifiable.add("Z");
        System.out.println("Q1 -> readOnly: " + readOnly + ", modifiable: " + modifiable);

        // Q2. How filter works?
        List<UserModel> filtered = userList.stream()
                .filter(user -> user.getAge() > 25)
                .collect(Collectors.toList());
        System.out.println("Q2 -> filtered (age > 25): " + filtered);

        // Q3. If no element matches filter?
        List<UserModel> emptyList = userList.stream()
                .filter(user -> user.getAge() > 100)
                .collect(Collectors.toList());
        System.out.println("Q3 -> emptyList: " + emptyList);

        // Q4. Difference between sorted and sorted with comparator?
        List<UserModel> sortedByName = userList.stream()
                .sorted(Comparator.comparing(UserModel::getName))
                .collect(Collectors.toList());
        List<UserModel> sortedWithCustom = userList.stream()
                .sorted(Comparator.comparing(UserModel::getName)
                        .thenComparingInt(UserModel::getAge))
                .collect(Collectors.toList());
        System.out.println("Q4 -> sortedByName: " + sortedByName);
        System.out.println("Q4 -> sortedWithCustom: " + sortedWithCustom);

        // Q5. Sort list in descending order by age
        List<UserModel> descByAge = userList.stream()
                .sorted(Comparator.comparingInt(UserModel::getAge).reversed())
                .collect(Collectors.toList());
        System.out.println("Q5 -> descByAge: " + descByAge);

        // 🔹 Intermediate Level

        // Q6. Return top 2 oldest users
        List<UserModel> top2Oldest = userList.stream()
                .sorted(Comparator.comparingInt(UserModel::getAge).reversed())
                .limit(2)
                .collect(Collectors.toList());
        System.out.println("Q6 -> top2Oldest: " + top2Oldest);

        // Q7. Group users by age
        Map<Integer, List<UserModel>> groupedByAge = userList.stream()
                .collect(Collectors.groupingBy(UserModel::getAge));
        System.out.println("Q7 -> groupedByAge: " + groupedByAge);

        // Q8. Sort by name first, then by age
        List<UserModel> sortByNameThenAge = userList.stream()
                .sorted(Comparator.comparing(UserModel::getName)
                        .thenComparingInt(UserModel::getAge))
                .collect(Collectors.toList());
        System.out.println("Q8 -> sortByNameThenAge: " + sortByNameThenAge);

        // Q9. Difference between map and flatMap?
        List<String> userNames = userList.stream()
                .map(UserModel::getName)
                .collect(Collectors.toList());
        System.out.println("Q9 -> userNames: " + userNames);

        // Q10. Output type of filter?
        List<UserModel> resultType = userList.stream()
                .filter(user -> user.getAge() > 20)
                .collect(Collectors.toList());
        System.out.println("Q10 -> resultType (age > 20): " + resultType);

        // 🔹 Advanced Level

        // Q11. Convert list into Map<name, age> using toMap
        Map<String, Integer> nameAgeMap = userList.stream()
                .collect(Collectors.toMap(UserModel::getName, UserModel::getAge));
        System.out.println("Q11 -> nameAgeMap: " + nameAgeMap);

        // Q12. Check if all users are above 18
        boolean allAbove18 = userList.stream()
                .allMatch(user -> user.getAge() > 18);
        System.out.println("Q12 -> allAbove18: " + allAbove18);

        // Q13. Difference between anyMatch, allMatch, noneMatch?
        boolean anyAbove30 = userList.stream()
                .anyMatch(user -> user.getAge() > 30);
        boolean allAbove10 = userList.stream()
                .allMatch(user -> user.getAge() > 10);
        boolean noneAbove40 = userList.stream()
                .noneMatch(user -> user.getAge() > 40);
        System.out.println("Q13 -> anyAbove30: " + anyAbove30 +
                ", allAbove10: " + allAbove10 +
                ", noneAbove40: " + noneAbove40);

        // Q14. Safely find oldest user
        Optional<UserModel> oldestUser = userList.stream()
                .max(Comparator.comparingInt(UserModel::getAge));
        System.out.println("Q14 -> oldestUser: " + oldestUser.orElse(null));

        // Q15. Efficient for large list -> use Stream (already efficient)
        List<UserModel> efficient = userList.stream()
                .filter(user -> user.getAge() > 25)
                .sorted(Comparator.comparing(UserModel::getName))
                .collect(Collectors.toList());
        System.out.println("Q15 -> efficient with stream: " + efficient);
    }
}
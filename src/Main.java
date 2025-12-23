public class Main {
    public static void main(String[] args) {

        Patient[] patients = {
                new Patient("Иванова", "жен", 25),
                new Patient("Петров", "муж", 40),
                new Patient("Сидорова", "жен", 30),
                new Patient("Кузнецов", "муж", 35),
                new Patient("Орлова", "жен", 50)
        };

        int sumAge = 0;
        int womenCount = 0;

        for (Patient p : patients) {
            sumAge += p.getAge();
            if (p.getGender().equalsIgnoreCase("жен")) {
                womenCount++;
            }
        }

        double averageAge = (double) sumAge / patients.length;

        System.out.println("Средний возраст: " + averageAge);
        System.out.println("Количество женщин: " + womenCount);
    }
}


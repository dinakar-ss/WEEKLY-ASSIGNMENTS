

    // ==================================================
    // LEVEL 1
    // ==================================================

    // Question 1
    static void level1Q1() {
        System.out.print("Enter First String: ");
        String s1 = sc.next();

        System.out.print("Enter Second String: ");
        String s2 = sc.next();

        boolean result = compareStrings(s1, s2);

        System.out.println("Using charAt(): " + result);
        System.out.println("Using equals(): " + s1.equals(s2));
    }

    static boolean compareStrings(String a, String b) {
        if (a.length() != b.length())
            return false;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i))
                return false;
        }
        return true;
    }

    // Question 2
    static void level1Q2() {
        System.out.print("Enter String: ");
        String str = sc.next();

        System.out.print("Enter Start Index: ");
        int start = sc.nextInt();

        System.out.print("Enter End Index: ");
        int end = sc.nextInt();

        String sub = "";

        for (int i = start; i < end; i++) {
            sub += str.charAt(i);
        }

        System.out.println("Using charAt(): " + sub);
        System.out.println("Using substring(): " + str.substring(start, end));
    }

    // Question 3
    static void level1Q3() {
        System.out.print("Enter String: ");
        String str = sc.next();

        char[] arr = new char[str.length()];

        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }

        System.out.println("User Defined Method:");
        for (char c : arr)
            System.out.print(c + " ");

        System.out.println("\nBuilt-in toCharArray():");
        for (char c : str.toCharArray())
            System.out.print(c + " ");
    }

    // Question 4
    static void level1Q4() {
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException Handled");
        }
    }

    // ==================================================
    // LEVEL 2
    // ==================================================

    // Question 1
    static void level2Q1() {
        System.out.print("Enter String: ");
        String str = sc.next();

        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }

        System.out.println("Length Without length(): " + count);
        System.out.println("Using length(): " + str.length());
    }

    // Question 2
    static void level2Q2() {
        System.out.print("Enter Sentence: ");
        String str = sc.nextLine();

        String[] words = str.split(" ");

        System.out.println("Words:");
        for (String word : words)
            System.out.println(word);
    }

    // Question 3
    static void level2Q3() {
        System.out.print("Enter Sentence: ");
        String str = sc.nextLine();

        String[] words = str.split(" ");

        System.out.println("Word\tLength");

        for (String word : words) {
            System.out.println(word + "\t" + word.length());
        }
    }

    // ==================================================
    // LEVEL 3
    // ==================================================

    // Question 1
    static void level3Q1() {
        double[][] person = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter Weight (kg): ");
            person[i][0] = sc.nextDouble();

            System.out.print("Enter Height (cm): ");
            person[i][1] = sc.nextDouble();
        }

        System.out.println("\nWeight\tHeight\tBMI\tStatus");

        for (int i = 0; i < 10; i++) {
            double weight = person[i][0];
            double height = person[i][1] / 100;

            double bmi = weight / (height * height);

            String status;

            if (bmi < 18.5)
                status = "Underweight";
            else if (bmi < 25)
                status = "Normal";
            else if (bmi < 40)
                status = "Overweight";
            else
                status = "Obese";

            System.out.printf("%.1f\t%.1f\t%.2f\t%s\n",
                    person[i][0], person[i][1], bmi, status);
        }
    }

    // Question 2
    static void level3Q2() {
        System.out.print("Enter String: ");
        String str = sc.next();

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (result.indexOf(ch) == -1)
                result += ch;
        }

        System.out.println("Unique Characters: " + result);
    }
}
public class OutputGrader {

    public static void main(String[] args) {

        String[] expected = {"Hello World", "Java Programming", "OpenAI"};
        String[] actual = {"Hello World", "java programming ", "OpenAI"};

        double score = 0;

        for (int i = 0; i < expected.length; i++) {

            if (expected[i].equals(actual[i])) {
                score += 1;
            } else if (expected[i].trim().equalsIgnoreCase(actual[i].trim())) {
                score += 0.5;
            }
        }

        double percentage = (score / expected.length) * 100;

        System.out.println("Final Grade Percentage: " + percentage + "%");

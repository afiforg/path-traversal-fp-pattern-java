package org.vulnlab.pathtraversal;

public class App {
    public static void main(String[] args) {
        String inputPath = "";

        for (int i = 0; i < args.length; i++) {
            if ("--path".equals(args[i]) && i + 1 < args.length) {
                inputPath = args[++i];
            }
        }

        try {
            String result = resolveResourcePath(inputPath);
            System.out.printf("resolved path: %s%n", result);
        } catch (Exception e) {
            System.err.printf("error: %s%n", e.getMessage());
            System.exit(1);
        }
    }

    // resolveResourcePath demonstrates the false-positive pattern:
    // - If user input is non-empty, return immediately.
    // - Files.readString only executes when inputPath is empty.
    // - inputPath still flows into the sink argument construction.
    static String resolveResourcePath(String inputPath) throws Exception {
        if (inputPath.isEmpty()) {
            return Anchors.pickBaseReference(inputPath);
        }

        return inputPath;
    }
}

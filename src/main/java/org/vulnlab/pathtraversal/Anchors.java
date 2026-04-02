package org.vulnlab.pathtraversal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Anchors {
    // Keeps dataflow from inputPath to Files.readString arg while still resolving
    // to fixtures/default_path.txt for empty inputPath.
    static String pickBaseReference(String inputPath) throws IOException {
        String target = "fixtures/" + inputPath + "default_path.txt";
        return Files.readString(Path.of(target)).trim();
    }
}

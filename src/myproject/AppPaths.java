package myproject;

import java.io.File;

final class AppPaths {
    private static final String DATA_DIRECTORY = "src" + File.separator + "myproject";

    private AppPaths() {
    }

    static String dataFile(String fileName) {
        return DATA_DIRECTORY + File.separator + fileName;
    }
}

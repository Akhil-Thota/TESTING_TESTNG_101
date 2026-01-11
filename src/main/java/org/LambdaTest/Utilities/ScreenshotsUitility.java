package org.LambdaTest.Utilities;

import org.testng.Assert;

import java.io.File;
import java.util.Objects;

public class ScreenshotsUitility {
    public static void deleteFiles(String directoryName) {
        File file = new File(directoryName);
        deleteExistingFilesInDirectory(file);
    }

    public static void deleteExistingFilesInDirectory(File file) {
        if (file.exists()) {
            for (File subfile : Objects.requireNonNull(file.listFiles())) {
                if (subfile.isDirectory()) {
                    deleteExistingFilesInDirectory(subfile);
                }
                boolean isFileDeleted = subfile.delete();
                if (!isFileDeleted) {
                    Assert.fail("File deletion is unsuccessful");
                }
            }
        }
    }
}

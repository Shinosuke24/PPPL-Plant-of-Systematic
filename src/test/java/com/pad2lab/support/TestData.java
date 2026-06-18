package com.pad2lab.support;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

public final class TestData {
  private TestData() {
  }

  public static ResearchRequestData validResearchRequest() {
    return new ResearchRequestData(
        "student.test@ugm.ac.id",
        "Budi Santoso",
        "23012345",
        "Faculty of Biology UGM",
        "081234567890",
        "Dr. Rina Sri Kasiamdari",
        "Monday, 10 June 2026"
    );
  }

  public static Path samplePdfPath() {
    return resourcePath("files/sample-research-letter.pdf");
  }

  public static Path invalidUploadPath() {
    return resourcePath("files/invalid-upload.txt");
  }

  private static Path resourcePath(String resourceName) {
    URL resource = TestData.class.getClassLoader().getResource(resourceName);
    if (resource == null) {
      throw new IllegalStateException("Missing test resource: " + resourceName);
    }

    try {
      return Path.of(resource.toURI());
    } catch (URISyntaxException exception) {
      throw new IllegalStateException("Unable to resolve resource path: " + resourceName, exception);
    }
  }
}

package org.example;

import org.example.utils.ComparisonUtils;

public class Main {
    public static void main(String[] args) {
        String javaPath = "/app/externals/java/build/libs/java-racingcar-1.0-SNAPSHOT.jar";
        String kotlinPath = "/app/externals/kotlin/app/build/libs/app-all.jar";
        String input = "ella,anne,ethan,noah,hero\n7\n";

        ComparisonUtils.areEquivalent(javaPath, kotlinPath, input);
    }
}

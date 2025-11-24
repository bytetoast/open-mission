package org.example.utils;

import org.example.runner.ProgramRunner;

import java.util.List;

public class ComparisonUtils {
    public static void areEquivalent(String pathJava, String pathKotlin, String input) {
        StringBuilder javaResult = new StringBuilder();
        StringBuilder kotlinResult = new StringBuilder();
        ProgramRunner runner = new ProgramRunner();

        try {
            kotlinResult.append(runner.run(List.of("java", "-jar", pathKotlin), input));
            System.out.println("프로그램1 결과:\n\t" + kotlinResult);
            javaResult.append(runner.run(List.of("java", "-jar", pathJava), input));
            System.out.println("프로그램2 결과:\n\t" + javaResult);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[채점 결과] 두 프로그램의 결과가 동일합니까? " + (javaResult.compareTo(kotlinResult) == 0 ? "예" : "아니오"));
    }
}

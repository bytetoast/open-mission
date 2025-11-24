package org.example.runner;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ProgramRunner {
    public String run(List<String> command, String input) throws IOException, InterruptedException {
        StringBuilder output = new StringBuilder();
        String line;
        ProcessBuilder builder = new ProcessBuilder(command);

        builder.redirectErrorStream(true);
        Process process = builder.start();
        OutputStream stream = process.getOutputStream();
        PrintWriter writer = new PrintWriter(stream);
        try {
            writer.write(input);
            writer.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
        try {
            while ((line = reader.readLine()) != null) {
                output.append(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException(String.valueOf(exitCode));
        }
        return output.toString();
    }
}

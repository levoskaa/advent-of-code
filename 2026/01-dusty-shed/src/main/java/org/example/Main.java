package org.example;

import java.io.*;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final String INPUT_FILE = "input.txt";

    static void main() {
        var inputStream = Main.class.getResourceAsStream("/" + INPUT_FILE);
        try (var br = new BufferedReader(new InputStreamReader(inputStream))) {
            IO.println(process(br));
        } catch(FileNotFoundException e) {
            IO.println("File %s not found".formatted(INPUT_FILE));
        } catch(IOException e) {
            IO.println("Error reading file %s".formatted(INPUT_FILE));
        }
    }

    static long process(BufferedReader bufferedReader) throws IOException {
        var counts = new HashMap<Integer, Integer>();
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            int num = Integer.parseInt(line);
            if (!counts.containsKey(num)) {
                counts.put(num, 0);
            }
            counts.compute(num, (k, v) -> v + 1);
        }

        int top3 = -1;
        int top2 = -1;
        int top1 = -1;
        for (var entry : counts.entrySet()) {
            var key = entry.getKey();
            var val = entry.getValue();

            if (top1 == -1 || counts.get(top1) < val) {
                top3 = top2;
                top2 = top1;
                top1 = key;
            } else if (top2 == -1 || counts.get(top2) < val) {
                top3 = top2;
                top2 = key;
            } else if (top3 == -1 || counts.get(top3) < val) {
                top3 = key;
            }
        }

        return top1 * top2 * top3;
    }
}

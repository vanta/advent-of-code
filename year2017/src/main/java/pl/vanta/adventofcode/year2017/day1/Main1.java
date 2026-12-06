package pl.vanta.adventofcode.year2017.day1;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Main1 {
    public static void main(String[] args) throws IOException {
        try (InputStream input = Main1.class.getResourceAsStream("/2017/day1.txt")) {
            System.out.println(Solver1.solve(new String(input.readAllBytes(), StandardCharsets.UTF_8)));
        }
    }
}

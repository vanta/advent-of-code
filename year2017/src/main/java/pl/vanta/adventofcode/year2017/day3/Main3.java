package pl.vanta.adventofcode.year2017.day3;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Main3 {
    public static void main(String[] args) throws IOException {
        try (InputStream input = Main3.class.getResourceAsStream("/2017/day3.txt")) {
            System.out.println(Solver3.solve(new String(input.readAllBytes(), StandardCharsets.UTF_8)));
        }
    }
}

package pl.vanta.adventofcode.year2017.day2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Main2 {
    public static void main(String[] args) throws IOException {
        try (InputStream input = Main2.class.getResourceAsStream("/2017/day2.txt")) {
            System.out.println(Solver2.solve(new String(input.readAllBytes(), StandardCharsets.UTF_8)));
        }
    }
}

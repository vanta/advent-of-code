package pl.vanta.adventofcode.year2017.day3;

import static java.lang.Math.abs;
import static java.lang.Math.ceil;
import static java.lang.Math.sqrt;

public class Solver3 {
    // Manhattan distance from square n of the spiral to square 1
    public static int solve(String input) {
        int n = Integer.parseInt(input.trim());

        return n == 1 ? 0 : calculate(n);
    }

    // Ring r ends at (2r+1)^2 and has 4 sides of 2r squares; the distance is r plus the offset from the side's middle
    static int calculate(int n) {
        int ring = (int) ceil(sqrt(n)) / 2;
        int side = 2 * ring;

        return ring + abs(ring - abs(n % side - 1));
    }
}

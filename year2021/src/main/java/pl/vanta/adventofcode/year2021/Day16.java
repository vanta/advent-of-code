package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.LongStream;

public class Day16 {
    private static final int LITERAL = 4;

    public static String parse(String input) {
        return input.trim();
    }

    public static long solve(String input) {
        return new Reader(toBinary(input)).readPacket().versionsSum();
    }

    public static long solve2(String input) {
        return new Reader(toBinary(input)).readPacket().value();
    }

    private static String toBinary(String hex) {
        var binary = new StringBuilder();

        for (char c : hex.toCharArray()) {
            String bits = Integer.toBinaryString(Character.digit(c, 16));
            binary.append("0".repeat(4 - bits.length())).append(bits);
        }

        return binary.toString();
    }

    public record Packet(int version, int typeId, long literal, List<Packet> subPackets) {
        long versionsSum() {
            return version + subPackets.stream().mapToLong(Packet::versionsSum).sum();
        }

        long value() {
            return switch (typeId) {
                case 0 -> values().sum();
                case 1 -> values().reduce(1, Math::multiplyExact);
                case 2 -> values().min().orElseThrow();
                case 3 -> values().max().orElseThrow();
                case LITERAL -> literal;
                case 5 -> subPackets.get(0).value() > subPackets.get(1).value() ? 1 : 0;
                case 6 -> subPackets.get(0).value() < subPackets.get(1).value() ? 1 : 0;
                case 7 -> subPackets.get(0).value() == subPackets.get(1).value() ? 1 : 0;
                default -> throw new IllegalStateException("Unknown packet type: " + typeId);
            };
        }

        private LongStream values() {
            return subPackets.stream().mapToLong(Packet::value);
        }
    }

    // Reads packets from a string of bits, moving forward as it goes
    private static class Reader {
        private final String bits;
        private int position;

        Reader(String bits) {
            this.bits = bits;
        }

        Packet readPacket() {
            int version = readInt(3);
            int typeId = readInt(3);

            if (typeId == LITERAL) {
                return new Packet(version, typeId, readLiteral(), List.of());
            }

            List<Packet> subPackets = new ArrayList<>();

            if (readInt(1) == 0) {
                int length = readInt(15);
                int end = position + length;

                while (position < end) {
                    subPackets.add(readPacket());
                }
            } else {
                int count = readInt(11);

                for (int i = 0; i < count; i++) {
                    subPackets.add(readPacket());
                }
            }

            return new Packet(version, typeId, 0, subPackets);
        }

        // Groups of 5 bits: a continuation bit followed by 4 bits of the number
        private long readLiteral() {
            long value = 0;
            boolean more = true;

            while (more) {
                more = readInt(1) == 1;
                value = (value << 4) | readInt(4);
            }

            return value;
        }

        private int readInt(int length) {
            int value = Integer.parseInt(bits, position, position + length, 2);
            position += length;

            return value;
        }
    }
}

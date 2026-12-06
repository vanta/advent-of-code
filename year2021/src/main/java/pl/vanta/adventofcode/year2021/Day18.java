package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.List;

public class Day18 {
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    // Pairs nested inside this many pairs explode
    private static final int EXPLODE_DEPTH = 4;
    private static final int SPLIT_THRESHOLD = 10;

    public static List<String> parse(String input) {
        return input.lines()
                .map(String::trim)
                .toList();
    }

    public static long solve(List<String> input) {
        return addAndReduceAll(input).getMagnitude();
    }

    public static Node addAndReduceAll(List<String> input) {
        return input.stream()
                .map(Day18::parseNumber)
                .reduce(Day18::addAndReduce)
                .orElseThrow();
    }

    // Largest magnitude of the sum of two different numbers, in either order
    public static long solve2(List<String> input) {
        long max = 0;

        for (String s1 : input) {
            for (String s2 : input) {
                if (!s1.equals(s2)) {
                    max = Math.max(max, addAndReduce(parseNumber(s1), parseNumber(s2)).getMagnitude());
                }
            }
        }

        return max;
    }

    public static Node parseNumber(String input) {
        return Node.fromList((List<?>) new NumberParser(input).read());
    }

    public static Node addAndReduce(Node n1, Node n2) {
        var result = Node.add(n1, n2);
        result.reduce();

        return result;
    }

    // Halves an odd number with the larger half first
    public static List<Integer> splitNumber(int number) {
        int smaller = number / 2;

        return List.of(number - smaller, smaller);
    }

    public static class Node {
        private Node parent;
        private Node left;
        private Node right;

        public Node(Node left, Node right) {
            this.left = left;
            this.right = right;
        }

        public Node(Node left, Node right, Node parent) {
            this(left, right);
            this.parent = parent;
        }

        // Builds a tree from nested two-element lists of Integers
        public static Node fromList(List<?> list) {
            var node = new Node(fromElement(list.get(LEFT)), fromElement(list.get(RIGHT)));
            node.left.parent = node;
            node.right.parent = node;

            return node;
        }

        private static Node fromElement(Object element) {
            return element instanceof Integer value
                    ? new NodeValue(value)
                    : fromList((List<?>) element);
        }

        public static Node add(Node n1, Node n2) {
            var node = new Node(n1, n2);
            n1.parent = node;
            n2.parent = node;

            return node;
        }

        public Node getParent() {
            return parent;
        }

        public Node getLeft() {
            return left;
        }

        public Node getRight() {
            return right;
        }

        // Explodes or splits, one action at a time, while any applies
        public void reduce() {
            while (explode() || split()) {
                // keep reducing
            }
        }

        public int getMagnitude() {
            return 3 * left.getMagnitude() + 2 * right.getMagnitude();
        }

        // Explodes the leftmost pair nested too deep; returns whether one exploded
        public boolean explode() {
            return explode(0);
        }

        boolean explode(int level) {
            if (level < EXPLODE_DEPTH - 1) {
                return left.explode(level + 1) || right.explode(level + 1);
            }

            return checkExplode();
        }

        boolean checkExplode() {
            if (left.canExplode()) {
                explodeChild(left);
                left = new NodeValue(0, this);
                return true;
            }
            if (left.checkExplode()) {
                return true;
            }
            if (right.canExplode()) {
                explodeChild(right);
                right = new NodeValue(0, this);
                return true;
            }

            return right.checkExplode();
        }

        // Adds the exploding pair's values to the nearest regular numbers on each side
        private static void explodeChild(Node pair) {
            int leftValue = ((NodeValue) pair.left).value;
            int rightValue = ((NodeValue) pair.right).value;

            var leftNeighbour = pair.findLeftNeighbour();
            if (leftNeighbour != null) {
                leftNeighbour.addToRightmost(leftValue);
            }

            var rightNeighbour = pair.findRightNeighbour();
            if (rightNeighbour != null) {
                rightNeighbour.addToLeftmost(rightValue);
            }
        }

        void addToLeftmost(int value) {
            left.addToLeftmost(value);
        }

        void addToRightmost(int value) {
            right.addToRightmost(value);
        }

        Node findLeftNeighbour() {
            if (parent == null) {
                return null;
            }

            return parent.left != this ? parent.left : parent.findLeftNeighbour();
        }

        Node findRightNeighbour() {
            if (parent == null) {
                return null;
            }

            return parent.right != this ? parent.right : parent.findRightNeighbour();
        }

        boolean canExplode() {
            return left instanceof NodeValue && right instanceof NodeValue;
        }

        // Splits the leftmost regular number of 10 or more; returns whether one was split
        public boolean split() {
            if (left instanceof NodeValue value && value.value >= SPLIT_THRESHOLD) {
                left = value.splitInto(this);
                return true;
            }
            if (left.split()) {
                return true;
            }
            if (right instanceof NodeValue value && value.value >= SPLIT_THRESHOLD) {
                right = value.splitInto(this);
                return true;
            }

            return right.split();
        }

        public Object toList() {
            return List.of(left.toList(), right.toList());
        }

        @Override
        public String toString() {
            return "[" + left + "," + right + "]";
        }
    }

    public static class NodeValue extends Node {
        private int value;

        public NodeValue(int value) {
            super(null, null);
            this.value = value;
        }

        public NodeValue(int value, Node parent) {
            super(null, null, parent);
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        // A pair of the halves, rounding down on the left
        Node splitInto(Node parent) {
            int half = value / 2;
            var pair = new Node(new NodeValue(half), new NodeValue(value - half), parent);
            pair.left.parent = pair;
            pair.right.parent = pair;

            return pair;
        }

        @Override
        boolean explode(int level) {
            return false;
        }

        @Override
        boolean checkExplode() {
            return false;
        }

        @Override
        boolean canExplode() {
            return false;
        }

        @Override
        public boolean split() {
            return false;
        }

        @Override
        void addToLeftmost(int value) {
            this.value += value;
        }

        @Override
        void addToRightmost(int value) {
            this.value += value;
        }

        @Override
        public int getMagnitude() {
            return value;
        }

        @Override
        public Object toList() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }

    // Reads a snailfish number such as [[1,2],3] into nested lists of Integers
    private static class NumberParser {
        private final String input;
        private int position;

        NumberParser(String input) {
            this.input = input;
        }

        Object read() {
            if (input.charAt(position) == '[') {
                position++;
                List<Object> pair = new ArrayList<>();
                pair.add(read());
                position++; // ','
                pair.add(read());
                position++; // ']'

                return pair;
            }

            int start = position;
            while (Character.isDigit(input.charAt(position))) {
                position++;
            }

            return Integer.parseInt(input.substring(start, position));
        }
    }
}

package pl.vanta.adventofcode.year2021

class Day13 {
    static Input parse(String input) {
        def folds = input.split('\n')
                .findAll { it.startsWith('fold') }
                .collect { it.replace('fold along ', '') }
                .collect { it.split('=') }
                .collect { new Fold(orientation: it[0].chars[0], value: it[1] as int) }

        def dots = input.split('\n')
                .findAll { it.contains(',') }
                .collect { it.split(',') }
                .collect { new Tuple2<>(it[0] as int, it[1] as int) } as Set

        new Input(paper: new Paper(dots), folds: folds)
    }

    static int solve(Input input) {
        def fold = input.folds[0]

        input.paper.fold(fold.getOrientation(), fold.getValue())

        input.paper.countDots()
    }

    static String solve2(Input input) {
        def fold = input.folds.each {
            input.paper.fold(it.getOrientation(), it.getValue())
        }

        input.paper.read()
    }

    static class Input {
        Paper paper
        List<Fold> folds = []
    }

    static class Fold {
        char orientation
        int value
    }

    static class Paper {
        private static final X = 'x' as char
        private static final Y = 'y' as char
        Set<Tuple2<Integer, Integer>> dots
        int maxX
        int maxY

        Paper(Set<Tuple2<Integer, Integer>> dots) {
            this.dots = dots

            maxX = dots.collect { it.getFirst() }.max()
            maxY = dots.collect { it.getSecond() }.max()
        }

        int countDots() {
            dots.size()
        }

        void fold(char orientation, int value) {
            def dotsToRemove
            def dotsToAdd

            if (X == orientation) {
                dotsToRemove = dots.findAll { it.getFirst() > value }
                dotsToAdd = dotsToRemove.collect { new Tuple2<>(maxX - it.getFirst(), it.getSecond()) }
                maxX = value - 1
            } else {
                dotsToRemove = dots.findAll { it.getSecond() > value }
                dotsToAdd = dotsToRemove.collect { new Tuple2<>(it.getFirst(), maxY - it.getSecond()) }
                maxY = value - 1
            }

            dots.removeAll(dotsToRemove)
            dots.addAll(dotsToAdd)

            println("Dots=$dots")
        }

        // Letters are separated by columns without dots; each one is trimmed to its dots and looked up in GLYPHS
        String read() {
            def xs = dots.collect { it.getFirst() }
            def ys = dots.collect { it.getSecond() }
            def minY = ys.min()
            def maxY = ys.max()

            def letters = []
            def current = []
            for (int x = xs.min(); x <= xs.max() + 1; x++) {
                def column = (minY..maxY).collect { y -> dots.contains(new Tuple2(x, y)) ? '#' : '.' }.join()
                if (column.contains('#')) {
                    current << column
                } else if (current) {
                    letters << current
                    current = []
                }
            }

            letters.collect { columns ->
                def pattern = trim(columnsToRows(columns))
                def letter = GLYPHS[pattern]
                if (letter == null) {
                    throw new IllegalStateException("Unknown letter:\n${pattern}")
                }
                letter
            }.join()
        }

        private static List<String> columnsToRows(List<String> columns) {
            (0..<columns[0].length()).collect { row -> columns.collect { it[row] }.join() }
        }

        // Removes empty rows and columns around the dots and joins the rows with '\n'
        private static String trim(List<String> rows) {
            def filled = rows.findAll { it.contains('#') }
            def first = filled.collect { it.indexOf('#') }.min()
            def last = filled.collect { it.lastIndexOf('#') }.max()
            filled.collect { it.substring(first, last + 1) }.join('\n')
        }

        // The puzzle's 4x6 font, plus the 5x5 square produced by the example input
        private static final Map<String, String> GLYPHS = [
                A: ['.##.', '#..#', '#..#', '####', '#..#', '#..#'],
                B: ['###.', '#..#', '###.', '#..#', '#..#', '###.'],
                C: ['.##.', '#..#', '#...', '#...', '#..#', '.##.'],
                E: ['####', '#...', '###.', '#...', '#...', '####'],
                F: ['####', '#...', '###.', '#...', '#...', '#...'],
                G: ['.##.', '#..#', '#...', '#.##', '#..#', '.###'],
                H: ['#..#', '#..#', '####', '#..#', '#..#', '#..#'],
                J: ['..##', '...#', '...#', '...#', '#..#', '.##.'],
                K: ['#..#', '#.#.', '##..', '#.#.', '#.#.', '#..#'],
                L: ['#...', '#...', '#...', '#...', '#...', '####'],
                O: ['#####', '#...#', '#...#', '#...#', '#####'],
                P: ['###.', '#..#', '#..#', '###.', '#...', '#...'],
                R: ['###.', '#..#', '#..#', '###.', '#.#.', '#..#'],
                S: ['.###', '#...', '#...', '.##.', '...#', '###.'],
                U: ['#..#', '#..#', '#..#', '#..#', '#..#', '.##.'],
                Z: ['####', '...#', '..#.', '.#..', '#...', '####'],
        ].collectEntries { letter, rows -> [(trim(rows)): letter] }

        void print() {
            for (int j = 0; j <= maxY; j++) {
                for (int i = 0; i <= maxX; i++) {
                    print(dots.contains(new Tuple2(i, j)) ? '#' : '.')
                }
                print('\n')
            }
        }
    }
}

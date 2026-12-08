package pl.vanta.adventofcode.year2026


import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.Location
import pl.vanta.adventofcode.ParserSolver

class Day7Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day7()
    }

    @Override
    Location getRealAnswer1() {
        new Location(19350, 11895)
    }

    @Override
    Location getRealAnswer2() {
        new Location(12949, 12233)
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: new Location(10185, 13797)],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: -1],
        ]
    }

    boolean skipExamplePart2() {
        true
    }
}

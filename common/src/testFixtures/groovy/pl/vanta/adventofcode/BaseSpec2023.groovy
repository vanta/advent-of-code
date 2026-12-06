package pl.vanta.adventofcode

import spock.lang.Specification

abstract class BaseSpec2023 extends Specification {
    abstract ParserSolver getParserSolver()
    abstract Object getRealAnswer1()
    abstract Object getRealAnswer2()

    abstract List<Map> getTestData1()
    abstract List<Map> getTestData2()

    ParserSolver getParserSolverPart2() {
        getParserSolver()
    }

    def 'should solve example data'() {
        setup:
        def parserSolver = data.solver as ParserSolver?: getParserSolver()
        def resourceName = "/2023/example-day${parserSolver.getDayNumber()}${data.suffix ?: ''}.txt"

        expect:
        parserSolver.solve(parserSolver.parse(parserSolver.getClass().getResource(resourceName).text)) == data.result

        where:
        data << getTestData1()
    }

    def 'should solve real data'() {
        setup:
        def parserSolver = getParserSolver()

        expect:
        parserSolver.solveReal(parserSolver.parse(parserSolver.getClass().getResource("/2023/day${parserSolver.getDayNumber()}.txt").text)) == this.getRealAnswer1()
    }

    def 'should solve example data - part2'() {
        setup:
        def parserSolver = data.solver as ParserSolver?: getParserSolver()
        def resourceName = "/2023/example-day${parserSolver.getDayNumber()}${data.suffix ?: ''}.txt"

        expect:
        parserSolver.solve2(parserSolver.parse2(parserSolver.getClass().getResource(resourceName).text)) == data.result

        where:
        data << getTestData2()
    }

    def 'should solve real data - part2'() {
        setup:
        def parserSolver = getParserSolverPart2()

        expect:
        parserSolver.solve2Real(parserSolver.parse2(parserSolver.getClass().getResource("/2023/day${parserSolver.getDayNumber()}.txt").text)) == this.getRealAnswer2()
    }
}

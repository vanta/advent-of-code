package pl.vanta.adventofcode.year2026

import pl.vanta.adventofcode.BaseSpec2026
import pl.vanta.adventofcode.ParserSolver

import static pl.vanta.adventofcode.year2026.Day9.getFix

class Day9Spec extends BaseSpec2026 {
    @Override
    ParserSolver getParserSolver() {
        new Day9()
    }

    @Override
    Object getRealAnswer1() {
        8033657479
    }

    @Override
    Object getRealAnswer2() {
        -1
    }

    @Override
    List<Map> getTestData1() {
        [
                [result: 290521],
                [result: 50104, suffix: '-tiny'],
                [result: 50104, suffix: '-tiny-empty'],
                [result: 1853455, suffix: '-large'],
                [result: 13, suffix: '-top-left'],
                [result: 26338, suffix: '-bottom-right'],
        ]
    }

    @Override
    List<Map> getTestData2() {
        [
                [result: 662985],
                [result: 2663193, suffix: '-large'],
        ]
    }

    def 'should return "F" char'() {
        expect:
        getFix(produce(t, b, l, r), 1, 1) == 'F' as char

        where:
        t   | b   | l   | r
        '-' | '.' | '|' | '.'
        'L' | '.' | '|' | '.'
        'J' | '.' | '|' | '.'
        '-' | '.' | 'J' | '.'
        'L' | '.' | 'J' | '.'
        'J' | '.' | 'J' | '.'
        '-' | '.' | '7' | '.'
        'L' | '.' | '7' | '.'
        'J' | '.' | '7' | '.'
        '.' | '|' | '.' | '-'
        '.' | '|' | '.' | '7'
        '.' | '|' | '.' | 'J'
        '.' | 'L' | '.' | '-'
        '.' | 'L' | '.' | '7'
        '.' | 'L' | '.' | 'J'
        '.' | 'J' | '.' | '-'
        '.' | 'J' | '.' | '7'
        '.' | 'J' | '.' | 'J'
    }
    def 'should return "7" char'() {
        expect:
        getFix(produce(t, b, l, r), 1, 1) == '7' as char

        where:
        t   | b   | r   | l
        '-' | '.' | '|' | '.'
        'L' | '.' | '|' | '.'
        'J' | '.' | '|' | '.'
        '-' | '.' | 'F' | '.'
        'L' | '.' | 'F' | '.'
        'J' | '.' | 'F' | '.'
        '-' | '.' | 'L' | '.'
        'L' | '.' | 'L' | '.'
        'J' | '.' | 'L' | '.'
        '.' | '|' | '.' | '-'
        '.' | '|' | '.' | 'F'
        '.' | '|' | '.' | 'L'
        '.' | 'L' | '.' | '-'
        '.' | 'L' | '.' | 'F'
        '.' | 'L' | '.' | 'L'
        '.' | 'J' | '.' | '-'
        '.' | 'J' | '.' | 'F'
        '.' | 'J' | '.' | 'L'
    }

    static char[][] produce(t, b, l, r) {
        var chars = new char[3][3]
        chars[0][1] = t
        chars[2][1] = b
        chars[1][0] = l
        chars[1][2] = r
        return chars
    }
}

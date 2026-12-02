package pl.vanta.adventofcode;

public interface ParserSolverGeneric<T, U, V> {
    /**
     * Year of the puzzle, derived from the solver's package (e.g. {@code ...year2023} -> 2023).
     * Each year lives in its own Gradle module, so tests must load inputs from the matching year.
     */
    default int getYearNumber() {
        var matcher = java.util.regex.Pattern.compile("year(\\d{4})").matcher(getClass().getPackageName());
        if (!matcher.find()) {
            throw new IllegalStateException("Cannot derive year from package of " + getClass().getName()
                    + "; override getYearNumber()");
        }
        return Integer.parseInt(matcher.group(1));
    }

    int getDayNumber();

    T parse(String lines);

    U solve(T parsedInput);

    V solve2(T parsedInput);

    default T parse2(String lines) {
        return parse(lines);
    }

    default U solveReal(T parsedInput){
        return solve(parsedInput);
    }

    default V solve2Real(T parsedInput){
        return solve2(parsedInput);
    }
}

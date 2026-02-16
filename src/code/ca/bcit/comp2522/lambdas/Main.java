package ca.bcit.comp2522.lambdas;

import java.util.List;

/**
 * Class description.
 *
 * @author Ryan Guan
 * @author Mischa Potter
 * @version 1.0
 */
class Main
{
    public static void main(final String[] args)
    {
        final int currentYear = 2025;
        final HockeyTeam team = sampleTeam();
        final List<HockeyPlayer> roster = team.getRoster();
        // 1) Supplier — create a call-up and add it
        // TODO: Write a Supplier<HockeyPlayer> lambda here
        // Supplier<HockeyPlayer> callUp = ...
        // roster.add(callUp.get());
        // 2) Predicate — forwards with 20+ goals
        // TODO: Write Predicate<HockeyPlayer> lambdas: isForward, has20Plus
        // Use them in a loop to print forwards with >=20 goals
        // 3) Function — map player to a label string
        // TODO: Write Function<HockeyPlayer,String> lambda
        // 4) Consumer — print names
        // TODO: Write Consumer<HockeyPlayer> lambda
        // 5) UnaryOperator — uppercase names
        // TODO: Write UnaryOperator<String> lambda
        // 6) Comparator — sort by goals DESC (no chaining)
        // TODO: Write Comparator<HockeyPlayer> lambda
        // Collections.sort(roster, yourComparator);
        // 7) Aggregation (loop) — total goals
        // TODO: Use a loop to sum goals across the roster
        // 8) Custom FI (EligibilityRule)
        // TODO: Write an EligibilityRule lambda
        // A player is eligible if age >= minAge AND goals >= minGoals
    }
}

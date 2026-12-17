package io.github.maxik2345.data.statistics;

public record FloorCounts(int one, int two, int three, int four, int five) {
    static final FloorCounts ZERO = new FloorCounts(0, 0, 0, 0, 0);

    public FloorCounts increment(int floor) {
        return switch (floor) {
            case 1 -> new FloorCounts(one + 1, two, three, four, five);
            case 2 -> new FloorCounts(one, two + 1, three, four, five);
            case 3 -> new FloorCounts(one, two, three + 1, four, five);
            case 4 -> new FloorCounts(one, two, three, four + 1, five);
            case 5 -> new FloorCounts(one, two, three, four, five + 1);
            default -> this;
        };
    }

    public String format() {
        return "1 эт.: %d, 2 эт.: %d, 3 эт.: %d, 4 эт.: %d, 5 эт.: %d"
                .formatted(one, two, three, four, five);
    }
}

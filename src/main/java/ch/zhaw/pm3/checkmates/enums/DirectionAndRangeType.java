package ch.zhaw.pm3.checkmates.enums;

public enum DirectionAndRangeType {
    Attack("Attack"),
    Movement("Movement"),
    AlternateFirstMovement("AlternativeFirstMoves");
    private final String type;

    DirectionAndRangeType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

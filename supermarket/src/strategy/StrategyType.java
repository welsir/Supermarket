package strategy;

public enum StrategyType {
    NORMAL("正常计价"),
    DISCOUNT("打折促销"),
    FULL_REDUCTION("满减促销");

    private final String description;

    StrategyType(String description) {
        this.description = description;
    }

    public String getDescription() { return description; }
}

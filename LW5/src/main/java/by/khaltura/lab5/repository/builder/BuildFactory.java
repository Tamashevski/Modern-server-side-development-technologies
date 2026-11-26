package by.khaltura.lab5.repository.builder;

// Фабрика строителей: по названию сущности возвращает нужный Builder
public final class BuildFactory {

    public static final String USER = "user";
    public static final String CATEGORY = "category";
    public static final String TASK = "task";
    public static final String BID = "bid";

    private BuildFactory() {
    }

    @SuppressWarnings("unchecked")
    public static <T> Builder<T> create(String type) {
        Builder<?> builder = switch (type) {
            case USER -> new UserBuilder();
            case CATEGORY -> new CategoryBuilder();
            case TASK -> new TaskBuilder();
            case BID -> new BidBuilder();
            default -> throw new IllegalArgumentException("Неизвестный тип строителя: " + type);
        };
        return (Builder<T>) builder;
    }
}

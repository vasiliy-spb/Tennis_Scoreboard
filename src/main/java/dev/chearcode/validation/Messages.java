package dev.chearcode.validation;

public enum Messages {
    SAME_NAME("names must be different"),
    BLANK_NAME("name must not be blank"),
    TOO_LONG_NAME("name length must be less then " + Limits.MAX_NAME_LENGTH.value()),
    TOO_SMALL_NAME("name length must be grater then " + Limits.MIN_NAME_LENGTH.value()),
    TOO_LONG_NAME_PART("name part length must be less then " + Limits.MAX_NAME_PART_LENGTH.value()),
    TOO_SMALL_NAME_PART("name part length must be grater then " + Limits.MIN_NAME_PART_LENGTH.value()),
    CONTAINS_DIGITS("name must not contains digits"),
    INVALID_CHARACTERS("name contains invalid characters"),
    TOO_MANY_DOTS("name must contain at most two dots"),
    TOO_MANY_APOSTROPHES("name must contain at most two apostrophes"),
    TOO_MANY_HYPHENS("name must contain at most two hyphens"),
    TOO_FEW_LETTERS("name must contain at least two letters"),
    MULTIPLE_SPACES("name must not contain multiple consecutive spaces"),
    INVALID_START_END("name must not start or end with a space, dot, apostrophe or hyphen"),
    ISOLATED_SPECIAL_CHAR("special characters must not be surrounded by spaces"),
    CONSECUTIVE_SPECIAL_CHARS("special characters must not appear consecutively"),
    DIFFERENT_LANGUAGES("name must be in only one language");

    private final String text;

    Messages(String text) {
        this.text = text;
    }

    public String text() {
        return text;
    }
}

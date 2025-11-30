package dev.chearcode.validation;

import dev.chearcode.dto.CreateMatchRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Set;
import java.util.regex.Pattern;

import static dev.chearcode.validation.Limits.*;
import static dev.chearcode.validation.Messages.*;

public class MatchValidator implements ConstraintValidator<ValidMatch, CreateMatchRequestDto> {
    private static final char DOT = '.';
    private static final char HYPHEN = '-';
    private static final char APOSTROPHE = '\'';
    private static final char SPACE = ' ';
    private static final Set<Character> NON_LETTER_CHARACTERS = Set.of(DOT, APOSTROPHE, HYPHEN, SPACE);
    private static final Pattern VALID_CHARS_PATTERN = Pattern.compile("^[\\p{L}\\s.'-]+$");
    private static final Pattern ISOLATED_SPECIAL_CHARS_PATTERN = Pattern.compile(".*\\s[.'-]\\s.*");
    private static final Pattern CONSECUTIVE_SPECIAL_CHARS_PATTERN = Pattern.compile(".*([\\s.'-]{2,}).*");
    private static final Pattern CYRILLIC_CHARS_PATTERN = Pattern.compile("[а-яА-Я]");
    private static final Pattern LATIN_CHARS_PATTERN = Pattern.compile("[a-zA-Z]");

    @Override
    public boolean isValid(CreateMatchRequestDto requestDto, ConstraintValidatorContext context) {
        String firstPlayerName = trimName(requestDto.firstPlayerName());
        String secondPlayerName = trimName(requestDto.secondPlayerName());

        if (!validateName(firstPlayerName, context)) {
            return false;
        }

        if (!validateName(secondPlayerName, context)) {
            return false;
        }

        return validateNamesAreDifferent(firstPlayerName, secondPlayerName, context);
    }

    private String trimName(String name) {
        return name != null ? name.trim() : null;
    }

    private boolean validateNamesAreDifferent(String firstName, String secondName, ConstraintValidatorContext context) {
        if (!firstName.equalsIgnoreCase(secondName)) {
            return true;
        }

        setMessage(context, SAME_NAME.text());
        return false;
    }

    private void setMessage(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
                .addConstraintViolation();
    }

    private boolean validateName(String name, ConstraintValidatorContext context) {
        if (isEmpty(name)) {
            setMessage(context, BLANK_NAME.text());
            return false;
        }

        if (hasTooLongLength(name)) {
            setMessage(context, TOO_LONG_NAME.text());
            return false;
        }

        if (hasTooSmallLength(name)) {
            setMessage(context, TOO_SMALL_NAME.text());
            return false;
        }

        if (hasTooLongPartLength(name)) {
            setMessage(context, TOO_LONG_NAME_PART.text());
            return false;
        }

        if (hasTooSmallPartLength(name)) {
            setMessage(context, TOO_SMALL_NAME_PART.text());
            return false;
        }

        if (containsDigits(name)) {
            setMessage(context, CONTAINS_DIGITS.text());
            return false;
        }

        if (hasDifferentLanguages(name)) {
            setMessage(context, DIFFERENT_LANGUAGES.text());
            return false;
        }

        if (!containsValidCharactersOnly(name)) {
            setMessage(context, INVALID_CHARACTERS.text());
            return false;
        }

        if (countCharacters(name, DOT) > MAX_DOTS.value()) {
            setMessage(context, TOO_MANY_DOTS.text());
            return false;
        }

        if (countCharacters(name, APOSTROPHE) > MAX_APOSTROPHES.value()) {
            setMessage(context, TOO_MANY_APOSTROPHES.text());
            return false;
        }

        if (countCharacters(name, HYPHEN) > MAX_HYPHENS.value()) {
            setMessage(context, TOO_MANY_HYPHENS.text());
            return false;
        }

        if (countLetters(name) < MIN_LETTERS.value()) {
            setMessage(context, TOO_FEW_LETTERS.text());
            return false;
        }

        if (hasMultipleSpaces(name)) {
            setMessage(context, MULTIPLE_SPACES.text());
            return false;
        }

        if (hasInvalidBoundaryCharacters(name)) {
            setMessage(context, INVALID_START_END.text());
            return false;
        }

        if (hasIsolatedSpecialCharacters(name)) {
            setMessage(context, ISOLATED_SPECIAL_CHAR.text());
            return false;
        }

        if (hasConsecutiveSpecialCharacters(name)) {
            setMessage(context, CONSECUTIVE_SPECIAL_CHARS.text());
            return false;
        }

        return true;
    }

    private boolean isEmpty(String name) {
        return name == null || name.isEmpty();
    }

    private boolean hasTooLongLength(String name) {
        return name.length() > MAX_NAME_LENGTH.value();
    }

    private boolean hasTooSmallLength(String name) {
        return name.length() < MIN_NAME_LENGTH.value();
    }

    private boolean hasTooLongPartLength(String name) {
        return Arrays.stream(name.split("\\s+"))
                .filter(part -> !part.isEmpty())
                .map(String::length)
                .anyMatch(length -> length > MAX_NAME_PART_LENGTH.value());
    }

    private boolean hasTooSmallPartLength(String name) {
        return Arrays.stream(name.split("\\s+"))
                .filter(part -> !part.isEmpty())
                .map(String::length)
                .anyMatch(length -> length < MIN_NAME_PART_LENGTH.value());
    }

    private boolean containsDigits(String name) {
        return name.chars()
                .anyMatch(Character::isDigit);
    }

    private boolean hasDifferentLanguages(String name) {
        return CYRILLIC_CHARS_PATTERN.matcher(name).find() && LATIN_CHARS_PATTERN.matcher(name).find();
    }

    private boolean containsValidCharactersOnly(String name) {
        return VALID_CHARS_PATTERN.matcher(name).matches();
    }

    private long countCharacters(String name, char character) {
        return name.chars()
                .filter(ch -> ch == character)
                .count();
    }

    private long countLetters(String name) {
        return name.chars()
                .filter(Character::isLetter)
                .count();
    }

    private boolean hasMultipleSpaces(String name) {
        return name.contains(SPACE + "" + SPACE);
    }

    private boolean hasInvalidBoundaryCharacters(String name) {
        char firstChar = name.charAt(0);
        char lastChar = name.charAt(name.length() - 1);

        return NON_LETTER_CHARACTERS.contains(firstChar) || NON_LETTER_CHARACTERS.contains(lastChar);
    }

    private boolean hasIsolatedSpecialCharacters(String name) {
        return ISOLATED_SPECIAL_CHARS_PATTERN.matcher(name).matches();
    }

    private boolean hasConsecutiveSpecialCharacters(String name) {
        return CONSECUTIVE_SPECIAL_CHARS_PATTERN.matcher(name).matches();
    }
}
package com.devskiller.jfairy.producer.person.locale.zh;

import com.devskiller.jfairy.producer.BaseProducer;
import com.devskiller.jfairy.producer.DateProducer;
import com.devskiller.jfairy.producer.TimeProvider;
import com.devskiller.jfairy.producer.person.NationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.util.ZhFairyUtil;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

/**
 * Chinese National Identity Card Number (GB 11643-1999), 18 characters: a 6 digit region code, the birth
 * date as {@code yyyyMMdd}, a 3 digit sequence number and a check character computed with ISO 7064
 * MOD 11-2, which is either a digit or {@code X}.
 *
 * @author Lhfcws
 * @since 27.02.17
 */
public class ZhNationalIdentityCardNumberProvider implements NationalIdentityCardNumberProvider {

    private static final int               SEQUENCE_MAX  = 999;
    private static final int               MAX_AGE       = 50;
    private static final DateTimeFormatter FORMATTER     = DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);
    private static final Pattern           VALID_PATTERN = Pattern.compile("\\d{17}[\\dX]");

    private static final int[]  WEIGHTS     = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
    private static final char[] CHECK_CHARS = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};

    private final BaseProducer baseProducer;
    private final DateProducer dateProducer;

    /**
     * Creates a provider with its own clock. Prefer {@link #ZhNationalIdentityCardNumberProvider(DateProducer, BaseProducer)}
     * so that birth dates follow the clock configured for {@code Fairy}.
     *
     * @param baseProducer source of randomness
     */
    public ZhNationalIdentityCardNumberProvider(BaseProducer baseProducer) {
        this(new DateProducer(baseProducer, new TimeProvider()), baseProducer);
    }

    /**
     * Creates a provider that takes birth dates from the given date producer.
     *
     * @param dateProducer producer for the birth date
     * @param baseProducer source of randomness
     * @since 0.10.1
     */
    public ZhNationalIdentityCardNumberProvider(DateProducer dateProducer, BaseProducer baseProducer) {
        this.dateProducer = dateProducer;
        this.baseProducer = baseProducer;
    }

    @Override
    public String get() {
        String base = baseProducer.randomElement(ZhFairyUtil.PROV_LIST)
                + ZhFairyUtil.getRandomNumStr(baseProducer, ZhFairyUtil.CITY_MAX, 2)
                + ZhFairyUtil.getRandomNumStr(baseProducer, ZhFairyUtil.DISTRICT_MAX, 2)
                + formatBirthDate()
                + ZhFairyUtil.getRandomNumStr(baseProducer, SEQUENCE_MAX, 3);
        return base + computeCheckChar(base);
    }

    /**
     * Checks length, character set, birth date and check character of the given number. The birth date only
     * has to exist in the calendar: its range is not checked, so a date in the future is accepted.
     *
     * @param nationalIdentityCardNumber number to check, may be {@code null}
     * @return {@code true} if the number is well-formed and its check character matches
     * @since 0.10.1
     */
    public static boolean isValid(String nationalIdentityCardNumber) {
        if (nationalIdentityCardNumber == null || !VALID_PATTERN.matcher(nationalIdentityCardNumber).matches()) {
            return false;
        }
        try {
            LocalDate.parse(nationalIdentityCardNumber.substring(6, 14), FORMATTER);
        } catch (DateTimeException ex) {
            return false;
        }
        return nationalIdentityCardNumber.charAt(17) == computeCheckChar(nationalIdentityCardNumber.substring(0, 17));
    }

    /**
     * Formats a random birth date within the last {@value #MAX_AGE} years.
     */
    private String formatBirthDate() {
        LocalDateTime birthDate = dateProducer.randomDateInThePast(MAX_AGE);
        return FORMATTER.format(birthDate);
    }

    /**
     * Computes the ISO 7064 MOD 11-2 check character over the first 17 digits.
     */
    private static char computeCheckChar(String digits) {
        int sum = 0;
        for (int i = 0; i < WEIGHTS.length; i++) {
            sum += Character.digit(digits.charAt(i), 10) * WEIGHTS[i];
        }
        return CHECK_CHARS[sum % 11];
    }

}

package com.devskiller.jfairy.producer.person;

import java.time.LocalDate;
import java.util.function.Supplier;

public interface NationalIdentityCardNumberProvider extends Supplier<String> {

    @Override
    String get();

    /**
     * Generates a number for the given person. Locales whose number contains the holder's birth date or sex
     * override this; the others ignore both.
     *
     * @param dateOfBirth the holder's date of birth
     * @param sex the holder's sex
     * @return the generated number
     * @since 0.10.1
     */
    default String get(LocalDate dateOfBirth, Person.Sex sex) {
        return get();
    }
}

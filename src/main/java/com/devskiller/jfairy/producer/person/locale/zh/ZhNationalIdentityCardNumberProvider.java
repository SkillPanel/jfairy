package com.devskiller.jfairy.producer.person.locale.zh;

import com.devskiller.jfairy.producer.BaseProducer;
import com.devskiller.jfairy.producer.DateProducer;
import com.devskiller.jfairy.producer.TimeProvider;
import com.devskiller.jfairy.producer.person.NationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.Person;
import com.devskiller.jfairy.producer.util.ZhFairyUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Chinese National Identity Card Number, total 18 digits
 *
 * @author Lhfcws
 * @since 27.02.17
 */
public class ZhNationalIdentityCardNumberProvider implements NationalIdentityCardNumberProvider {

    /**
     * The last 4 digit is an order number from 0001 to 9999
     */
    private static final int ORDER_MAX = 9999;
    private static final int BIRTH_DATE_START = 6;
    private static final int BIRTH_DATE_END = 14;
    /**
     * The 17th digit is odd for men and even for women
     */
    private static final int SEX_DIGIT = 16;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    private final BaseProducer baseProducer;
    private final DateProducer dateProducer;

    public ZhNationalIdentityCardNumberProvider(BaseProducer baseProducer) {
        this.baseProducer = baseProducer;
        this.dateProducer = new DateProducer(baseProducer, new TimeProvider());
    }

    @Override
    public String get() {
        return baseProducer.randomElement(ZhFairyUtil.PROV_LIST)
                + ZhFairyUtil.getRandomNumStr(baseProducer, ZhFairyUtil.CITY_MAX, 2)
                + ZhFairyUtil.getRandomNumStr(baseProducer, ZhFairyUtil.DISTRICT_MAX, 2)
                + getBirthDate()
                + ZhFairyUtil.getRandomNumStr(baseProducer, ORDER_MAX, 4);
    }

    @Override
    public String get(LocalDate dateOfBirth, Person.Sex sex) {
        StringBuilder number = new StringBuilder(get());
        number.replace(BIRTH_DATE_START, BIRTH_DATE_END, FORMATTER.format(dateOfBirth));
        char digit = number.charAt(SEX_DIGIT);
        boolean odd = (digit - '0') % 2 == 1;
        if (odd != (sex == Person.Sex.MALE)) {
            number.setCharAt(SEX_DIGIT, digit == '9' ? '8' : (char) (digit + 1));
        }
        return number.toString();
    }

    private String getBirthDate() {
        LocalDateTime birthDate = this.dateProducer.randomDateInThePast(50);
        return FORMATTER.format(birthDate);
    }
}

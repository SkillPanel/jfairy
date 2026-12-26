package com.devskiller.jfairy

import com.devskiller.jfairy.producer.company.Company
import com.devskiller.jfairy.producer.person.Person
import com.devskiller.jfairy.producer.person.PersonProperties

import spock.lang.Specification

import java.time.format.DateTimeFormatter

/**
 *
 * com.devskiller.jfairy.FairyZhSpec
 * @author lhfcws
 * @since 2017/3/2
 */
class FairyZhSpec extends Specification {
    private final int SEED = 1
    private Fairy fairy = Fairy.builder().withRandomSeed(SEED).withLocale(Locale.CHINA).build()

    /********************
     * Person
     */
    def "Should create Chinese name"() {
        when:
        Person person = fairy.person()
        then:
        person.fullName == '孙 泽民'
    }

    def "Should create Chinese id card"() {
        when:
        Person person = fairy.person()
        then:
        person.nationalIdentityCardNumber.length() == 18
    }

    def "Should create Chinese id card matching the person's birth date and sex"() {
        expect:
        100.times {
            Person person = fairy.person()
            String id = person.nationalIdentityCardNumber
            assert id ==~ /\d{17}[\dX]/
            assert id[6..13] == person.dateOfBirth.format(DateTimeFormatter.BASIC_ISO_DATE)
            assert (id[16].toInteger() % 2 == 1) == person.male
        }
    }

    def "Should create empty since Chinese id number is the only citizen id in China"() {
        when:
        Person person = fairy.person()
        then:
        person.nationalIdentificationNumber.length() == 0
    }

    def "Should create Chinese address"() {
        when:
        Person person = fairy.person()
        then:
        person.address.addressLine1 == '南京市江海大道98号'
    }

    def "Should create Chinese city"() {
        when:
        Person person = fairy.person()
        then:
        person.address.city == '南京'
    }

    def "Should keep an id card number set by the caller"() {
        expect:
        fairy.person(PersonProperties.withNationalIdentityCardNumber('123')).nationalIdentityCardNumber == '123'
    }

    /********************
     * Company
     */
    def "Should create Chinese company name"() {
        when:
        Company company = fairy.company()
        then:
        company.name == "后海金融"
    }

    def "Should create Chinese company url"() {
        when:
        Company company = fairy.company()
        then:
        company.url == "http://www.540e6d7791.org"
    }

    def "Should create Chinese company vat"() {
        when:
        Company company = fairy.company()
        then:
        company.vatIdentificationNumber.length() == 15
    }
}

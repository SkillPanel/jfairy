package com.devskiller.jfairy.producer.person.locale.zh

import static com.devskiller.jfairy.producer.person.locale.zh.ZhNationalIdentityCardNumberProvider.isValid

import com.devskiller.jfairy.producer.BaseProducer
import com.devskiller.jfairy.producer.DateProducer
import com.devskiller.jfairy.producer.RandomGenerator
import com.devskiller.jfairy.producer.TimeProvider

import spock.lang.Specification
import spock.lang.Unroll

class ZhNationalIdentityCardNumberProviderSpec extends Specification {

    private BaseProducer baseProducer = new BaseProducer(new RandomGenerator())
    private ZhNationalIdentityCardNumberProvider generator =
        new ZhNationalIdentityCardNumberProvider(new DateProducer(baseProducer, new TimeProvider()), baseProducer)

    @Unroll
    def "Should validate #number as #valid"() {
        expect:
            isValid(number) == valid
        where:
            number               | valid
            '11010519491231002X' | true
            '440524188001010014' | true
            '110105194912310020' | false
            '110105194913310021' | false
            '110105194902290029' | false
            '11010519491231002x' | false
            '1101051949123100'   | false
            ''                   | false
            null                 | false
    }

    def "Should always generate valid number"() {
        expect:
            isValid(generator.get())
        where:
            i << (1..1000)
    }

}

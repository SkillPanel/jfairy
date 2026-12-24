package com.devskiller.jfairy;

import com.devskiller.jfairy.data.DataMaster;
import com.devskiller.jfairy.producer.BaseProducer;
import com.devskiller.jfairy.producer.DateProducer;
import com.devskiller.jfairy.producer.company.locale.br.BrVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.de.DeVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.en.EnVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.es.EsVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.fr.FrVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.it.ItVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.ja.JaVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.ka.KaVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.pl.PlVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.sk.SkVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.sv.SvVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.tr.TrVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.company.locale.zh.ZhVATIdentificationNumberProvider;
import com.devskiller.jfairy.producer.person.NationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.NoNationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.br.BrAddressProvider;
import com.devskiller.jfairy.producer.person.locale.br.BrNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.br.BrPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.de.DeAddressProvider;
import com.devskiller.jfairy.producer.person.locale.de.DeNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.de.DePassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.en.EnAddressProvider;
import com.devskiller.jfairy.producer.person.locale.en.EnNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.en.EnPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.es.EsAddressProvider;
import com.devskiller.jfairy.producer.person.locale.es.EsNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.es.EsPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.fr.FrAddressProvider;
import com.devskiller.jfairy.producer.person.locale.fr.FrNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.fr.FrPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.it.ItAddressProvider;
import com.devskiller.jfairy.producer.person.locale.it.ItNationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.it.ItNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.it.ItPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.ja.JaAddressProvider;
import com.devskiller.jfairy.producer.person.locale.ja.JaNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.ja.JaPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.ka.KaAddressProvider;
import com.devskiller.jfairy.producer.person.locale.ka.KaNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.ka.KaPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.pl.PlAddressProvider;
import com.devskiller.jfairy.producer.person.locale.pl.PlNationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.pl.PlNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.pl.PlPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.sk.SkAddressProvider;
import com.devskiller.jfairy.producer.person.locale.sk.SkNationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.sk.SkNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.sk.SkPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.sv.SvAddressProvider;
import com.devskiller.jfairy.producer.person.locale.sv.SvNationalIdentificationNumberFactory;
import com.devskiller.jfairy.producer.person.locale.sv.SvNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.sv.SvPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.tr.TrAddressProvider;
import com.devskiller.jfairy.producer.person.locale.tr.TrNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.tr.TrPassportNumberProvider;
import com.devskiller.jfairy.producer.person.locale.zh.ZhAddressProvider;
import com.devskiller.jfairy.producer.person.locale.zh.ZhNationalIdentityCardNumberProvider;
import com.devskiller.jfairy.producer.person.locale.zh.ZhPassportNumberProvider;
import com.devskiller.jfairy.producer.util.LanguageCode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;

/**
 * Factory for creating locale-specific provider implementations
 */
final class LocaleSpecificProvidersFactory {

    private static final Logger LOG = LoggerFactory.getLogger(LocaleSpecificProvidersFactory.class);

    private LocaleSpecificProvidersFactory() {
    }

    static LocaleSpecificProviders createProvidersForLocale(Locale locale,
                                                            DataMaster dataMaster,
                                                            BaseProducer baseProducer,
                                                            DateProducer dateProducer) {
        LanguageCode code = LanguageCode.forLocale(locale).orElse(null);
        if (code == null) {
            LOG.warn("Unknown locale {}", locale);
            code = LanguageCode.EN;
        } else if (!code.getIsoLanguage().equals(locale.getLanguage())) {
            String isoLanguage = code.getIsoLanguage();
            LOG.warn("Locale {} is deprecated, use {} instead", locale, isoLanguage);
        }

        return switch (code) {
            case PL -> createPlProviders(dataMaster, baseProducer, dateProducer);
            case EN -> createEnProviders(dataMaster, baseProducer);
            case ES -> createEsProviders(dataMaster, baseProducer);
            case FR -> createFrProviders(dataMaster, baseProducer);
            case IT -> createItProviders(dataMaster, baseProducer, dateProducer);
            case SK -> createSkProviders(dataMaster, baseProducer, dateProducer);
            case SV -> createSvProviders(dataMaster, baseProducer, dateProducer);
            case ZH -> createZhProviders(dataMaster, baseProducer, dateProducer);
            case DE -> createDeProviders(dataMaster, baseProducer);
            case KA -> createKaProviders(dataMaster, baseProducer);
            case BR -> createBrProviders(dataMaster, baseProducer);
            case TR -> createTrProviders(dataMaster, baseProducer);
            case JA -> createJaProviders(dataMaster, baseProducer);
        };
    }

    private static LocaleSpecificProviders createPlProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer,
                                                             DateProducer dateProducer) {
        return new LocaleSpecificProviders(
                new PlNationalIdentificationNumberFactory(baseProducer, dateProducer),
                new PlNationalIdentityCardNumberProvider(dateProducer, baseProducer),
                new PlVATIdentificationNumberProvider(baseProducer),
                new PlAddressProvider(dataMaster, baseProducer),
                new PlPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createSkProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer,
                                                             DateProducer dateProducer) {
        return new LocaleSpecificProviders(
                new SkNationalIdentificationNumberFactory(baseProducer, dateProducer),
                new SkNationalIdentityCardNumberProvider(dateProducer, baseProducer),
                new SkVATIdentificationNumberProvider(baseProducer),
                new SkAddressProvider(dataMaster, baseProducer),
                new SkPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createEnProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new EnNationalIdentityCardNumberProvider(baseProducer),
                new EnVATIdentificationNumberProvider(baseProducer),
                new EnAddressProvider(dataMaster, baseProducer),
                new EnPassportNumberProvider(baseProducer)
        );
    }

    /**
     * Creates providers for French locale.
     *
     * @param dataMaster   data source
     * @param baseProducer base producer
     * @return French specific providers
     */
    private static LocaleSpecificProviders createFrProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new FrNationalIdentityCardNumberProvider(baseProducer),
                new FrVATIdentificationNumberProvider(baseProducer),
                new FrAddressProvider(dataMaster, baseProducer),
                new FrPassportNumberProvider(baseProducer)
        );
    }

    /**
     * Creates providers for Italian locale.
     *
     * @param dataMaster   data source
     * @param baseProducer base producer
     * @param dateProducer date producer
     * @return Italian specific providers
     */
    private static LocaleSpecificProviders createItProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer,
                                                             DateProducer dateProducer) {
        return new LocaleSpecificProviders(
                new ItNationalIdentificationNumberFactory(dataMaster, baseProducer, dateProducer),
                new ItNationalIdentityCardNumberProvider(baseProducer),
                new ItVATIdentificationNumberProvider(baseProducer),
                new ItAddressProvider(dataMaster, baseProducer),
                new ItPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createEsProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new EsNationalIdentityCardNumberProvider(baseProducer),
                new EsVATIdentificationNumberProvider(baseProducer),
                new EsAddressProvider(dataMaster, baseProducer),
                new EsPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createSvProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer,
                                                             DateProducer dateProducer) {
        NationalIdentificationNumberFactory nationalIdFactory = new SvNationalIdentificationNumberFactory(baseProducer, dateProducer);
        return new LocaleSpecificProviders(
                nationalIdFactory,
                new SvNationalIdentityCardNumberProvider(baseProducer),
                new SvVATIdentificationNumberProvider(baseProducer, dateProducer, nationalIdFactory),
                new SvAddressProvider(dataMaster, baseProducer),
                new SvPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createZhProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer,
                                                             DateProducer dateProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new ZhNationalIdentityCardNumberProvider(dateProducer, baseProducer),
                new ZhVATIdentificationNumberProvider(baseProducer),
                new ZhAddressProvider(dataMaster, baseProducer),
                new ZhPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createDeProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new DeNationalIdentityCardNumberProvider(baseProducer),
                new DeVATIdentificationNumberProvider(baseProducer),
                new DeAddressProvider(dataMaster, baseProducer),
                new DePassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createKaProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new KaNationalIdentityCardNumberProvider(baseProducer),
                new KaVATIdentificationNumberProvider(baseProducer),
                new KaAddressProvider(dataMaster, baseProducer),
                new KaPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createBrProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new BrNationalIdentityCardNumberProvider(baseProducer),
                new BrVATIdentificationNumberProvider(baseProducer),
                new BrAddressProvider(dataMaster, baseProducer),
                new BrPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createTrProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new TrNationalIdentityCardNumberProvider(baseProducer),
                new TrVATIdentificationNumberProvider(baseProducer),
                new TrAddressProvider(dataMaster, baseProducer),
                new TrPassportNumberProvider(baseProducer)
        );
    }

    private static LocaleSpecificProviders createJaProviders(DataMaster dataMaster,
                                                             BaseProducer baseProducer) {
        return new LocaleSpecificProviders(
                new NoNationalIdentificationNumberFactory(),
                new JaNationalIdentityCardNumberProvider(baseProducer),
                new JaVATIdentificationNumberProvider(baseProducer),
                new JaAddressProvider(dataMaster, baseProducer),
                new JaPassportNumberProvider(baseProducer)
        );
    }
}

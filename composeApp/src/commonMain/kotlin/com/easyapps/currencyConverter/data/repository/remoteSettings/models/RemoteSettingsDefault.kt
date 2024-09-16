package com.easyapps.currencyConverter.data.repository.remoteSettings.models

import com.easyapps.currencyConverter.core.common.conditions.conditions.Conditions

val remoteSettingsDefault: RemoteSettings = RemoteSettings(
    informationSettings = InformationSettings(
        textBlock = InformationSettings.TextBlock(
            isVisible = true,
            bodyLangMap = mapOf(
                "en" to "В настоящее время курсы валют в приложении обновляются ежедневно. Частота обновления данных может изменяться и зависит от уровня монетизации приложения. Мы стремимся улучшать частоту обновлений по мере увеличения доходов, чтобы предоставить вам более точные и актуальные данные.\n" +
                        "Поддержите проект и помогите нам перейти на более частые обновления данных, оформив подписку. Ваша поддержка позволит нам предоставить вам самую актуальную информацию о курсах валют."
            ),
            titleLangMap = mapOf(
                "en" to "Обновление данных"
            ),
            isButtonVisible = true
        ),
        rulesBlock = InformationSettings.RulesBlock(
            isVisible = true,
            // TODO тут тестовые ссылки, надо будет перезагрузить
            termsOfServiceUrlLangMap = mapOf(
                "en" to "https://firebasestorage.googleapis.com/v0/b/currencyconverter-4267a.appspot.com/o/documents%2F%D0%A3%D1%81%D0%BB%D0%BE%D0%B2%D0%B8%D1%8F%20%D1%8D%D0%BA%D1%81%D0%BF%D0%BB%D1%83%D0%B0%D1%82%D0%B0%D1%86%D0%B8%D0%B8.html?alt=media&token=1ffe34a4-a94b-49c9-81c5-239c1f575481"
            ),
            privacyPolicyUrlLangMap = mapOf(
                "en" to "https://firebasestorage.googleapis.com/v0/b/currencyconverter-4267a.appspot.com/o/documents%2F%D0%A3%D1%81%D0%BB%D0%BE%D0%B2%D0%B8%D1%8F%20%D1%8D%D0%BA%D1%81%D0%BF%D0%BB%D1%83%D0%B0%D1%82%D0%B0%D1%86%D0%B8%D0%B8.html?alt=media&token=1ffe34a4-a94b-49c9-81c5-239c1f575481"
            ),
        )
    ),
    adsSettings = AdsSettings(
        isEnabled = true
    ),
    premiumSettings = PremiumSettings(
        descriptionItems = listOf(
            PremiumSettings.DescriptionItem(
                id = "description_item_1",
                order = 1,
                conditions = Conditions(enabled = true),
                titleLangMap = mapOf(
                    "en" to "test"
                ),
                descriptionLangMap = mapOf(
                    "en" to "test"
                )
            ),
            PremiumSettings.DescriptionItem(
                id = "description_item_2",
                order = 2,
                conditions = Conditions(enabled = true),
                titleLangMap = mapOf(
                    "en" to "test2"
                ),
                descriptionLangMap = null
            )
        )
    )
)
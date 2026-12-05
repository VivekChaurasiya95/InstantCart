package in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.transformer;

import androidx.work.impl.model.p;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfig;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse;
import com.swiggy.presentation.dinersone.v2.LegalDrinkingAgeConfig;
import com.swiggy.presentation.dinersone.v2.MenuLayout;
import com.swiggy.presentation.dinersone.v2.ThemeInfo;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.dineout.digitalmenuconfig.model.DigitalMenuTheme;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuConfigEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuLayout;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuVersion;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.LegalDrinkingAgeConfigEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/transformer/DineoutDigitalMenuConfigTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfigResponse;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuConfigEntity;", "<init>", "()V", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", LoggingConstants.VERSION_KEY, "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuVersion;", "transformVersion", "(Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;)Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuVersion;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "menuLayout", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuLayout;", "transformMenuLayout", "(Lcom/swiggy/presentation/dinersone/v2/MenuLayout;)Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuLayout;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;", "themeInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;", "transformThemeInfo", "(Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;", CollectionLinkProcessor.THEME, "transformTheme", "(Lcom/swiggy/presentation/dinersone/v2/ThemeInfo$Theme;)Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;", "Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;", PaymentConstants.Category.CONFIG, "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;", "transformLegalDrinkingAgeConfig", "(Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;)Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfigResponse;)Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuConfigEntity;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutDigitalMenuConfigTransformer implements c {
    private final LegalDrinkingAgeConfigEntity transformLegalDrinkingAgeConfig(LegalDrinkingAgeConfig config) {
        if (config == null) {
            return null;
        }
        if (config.equals(new LegalDrinkingAgeConfig(false, 0, null, null, null, null, null, 0, null, 511, null))) {
            return null;
        }
        boolean is_enabled = config.getIs_enabled();
        int legal_drinking_age = config.getLegal_drinking_age();
        String title_text = config.getTitle_text();
        if (title_text == null) {
            title_text = "";
        }
        String subtitle_text = config.getSubtitle_text();
        if (subtitle_text == null) {
            subtitle_text = "";
        }
        String consent_text = config.getConsent_text();
        if (consent_text == null) {
            consent_text = "";
        }
        String primary_button_text = config.getPrimary_button_text();
        if (primary_button_text == null) {
            primary_button_text = "";
        }
        String secondary_button_text = config.getSecondary_button_text();
        if (secondary_button_text == null) {
            secondary_button_text = "";
        }
        return new LegalDrinkingAgeConfigEntity(is_enabled, legal_drinking_age, title_text, subtitle_text, consent_text, primary_button_text, secondary_button_text, config.getWindow_time_in_seconds());
    }

    private final DigitalMenuLayout transformMenuLayout(MenuLayout menuLayout) {
        if (Intrinsics.e(menuLayout, MenuLayout.MENU_LAYOUT_1X1.INSTANCE)) {
            return DigitalMenuLayout.MENU_LAYOUT_1X1;
        }
        if (Intrinsics.e(menuLayout, MenuLayout.MENU_LAYOUT_2X2.INSTANCE)) {
            return DigitalMenuLayout.MENU_LAYOUT_2X2;
        }
        if (Intrinsics.e(menuLayout, MenuLayout.MENU_LAYOUT_INVALID.INSTANCE)) {
            return DigitalMenuLayout.MENU_LAYOUT_INVALID;
        }
        if (menuLayout instanceof MenuLayout.Unrecognized) {
            return DigitalMenuLayout.MENU_LAYOUT_INVALID;
        }
        p.j();
        return null;
    }

    private final DigitalMenuTheme transformTheme(ThemeInfo.Theme theme) {
        if (Intrinsics.e(theme, ThemeInfo.Theme.THEME_DIGITAL_MENU_BRAND_BLUE.INSTANCE)) {
            return DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLUE;
        }
        if (Intrinsics.e(theme, ThemeInfo.Theme.THEME_DIGITAL_MENU_BRAND_GREEN.INSTANCE)) {
            return DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_GREEN;
        }
        if (Intrinsics.e(theme, ThemeInfo.Theme.THEME_DIGITAL_MENU_BRAND_ORANGE.INSTANCE)) {
            return DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_ORANGE;
        }
        return Intrinsics.e(theme, ThemeInfo.Theme.THEME_DIGITAL_MENU_BRAND_BLACK.INSTANCE) ? DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLACK : DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLACK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final DigitalMenuTheme transformThemeInfo(ThemeInfo themeInfo) {
        ThemeInfo.Theme theme = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (themeInfo != null) {
            if (!themeInfo.equals(new ThemeInfo(theme, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0))) {
                return transformTheme(themeInfo.getTheme());
            }
        }
        return null;
    }

    private final DigitalMenuVersion transformVersion(com.swiggy.presentation.dinersone.v2.DigitalMenuVersion version) {
        if (Intrinsics.e(version, com.swiggy.presentation.dinersone.v2.DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE)) {
            return DigitalMenuVersion.DIGITAL_MENU_VERSION_V2;
        }
        if (Intrinsics.e(version, com.swiggy.presentation.dinersone.v2.DigitalMenuVersion.DIGITAL_MENU_VERSION_V1.INSTANCE)) {
            return DigitalMenuVersion.DIGITAL_MENU_VERSION_V1;
        }
        if (Intrinsics.e(version, com.swiggy.presentation.dinersone.v2.DigitalMenuVersion.DIGITAL_MENU_VERSION_V2.INSTANCE)) {
            return DigitalMenuVersion.DIGITAL_MENU_VERSION_V2;
        }
        if (version instanceof com.swiggy.presentation.dinersone.v2.DigitalMenuVersion.Unrecognized) {
            return DigitalMenuVersion.DIGITAL_MENU_VERSION_V1;
        }
        p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DigitalMenuConfigEntity transform(@NotNull DigitalMenuConfigResponse t) {
        com.swiggy.presentation.dinersone.v2.DigitalMenuVersion version;
        MenuLayout menu_layout;
        t.getClass();
        if (Intrinsics.e(t, new DigitalMenuConfigResponse(0, null, null, null, 15, null))) {
            return null;
        }
        try {
            DigitalMenuConfig config = t.getConfig();
            if (config == null || (version = config.getVersion()) == null) {
                version = com.swiggy.presentation.dinersone.v2.DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE;
            }
            DigitalMenuVersion digitalMenuVersionTransformVersion = transformVersion(version);
            if (config == null || (menu_layout = config.getMenu_layout()) == null) {
                menu_layout = MenuLayout.MENU_LAYOUT_INVALID.INSTANCE;
            }
            return new DigitalMenuConfigEntity(digitalMenuVersionTransformVersion, transformMenuLayout(menu_layout), transformThemeInfo(config != null ? config.getTheme_info() : null), config != null ? config.getIs_new_pin_flow() : false, config != null ? config.getIs_new_payment_flow() : false, transformLegalDrinkingAgeConfig(config != null ? config.getLegal_drinking_age_config() : null));
        } catch (Exception unused) {
            return null;
        }
    }
}

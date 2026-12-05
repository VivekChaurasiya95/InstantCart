package in.swiggy.android.apputils;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ThemeType a(String str, ThemeType themeType) {
        themeType.getClass();
        if (str != null && str.length() != 0) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            switch (upperCase.hashCode()) {
                case -1646729372:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK")) {
                        return ThemeType.DO_DIGITAL_MENU_BRAND_BLACK;
                    }
                    break;
                case -1641929112:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN")) {
                        return ThemeType.DO_DIGITAL_MENU_BRAND_GREEN;
                    }
                    break;
                case -330214347:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE")) {
                        return ThemeType.DO_DIGITAL_MENU_BRAND_BLUE;
                    }
                    break;
                case 868727625:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE")) {
                        return ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE;
                    }
                    break;
            }
        }
        return themeType;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int b(String str, AppType appType) {
        str.getClass();
        appType.getClass();
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        switch (upperCase.hashCode()) {
            case -1646729372:
                if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK")) {
                    return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlack;
                }
                break;
            case -1641929112:
                if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN")) {
                    return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandGreen;
                }
                break;
            case -330214347:
                if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE")) {
                    return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlue;
                }
                break;
            case 868727625:
                if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE")) {
                    return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandOrange;
                }
                break;
        }
        if (com.bumptech.glide.d.c0(appType)) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        return appType == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
    }

    public static int c(BusinessLine businessLine, String str, d0 d0Var, AppType appType, ThemeCategories themeCategories) {
        businessLine.getClass();
        appType.getClass();
        if (businessLine == BusinessLine.Gifting) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
        }
        if (businessLine == BusinessLine.Instamart) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        if (businessLine != BusinessLine.Dineout) {
            if (businessLine == BusinessLine.Events) {
                return d0Var != null ? d0.d(d0Var, str, businessLine) : in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
            }
            if (com.bumptech.glide.d.h0(appType)) {
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
            }
            return themeCategories == ThemeCategories.THEME_GOURMET ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        ThemeType themeType = (themeCategories == ThemeCategories.THEME_DINEOUT_DARK || (d0Var != null && d0Var.i())) ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i2 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public static int d(AppType appType, int i2) {
        appType.getClass();
        if (BusinessLine.Instamart == null || com.bumptech.glide.d.c0(appType)) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        return com.bumptech.glide.d.h0(appType) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
    }

    public static int e(int i2, AppType appType, BusinessLine businessLine) {
        if ((i2 & 2) != 0) {
            appType = null;
        }
        businessLine.getClass();
        if (businessLine == BusinessLine.Instamart) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        if (businessLine != BusinessLine.Dineout) {
            return appType == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        ThemeType themeType = ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public static int f(int i2, AppType appType, BusinessLine businessLine) {
        if ((i2 & 2) != 0) {
            businessLine = null;
        }
        appType.getClass();
        if (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        if (businessLine != BusinessLine.Dineout) {
            return appType == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        ThemeType themeType = ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public static ThemeColorMode g(BusinessLine businessLine, AppType appType, ThemeType themeType, boolean z) {
        appType.getClass();
        if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appType) || themeType == ThemeType.INSTAMART_LIGHT) {
            return ThemeColorMode.InstamartLight;
        }
        if (themeType != null && in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            int i2 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
            if (i2 != 1) {
                return i2 != 2 ? ThemeColorMode.Light : ThemeColorMode.DineoutDark;
            }
            return ThemeColorMode.DineoutLight;
        }
        if (businessLine != BusinessLine.Dineout) {
            return (com.bumptech.glide.d.h0(appType) || themeType == ThemeType.TOING) ? ThemeColorMode.TOING : ThemeColorMode.Light;
        }
        ThemeType themeType2 = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        themeType2.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType2.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? ThemeColorMode.Light : ThemeColorMode.DineoutDark;
        }
        return ThemeColorMode.DineoutLight;
    }

    public static /* synthetic */ ThemeColorMode h(BusinessLine businessLine, AppType appType, ThemeType themeType, int i2) {
        if ((i2 & 1) != 0) {
            businessLine = null;
        }
        if ((i2 & 2) != 0) {
            appType = AppType.Swiggy;
        }
        if ((i2 & 4) != 0) {
            themeType = null;
        }
        return g(businessLine, appType, themeType, false);
    }

    public static int i(int i2, AppType appType, BusinessLine businessLine) {
        if ((i2 & 1) != 0) {
            businessLine = null;
        }
        appType.getClass();
        if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appType)) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        }
        if (businessLine != BusinessLine.Dineout) {
            return com.bumptech.glide.d.h0(appType) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        ThemeType themeType = ThemeType.DINEOUT_LIGHT;
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public static ThemeType j(BusinessLine businessLine, AppType appType, boolean z) {
        appType.getClass();
        if (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appType)) {
            return ThemeType.INSTAMART_LIGHT;
        }
        if (businessLine == BusinessLine.Dineout) {
            return z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        }
        return com.bumptech.glide.d.h0(appType) ? ThemeType.TOING : ThemeType.DEFAULT;
    }

    public static /* synthetic */ ThemeType k(int i2, AppType appType, BusinessLine businessLine) {
        if ((i2 & 1) != 0) {
            businessLine = null;
        }
        return j(businessLine, appType, false);
    }
}

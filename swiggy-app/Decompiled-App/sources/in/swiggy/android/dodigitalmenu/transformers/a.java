package in.swiggy.android.dodigitalmenu.transformers;

import in.swiggy.android.tejas.commons.feature.dineout.digitalmenuconfig.model.DigitalMenuTheme;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuLayout;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuVersion;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46076a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f46077c;

    static {
        int[] iArr = new int[DigitalMenuVersion.values().length];
        try {
            iArr[DigitalMenuVersion.DIGITAL_MENU_VERSION_V1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DigitalMenuVersion.DIGITAL_MENU_VERSION_V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f46076a = iArr;
        int[] iArr2 = new int[DigitalMenuLayout.values().length];
        try {
            iArr2[DigitalMenuLayout.MENU_LAYOUT_1X1.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[DigitalMenuLayout.MENU_LAYOUT_2X2.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[DigitalMenuLayout.MENU_LAYOUT_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[DigitalMenuTheme.values().length];
        try {
            iArr3[DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_GREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_ORANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLACK.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[DigitalMenuTheme.THEME_DEFAULT.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        f46077c = iArr3;
    }
}

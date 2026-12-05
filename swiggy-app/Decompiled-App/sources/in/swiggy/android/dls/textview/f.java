package in.swiggy.android.dls.textview;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45209a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ThemeType.DINEOUT_LIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ThemeType.DARK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ThemeType.GOURMET_DARK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ThemeType.DINEOUT_DARK.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ThemeType.POP.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ThemeType.INSTAMART_LIGHT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[ThemeType.INSTAMART_DARK.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[ThemeType.TOING.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[ThemeType.GIFTING_LIGHT.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        f45209a = iArr;
        int[] iArr2 = new int[TextGradient.values().length];
        try {
            iArr2[TextGradient.SWIGGY_AI.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[TextGradient.FOOD_GEN_AI.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        b = iArr2;
    }
}

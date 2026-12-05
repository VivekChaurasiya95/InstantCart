package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35308a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f35309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f35310d;

    static {
        int[] iArr = new int[MenuToolbarSearchOrigin.values().length];
        try {
            iArr[MenuToolbarSearchOrigin.MenuHeaderNormal.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuToolbarSearchOrigin.MenuHeaderScrolled.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuToolbarSearchOrigin.LandingSearchScrolled.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f35308a = iArr;
        int[] iArr2 = new int[MenuMicrophoneOrigin.values().length];
        try {
            iArr2[MenuMicrophoneOrigin.Toolbar.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[MenuMicrophoneOrigin.InlineSearch.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[MenuMicrophoneOrigin.SearchPage.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[MenuBrandPageMediaType.values().length];
        try {
            iArr3[MenuBrandPageMediaType.Image.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[MenuBrandPageMediaType.Lottie.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f35309c = iArr3;
        int[] iArr4 = new int[MenuType.values().length];
        try {
            iArr4[MenuType.CAFE.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr4[MenuType.HOMESTYLE_FOOD.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        f35310d = iArr4;
    }
}

package in.swiggy.android.fragments.dynamicWidget;

import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51397a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f51398c;

    static {
        int[] iArr = new int[CardType.values().length];
        try {
            iArr[CardType.HALF_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardType.POPUP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardType.FULL_SCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f51397a = iArr;
        int[] iArr2 = new int[BannerType.values().length];
        try {
            iArr2[BannerType.INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BannerType.WEBVIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BannerType.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BannerType.VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[BannerType.LOTTIE.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[PopUpWidgetCrossButtonPosition.values().length];
        try {
            iArr3[PopUpWidgetCrossButtonPosition.TOP_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[PopUpWidgetCrossButtonPosition.TOP_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        f51398c = iArr3;
    }
}

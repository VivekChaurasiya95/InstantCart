package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48435a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PopUpWidgetCrossButtonPosition.values().length];
        try {
            iArr[PopUpWidgetCrossButtonPosition.TOP_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PopUpWidgetCrossButtonPosition.TOP_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48435a = iArr;
        int[] iArr2 = new int[BannerType.values().length];
        try {
            iArr2[BannerType.OFFER_BUNDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[BannerType.CHURN_MANAGEMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BannerType.HABIT_FORMING.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BannerType.BG_LOTTIE.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BannerType.BG_IMAGE.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

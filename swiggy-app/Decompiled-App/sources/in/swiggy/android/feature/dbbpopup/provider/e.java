package in.swiggy.android.feature.dbbpopup.provider;

import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48356a;

    static {
        int[] iArr = new int[BannerType.values().length];
        try {
            iArr[BannerType.HABIT_FORMING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BannerType.CHURN_MANAGEMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48356a = iArr;
    }
}

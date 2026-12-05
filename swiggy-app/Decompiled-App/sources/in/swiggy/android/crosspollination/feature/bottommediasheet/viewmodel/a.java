package in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39151a;

    static {
        int[] iArr = new int[CrossButtonPosition.values().length];
        try {
            iArr[CrossButtonPosition.TopLeft.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CrossButtonPosition.TopRight.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39151a = iArr;
    }
}

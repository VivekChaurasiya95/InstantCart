package in.swiggy.android.mxn.feature.floatingwidget;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58830a;

    static {
        int[] iArr = new int[MediaCreativeType.values().length];
        try {
            iArr[MediaCreativeType.Image.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MediaCreativeType.Lottie.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f58830a = iArr;
    }
}

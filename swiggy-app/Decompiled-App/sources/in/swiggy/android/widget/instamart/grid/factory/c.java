package in.swiggy.android.widget.instamart.grid.factory;

import in.swiggy.android.tejas.im.topPicks.data.TopPickMediaType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73618a;

    static {
        int[] iArr = new int[TopPickMediaType.values().length];
        try {
            iArr[TopPickMediaType.MEDIA_TYPE_LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TopPickMediaType.MEDIA_TYPE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f73618a = iArr;
    }
}

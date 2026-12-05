package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54670a;

    static {
        int[] iArr = new int[InlineBannerWidgetType.values().length];
        try {
            iArr[InlineBannerWidgetType.SPONSORED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InlineBannerWidgetType.HEADER_STRIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f54670a = iArr;
    }
}

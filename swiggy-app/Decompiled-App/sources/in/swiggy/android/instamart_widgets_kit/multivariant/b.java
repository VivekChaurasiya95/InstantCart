package in.swiggy.android.instamart_widgets_kit.multivariant;

import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55034a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.ATTRIBUTE_GUIDE_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.ATTRIBUTE_GUIDE_IMPRESSION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EventType.IMPRESSION_ITEM_VARIATE_ATTRIBUTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f55034a = iArr;
    }
}

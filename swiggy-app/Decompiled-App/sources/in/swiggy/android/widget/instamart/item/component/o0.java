package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.dls.im.componentkit.items.QATagType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73987a;

    static {
        int[] iArr = new int[QATagType.values().length];
        try {
            iArr[QATagType.SINGLE_QUANTITY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[QATagType.ATTRIBUTES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[QATagType.MULTIPLE_QUANTITY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f73987a = iArr;
    }
}

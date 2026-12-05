package in.swiggy.android.mxn.gifting.model;

import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59347a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ProductCardViewType.values().length];
        try {
            iArr[ProductCardViewType.VIEW_TYPE_LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ProductCardViewType.VIEW_TYPE_SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f59347a = iArr;
        int[] iArr2 = new int[VegClassifier.values().length];
        try {
            iArr2[VegClassifier.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[VegClassifier.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

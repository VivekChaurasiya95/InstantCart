package in.swiggy.android.giftingCart;

import in.swiggy.android.giftingCartKit.models.GiftingItemType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51631a;

    static {
        int[] iArr = new int[GiftingItemType.values().length];
        try {
            iArr[GiftingItemType.INSTAMART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GiftingItemType.FOOD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51631a = iArr;
    }
}

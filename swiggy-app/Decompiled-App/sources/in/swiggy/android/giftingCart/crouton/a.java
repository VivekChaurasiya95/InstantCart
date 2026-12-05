package in.swiggy.android.giftingCart.crouton;

import in.swiggy.android.giftingCartKit.models.GiftingItemType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51632a;

    static {
        int[] iArr = new int[GiftingItemType.values().length];
        try {
            iArr[GiftingItemType.FOOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GiftingItemType.INSTAMART.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51632a = iArr;
    }
}

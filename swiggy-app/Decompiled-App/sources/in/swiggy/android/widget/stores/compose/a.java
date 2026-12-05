package in.swiggy.android.widget.stores.compose;

import in.swiggy.android.widget.stores.compose.kit.StoreOfferIcon;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78731a;

    static {
        int[] iArr = new int[StoreOfferIcon.values().length];
        try {
            iArr[StoreOfferIcon.Offer.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StoreOfferIcon.Freebie.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f78731a = iArr;
    }
}

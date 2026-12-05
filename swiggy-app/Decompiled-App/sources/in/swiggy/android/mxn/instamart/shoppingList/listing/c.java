package in.swiggy.android.mxn.instamart.shoppingList.listing;

import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59964a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.CLICK_ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f59964a = iArr;
    }
}

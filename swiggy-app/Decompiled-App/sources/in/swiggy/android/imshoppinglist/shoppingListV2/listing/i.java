package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.ShoppingListMenuAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53128a;

    static {
        int[] iArr = new int[ShoppingListMenuAction.values().length];
        try {
            iArr[ShoppingListMenuAction.ACTION_SAVE_CONTEXTUAL_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShoppingListMenuAction.ACTION_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f53128a = iArr;
    }
}

package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53283a;

    static {
        int[] iArr = new int[ShoppingListSearchFragmentName.values().length];
        try {
            iArr[ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_LANDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_AUTO_SUGGEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ShoppingListSearchFragmentName.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f53283a = iArr;
    }
}

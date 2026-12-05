package in.swiggy.android.imshoppinglist.shoppingListV2.factories;

import in.swiggy.android.tejas.im.shoppingList.ItemWidgetViewType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53072a;

    static {
        int[] iArr = new int[ItemWidgetViewType.values().length];
        try {
            iArr[ItemWidgetViewType.SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemWidgetViewType.LISTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemWidgetViewType.OIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemWidgetViewType.PRE_SELECT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ItemWidgetViewType.INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f53072a = iArr;
    }
}

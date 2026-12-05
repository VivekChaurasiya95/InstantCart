package in.swiggy.android.instamart_widgets.oos;

import in.swiggy.android.instamart_base.items.ItemWidgetType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54729a;

    static {
        int[] iArr = new int[ItemWidgetType.values().length];
        try {
            iArr[ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemWidgetType.VIEW_TYPE_OIC_V4.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f54729a = iArr;
    }
}

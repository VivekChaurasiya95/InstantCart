package in.swiggy.android.widget.clustercard.itemwidget.factory;

import in.swiggy.android.tejas.im.shoppingList.ItemWidgetViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69360a;

    static {
        int[] iArr = new int[ItemWidgetViewType.values().length];
        try {
            iArr[ItemWidgetViewType.OIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemWidgetViewType.PRE_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69360a = iArr;
    }
}

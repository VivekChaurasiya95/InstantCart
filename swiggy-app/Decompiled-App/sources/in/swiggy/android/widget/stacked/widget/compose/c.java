package in.swiggy.android.widget.stacked.widget.compose;

import in.swiggy.android.widget.stacked.widget.compose.kit.InstamartStackedItemPlaceholder;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78343a;

    static {
        int[] iArr = new int[InstamartStackedItemPlaceholder.values().length];
        try {
            iArr[InstamartStackedItemPlaceholder.ItemCollection.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InstamartStackedItemPlaceholder.StackedWidgetCollection.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f78343a = iArr;
    }
}

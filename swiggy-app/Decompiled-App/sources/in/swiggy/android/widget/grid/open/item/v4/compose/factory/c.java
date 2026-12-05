package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.imCart.quantity.OpenItemIncrementEvent;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72501a;

    static {
        int[] iArr = new int[OpenItemIncrementEvent.values().length];
        try {
            iArr[OpenItemIncrementEvent.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OpenItemIncrementEvent.INCREMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OpenItemIncrementEvent.ADD_VARIANT_SELECTOR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f72501a = iArr;
    }
}

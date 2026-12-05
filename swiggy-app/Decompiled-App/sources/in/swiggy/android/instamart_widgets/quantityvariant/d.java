package in.swiggy.android.instamart_widgets.quantityvariant;

import in.swiggy.android.tejas.commons.feature.InventoryStatus;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54870a;

    static {
        int[] iArr = new int[InventoryStatus.values().length];
        try {
            iArr[InventoryStatus.INVENTORY_STATUS_SOLD_OUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f54870a = iArr;
    }
}

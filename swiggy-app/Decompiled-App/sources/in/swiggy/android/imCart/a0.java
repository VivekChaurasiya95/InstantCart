package in.swiggy.android.imCart;

import in.swiggy.android.imCart.operations.BulkAdditionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52002a;

    static {
        int[] iArr = new int[BulkAdditionType.values().length];
        try {
            iArr[BulkAdditionType.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BulkAdditionType.MERGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BulkAdditionType.ADD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f52002a = iArr;
    }
}

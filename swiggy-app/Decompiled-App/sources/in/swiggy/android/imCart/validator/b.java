package in.swiggy.android.imCart.validator;

import in.swiggy.android.imCart.operations.BulkAdditionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52501a;

    static {
        int[] iArr = new int[BulkAdditionType.values().length];
        try {
            iArr[BulkAdditionType.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f52501a = iArr;
    }
}

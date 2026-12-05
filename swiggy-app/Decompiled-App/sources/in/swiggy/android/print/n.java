package in.swiggy.android.print;

import in.swiggy.android.tejas.print.data.ValidationStatus;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f62335a;

    static {
        int[] iArr = new int[ValidationStatus.values().length];
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f62335a = iArr;
    }
}

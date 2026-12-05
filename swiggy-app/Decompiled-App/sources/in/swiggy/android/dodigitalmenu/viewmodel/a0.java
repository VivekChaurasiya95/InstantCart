package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.model.response.TablePinData$PinStatus;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46377a;

    static {
        int[] iArr = new int[TablePinData$PinStatus.values().length];
        try {
            iArr[TablePinData$PinStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TablePinData$PinStatus.PIN_ALREADY_GENERATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TablePinData$PinStatus.USER_VERIFIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TablePinData$PinStatus.PIN_GENERATED_BY_OTHER_USER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[TablePinData$PinStatus.PIN_GENERATION_SKIPPED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[TablePinData$PinStatus.BILL_GENERATED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f46377a = iArr;
    }
}

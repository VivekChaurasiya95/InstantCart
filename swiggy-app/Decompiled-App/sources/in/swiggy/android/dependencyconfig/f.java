package in.swiggy.android.dependencyconfig;

import in.swiggy.android.swiggylynx.model.address.edit.OperationType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41472a;

    static {
        int[] iArr = new int[OperationType.values().length];
        try {
            iArr[OperationType.ADD_ADDRESS_FULL_FORM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OperationType.EDIT_ADDRESS_FULL_FORM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OperationType.ADD_RECEIVER_DETAILS_HALF_CARD_1.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[OperationType.ADD_RECEIVER_DETAILS_HALF_CARD_2.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f41472a = iArr;
    }
}

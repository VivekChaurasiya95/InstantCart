package in.swiggy.android.utils;

import in.swiggy.android.swiggylynx.model.address.edit.OperationType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68106a;

    static {
        int[] iArr = new int[OperationType.values().length];
        try {
            iArr[OperationType.GPS_ON_ADD_ADDRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OperationType.GPS_OFF_ADD_ADDRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OperationType.GPS_ON_ADD_RECEIVER_DETAILS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[OperationType.GPS_OFF_ADD_RECEIVER_DETAILS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f68106a = iArr;
    }
}

package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.permission.PermissionRequest;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58105a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OperationType.values().length];
        try {
            iArr[OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OperationType.ADD_RECEIVER_DETAILS_HALF_CARD_1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f58105a = iArr;
        int[] iArr2 = new int[PermissionRequest.values().length];
        try {
            iArr2[PermissionRequest.RATIONALE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}

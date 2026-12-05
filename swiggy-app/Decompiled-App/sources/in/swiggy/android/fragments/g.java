package in.swiggy.android.fragments;

import in.swiggy.android.permission.PermissionRequest;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51427a;

    static {
        int[] iArr = new int[PermissionRequest.values().length];
        try {
            iArr[PermissionRequest.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PermissionRequest.RATIONALE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51427a = iArr;
    }
}

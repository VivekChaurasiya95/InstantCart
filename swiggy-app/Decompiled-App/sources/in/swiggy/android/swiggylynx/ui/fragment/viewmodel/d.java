package in.swiggy.android.swiggylynx.ui.fragment.viewmodel;

import in.swiggy.android.swiggylynx.ui.fragment.LynxTransactionType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f65992a;

    static {
        int[] iArr = new int[LynxTransactionType.values().length];
        try {
            iArr[LynxTransactionType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LynxTransactionType.REPLACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f65992a = iArr;
    }
}

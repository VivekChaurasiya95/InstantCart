package in.swiggy.android.dls.compose.inputfield.core;

import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44380a;

    static {
        int[] iArr = new int[DlsKeyboardType.values().length];
        try {
            iArr[DlsKeyboardType.Number.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DlsKeyboardType.Default.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f44380a = iArr;
    }
}

package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52857a;

    static {
        int[] iArr = new int[MediaIntent.values().length];
        try {
            iArr[MediaIntent.AUTOMATIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MediaIntent.USER_INITIATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f52857a = iArr;
    }
}

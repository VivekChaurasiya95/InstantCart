package in.swiggy.android.imPdp.views;

import in.swiggy.android.imPdp.PdpState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53022a;

    static {
        int[] iArr = new int[PdpState.values().length];
        try {
            iArr[PdpState.POPUP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PdpState.FULL_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PdpState.EXITING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f53022a = iArr;
    }
}

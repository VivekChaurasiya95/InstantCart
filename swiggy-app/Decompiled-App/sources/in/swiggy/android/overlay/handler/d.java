package in.swiggy.android.overlay.handler;

import in.swiggy.android.overlay.data.UpdateOverlaysStateAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61325a;

    static {
        int[] iArr = new int[UpdateOverlaysStateAction.values().length];
        try {
            iArr[UpdateOverlaysStateAction.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UpdateOverlaysStateAction.REMOVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f61325a = iArr;
    }
}

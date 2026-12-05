package in.swiggy.android.instamartcommons.imReels.sneakpeek;

import in.swiggy.android.instamart.config.ImReelSneakPeekTriggerMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55209a;

    static {
        int[] iArr = new int[ImReelSneakPeekTriggerMode.values().length];
        try {
            iArr[ImReelSneakPeekTriggerMode.SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ImReelSneakPeekTriggerMode.THRESHOLD_PERCENTAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f55209a = iArr;
    }
}

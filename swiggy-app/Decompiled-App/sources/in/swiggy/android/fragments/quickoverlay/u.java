package in.swiggy.android.fragments.quickoverlay;

import in.swiggy.android.activities.PDPLaunchType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51501a;

    static {
        int[] iArr = new int[PDPLaunchType.values().length];
        try {
            iArr[PDPLaunchType.FULL_SCREEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PDPLaunchType.HALFCARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PDPLaunchType.HALFCARD_WITH_TRANSITION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PDPLaunchType.INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f51501a = iArr;
    }
}

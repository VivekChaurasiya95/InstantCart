package in.swiggy.android.perfkit.perfkit;

import in.swiggy.android.perfkit.logging.PerfkitLogLevel;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61948a;

    static {
        int[] iArr = new int[PerfkitLogLevel.values().length];
        try {
            iArr[PerfkitLogLevel.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PerfkitLogLevel.INFO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PerfkitLogLevel.WARN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PerfkitLogLevel.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f61948a = iArr;
    }
}

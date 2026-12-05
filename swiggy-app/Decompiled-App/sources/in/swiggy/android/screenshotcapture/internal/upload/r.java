package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.FlushOutcome;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f63313a;

    static {
        int[] iArr = new int[FlushOutcome.values().length];
        try {
            iArr[FlushOutcome.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FlushOutcome.NOTHING_PENDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FlushOutcome.DISABLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FlushOutcome.BACKOFF.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FlushOutcome.ALREADY_RUNNING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FlushOutcome.ERROR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f63313a = iArr;
    }
}

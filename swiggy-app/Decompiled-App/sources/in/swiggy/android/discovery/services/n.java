package in.swiggy.android.discovery.services;

import in.swiggy.android.nudgeFramework.NudgeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42408a;

    static {
        int[] iArr = new int[NudgeType.values().length];
        try {
            iArr[NudgeType.LOUD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NudgeType.SUBTLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42408a = iArr;
    }
}

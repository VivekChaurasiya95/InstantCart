package in.swiggy.address.formV2.analytics;

import in.swiggy.address.formV2.statemanagers.common.UpdateSource;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27833a;

    static {
        int[] iArr = new int[UpdateSource.values().length];
        try {
            iArr[UpdateSource.USER_INPUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UpdateSource.AUTO_POPULATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f27833a = iArr;
    }
}

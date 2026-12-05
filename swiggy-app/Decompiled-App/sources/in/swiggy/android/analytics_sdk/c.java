package in.swiggy.android.analytics_sdk;

import in.swiggy.klytics.model.output.EventSyncType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30143a;

    static {
        int[] iArr = new int[EventSyncType.values().length];
        try {
            iArr[EventSyncType.SWIGGYLYTICS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventSyncType.GTM_SWIGGYLYTICS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f30143a = iArr;
    }
}

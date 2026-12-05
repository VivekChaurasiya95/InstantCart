package in.swiggy.android.accounts.instamart;

import in.swiggy.android.analytics.utils.EventType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29627a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f29627a = iArr;
    }
}

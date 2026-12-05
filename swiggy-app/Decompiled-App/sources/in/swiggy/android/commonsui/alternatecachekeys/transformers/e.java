package in.swiggy.android.commonsui.alternatecachekeys.transformers;

import com.facebook.network.connectionclass.ConnectionQuality;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32097a;

    static {
        int[] iArr = new int[ConnectionQuality.values().length];
        try {
            iArr[ConnectionQuality.GOOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConnectionQuality.EXCELLENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f32097a = iArr;
    }
}

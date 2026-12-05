package in.swiggy.android.commonsui.alternatecachekeys.transformers;

import com.facebook.network.connectionclass.ConnectionQuality;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32094a;

    static {
        int[] iArr = new int[ConnectionQuality.values().length];
        try {
            iArr[ConnectionQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f32094a = iArr;
    }
}

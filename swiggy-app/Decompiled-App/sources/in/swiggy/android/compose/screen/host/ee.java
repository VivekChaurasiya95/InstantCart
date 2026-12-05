package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34878a;

    static {
        int[] iArr = new int[Lifecycle.Event.values().length];
        try {
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f34878a = iArr;
    }
}

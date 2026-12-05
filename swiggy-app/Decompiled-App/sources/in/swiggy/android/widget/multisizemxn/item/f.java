package in.swiggy.android.widget.multisizemxn.item;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75929a;

    static {
        int[] iArr = new int[RemoteLottieRepeatMode.values().length];
        try {
            iArr[RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f75929a = iArr;
    }
}

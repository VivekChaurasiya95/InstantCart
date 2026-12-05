package in.swiggy.android.mxn.grid.viewmodels.remotelottie;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59693a;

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
        f59693a = iArr;
    }
}

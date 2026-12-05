package in.swiggy.android.mxn.feature.floatingwidget.viewmodel;

import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58857a;

    static {
        int[] iArr = new int[LottieRepeatMode.values().length];
        try {
            iArr[LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f58857a = iArr;
    }
}

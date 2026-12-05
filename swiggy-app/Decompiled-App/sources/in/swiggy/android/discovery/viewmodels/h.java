package in.swiggy.android.discovery.viewmodels;

import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43252a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AnimationType.values().length];
        try {
            iArr[AnimationType.UNRECOGNIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_ENTRY_PUSH_DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_WIDGET_JERKY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_ENTRY_PUSH_UP.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f43252a = iArr;
        int[] iArr2 = new int[RemoteLottieRepeatMode.values().length];
        try {
            iArr2[RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
    }
}

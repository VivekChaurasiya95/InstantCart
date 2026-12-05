package in.swiggy.android.lottieloader;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.LottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55611a;

    static {
        int[] iArr = new int[LottieRepeatMode.values().length];
        try {
            iArr[LottieRepeatMode.LOTTIE_REPEAT_MODE_LOOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LottieRepeatMode.LOTTIE_REPEAT_MODE_REVERSE_LOOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f55611a = iArr;
    }
}

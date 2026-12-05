package in.swiggy.android.categoryTab;

import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31079a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CreativeType.values().length];
        try {
            iArr[CreativeType.LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f31079a = iArr;
        int[] iArr2 = new int[LottieRepeatMode.values().length];
        try {
            iArr2[LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}

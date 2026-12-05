package in.swiggy.android.mxn.instamart;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f59748a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[MediaCreativeType.values().length];
        try {
            iArr[MediaCreativeType.Image.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MediaCreativeType.Lottie.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f59748a = iArr;
        int[] iArr2 = new int[LottieRepeatMode.values().length];
        try {
            iArr2[LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

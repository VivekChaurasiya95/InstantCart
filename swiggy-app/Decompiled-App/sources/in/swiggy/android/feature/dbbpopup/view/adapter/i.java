package in.swiggy.android.feature.dbbpopup.view.adapter;

import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomBarPopupCardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48398a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f48399c;

    static {
        int[] iArr = new int[BottomBarPopupCardType.values().length];
        try {
            iArr[BottomBarPopupCardType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BottomBarPopupCardType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48398a = iArr;
        int[] iArr2 = new int[BottomToolTipCardType.values().length];
        try {
            iArr2[BottomToolTipCardType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[BottomToolTipCardType.CARD_LARGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BottomToolTipCardType.CARD_SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BottomToolTipCardType.CARD_MEDIUM.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[BannerType.values().length];
        try {
            iArr3[BannerType.BG_LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        f48399c = iArr3;
    }
}

package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77994a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f77996d;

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
        f77994a = iArr;
        int[] iArr2 = new int[OfferType.values().length];
        try {
            iArr2[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
        int[] iArr3 = new int[HeaderTypeV2.values().length];
        try {
            iArr3[HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        f77995c = iArr3;
        int[] iArr4 = new int[RestaurantDisplayType.values().length];
        try {
            iArr4[RestaurantDisplayType.Default.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr4[RestaurantDisplayType.BigCard.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        f77996d = iArr4;
    }
}

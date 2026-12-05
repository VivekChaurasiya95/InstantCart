package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailChicletOfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77921a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f77923d;

    static {
        int[] iArr = new int[RigBaseOneType.values().length];
        try {
            iArr[RigBaseOneType.ONE_LITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigBaseOneType.ONE_BLACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigBaseOneType.ONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f77921a = iArr;
        int[] iArr2 = new int[RigThumbnailChicletOfferType.values().length];
        try {
            iArr2[RigThumbnailChicletOfferType.POCKET_HERO.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RigThumbnailChicletOfferType.NEXT_ORDER_BENEFIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[RigThumbnailChicletOfferType.CRAZY_DEAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RigThumbnailChicletOfferType.EO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[RigThumbnailChicletOfferType.INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[RigBaseSlaIcon.values().length];
        try {
            iArr3[RigBaseSlaIcon.BOLT.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[RigBaseSlaIcon.ONE_BLACK_EXPRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        f77922c = iArr3;
        int[] iArr4 = new int[RatingAssetBracket.values().length];
        try {
            iArr4[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[RatingAssetBracket.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[RatingAssetBracket.GREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[RatingAssetBracket.GREEN_2.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[RatingAssetBracket.ORANGE.ordinal()] = 5;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[RatingAssetBracket.GREY.ordinal()] = 6;
        } catch (NoSuchFieldError unused16) {
        }
        f77923d = iArr4;
    }
}

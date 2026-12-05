package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.RigBaseOfferKind;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77884a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77885c;

    static {
        int[] iArr = new int[RigBaseSlaIcon.values().length];
        try {
            iArr[RigBaseSlaIcon.BOLT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigBaseSlaIcon.ONE_BLACK_EXPRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f77884a = iArr;
        int[] iArr2 = new int[RatingAssetBracket.values().length];
        try {
            iArr2[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RatingAssetBracket.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RatingAssetBracket.GREEN_2.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[RatingAssetBracket.GREY.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RatingAssetBracket.GREEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[RatingAssetBracket.ORANGE.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[RigBaseOfferKind.values().length];
        try {
            iArr3[RigBaseOfferKind.DEAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[RigBaseOfferKind.CASHBACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[RigBaseOfferKind.FREE_DELIVERY.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[RigBaseOfferKind.STANDARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[RigBaseOfferKind.POCKET_HERO.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[RigBaseOfferKind.SOS.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        f77885c = iArr3;
    }
}

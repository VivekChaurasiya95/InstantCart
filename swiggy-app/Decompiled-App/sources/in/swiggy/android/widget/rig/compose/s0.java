package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardDeliveryIconType;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardExplicitSignalAction;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardOfferLocalIcon;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardOfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77906a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f77908d;

    static {
        int[] iArr = new int[RigRestaurantCardExplicitSignalAction.values().length];
        try {
            iArr[RigRestaurantCardExplicitSignalAction.FAVORITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.UNFAVORITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.HIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.UNHIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f77906a = iArr;
        int[] iArr2 = new int[RigRestaurantCardOfferLocalIcon.values().length];
        try {
            iArr2[RigRestaurantCardOfferLocalIcon.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RigRestaurantCardOfferLocalIcon.FLASH_DEAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[RigRestaurantCardOfferLocalIcon.ONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[RigRestaurantCardOfferLocalIcon.ONE_BLACK.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[RigRestaurantCardOfferLocalIcon.POCKET_HERO.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
        int[] iArr3 = new int[RigRestaurantCardOfferType.values().length];
        try {
            iArr3[RigRestaurantCardOfferType.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[RigRestaurantCardOfferType.LOYALTY.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[RigRestaurantCardOfferType.CASHBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[RigRestaurantCardOfferType.POCKET_HERO.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        f77907c = iArr3;
        int[] iArr4 = new int[RigRestaurantCardDeliveryIconType.values().length];
        try {
            iArr4[RigRestaurantCardDeliveryIconType.ONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[RigRestaurantCardDeliveryIconType.ONE_LITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[RigRestaurantCardDeliveryIconType.ONE_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr4[RigRestaurantCardDeliveryIconType.POCKET_HERO.ordinal()] = 4;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr4[RigRestaurantCardDeliveryIconType.DYNAMIC_FREE_DELIVERY.ordinal()] = 5;
        } catch (NoSuchFieldError unused19) {
        }
        f77908d = iArr4;
        int[] iArr5 = new int[RigBaseOneType.values().length];
        try {
            iArr5[RigBaseOneType.ONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr5[RigBaseOneType.ONE_LITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr5[RigBaseOneType.ONE_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused22) {
        }
    }
}

package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardExplicitSignalAction;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77594a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77595c;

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
        f77594a = iArr;
        int[] iArr2 = new int[RigRestaurantCardExplicitSignalResult.values().length];
        try {
            iArr2[RigRestaurantCardExplicitSignalResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RigRestaurantCardExplicitSignalResult.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[RigRestaurantCardExplicitSignalResult.EXPIRED_LOGIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[RestaurantDisplayType.values().length];
        try {
            iArr3[RestaurantDisplayType.Default.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[RestaurantDisplayType.BigCard.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        f77595c = iArr3;
    }
}

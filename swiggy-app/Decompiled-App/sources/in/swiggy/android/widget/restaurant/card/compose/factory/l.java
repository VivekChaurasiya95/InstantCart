package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76888a;

    static {
        int[] iArr = new int[RestaurantDisplayType.values().length];
        try {
            iArr[RestaurantDisplayType.BigCard.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestaurantDisplayType.WithoutPslaAndRating.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f76888a = iArr;
    }
}

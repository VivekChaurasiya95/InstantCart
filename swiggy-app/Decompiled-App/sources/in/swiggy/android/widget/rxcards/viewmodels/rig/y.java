package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.widget.restaurant.commons.RestaurantDetailsDataModel$BadgesPosition;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78114a;

    static {
        int[] iArr = new int[RestaurantDetailsDataModel$BadgesPosition.values().length];
        try {
            iArr[RestaurantDetailsDataModel$BadgesPosition.ABOVE_DISH_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestaurantDetailsDataModel$BadgesPosition.ABOVE_DISHES_IMAGE_TOP_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f78114a = iArr;
    }
}

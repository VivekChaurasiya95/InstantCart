package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77142a;

    static {
        int[] iArr = new int[RestaurantCardExtraActionType.values().length];
        try {
            iArr[RestaurantCardExtraActionType.ShowMoreLikeThis.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestaurantCardExtraActionType.Favorite.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RestaurantCardExtraActionType.Unfavorite.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RestaurantCardExtraActionType.Hide.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RestaurantCardExtraActionType.Unhide.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f77142a = iArr;
    }
}

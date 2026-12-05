package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72909a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RatingAssetBracket.values().length];
        try {
            iArr[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RatingAssetBracket.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RatingAssetBracket.GREEN_2.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RatingAssetBracket.GREY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f72909a = iArr;
        int[] iArr2 = new int[ConfigurableRatingType.values().length];
        try {
            iArr2[ConfigurableRatingType.PARTIAL_FILLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}

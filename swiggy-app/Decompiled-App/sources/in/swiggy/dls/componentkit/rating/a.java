package in.swiggy.dls.componentkit.rating;

import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81563a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ConfigurableRatingType.values().length];
        try {
            iArr[ConfigurableRatingType.FILLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ConfigurableRatingType.FILLED_MATCH_PARENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ConfigurableRatingType.PARTIAL_FILLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f81563a = iArr;
        int[] iArr2 = new int[RatingAssetBracket.values().length];
        try {
            iArr2[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RatingAssetBracket.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}

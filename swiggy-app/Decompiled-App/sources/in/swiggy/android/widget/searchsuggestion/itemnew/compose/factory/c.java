package in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory;

import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78194a;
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
            iArr[RatingAssetBracket.GREY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RatingAssetBracket.ORANGE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RatingAssetBracket.GREEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[RatingAssetBracket.GREEN_2.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f78194a = iArr;
        int[] iArr2 = new int[ConfigurableRatingType.values().length];
        try {
            iArr2[ConfigurableRatingType.FILLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ConfigurableRatingType.FILLED_MATCH_PARENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[ConfigurableRatingType.PARTIAL_FILLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}

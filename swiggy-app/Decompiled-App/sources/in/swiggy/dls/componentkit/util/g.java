package in.swiggy.dls.componentkit.util;

import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82243a;

    static {
        int[] iArr = new int[RatingAssetBracket.values().length];
        try {
            iArr[RatingAssetBracket.GREY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RatingAssetBracket.ORANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RatingAssetBracket.GREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RatingAssetBracket.GREEN_2.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[RatingAssetBracket.NEW.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f82243a = iArr;
    }
}

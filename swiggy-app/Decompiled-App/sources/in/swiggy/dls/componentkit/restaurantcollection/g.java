package in.swiggy.dls.componentkit.restaurantcollection;

import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81825a;

    static {
        int[] iArr = new int[RatingAssetBracket.values().length];
        try {
            iArr[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f81825a = iArr;
    }
}

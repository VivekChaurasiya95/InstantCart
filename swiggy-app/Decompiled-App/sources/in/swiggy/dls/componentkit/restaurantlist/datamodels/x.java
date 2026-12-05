package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81920a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RestoNetworkState.values().length];
        try {
            iArr[RestoNetworkState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RestoNetworkState.LOADED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f81920a = iArr;
        int[] iArr2 = new int[RatingAssetBracket.values().length];
        try {
            iArr2[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}

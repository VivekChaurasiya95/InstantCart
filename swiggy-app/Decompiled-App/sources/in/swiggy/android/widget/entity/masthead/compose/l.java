package in.swiggy.android.widget.entity.masthead.compose;

import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71355a;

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
            iArr[RatingAssetBracket.GREEN_2.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f71355a = iArr;
    }
}

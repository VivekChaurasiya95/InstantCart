package in.swiggy.android.apputils.configurablerating;

import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30310a;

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
        f30310a = iArr;
    }
}

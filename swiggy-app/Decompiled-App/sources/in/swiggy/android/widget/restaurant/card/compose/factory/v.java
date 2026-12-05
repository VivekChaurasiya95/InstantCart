package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.widget.restaurant.card.compose.RestaurantCardExtraActionType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76924a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[HeaderTypeV2.values().length];
        try {
            iArr[HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f76924a = iArr;
        int[] iArr2 = new int[RestaurantCardExtraActionType.values().length];
        try {
            iArr2[RestaurantCardExtraActionType.Favorite.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[RestaurantCardExtraActionType.Unfavorite.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RestaurantCardExtraActionType.Hide.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RestaurantCardExtraActionType.Unhide.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[RestaurantCardExtraActionType.ShowMoreLikeThis.ordinal()] = 5;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}

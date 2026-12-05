package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77510a;

    static {
        int[] iArr = new int[DishGroupViewType.values().length];
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING_V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        f77510a = iArr;
    }
}

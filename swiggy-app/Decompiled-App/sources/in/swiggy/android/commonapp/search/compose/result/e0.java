package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31494a;

    static {
        int[] iArr = new int[DishGroupViewType.values().length];
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f31494a = iArr;
    }
}

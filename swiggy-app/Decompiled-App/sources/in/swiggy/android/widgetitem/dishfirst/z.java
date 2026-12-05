package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemDataModel$BadgePosition;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79518a;

    static {
        int[] iArr = new int[RecommendedMenuItemDataModel$BadgePosition.values().length];
        try {
            iArr[RecommendedMenuItemDataModel$BadgePosition.ABOVE_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RecommendedMenuItemDataModel$BadgePosition.IMAGE_TOP_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RecommendedMenuItemDataModel$BadgePosition.BELOW_DISH_TITLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RecommendedMenuItemDataModel$BadgePosition.ABOVE_DESCRIPTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f79518a = iArr;
    }
}

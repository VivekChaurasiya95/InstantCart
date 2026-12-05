package in.swiggy.android.widget.item.meals;

import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74529a;

    static {
        int[] iArr = new int[MealCollectionType.values().length];
        try {
            iArr[MealCollectionType.MASTHEAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MealCollectionType.INLINE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MealCollectionType.SORTD_INLINE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MealCollectionType.IMMERSIVE_INLINE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[MealCollectionType.VERTICAL_LISTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[MealCollectionType.INVALID.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f74529a = iArr;
    }
}

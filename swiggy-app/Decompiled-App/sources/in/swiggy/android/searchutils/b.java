package in.swiggy.android.searchutils;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishOrderedCount;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64235a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f64236c;

    static {
        int[] iArr = new int[DishOrderedCount.values().length];
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_3.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_4.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_5.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_6.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_7.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_8.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_9.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_FREQUENT.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[DishOrderedCount.ORDERED_COUNT_INVALID.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        f64235a = iArr;
        int[] iArr2 = new int[SearchEntryPoint.values().length];
        try {
            iArr2[SearchEntryPoint.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[SearchEntryPoint.EVENTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[SearchEntryPoint.INSTAMART.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr2[SearchEntryPoint.IRCTC_FOOD_SCREEN.ordinal()] = 4;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr2[SearchEntryPoint.GIFTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused16) {
        }
        b = iArr2;
        int[] iArr3 = new int[SuggestionsType.values().length];
        try {
            iArr3[SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME.ordinal()] = 1;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[SuggestionsType.SUGGESTION_TYPE_OTHERS.ordinal()] = 2;
        } catch (NoSuchFieldError unused18) {
        }
        f64236c = iArr3;
    }
}

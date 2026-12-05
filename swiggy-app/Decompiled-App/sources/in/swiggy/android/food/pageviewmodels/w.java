package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50960a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f50961c;

    static {
        int[] iArr = new int[FoodPmmOrchestrator$PmmType.values().length];
        try {
            iArr[FoodPmmOrchestrator$PmmType.BL_FTUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FoodPmmOrchestrator$PmmType.BL_STORY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FoodPmmOrchestrator$PmmType.PATHWAYS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FoodPmmOrchestrator$PmmType.AI_SEARCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f50960a = iArr;
        int[] iArr2 = new int[UIType.values().length];
        try {
            iArr2[UIType.SWIGGY_AI.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[FacetSelectionType.values().length];
        try {
            iArr3[FacetSelectionType.SINGLE_SELECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[FacetSelectionType.MULTI_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[FacetSelectionType.RANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        f50961c = iArr3;
    }
}

package in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions;

import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58701a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f58702c;

    static {
        int[] iArr = new int[SubCategoryIcon.values().length];
        try {
            iArr[SubCategoryIcon.Arrow.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f58701a = iArr;
        int[] iArr2 = new int[SuggestionsType.values().length];
        try {
            iArr2[SuggestionsType.SUGGESTION_TYPE_RESTAURANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[SuggestionsType.SUGGESTION_TYPE_DINEOUT_RESTAURANT.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[SuggestionsType.SUGGESTION_TYPE_DINEOUT_OUTLETS.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[SuggestionsType.SUGGESTION_TYPE_EVENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[SearchEntryPoint.values().length];
        try {
            iArr3[SearchEntryPoint.INSTAMART.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[SearchEntryPoint.EVENTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[SearchEntryPoint.DINEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        f58702c = iArr3;
    }
}

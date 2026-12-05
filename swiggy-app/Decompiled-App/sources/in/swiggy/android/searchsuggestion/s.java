package in.swiggy.android.searchsuggestion;

import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64213a;

    static {
        int[] iArr = new int[SuggestionsType.values().length];
        try {
            iArr[SuggestionsType.SUGGESTION_TYPE_OTHERS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f64213a = iArr;
    }
}

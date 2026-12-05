package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.compose.search.suggestion.SearchSuggestionRequestOrigin;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31759a;

    static {
        int[] iArr = new int[SearchSuggestionRequestOrigin.values().length];
        try {
            iArr[SearchSuggestionRequestOrigin.Query.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchSuggestionRequestOrigin.Retry.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchSuggestionRequestOrigin.LocationChange.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31759a = iArr;
    }
}

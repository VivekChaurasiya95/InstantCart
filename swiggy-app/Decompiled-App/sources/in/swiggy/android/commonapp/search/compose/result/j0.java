package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31574a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[SearchSubmitSource.values().length];
        try {
            iArr[SearchSubmitSource.Suggestion.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchSubmitSource.Ime.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchSubmitSource.Recent.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SearchSubmitSource.Trending.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SearchSubmitSource.Frequent.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SearchSubmitSource.Voice.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SearchSubmitSource.Route.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f31574a = iArr;
        int[] iArr2 = new int[MultiLevelFacetType.values().length];
        try {
            iArr2[MultiLevelFacetType.FACET_TYPE_FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[MultiLevelFacetType.FACET_TYPE_QUICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}

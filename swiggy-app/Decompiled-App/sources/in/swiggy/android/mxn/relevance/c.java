package in.swiggy.android.mxn.relevance;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60038a;

    static {
        int[] iArr = new int[RelevanceType.values().length];
        try {
            iArr[RelevanceType.HYBRID_RESTAURANTS_WIDGET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f60038a = iArr;
    }
}

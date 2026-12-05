package in.swiggy.android.discovery.viewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43249a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f43249a = iArr;
        int[] iArr2 = new int[FacetSelectionType.values().length];
        try {
            iArr2[FacetSelectionType.RANGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}

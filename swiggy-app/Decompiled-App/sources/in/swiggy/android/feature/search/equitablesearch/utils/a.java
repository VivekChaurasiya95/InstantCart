package in.swiggy.android.feature.search.equitablesearch.utils;

import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50246a;

    static {
        int[] iArr = new int[BusinessLineType.values().length];
        try {
            iArr[BusinessLineType.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLineType.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLineType.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f50246a = iArr;
    }
}

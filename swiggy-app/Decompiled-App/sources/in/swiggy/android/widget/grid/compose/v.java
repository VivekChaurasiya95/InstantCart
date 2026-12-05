package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71763a;

    static {
        int[] iArr = new int[LabelAlignment.values().length];
        try {
            iArr[LabelAlignment.CenterAlignment.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LabelAlignment.RightAlignment.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f71763a = iArr;
    }
}

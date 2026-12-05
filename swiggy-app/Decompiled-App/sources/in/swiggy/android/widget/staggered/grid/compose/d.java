package in.swiggy.android.widget.staggered.grid.compose;

import in.swiggy.android.widget.staggered.grid.compose.kit.StaggeredScaleType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78681a;

    static {
        int[] iArr = new int[StaggeredScaleType.values().length];
        try {
            iArr[StaggeredScaleType.CROP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StaggeredScaleType.FIXED_WIDTH_FROM_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StaggeredScaleType.FIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f78681a = iArr;
    }
}

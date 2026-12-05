package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.DisplayType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58550a;

    static {
        int[] iArr = new int[DisplayType.values().length];
        try {
            iArr[DisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DisplayType.DISPLAY_TYPE_MX2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DisplayType.DISPLAY_TYPE_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DisplayType.UNRECOGNIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f58550a = iArr;
    }
}

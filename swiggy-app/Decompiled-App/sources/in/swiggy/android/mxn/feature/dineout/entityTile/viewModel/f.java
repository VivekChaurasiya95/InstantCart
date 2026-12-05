package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShapeEnum;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58525a;

    static {
        int[] iArr = new int[ShapeEnum.values().length];
        try {
            iArr[ShapeEnum.SHAPE_CIRCLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShapeEnum.SHAPE_HEXAGON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f58525a = iArr;
    }
}

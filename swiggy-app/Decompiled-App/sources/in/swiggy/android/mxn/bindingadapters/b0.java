package in.swiggy.android.mxn.bindingadapters;

import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetPosition;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58298a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ScaleTypeEntity.values().length];
        try {
            iArr[ScaleTypeEntity.SCALE_TYPE_FILL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScaleTypeEntity.SCALE_TYPE_FIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScaleTypeEntity.SCALE_TYPE_CENTER_CROP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ScaleTypeEntity.SCALE_TYPE_CENTER_INSIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f58298a = iArr;
        int[] iArr2 = new int[AssetPosition.values().length];
        try {
            iArr2[AssetPosition.POSITION_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AssetPosition.POSITION_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}

package in.swiggy.android.widget.image.compose;

import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f73535a;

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
            iArr[ScaleTypeEntity.SCALE_TYPE_CENTER_INSIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f73535a = iArr;
    }
}

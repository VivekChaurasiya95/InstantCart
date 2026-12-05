package in.swiggy.android.widget.primaryfilters.internal;

import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76457a;

    static {
        int[] iArr = new int[VegModeSelectType.values().length];
        try {
            iArr[VegModeSelectType.VEG_MODE_TYPE_PURE_VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f76457a = iArr;
    }
}

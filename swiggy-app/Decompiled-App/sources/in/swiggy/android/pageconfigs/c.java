package in.swiggy.android.pageconfigs;

import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61586a;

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
        f61586a = iArr;
    }
}

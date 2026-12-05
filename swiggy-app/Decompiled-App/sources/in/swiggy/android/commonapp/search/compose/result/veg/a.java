package in.swiggy.android.commonapp.search.compose.result.veg;

import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31701a;

    static {
        int[] iArr = new int[VegModeToggleState.values().length];
        try {
            iArr[VegModeToggleState.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VegModeToggleState.VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VegModeToggleState.PURE_VEG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31701a = iArr;
    }
}

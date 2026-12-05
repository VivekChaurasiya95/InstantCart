package in.swiggy.android.dlsutils;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45336a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.DINEOUT_LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.DINEOUT_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f45336a = iArr;
    }
}

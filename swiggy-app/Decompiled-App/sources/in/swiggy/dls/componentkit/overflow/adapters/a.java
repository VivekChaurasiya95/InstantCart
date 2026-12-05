package in.swiggy.dls.componentkit.overflow.adapters;

import in.swiggy.android.dls.theme.ThemeColorMode;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81442a;

    static {
        int[] iArr = new int[ThemeColorMode.values().length];
        try {
            iArr[ThemeColorMode.Light.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeColorMode.Dark.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f81442a = iArr;
    }
}

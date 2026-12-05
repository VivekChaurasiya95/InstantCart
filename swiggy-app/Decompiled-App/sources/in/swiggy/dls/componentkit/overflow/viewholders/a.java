package in.swiggy.dls.componentkit.overflow.viewholders;

import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81467a;
    public static final /* synthetic */ int[] b;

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
        f81467a = iArr;
        int[] iArr2 = new int[OverflowSize.values().length];
        try {
            iArr2[OverflowSize.LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[OverflowSize.SMALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

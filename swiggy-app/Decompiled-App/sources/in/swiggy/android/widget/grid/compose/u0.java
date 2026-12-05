package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.widget.compose.kit.ComposeItemTheme;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71762a;

    static {
        int[] iArr = new int[ComposeItemTheme.values().length];
        try {
            iArr[ComposeItemTheme.Dark.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ComposeItemTheme.Light.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ComposeItemTheme.InstamartLight.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ComposeItemTheme.InstamartDark.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f71762a = iArr;
    }
}

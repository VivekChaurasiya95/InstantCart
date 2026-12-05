package in.swiggy.android.discovery.splitpage;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42532a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.DINEOUT_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42532a = iArr;
    }
}

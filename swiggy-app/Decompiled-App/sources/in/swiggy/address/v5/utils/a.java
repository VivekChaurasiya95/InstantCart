package in.swiggy.address.v5.utils;

import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29209a;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.POP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.TOING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f29209a = iArr;
    }
}

package in.swiggy.android.commonsui.utils;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32694a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.Toing.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f32694a = iArr;
    }
}

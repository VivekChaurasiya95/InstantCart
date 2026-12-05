package in.swiggy.android.constants;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39052a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppType.Swiggy.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39052a = iArr;
    }
}

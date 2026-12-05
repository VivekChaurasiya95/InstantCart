package in.swiggy.android.utils.appupdates;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67990a;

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
        f67990a = iArr;
    }
}

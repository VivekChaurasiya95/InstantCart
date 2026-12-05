package in.swiggy.android.feature.search.util;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50506a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Toing.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f50506a = iArr;
    }
}

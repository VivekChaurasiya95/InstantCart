package in.swiggy.android.dependencyconfig;

import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41466a;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.DineoutShell.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f41466a = iArr;
    }
}

package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f57850a;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLine.Dineout.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f57850a = iArr;
    }
}

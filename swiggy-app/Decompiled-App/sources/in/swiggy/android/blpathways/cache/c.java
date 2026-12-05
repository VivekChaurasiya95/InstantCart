package in.swiggy.android.blpathways.cache;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30536a;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f30536a = iArr;
    }
}

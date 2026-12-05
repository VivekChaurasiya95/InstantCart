package in.swiggy.android.feature.bottombar.l1bottombar;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47790a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AppType.values().length];
        try {
            iArr[AppType.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f47790a = iArr;
        int[] iArr2 = new int[BusinessLine.values().length];
        try {
            iArr2[BusinessLine.Dineout.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}

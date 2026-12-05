package in.swiggy.android.searchsuggestion;

import in.swiggy.android.searchsuggestion.utils.NudgeCategory;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f64162a;

    static {
        int[] iArr = new int[NudgeCategory.values().length];
        try {
            iArr[NudgeCategory.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f64162a = iArr;
    }
}

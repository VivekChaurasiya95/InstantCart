package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoDisplayType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45773a;

    static {
        int[] iArr = new int[DealDateInfoDisplayType.values().length];
        try {
            iArr[DealDateInfoDisplayType.DISPLAY_TYPE_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DealDateInfoDisplayType.DISPLAY_TYPE_MONTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f45773a = iArr;
    }
}

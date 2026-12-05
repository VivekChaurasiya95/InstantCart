package in.swiggy.android.dovoucher.usecase;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.ButtonTypeData;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47482a;

    static {
        int[] iArr = new int[ButtonTypeData.values().length];
        try {
            iArr[ButtonTypeData.BUTTON_TYPE_ADD_SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ButtonTypeData.BUTTON_TYPE_ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f47482a = iArr;
    }
}

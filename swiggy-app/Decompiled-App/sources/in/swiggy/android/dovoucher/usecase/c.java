package in.swiggy.android.dovoucher.usecase;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VegClassifier;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47479a;

    static {
        int[] iArr = new int[VegClassifier.values().length];
        try {
            iArr[VegClassifier.VEG_CLASSIFIER_PURE_VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VegClassifier.VEG_CLASSIFIER_PURE_NONVEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f47479a = iArr;
    }
}

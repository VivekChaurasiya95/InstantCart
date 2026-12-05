package in.swiggy.android.docamerapaybill.viewmodels;

import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45444a;

    static {
        int[] iArr = new int[GenerateBillWidgetState.values().length];
        try {
            iArr[GenerateBillWidgetState.Received.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GenerateBillWidgetState.Pending.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GenerateBillWidgetState.TakingLonger.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GenerateBillWidgetState.Retry.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[GenerateBillWidgetState.Default.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[GenerateBillWidgetState.Invalid.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[GenerateBillWidgetState.Generate.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f45444a = iArr;
    }
}

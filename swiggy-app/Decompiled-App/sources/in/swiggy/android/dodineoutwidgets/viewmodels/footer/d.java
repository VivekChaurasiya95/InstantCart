package in.swiggy.android.dodineoutwidgets.viewmodels.footer;

import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46776a;

    static {
        int[] iArr = new int[CtaListState.values().length];
        try {
            iArr[CtaListState.CTA_LIST_STATE_DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CtaListState.CTA_LIST_STATE_ENABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f46776a = iArr;
    }
}

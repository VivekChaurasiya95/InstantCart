package in.swiggy.dls.do_component_kit.dineout.edp.ui;

import in.swiggy.dls.do_component_kit.dineout.datamodel.CtaState;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82750a;

    static {
        int[] iArr = new int[CtaState.values().length];
        try {
            iArr[CtaState.CTA_ENABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CtaState.CTA_DISABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CtaState.CTA_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f82750a = iArr;
    }
}

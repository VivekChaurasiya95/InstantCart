package in.swiggy.dls.componentkit.deals;

import in.swiggy.dls.componentkit.deals.datamodels.CtaType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f80839a;

    static {
        int[] iArr = new int[CtaType.values().length];
        try {
            iArr[CtaType.Primary.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CtaType.Secondary.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CtaType.Disabled.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f80839a = iArr;
    }
}

package in.swiggy.dls.do_component_kit.offerwidget.v2;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83110a;

    static {
        int[] iArr = new int[OfferTabV2$TabState.values().length];
        try {
            iArr[OfferTabV2$TabState.SELECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OfferTabV2$TabState.UNSELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OfferTabV2$TabState.DISABLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f83110a = iArr;
    }
}

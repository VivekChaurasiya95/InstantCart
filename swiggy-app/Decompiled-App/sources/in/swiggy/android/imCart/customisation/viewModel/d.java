package in.swiggy.android.imCart.customisation.viewModel;

import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52190a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.CLICK_DEC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EventType.CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f52190a = iArr;
    }
}

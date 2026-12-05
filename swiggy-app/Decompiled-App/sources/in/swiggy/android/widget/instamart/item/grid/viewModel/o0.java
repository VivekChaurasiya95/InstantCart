package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74252a;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74252a = iArr;
    }
}

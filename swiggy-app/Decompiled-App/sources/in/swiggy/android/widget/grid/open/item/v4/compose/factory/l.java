package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f72551a;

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
        f72551a = iArr;
    }
}

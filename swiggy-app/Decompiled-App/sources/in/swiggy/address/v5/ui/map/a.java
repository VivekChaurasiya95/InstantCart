package in.swiggy.address.v5.ui.map;

import in.swiggy.address.v5.ui.SnapMode;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29140a;

    static {
        int[] iArr = new int[SnapMode.values().length];
        try {
            iArr[SnapMode.ENTER_POI.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SnapMode.SELECT_FROM_MAP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SnapMode.TOWER_CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29140a = iArr;
    }
}

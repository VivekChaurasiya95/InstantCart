package in.swiggy.android.menu.header;

import in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55968a;

    static {
        int[] iArr = new int[TextDecoration.values().length];
        try {
            iArr[TextDecoration.STRIKE_THROUGH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextDecoration.UNDERLINE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextDecoration.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f55968a = iArr;
    }
}

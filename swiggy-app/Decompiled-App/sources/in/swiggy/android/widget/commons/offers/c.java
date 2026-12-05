package in.swiggy.android.widget.commons.offers;

import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69617a;

    static {
        int[] iArr = new int[HeaderTypeV2.values().length];
        try {
            iArr[HeaderTypeV2.HEADER_TYPE_V2_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HeaderTypeV2.HEADER_TYPE_V2_TOP_UP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f69617a = iArr;
    }
}

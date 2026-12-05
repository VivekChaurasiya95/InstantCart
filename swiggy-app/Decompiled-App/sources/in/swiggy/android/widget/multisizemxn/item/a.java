package in.swiggy.android.widget.multisizemxn.item;

import in.swiggy.android.commonsui.utils.AssetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75894a;

    static {
        int[] iArr = new int[AssetType.values().length];
        try {
            iArr[AssetType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AssetType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f75894a = iArr;
    }
}

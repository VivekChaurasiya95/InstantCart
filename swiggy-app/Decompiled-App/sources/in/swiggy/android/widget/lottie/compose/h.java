package in.swiggy.android.widget.lottie.compose;

import com.airbnb.lottie.model.layer.Layer$LayerType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74782a;

    static {
        int[] iArr = new int[Layer$LayerType.values().length];
        try {
            iArr[Layer$LayerType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Layer$LayerType.PRE_COMP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74782a = iArr;
    }
}

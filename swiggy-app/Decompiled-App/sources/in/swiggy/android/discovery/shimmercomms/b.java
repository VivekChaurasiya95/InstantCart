package in.swiggy.android.discovery.shimmercomms;

import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42447a;

    static {
        int[] iArr = new int[CreativeType.values().length];
        try {
            iArr[CreativeType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CreativeType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42447a = iArr;
    }
}

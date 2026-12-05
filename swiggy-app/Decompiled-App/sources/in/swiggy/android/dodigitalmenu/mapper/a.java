package in.swiggy.android.dodigitalmenu.mapper;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.OverlayType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45942a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CreativeType.values().length];
        try {
            iArr[CreativeType.LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f45942a = iArr;
        int[] iArr2 = new int[OverlayType.values().length];
        try {
            iArr2[OverlayType.OVERLAY_TYPE_BADGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[OverlayType.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
    }
}

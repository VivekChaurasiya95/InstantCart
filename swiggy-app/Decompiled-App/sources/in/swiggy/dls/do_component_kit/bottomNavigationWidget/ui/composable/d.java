package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.AssetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82440a;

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
        f82440a = iArr;
    }
}

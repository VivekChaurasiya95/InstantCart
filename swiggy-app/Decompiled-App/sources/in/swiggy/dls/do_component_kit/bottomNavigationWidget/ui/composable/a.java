package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable;

import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.GradientType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82431a;

    static {
        int[] iArr = new int[GradientType.values().length];
        try {
            iArr[GradientType.GRADIENT_TYPE_OVERALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GradientType.GRADIENT_TYPE_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GradientType.GRADIENT_TYPE_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GradientType.GRADIENT_TYPE_INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f82431a = iArr;
    }
}

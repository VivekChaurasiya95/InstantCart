package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderFasterOutletVariant;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75405a;

    static {
        int[] iArr = new int[MenuHeaderFasterOutletVariant.values().length];
        try {
            iArr[MenuHeaderFasterOutletVariant.Static.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuHeaderFasterOutletVariant.Haptic.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuHeaderFasterOutletVariant.AutomaticTransition.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f75405a = iArr;
    }
}

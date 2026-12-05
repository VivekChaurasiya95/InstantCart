package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.compose.kit.ItemFocusScrollBehavior;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35066a;

    static {
        int[] iArr = new int[ItemFocusScrollBehavior.values().length];
        try {
            iArr[ItemFocusScrollBehavior.Immediate.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemFocusScrollBehavior.Animated.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f35066a = iArr;
    }
}

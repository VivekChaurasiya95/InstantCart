package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import in.swiggy.android.widget.compose.kit.ItemFocusScrollBehavior;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f75677a;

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
        f75677a = iArr;
    }
}

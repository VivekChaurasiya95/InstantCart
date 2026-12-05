package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.MenuGroupOrderToastStyle;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f40245a;

    static {
        int[] iArr = new int[MenuGroupOrderToastStyle.values().length];
        try {
            iArr[MenuGroupOrderToastStyle.Plain.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuGroupOrderToastStyle.CartLocked.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuGroupOrderToastStyle.ItemsReverted.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f40245a = iArr;
    }
}

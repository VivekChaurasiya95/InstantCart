package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.MenuSearchInputSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39567a;

    static {
        int[] iArr = new int[MenuSearchInputSource.values().length];
        try {
            iArr[MenuSearchInputSource.Typed.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuSearchInputSource.Voice.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39567a = iArr;
    }
}

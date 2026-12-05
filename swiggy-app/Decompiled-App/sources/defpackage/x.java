package defpackage;

import in.swiggy.android.dls.button.ButtonType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f91173a;

    static {
        int[] iArr = new int[ButtonType.values().length];
        try {
            iArr[ButtonType.Primary.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ButtonType.Secondary.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ButtonType.Tertiary.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ButtonType.Positive.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f91173a = iArr;
    }
}

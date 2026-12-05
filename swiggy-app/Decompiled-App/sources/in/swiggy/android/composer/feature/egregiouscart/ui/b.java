package in.swiggy.android.composer.feature.egregiouscart.ui;

import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37898a;

    static {
        int[] iArr = new int[ButtonType.values().length];
        try {
            iArr[ButtonType.BUTTON_TYPE_PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ButtonType.BUTTON_TYPE_SECONDARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ButtonType.BUTTON_TYPE_TERTIARY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ButtonType.BUTTON_TYPE_POSITIVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ButtonType.BUTTON_TYPE_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f37898a = iArr;
    }
}

package in.swiggy.android.header_widget.ui;

import in.swiggy.android.header_widget.data.PmmAnimationSequence;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51923a;

    static {
        int[] iArr = new int[PmmAnimationSequence.values().length];
        try {
            iArr[PmmAnimationSequence.LOGO_ELONGATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PmmAnimationSequence.ELONGATED_STANDALONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PmmAnimationSequence.LOGO_ELONGATED_LOGO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PmmAnimationSequence.LOGO_STANDALONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PmmAnimationSequence.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f51923a = iArr;
    }
}

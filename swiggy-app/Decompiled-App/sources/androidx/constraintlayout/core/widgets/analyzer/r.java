package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9142a;

    static {
        int[] iArr = new int[ConstraintAnchor$Type.values().length];
        f9142a = iArr;
        try {
            iArr[ConstraintAnchor$Type.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9142a[ConstraintAnchor$Type.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9142a[ConstraintAnchor$Type.TOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f9142a[ConstraintAnchor$Type.BASELINE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f9142a[ConstraintAnchor$Type.BOTTOM.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}

package in.swiggy.android.base.activities;

import in.swiggy.android.commonsui.ui.utils.Transition;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30496a;

    static {
        int[] iArr = new int[Transition.values().length];
        f30496a = iArr;
        try {
            iArr[Transition.RIGHT_IN_RIGHT_OUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f30496a[Transition.BOTTOM_IN_BOTTOM_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f30496a[Transition.BOTTOM_IN_OVERSHOOT_BOTTOM_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f30496a[Transition.NO_ANIMATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f30496a[Transition.NO_ANIMATION_BOTTOM_OUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f30496a[Transition.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}

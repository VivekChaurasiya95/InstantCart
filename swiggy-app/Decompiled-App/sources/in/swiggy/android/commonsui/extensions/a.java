package in.swiggy.android.commonsui.extensions;

import in.swiggy.android.commonsui.ui.utils.Transition;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32259a;

    static {
        int[] iArr = new int[Transition.values().length];
        try {
            iArr[Transition.RIGHT_IN_RIGHT_OUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Transition.BOTTOM_IN_BOTTOM_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Transition.BOTTOM_IN_OVERSHOOT_BOTTOM_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Transition.NO_ANIMATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Transition.NO_ANIMATION_BOTTOM_OUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Transition.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f32259a = iArr;
    }
}

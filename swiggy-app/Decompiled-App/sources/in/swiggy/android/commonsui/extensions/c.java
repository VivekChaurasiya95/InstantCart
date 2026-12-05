package in.swiggy.android.commonsui.extensions;

import in.swiggy.android.commonsui.ui.fragment.FragmentTransitionType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32261a;

    static {
        int[] iArr = new int[FragmentTransitionType.values().length];
        try {
            iArr[FragmentTransitionType.RIGHT_IN_RIGHT_OUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FragmentTransitionType.SLIDE_UP_SLIDE_DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FragmentTransitionType.FADE_IN_SLIDE_DOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FragmentTransitionType.FADE_IN_FADE_OUT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FragmentTransitionType.DEFAULT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FragmentTransitionType.NO_TRANSITION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f32261a = iArr;
    }
}

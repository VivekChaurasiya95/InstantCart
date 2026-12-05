package in.swiggy.android.feature.header;

import in.swiggy.android.tejas.feature.header.model.AnimationSequence;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48905a;

    static {
        int[] iArr = new int[AnimationSequence.values().length];
        try {
            iArr[AnimationSequence.INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AnimationSequence.LOGO_ELONGATED_LOGO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AnimationSequence.STORY_LOGO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AnimationSequence.STORY_LOGO_ELONGATED_LOGO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AnimationSequence.LOGO_ELONGATED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AnimationSequence.STORY_LOGO_ELONGATED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f48905a = iArr;
    }
}

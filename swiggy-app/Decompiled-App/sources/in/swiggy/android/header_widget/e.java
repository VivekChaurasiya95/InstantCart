package in.swiggy.android.header_widget;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.header_widget.data.PmmVisualState;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51814a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f51815c;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f51814a = iArr;
        int[] iArr2 = new int[PmmVisualState.values().length];
        try {
            iArr2[PmmVisualState.LOGO.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[PmmVisualState.ELONGATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
        int[] iArr3 = new int[AnimationSequence.values().length];
        try {
            iArr3[AnimationSequence.LOGO_ELONGATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr3[AnimationSequence.STORY_LOGO_ELONGATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[AnimationSequence.LOGO_ELONGATED_LOGO.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[AnimationSequence.STORY_LOGO_ELONGATED_LOGO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[AnimationSequence.STORY_LOGO.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[AnimationSequence.INVALID.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        f51815c = iArr3;
    }
}

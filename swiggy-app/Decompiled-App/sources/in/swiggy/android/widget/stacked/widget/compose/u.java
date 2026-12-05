package in.swiggy.android.widget.stacked.widget.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabCtaStyle;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabsLayout;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f78555a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f78556c;

    static {
        int[] iArr = new int[StackedTabsLayout.values().length];
        try {
            iArr[StackedTabsLayout.ImageAdjacentSquare.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StackedTabsLayout.SegmentPill.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f78555a = iArr;
        int[] iArr2 = new int[StackedTabCtaStyle.values().length];
        try {
            iArr2[StackedTabCtaStyle.Instamart.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[StackedTabCtaStyle.Food.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[TextColor.values().length];
        try {
            iArr3[TextColor.COLOR_PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_PRIMARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_SECONDARY.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_TERTIARY.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGH_EMPHASIS.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_MED_EMPHASIS.ordinal()] = 7;
        } catch (NoSuchFieldError unused11) {
        }
        f78556c = iArr3;
    }
}

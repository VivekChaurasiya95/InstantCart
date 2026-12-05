package in.swiggy.android.widget.primary.filters.compose.factory;

import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76318a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f76320d;

    static {
        int[] iArr = new int[VegModeSelectType.values().length];
        try {
            iArr[VegModeSelectType.VEG_MODE_TYPE_PURE_VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f76318a = iArr;
        int[] iArr2 = new int[FacetBehaviour.values().length];
        try {
            iArr2[FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[ViewType.values().length];
        try {
            iArr3[ViewType.VIEW_TYPE_TABBED_UI.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[ViewType.VIEW_TYPE_SQUARE_WITH_TICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ViewType.VIEW_TYPE_CIRCLE_WITH_TICK.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ViewType.VIEW_TYPE_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        f76319c = iArr3;
        int[] iArr4 = new int[FacetAnimationType.values().length];
        try {
            iArr4[FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        f76320d = iArr4;
    }
}

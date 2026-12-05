package in.swiggy.android.widget.primaryfilters.internal;

import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76441a;

    static {
        int[] iArr = new int[ViewType.values().length];
        try {
            iArr[ViewType.VIEW_TYPE_SQUARE_WITH_TICK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ViewType.VIEW_TYPE_TABBED_UI.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ViewType.VIEW_TYPE_CIRCLE_WITH_TICK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ViewType.VIEW_TYPE_INVALID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f76441a = iArr;
    }
}

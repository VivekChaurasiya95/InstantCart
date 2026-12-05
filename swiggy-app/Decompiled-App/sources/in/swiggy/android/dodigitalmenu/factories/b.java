package in.swiggy.android.dodigitalmenu.factories;

import in.swiggy.android.tejas.feature.scenefloatingwidget.model.FABWidgetModeV2;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45898a;

    static {
        int[] iArr = new int[FABWidgetModeV2.values().length];
        try {
            iArr[FABWidgetModeV2.FAB_WIDGET_MODE_MULTIPLE_RADIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FABWidgetModeV2.FAB_WIDGET_MODE_MULTIPLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FABWidgetModeV2.FAB_WIDGET_MODE_SINGLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FABWidgetModeV2.FAB_WIDGET_MODE_INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f45898a = iArr;
    }
}

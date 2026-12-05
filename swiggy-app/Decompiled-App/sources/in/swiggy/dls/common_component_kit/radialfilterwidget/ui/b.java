package in.swiggy.dls.common_component_kit.radialfilterwidget.ui;

import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79754a;

    static {
        int[] iArr = new int[ToggleCrossView.IconState.values().length];
        try {
            iArr[ToggleCrossView.IconState.TOGGLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ToggleCrossView.IconState.CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ToggleCrossView.IconState.CHECKMARK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f79754a = iArr;
    }
}

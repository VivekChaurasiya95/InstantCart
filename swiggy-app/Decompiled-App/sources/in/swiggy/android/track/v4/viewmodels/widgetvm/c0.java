package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.track.v4.data.statuswidget.model.PILLTYPE;
import in.swiggy.android.track.v4.data.statuswidget.model.StatusBodyLayout;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67668a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[StatusBodyLayout.values().length];
        try {
            iArr[StatusBodyLayout.BODY_LAYOUT_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StatusBodyLayout.BODY_LAYOUT_SWIPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StatusBodyLayout.BODY_LAYOUT_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f67668a = iArr;
        int[] iArr2 = new int[PILLTYPE.values().length];
        try {
            iArr2[PILLTYPE.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[PILLTYPE.EXPRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}

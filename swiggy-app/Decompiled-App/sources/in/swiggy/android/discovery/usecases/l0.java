package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42875a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f42876c;

    static {
        int[] iArr = new int[LayoutType.values().length];
        try {
            iArr[LayoutType.EVENTS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LayoutType.DINEOUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42875a = iArr;
        int[] iArr2 = new int[RemoteLottieRepeatMode.values().length];
        try {
            iArr2[RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
        int[] iArr3 = new int[BusinessLine.values().length];
        try {
            iArr3[BusinessLine.Dineout.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        f42876c = iArr3;
    }
}

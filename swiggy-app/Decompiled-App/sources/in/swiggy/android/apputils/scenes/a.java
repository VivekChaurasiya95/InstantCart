package in.swiggy.android.apputils.scenes;

import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30389a;

    static {
        int[] iArr = new int[TitleRenderType.values().length];
        try {
            iArr[TitleRenderType.TITLE_RENDER_TYPE_OVERLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TitleRenderType.TITLE_RENDER_TYPE_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f30389a = iArr;
    }
}

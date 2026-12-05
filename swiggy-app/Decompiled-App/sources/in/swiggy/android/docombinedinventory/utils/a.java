package in.swiggy.android.docombinedinventory.utils;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DisplayType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45729a;

    static {
        int[] iArr = new int[DisplayType.values().length];
        try {
            iArr[DisplayType.DISPLAY_TYPE_DROPDOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DisplayType.DISPLAY_TYPE_SCROLL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f45729a = iArr;
    }
}

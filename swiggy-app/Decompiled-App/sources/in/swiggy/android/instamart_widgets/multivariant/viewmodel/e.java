package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import in.swiggy.android.tejas.commons.feature.DisplayStyle;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54697a;

    static {
        int[] iArr = new int[DisplayStyle.values().length];
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_AND_TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_TEXT_AND_PRICE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_SWATCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f54697a = iArr;
    }
}

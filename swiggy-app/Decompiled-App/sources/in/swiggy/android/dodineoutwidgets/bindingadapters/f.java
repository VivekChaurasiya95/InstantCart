package in.swiggy.android.dodineoutwidgets.bindingadapters;

import in.swiggy.android.dodineoutwidgets.models.TagDisplayType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46542a;

    static {
        int[] iArr = new int[TagDisplayType.values().length];
        try {
            iArr[TagDisplayType.SEQUENCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TagDisplayType.FLIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f46542a = iArr;
    }
}

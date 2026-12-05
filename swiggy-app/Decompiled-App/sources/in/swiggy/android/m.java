package in.swiggy.android;

import in.swiggy.android.filters_kit.FilterUiType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55625a;

    static {
        int[] iArr = new int[FilterUiType.values().length];
        try {
            iArr[FilterUiType.DontKnowYet.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FilterUiType.Old.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FilterUiType.NewWithoutDiffUtil.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FilterUiType.New.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f55625a = iArr;
    }
}

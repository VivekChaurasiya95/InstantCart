package in.swiggy.android.widget.primary.filters.compose;

import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76349a;

    static {
        int[] iArr = new int[PrimaryFilterViewType.values().length];
        try {
            iArr[PrimaryFilterViewType.Tabbed.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PrimaryFilterViewType.SquareWithTick.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PrimaryFilterViewType.SquareWithChecked.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PrimaryFilterViewType.CircleWithTick.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f76349a = iArr;
    }
}

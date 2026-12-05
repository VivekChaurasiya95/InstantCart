package in.swiggy.android.commonsui.viewpager;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f33026a;

    static {
        int[] iArr = new int[IndicatorDot$State.values().length];
        try {
            iArr[IndicatorDot$State.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IndicatorDot$State.INACTIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IndicatorDot$State.MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[IndicatorDot$State.SMALL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f33026a = iArr;
    }
}

package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79860a;

    static {
        int[] iArr = new int[DotState.values().length];
        try {
            iArr[DotState.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DotState.INACTIVE_MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DotState.INACTIVE_SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f79860a = iArr;
    }
}

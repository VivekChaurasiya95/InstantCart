package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11803a;

    static {
        int[] iArr = new int[ObservedTableStates$ObserveOp.values().length];
        try {
            iArr[ObservedTableStates$ObserveOp.NO_OP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ObservedTableStates$ObserveOp.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ObservedTableStates$ObserveOp.REMOVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f11803a = iArr;
    }
}

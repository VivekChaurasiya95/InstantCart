package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10714a;

    static {
        int[] iArr = new int[SpecialEffectsController$Operation$LifecycleImpact.values().length];
        try {
            iArr[SpecialEffectsController$Operation$LifecycleImpact.ADDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SpecialEffectsController$Operation$LifecycleImpact.REMOVING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SpecialEffectsController$Operation$LifecycleImpact.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f10714a = iArr;
    }
}

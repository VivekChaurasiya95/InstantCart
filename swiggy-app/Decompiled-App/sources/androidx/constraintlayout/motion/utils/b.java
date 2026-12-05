package androidx.constraintlayout.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends androidx.constraintlayout.motion.widget.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.n f9201a;
    public androidx.constraintlayout.core.motion.utils.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.m f9202c;

    public b() {
        androidx.constraintlayout.core.motion.utils.n nVar = new androidx.constraintlayout.core.motion.utils.n();
        nVar.f9068k = false;
        this.f9201a = nVar;
        this.f9202c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.f9202c.a();
    }

    public final void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        androidx.constraintlayout.core.motion.utils.n nVar = this.f9201a;
        this.f9202c = nVar;
        nVar.f9069l = f2;
        boolean z = f2 > f3;
        nVar.f9068k = z;
        if (z) {
            nVar.d(-f4, f2 - f3, f6, f7, f5);
        } else {
            nVar.d(f4, f3 - f2, f6, f7, f5);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        return this.f9202c.getInterpolation(f2);
    }
}

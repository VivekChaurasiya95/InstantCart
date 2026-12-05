package androidx.compose.animation;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2801a;
    public final float b;

    public j0(float f2, androidx.compose.ui.unit.d dVar) {
        this.f2801a = f2;
        float fL0 = dVar.l0();
        float f3 = k0.f2802a;
        this.b = fL0 * 386.0878f * 160.0f * 0.84f;
    }

    public final i0 a(float f2) {
        float[] fArr = d.f2701a;
        float f3 = this.f2801a;
        float f4 = this.b;
        double dA = d.a(f2, f3 * f4);
        double d2 = k0.f2802a;
        double d3 = d2 - 1.0d;
        return new i0(f2, (float) (Math.exp((d2 / d3) * dA) * ((double) (f3 * f4))), (long) (Math.exp(dA / d3) * 1000.0d));
    }
}

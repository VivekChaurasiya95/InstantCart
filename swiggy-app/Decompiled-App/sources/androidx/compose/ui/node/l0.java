package androidx.compose.ui.node;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements androidx.compose.ui.unit.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7834a;
    public long b = 9223372034707292159L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7835c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f7836d;

    public l0(n0 n0Var) {
        this.f7836d = n0Var;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [byte[], java.io.Serializable] */
    public final void a(androidx.compose.ui.layout.t tVar, float f2) {
        n0 n0Var = this.f7836d;
        w1 w1Var = n0Var.f7852m;
        if (w1Var == null) {
            w1Var = new w1();
            n0Var.f7852m = w1Var;
        }
        int iD = kotlin.collections.x.D((androidx.compose.ui.layout.t[]) w1Var.f7904c, tVar);
        if (iD >= 0) {
            float[] fArr = (float[]) w1Var.f7905d;
            if (fArr[iD] != f2) {
                fArr[iD] = f2;
                ((byte[]) w1Var.f7906e)[iD] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) w1Var.f7906e;
                if (bArr[iD] == 2) {
                    bArr[iD] = 0;
                    return;
                }
                return;
            }
        }
        int i2 = w1Var.b;
        androidx.compose.ui.layout.t[] tVarArr = (androidx.compose.ui.layout.t[]) w1Var.f7904c;
        if (i2 == tVarArr.length) {
            int i3 = i2 * 2;
            w1Var.f7904c = (androidx.compose.ui.layout.t[]) Arrays.copyOf(tVarArr, i3);
            w1Var.f7905d = Arrays.copyOf((float[]) w1Var.f7905d, i3);
            w1Var.f7906e = Arrays.copyOf((byte[]) w1Var.f7906e, i3);
        }
        ((androidx.compose.ui.layout.t[]) w1Var.f7904c)[i2] = tVar;
        ((byte[]) w1Var.f7906e)[i2] = 3;
        ((float[]) w1Var.f7905d)[i2] = f2;
        w1Var.b++;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7836d.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7836d.s0();
    }
}

package androidx.compose.ui.platform;

import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements androidx.compose.ui.node.n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.graphics.layer.b f8103a;
    public final androidx.compose.ui.graphics.g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f8104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f8105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f8106e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8108g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f8110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8111j;
    public int n;
    public androidx.compose.ui.graphics.i0 p;
    public boolean q;
    public boolean r;
    public boolean t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8107f = 9223372034707292159L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f8109h = androidx.compose.ui.graphics.n0.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.compose.ui.unit.d f8112k = com.bumptech.glide.d.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayoutDirection f8113l = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.graphics.drawscope.b f8114m = new androidx.compose.ui.graphics.drawscope.b();
    public long o = androidx.compose.ui.graphics.f1.b;
    public boolean s = true;
    public final Function1 u = new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
            androidx.compose.ui.graphics.y yVarK = dVar.x0().k();
            Function2 function2 = this.b.f8105d;
            if (function2 != null) {
                function2.invoke(yVarK, (androidx.compose.ui.graphics.layer.b) dVar.x0().f12685c);
            }
            return Unit.f87273a;
        }
    };

    public o1(androidx.compose.ui.graphics.layer.b bVar, androidx.compose.ui.graphics.g0 g0Var, u uVar, Function2 function2, Function0 function0) {
        this.f8103a = bVar;
        this.b = g0Var;
        this.f8104c = uVar;
        this.f8105d = function2;
        this.f8106e = function0;
    }

    public final float[] a() {
        float[] fArrA = this.f8110i;
        if (fArrA == null) {
            fArrA = androidx.compose.ui.graphics.n0.a();
            this.f8110i = fArrA;
        }
        if (this.r) {
            this.r = false;
            float[] fArrB = b();
            if (this.s) {
                return fArrB;
            }
            if (!m1.i(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.q;
        float[] fArr = this.f8109h;
        if (z) {
            androidx.compose.ui.graphics.layer.b bVar = this.f8103a;
            long jL = bVar.v;
            androidx.compose.ui.graphics.layer.d dVar = bVar.f7132a;
            if ((9223372034707292159L & jL) == 9205357640488583168L) {
                jL = com.bumptech.glide.e.l(com.facebook.appevents.cloudbridge.c.g0(this.f8107f));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL & 4294967295L));
            float fI = dVar.I();
            float fH = dVar.H();
            float fJ = dVar.J();
            float fJ2 = dVar.j();
            float fL = dVar.l();
            float fZ = dVar.z();
            float fN = dVar.N();
            double d2 = ((double) fJ) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d2);
            float fCos = (float) Math.cos(d2);
            float f2 = -fSin;
            float f3 = (fH * fCos) - (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * fSin);
            float f4 = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * fCos) + (fH * fSin);
            double d3 = ((double) fJ2) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d3);
            float fCos2 = (float) Math.cos(d3);
            float f5 = -fSin2;
            float f6 = fSin * fSin2;
            float f7 = fSin * fCos2;
            float f8 = fCos * fSin2;
            float f9 = fCos * fCos2;
            float f10 = (f4 * fSin2) + (fI * fCos2);
            float f11 = (f4 * fCos2) + ((-fI) * fSin2);
            double d4 = ((double) fL) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d4);
            float fCos3 = (float) Math.cos(d4);
            float f12 = -fSin3;
            float f13 = (fCos3 * f6) + (f12 * fCos2);
            float f14 = (f6 * fSin3) + (fCos2 * fCos3);
            float f15 = fSin3 * fCos;
            float f16 = f14 * fZ;
            float f17 = f15 * fZ;
            float f18 = ((fSin3 * f7) + (fCos3 * f5)) * fZ;
            float f19 = f13 * fN;
            float f20 = fCos * fCos3 * fN;
            float f21 = ((fCos3 * f7) + (f12 * f5)) * fN;
            float f22 = f8 * 1.0f;
            float f23 = f2 * 1.0f;
            float f24 = f9 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f16;
                fArr[1] = f17;
                fArr[2] = f18;
                fArr[3] = 0.0f;
                fArr[4] = f19;
                fArr[5] = f20;
                fArr[6] = f21;
                fArr[7] = 0.0f;
                fArr[8] = f22;
                fArr[9] = f23;
                fArr[10] = f24;
                fArr[11] = 0.0f;
                float f25 = -fIntBitsToFloat;
                fArr[12] = ((f16 * f25) - (fIntBitsToFloat2 * f19)) + f10 + fIntBitsToFloat;
                fArr[13] = ((f17 * f25) - (fIntBitsToFloat2 * f20)) + f3 + fIntBitsToFloat2;
                fArr[14] = ((f25 * f18) - (fIntBitsToFloat2 * f21)) + f11;
                fArr[15] = 1.0f;
            }
            this.q = false;
            this.s = in.swiggy.android.feature.logout.a.K(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.f8111j || this.f8108g) {
            return;
        }
        this.f8104c.invalidate();
        f(true);
    }

    public final void d(long j2) {
        boolean zO = u.o();
        u uVar = this.f8104c;
        if (zO) {
            uVar.M(-4.0f);
        }
        androidx.compose.ui.graphics.layer.b bVar = this.f8103a;
        if (!androidx.compose.ui.unit.k.b(bVar.t, j2)) {
            bVar.t = j2;
            bVar.f7132a.i((int) (j2 >> 32), (int) (j2 & 4294967295L), bVar.u);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            e3.a(uVar);
        } else {
            uVar.invalidate();
        }
    }

    public final void e(long j2) {
        if (androidx.compose.ui.unit.m.b(j2, this.f8107f)) {
            return;
        }
        if (u.o()) {
            this.f8104c.M(-4.0f);
        }
        this.f8107f = j2;
        c();
    }

    public final void f(boolean z) {
        if (z != this.f8111j) {
            this.f8111j = z;
            u uVar = this.f8104c;
            androidx.collection.l0 l0Var = uVar.E;
            boolean z2 = uVar.G;
            if (!z) {
                if (z2) {
                    return;
                }
                l0Var.j(this);
                androidx.collection.l0 l0Var2 = uVar.F;
                if (l0Var2 != null) {
                    l0Var2.j(this);
                    return;
                }
                return;
            }
            if (!z2) {
                l0Var.a(this);
                return;
            }
            androidx.collection.l0 l0Var3 = uVar.F;
            if (l0Var3 == null) {
                l0Var3 = new androidx.collection.l0();
                uVar.F = l0Var3;
            }
            l0Var3.a(this);
        }
    }

    public final void g() {
        u.o();
        if (this.f8111j) {
            if (!androidx.compose.ui.graphics.f1.a(this.o, androidx.compose.ui.graphics.f1.b) && !androidx.compose.ui.unit.m.b(this.f8103a.u, this.f8107f)) {
                androidx.compose.ui.graphics.layer.b bVar = this.f8103a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.o >> 32)) * ((int) (this.f8107f >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.o & 4294967295L)) * ((int) (this.f8107f & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!androidx.compose.ui.geometry.b.b(bVar.v, jFloatToRawIntBits)) {
                    bVar.v = jFloatToRawIntBits;
                    bVar.f7132a.F(jFloatToRawIntBits);
                }
            }
            this.f8103a.e(this.f8112k, this.f8113l, this.f8107f, this.u);
            f(false);
        }
    }
}

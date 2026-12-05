package kotlinx.serialization.json.internal;

import androidx.core.view.d2;
import com.bumptech.glide.load.engine.g0;
import com.google.android.gms.common.api.internal.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends com.google.android.gms.dynamite.f implements kotlinx.serialization.json.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g0 f88694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.serialization.json.b f88695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WriteMode f88696m;
    public final kotlinx.serialization.json.p[] n;
    public final e0 o;
    public final kotlinx.serialization.json.i p;
    public boolean q;
    public String r;
    public String s;

    public y(g0 g0Var, kotlinx.serialization.json.b bVar, WriteMode writeMode, kotlinx.serialization.json.p[] pVarArr) {
        g0Var.getClass();
        this.f88694k = g0Var;
        this.f88695l = bVar;
        this.f88696m = writeMode;
        this.n = pVarArr;
        this.o = bVar.b;
        this.p = bVar.f88605a;
        int iOrdinal = writeMode.ordinal();
        if (pVarArr != null) {
            kotlinx.serialization.json.p pVar = pVarArr[iOrdinal];
            if (pVar == null && pVar == this) {
                return;
            }
            pVarArr[iOrdinal] = this;
        }
    }

    @Override // kotlinx.serialization.json.p
    public final void A(kotlinx.serialization.json.l lVar) {
        lVar.getClass();
        if (this.r == null || (lVar instanceof kotlinx.serialization.json.z)) {
            e(kotlinx.serialization.json.n.f88699a, lVar);
        } else {
            k.l(this.s, lVar);
            throw null;
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void B(int i2) {
        if (this.q) {
            G(String.valueOf(i2));
        } else {
            this.f88694k.f(i2);
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void G(String str) {
        str.getClass();
        this.f88694k.j(str);
    }

    @Override // com.google.android.gms.dynamite.f
    public final void V(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        int i3 = x.f88693a[this.f88696m.ordinal()];
        g0 g0Var = this.f88694k;
        boolean z = true;
        if (i3 == 1) {
            if (!g0Var.f15233a) {
                g0Var.e(',');
            }
            g0Var.b();
            return;
        }
        if (i3 == 2) {
            if (g0Var.f15233a) {
                this.q = true;
                g0Var.b();
                return;
            }
            if (i2 % 2 == 0) {
                g0Var.e(',');
                g0Var.b();
            } else {
                g0Var.e(':');
                g0Var.l();
                z = false;
            }
            this.q = z;
            return;
        }
        if (i3 != 3) {
            if (!g0Var.f15233a) {
                g0Var.e(',');
            }
            g0Var.b();
            k.i(serialDescriptor, this.f88695l);
            G(serialDescriptor.f(i2));
            g0Var.e(':');
            g0Var.l();
            return;
        }
        if (i2 == 0) {
            this.q = true;
        }
        if (i2 == 1) {
            g0Var.e(',');
            g0Var.l();
            this.q = false;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final e0 a() {
        return this.o;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final kotlinx.serialization.encoding.b b(SerialDescriptor serialDescriptor) {
        kotlinx.serialization.json.p pVar;
        serialDescriptor.getClass();
        kotlinx.serialization.json.b bVar = this.f88695l;
        WriteMode writeModeK = k.k(serialDescriptor, bVar);
        char c2 = writeModeK.begin;
        g0 g0Var = this.f88694k;
        if (c2 != 0) {
            g0Var.e(c2);
            g0Var.a();
        }
        String str = this.r;
        if (str != null) {
            String strI = this.s;
            if (strI == null) {
                strI = serialDescriptor.i();
            }
            g0Var.b();
            g0Var.j(str);
            g0Var.e(':');
            g0Var.l();
            G(strI);
            this.r = null;
            this.s = null;
        }
        if (this.f88696m == writeModeK) {
            return this;
        }
        kotlinx.serialization.json.p[] pVarArr = this.n;
        return (pVarArr == null || (pVar = pVarArr[writeModeK.ordinal()]) == null) ? new y(g0Var, bVar, writeModeK, pVarArr) : pVar;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.b
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        WriteMode writeMode = this.f88696m;
        if (writeMode.end != 0) {
            g0 g0Var = this.f88694k;
            g0Var.m();
            g0Var.c();
            g0Var.e(writeMode.end);
        }
    }

    @Override // kotlinx.serialization.json.p
    public final kotlinx.serialization.json.b d() {
        return this.f88695l;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(kotlinx.serialization.h hVar, Object obj) {
        String strE;
        kotlinx.serialization.h hVarP;
        hVar.getClass();
        kotlinx.serialization.json.b bVar = this.f88695l;
        boolean z = hVar instanceof kotlinx.serialization.internal.b;
        ClassDiscriminatorMode classDiscriminatorMode = bVar.f88605a.f88629h;
        if (!z) {
            int i2 = u.f88684a[classDiscriminatorMode.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    com.facebook.appevents.internal.e eVarD = hVar.getDescriptor().d();
                    strE = (Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.b) || Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88495e)) ? k.e(hVar.getDescriptor(), bVar) : null;
                }
            }
        } else if (classDiscriminatorMode != ClassDiscriminatorMode.NONE) {
        }
        if (z) {
            kotlinx.serialization.internal.b bVar2 = (kotlinx.serialization.internal.b) hVar;
            if (obj == null) {
                d2.h(bVar2.getDescriptor(), "Value for serializer ", " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            hVarP = com.facebook.appevents.f.p(bVar2, this, obj);
        } else {
            hVarP = hVar;
        }
        if (strE != null) {
            k.a(bVar, hVar, hVarP, strE);
            k.d(hVarP.getDescriptor().d());
            String strI = hVarP.getDescriptor().i();
            this.r = strE;
            this.s = strI;
        }
        hVarP.serialize(this, obj);
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void f(double d2) {
        if (this.q) {
            G(String.valueOf(d2));
        } else {
            ((t) this.f88694k.b).g(String.valueOf(d2));
        }
        if (Math.abs(d2) > Double.MAX_VALUE) {
            throw kotlin.jvm.internal.m.b(null, Double.valueOf(d2));
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void h(byte b) {
        if (this.q) {
            G(String.valueOf((int) b));
        } else {
            this.f88694k.d(b);
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.b
    public final void i(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.h hVar, Object obj) {
        serialDescriptor.getClass();
        hVar.getClass();
        if (obj != null || this.p.f88625d) {
            super.i(serialDescriptor, i2, hVar, obj);
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void l(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        G(serialDescriptor.f(i2));
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final Encoder m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zB = z.b(serialDescriptor);
        WriteMode writeMode = this.f88696m;
        kotlinx.serialization.json.b bVar = this.f88695l;
        g0 fVar = this.f88694k;
        if (zB) {
            if (!(fVar instanceof g)) {
                fVar = new g((t) fVar.b, this.q);
            }
            return new y(fVar, bVar, writeMode, null);
        }
        if (z.a(serialDescriptor)) {
            if (!(fVar instanceof f)) {
                fVar = new f((t) fVar.b, this.q);
            }
            return new y(fVar, bVar, writeMode, null);
        }
        if (this.r != null) {
            this.s = serialDescriptor.i();
        }
        return this;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void n(long j2) {
        if (this.q) {
            G(String.valueOf(j2));
        } else {
            this.f88694k.g(j2);
        }
    }

    @Override // kotlinx.serialization.encoding.b
    public final boolean o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.p.f88623a;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void p() {
        this.f88694k.h("null");
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void q(short s) {
        if (this.q) {
            G(String.valueOf((int) s));
        } else {
            this.f88694k.i(s);
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void s(boolean z) {
        if (this.q) {
            G(String.valueOf(z));
        } else {
            ((t) this.f88694k.b).g(String.valueOf(z));
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void v(float f2) {
        if (this.q) {
            G(String.valueOf(f2));
        } else {
            ((t) this.f88694k.b).g(String.valueOf(f2));
        }
        if (Math.abs(f2) > Float.MAX_VALUE) {
            throw kotlin.jvm.internal.m.b(null, Float.valueOf(f2));
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public final void w(char c2) {
        G(String.valueOf(c2));
    }
}

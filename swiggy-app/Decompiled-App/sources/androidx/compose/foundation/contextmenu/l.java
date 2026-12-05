package androidx.compose.foundation.contextmenu;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.t0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.x;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.window.SecureFlagPolicy;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3013a;

    static {
        SecureFlagPolicy secureFlagPolicy = SecureFlagPolicy.Inherit;
        x xVar = androidx.compose.ui.window.f.f8832a;
        SecureFlagPolicy secureFlagPolicy2 = SecureFlagPolicy.Inherit;
        SecureFlagPolicy secureFlagPolicy3 = SecureFlagPolicy.Inherit;
        long j2 = a0.f7009e;
        long j3 = a0.b;
        f3013a = new d(j2, j3, j3, a0.c(0.38f, j3, 14), a0.c(0.38f, j3, 14));
    }

    public static final void a(d dVar, q qVar, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-527864079);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.f fVar2 = h.f2992a;
            q qVarG = f2.g(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, h.f2994d, 1, n1.i(p.d(n.e(qVar, 3.0f, androidx.compose.foundation.shape.g.b(4.0f), false, 0L, 0L, 28), dVar.f2981a, androidx.compose.ui.graphics.i0.b), IntrinsicSize.Max)), f2.f(i0Var), true);
            int i4 = (i3 << 3) & 7168;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            fVar.invoke(b0.f3543a, i0Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(dVar, qVar, fVar, i2, 2);
        }
    }

    public static final void b(q qVar, d dVar, Function1 function1, m mVar, int i2, int i3) {
        int i4;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-625529233);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i5 = i4 | 48;
        } else {
            i5 = i4 | (i0Var.g(dVar) ? 32 : 16);
        }
        int i8 = i5 | (i0Var.i(function1) ? 256 : 128);
        int i9 = 0;
        if (i0Var.Z(i8 & 1, (i8 & 147) != 146)) {
            if (i6 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            if (i7 != 0) {
                dVar = f3013a;
            }
            a(dVar, qVar, androidx.compose.runtime.internal.g.d(-250345048, new i(i9, function1, dVar), i0Var), i0Var, ((i8 << 3) & 112) | ((i8 >> 3) & 14) | 384);
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        d dVar2 = dVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(qVar2, dVar2, function1, i2, i3, 1);
        }
    }

    public static final void c(String str, boolean z, d dVar, q qVar, kotlin.jvm.functions.c cVar, Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2001167027);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(dVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(cVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            androidx.compose.ui.f fVar = h.f2992a;
            float f2 = h.f2993c;
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(f2, true, new c0(false));
            boolean z2 = ((i4 & 112) == 32) | ((458752 & i4) == 131072);
            Object objU = i0Var2.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new j(z, function0, 0);
                i0Var2.t0(objU);
            }
            q qVarM = androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.q(n2.e(p.k(qVar, z, str, null, null, (Function0) objU, 12), 1.0f), 112.0f, 48.0f, 280.0f, 48.0f));
            i2 i2VarA = g2.a(hVar, fVar, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            if (cVar == null) {
                i0Var2.j0(-1597947094);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1597947093);
                float f3 = h.f2995e;
                q qVarM2 = n2.m(androidx.compose.ui.n.b, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, 2);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                cVar.invoke(new a0(z ? dVar.f2982c : dVar.f2984e), i0Var2, 0);
                i0Var2.s(true);
                i0Var2.s(false);
            }
            long j2 = z ? dVar.b : dVar.f2983d;
            t0.b(str, new r1(1.0f, true), new b1(j2, h.f2998h, h.f2999i, null, null, h.f3001k, 0L, null, null, h.b, h.f3000j, null, null, 0, 16613240), null, 0, false, 1, 0, null, i0Var2, (i4 & 14) | 1572864, 952);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(str, z, dVar, qVar, cVar, function0, i2);
        }
    }
}

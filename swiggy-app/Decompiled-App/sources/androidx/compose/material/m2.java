package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5746a = 0;

    static {
        com.google.android.gms.dynamite.f.o0(8);
    }

    public static final void a(final String str, final Function1 function1, final androidx.compose.ui.q qVar, boolean z, androidx.compose.ui.text.b1 b1Var, final Function2 function2, androidx.compose.ui.graphics.a aVar, final androidx.compose.foundation.text.h1 h1Var, final androidx.compose.foundation.text.g1 g1Var, int i2, int i3, androidx.compose.ui.graphics.z0 z0Var, final r0 r0Var, androidx.compose.runtime.m mVar, final int i4) {
        androidx.compose.runtime.i0 i0Var;
        final boolean z2;
        final androidx.compose.ui.text.b1 b1Var2;
        final androidx.compose.ui.graphics.a aVar2;
        final int i5;
        final int i6;
        final androidx.compose.ui.graphics.z0 z0Var2;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        androidx.compose.ui.text.b1 b1Var3;
        androidx.compose.ui.graphics.a aVar3;
        androidx.compose.ui.graphics.z0 z0Var3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(801000036);
        int i11 = i4 | (i0Var2.g(str) ? 4 : 2) | 907635712;
        int i12 = (i0Var2.g(g1Var) ? Barcode.FORMAT_PDF417 : 1024) | 47800758 | (i0Var2.g(r0Var) ? 536870912 : 268435456);
        if (i0Var2.Z(i11 & 1, ((i11 & 306783379) == 306783378 && (306783379 & i12) == 306783378) ? false : true)) {
            i0Var2.e0();
            if ((i4 & 1) == 0 || i0Var2.F()) {
                androidx.compose.ui.text.b1 b1Var4 = (androidx.compose.ui.text.b1) i0Var2.k(q5.f5887a);
                i7 = i11 & (-458753);
                androidx.compose.foundation.shape.f fVar = ((k3) i0Var2.k(l3.f5724a)).f5712a;
                i8 = i12 & (-235339777);
                z3 = true;
                i9 = 1;
                i10 = Integer.MAX_VALUE;
                b1Var3 = b1Var4;
                aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                z0Var3 = fVar;
            } else {
                i0Var2.c0();
                i7 = i11 & (-458753);
                b1Var3 = b1Var;
                aVar3 = aVar;
                i10 = i2;
                i9 = i3;
                z0Var3 = z0Var;
                i8 = i12 & (-235339777);
                z3 = z;
            }
            int i13 = i7;
            i0Var2.t();
            i0Var2.j0(-245181289);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var2.s(false);
            i0Var2.j0(961927346);
            long jC = b1Var3.c();
            long j2 = jC != 16 ? jC : ((androidx.compose.ui.graphics.a0) r0Var.c(z3, i0Var2).getValue()).f7017a;
            i0Var2.s(false);
            androidx.compose.ui.text.b1 b1VarE = b1Var3.e(new androidx.compose.ui.text.b1(j2, 0L, null, null, null, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777214));
            i0Var2.j0(-244324666);
            i0Var2.s(false);
            androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.ui.n.b);
            f0.r(i0Var2, 3);
            androidx.compose.ui.text.b1 b1Var5 = b1Var3;
            androidx.compose.ui.graphics.a aVar4 = aVar3;
            boolean z4 = z3;
            i0Var = i0Var2;
            int i14 = i9;
            androidx.compose.foundation.text.k.b(str, function1, androidx.compose.foundation.layout.n2.a(qVarThen, 280.0f, 56.0f), z4, false, b1VarE, h1Var, g1Var, false, i10, i14, aVar4, null, lVar, new androidx.compose.ui.graphics.b1(((androidx.compose.ui.graphics.a0) r0Var.a(i0Var2).getValue()).f7017a), androidx.compose.runtime.internal.g.d(-591103097, new i2(str, z3, aVar3, lVar, function2, z0Var3, r0Var), i0Var2), i0Var, (64638 & i13) | 1572864 | ((i8 << 12) & 29360128) | 100663296, 196662, 4096);
            z2 = z4;
            aVar2 = aVar4;
            i6 = i14;
            z0Var2 = z0Var3;
            b1Var2 = b1Var5;
            i5 = i10;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z2 = z;
            b1Var2 = b1Var;
            aVar2 = aVar;
            i5 = i2;
            i6 = i3;
            z0Var2 = z0Var;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, function1, qVar, z2, b1Var2, function2, aVar2, h1Var, g1Var, i5, i6, z0Var2, r0Var, i4) { // from class: androidx.compose.material.j2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f5677a;
                public final /* synthetic */ Function1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f5678c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f5679d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.text.b1 f5680e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function2 f5681f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.a f5682g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.text.h1 f5683h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.text.g1 f5684i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f5685j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f5686k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.z0 f5687l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ r0 f5688m;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(12583345);
                    m2.a(this.f5677a, this.b, this.f5678c, this.f5679d, this.f5680e, this.f5681f, this.f5682g, this.f5683h, this.f5684i, this.f5685j, this.f5686k, this.f5687l, this.f5688m, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.q qVar, Function2 function2, kotlin.jvm.functions.c cVar, Function2 function3, final Function2 function4, final Function2 function5, final float f2, final Function1 function1, final androidx.compose.runtime.internal.f fVar, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function2 function6;
        kotlin.jvm.functions.c cVar2;
        final Function2 function7;
        boolean z;
        kotlin.jvm.functions.c cVar3;
        Function2 function8;
        boolean z2;
        Function2 function9 = function3;
        final androidx.compose.foundation.layout.a2 a2Var2 = a2Var;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(36320288);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function9) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.h(false) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= i0Var.d(f2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= i0Var.i(function1) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= i0Var.i(fVar) ? 536870912 : 268435456;
        }
        char c2 = i0Var.g(a2Var2) ? (char) 4 : (char) 2;
        int i4 = i3;
        if (i0Var.Z(i4 & 1, ((i3 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            boolean z3 = ((i4 & 234881024) == 67108864) | ((i4 & 3670016) == 1048576) | ((i4 & 29360128) == 8388608) | ((c2 & 14) == 4);
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n2(function1, f2, a2Var2);
                i0Var.t0(objU);
            }
            n2 n2Var = (n2) objU;
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(androidx.compose.ui.platform.i1.n);
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, n2Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function12);
            }
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function13);
            fVar.invoke(i0Var, Integer.valueOf((i4 >> 27) & 14));
            r1 r1Var = r1.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (function4 != null) {
                i0Var.j0(1336978507);
                androidx.compose.ui.q qVarG = androidx.compose.ui.layout.f0.g(nVar, "Leading");
                androidx.compose.runtime.z2 z2Var = m1.f5744a;
                androidx.compose.ui.q qVarThen = qVarG.then(r1Var);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iJ2 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                    defpackage.w.A(iJ2, i0Var, iJ2, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, function13);
                function4.invoke(i0Var, Integer.valueOf((i4 >> 12) & 14));
                i0Var.s(true);
                z = false;
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(1337224523);
                i0Var.s(false);
            }
            if (function5 != null) {
                i0Var.j0(1337267241);
                androidx.compose.ui.q qVarG2 = androidx.compose.ui.layout.f0.g(nVar, "Trailing");
                androidx.compose.runtime.z2 z2Var2 = m1.f5744a;
                androidx.compose.ui.q qVarThen2 = qVarG2.then(r1Var);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
                int iJ3 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                    defpackage.w.A(iJ3, i0Var, iJ3, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, function13);
                function5.invoke(i0Var, Integer.valueOf((i4 >> 15) & 14));
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(1337515179);
                i0Var.s(z);
            }
            a2Var2 = a2Var;
            float fH = androidx.compose.foundation.layout.k.h(a2Var2, layoutDirection);
            float fG = androidx.compose.foundation.layout.k.g(a2Var2, layoutDirection);
            if (function4 != null) {
                fH -= 12.0f;
                if (fH < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fH = 0.0f;
                }
            }
            float f3 = fH;
            if (function5 != null) {
                fG -= 12.0f;
                if (fG < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fG = 0.0f;
                }
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            if (cVar != null) {
                i0Var.j0(1338367152);
                kotlin.jvm.functions.c cVar4 = cVar;
                cVar4.invoke(androidx.compose.ui.layout.f0.g(nVar, "Hint").then(qVarO), i0Var, Integer.valueOf((i4 >> 3) & 112));
                i0Var.s(false);
                cVar3 = cVar4;
            } else {
                cVar3 = cVar;
                i0Var.j0(1338454603);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarThen3 = androidx.compose.ui.layout.f0.g(nVar, "TextField").then(qVarO);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, true);
            int iJ4 = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD3, function10);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function11);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ4))) {
                defpackage.w.A(iJ4, i0Var, iJ4, function12);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD4, function13);
            Function2 function14 = function2;
            function14.invoke(i0Var, Integer.valueOf((i4 >> 3) & 14));
            i0Var.s(true);
            if (function3 != null) {
                i0Var.j0(1338685429);
                androidx.compose.ui.q qVarG3 = androidx.compose.ui.layout.f0.g(nVar, "Label");
                androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iJ5 = androidx.compose.runtime.t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarG3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function11);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ5))) {
                    defpackage.w.A(iJ5, i0Var, iJ5, function12);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD5, function13);
                Function2 function15 = function3;
                function15.invoke(i0Var, Integer.valueOf((i4 >> 9) & 14));
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
                function8 = function15;
            } else {
                function8 = function3;
                z2 = true;
                i0Var.j0(1338768075);
                i0Var.s(false);
            }
            i0Var.s(z2);
            function7 = function8;
            function6 = function14;
            cVar2 = cVar3;
        } else {
            function6 = function2;
            cVar2 = cVar;
            i0Var.c0();
            function7 = function9;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function2 function16 = function6;
            final kotlin.jvm.functions.c cVar5 = cVar2;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    m2.b(qVar, function16, cVar5, function7, function4, function5, f2, function1, fVar, a2Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final int c(int i2, int i3, int i4, int i5, int i6, float f2, long j2, float f3, androidx.compose.foundation.layout.a2 a2Var) {
        int iMax = Math.max(i4, Math.max(i6, in.swiggy.android.widget.list.expandable.cta.di.a.I(f2, i5, 0)));
        float fD = a2Var.d() * f3;
        return androidx.compose.ui.unit.c.f(Math.max(i2, Math.max(i3, kotlin.math.c.b(in.swiggy.android.widget.list.expandable.cta.di.a.H(fD, Math.max(fD, i5 / 2.0f), f2) + iMax + (a2Var.a() * f3)))), j2);
    }

    public static final int d(int i2, int i3, int i4, int i5, int i6, float f2, long j2, float f3, androidx.compose.foundation.layout.a2 a2Var) {
        int iMax = Math.max(i4, Math.max(in.swiggy.android.widget.list.expandable.cta.di.a.I(f2, i5, 0), i6)) + i2 + i3;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return androidx.compose.ui.unit.c.g(Math.max(iMax, kotlin.math.c.b((i5 + ((a2Var.c(layoutDirection) + a2Var.b(layoutDirection)) * f3)) * f2)), j2);
    }
}

package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.q f5665a;
    public static final androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f5666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f5667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f5668e;

    static {
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        f5665a = androidx.compose.foundation.layout.k.o(nVar, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
        b = androidx.compose.foundation.layout.k.o(nVar, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 28.0f, 2);
        f5666c = com.google.android.gms.dynamite.f.o0(40);
        f5667d = com.google.android.gms.dynamite.f.o0(36);
        f5668e = com.google.android.gms.dynamite.f.o0(38);
    }

    public static final void a(Function2 function2, Function2 function3, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        boolean z2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1213983107);
        int i3 = i2 | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function3) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(1.0f, false);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = f.b;
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, r1Var);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0Var, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function6);
            }
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            if (function2 == null) {
                i0Var.j0(1809237538);
                i0Var.s(false);
                z = false;
            } else {
                i0Var.j0(1809237539);
                androidx.compose.ui.q qVarThen = androidx.compose.ui.layout.f0.g(f5665a, EntityTileTextContainer.TITLE).then(new androidx.compose.foundation.layout.b1(eVar));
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
                androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                    defpackage.w.A(iJ2, i0Var, iJ2, function6);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
                function2.invoke(i0Var, 0);
                i0Var.s(true);
                z = false;
                i0Var.s(false);
            }
            if (function3 == null) {
                i0Var.j0(1809370342);
                i0Var.s(z);
                z2 = true;
            } else {
                i0Var.j0(1809370343);
                androidx.compose.ui.q qVarThen2 = androidx.compose.ui.layout.f0.g(b, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT).then(new androidx.compose.foundation.layout.b1(eVar));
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
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                    defpackage.w.A(iJ3, i0Var, iJ3, function6);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                function3.invoke(i0Var, 0);
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(function2, function3, i2);
        }
    }

    public static final void b(androidx.compose.runtime.internal.f fVar, androidx.compose.ui.q qVar, Function2 function2, Function2 function3, androidx.compose.ui.graphics.z0 z0Var, long j2, long j3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1945098332);
        int i3 = i2 | (i0Var.i(fVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(z0Var) ? 16384 : 8192) | (i0Var.f(j2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.f(j3) ? 1048576 : 524288);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            int i5 = ((i3 >> 3) & 14) | 1572864;
            int i6 = i3 >> 9;
            kotlin.jvm.internal.u.b(qVar, z0Var, j2, j3, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(802957984, new a(function2, function3, fVar, i4), i0Var), i0Var, i5 | (i6 & 112) | (i6 & 896) | (i6 & 7168), 48);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(fVar, qVar, function2, function3, z0Var, j2, j3, i2);
        }
    }

    public static final void c(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1271829505);
        int i3 = 1;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new f(2);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iJ = androidx.compose.runtime.t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.s0(fVar, i2, i3);
        }
    }
}

package com.swiggy.android.dw.renderer.compose;

import androidx.compose.animation.core.g0;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f25494a = new z2(new com.moengage.richnotification.internal.builder.i(26));
    public static final z2 b = new z2(new com.moengage.richnotification.internal.builder.i(27));

    public static final void a(h hVar, com.swiggy.android.dw.schema.model.v2.l lVar, androidx.compose.runtime.m mVar, int i2) {
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1029664544);
        int i3 = (i0Var.i(hVar) ? 4 : 2) | i2 | (i0Var.i(lVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            b(hVar, lVar, i0Var, (i3 & 112) | (i3 & 14) | 28032);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(hVar, lVar, i2, 0);
        }
    }

    public static final void b(h hVar, com.swiggy.android.dw.schema.model.v2.l lVar, androidx.compose.runtime.m mVar, int i2) {
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1175019300);
        int i3 = (i0Var.i(hVar) ? 4 : 2) | i2 | (i0Var.i(lVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            c(hVar, lVar, i0Var, (i3 & 112) | (i3 & 14) | 196608 | 28032);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(hVar, lVar, i2, 1);
        }
    }

    public static final void c(h hVar, com.swiggy.android.dw.schema.model.v2.l lVar, androidx.compose.runtime.m mVar, int i2) {
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(967231800);
        int i3 = (i0Var.i(hVar) ? 4 : 2) | i2 | (i0Var.i(lVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.b(new w1[]{f25494a.a(hVar), b.a(new a())}, androidx.compose.runtime.internal.g.d(-2022662862, new g0(lVar, 20), i0Var), i0Var, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(hVar, lVar, i2, 2);
        }
    }
}

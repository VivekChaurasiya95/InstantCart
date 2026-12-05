package com.swiggy.android.dw.renderer.compose;

import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.properties.l4;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.q4;
import com.swiggy.android.dw.schema.properties.r4;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w2;
import com.swiggy.android.dw.schema.properties.x2;
import defpackage.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.h f25504a;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.dynamic.widget.compose.c f25505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f25506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.a f25507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f25508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final coil.compose.h f25509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f25510h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f25511i = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f25512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f25513k;

    public h(in.swiggy.android.widget.dynamic.widget.compose.factory.h hVar, in.swiggy.android.widget.dynamic.widget.compose.factory.h hVar2, in.swiggy.android.widget.dynamic.widget.compose.c cVar, Function1 function1, in.swiggy.android.widget.dynamic.widget.compose.factory.a aVar, in.swiggy.android.dochatbot.databinding.b bVar, coil.compose.h hVar3) {
        this.f25504a = hVar;
        this.b = hVar2;
        this.f25505c = cVar;
        this.f25506d = function1;
        this.f25507e = aVar;
        this.f25508f = bVar;
        this.f25509g = hVar3;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.f25512j = j0VarB;
        this.f25513k = kotlinx.coroutines.flow.i.c(j0VarB);
    }

    public static float d(float f2, androidx.compose.runtime.m mVar) {
        return ((androidx.compose.ui.unit.d) ((i0) mVar).k(i1.f8066h)).l0() * f2;
    }

    public final void a(k0 k0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        k0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(734675080);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(k0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(this) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.meals.compose.factory.g gVar = (in.swiggy.android.widget.meals.compose.factory.g) this.f25510h.get(k0Var.f26050d);
            if (gVar != null) {
                i0Var.j0(-447889596);
                gVar.a(k0Var, i0Var, i3 & 14);
                i0Var.s(false);
            } else {
                i0Var.j0(-447830820);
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
                i0Var.s(true);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(this, k0Var, i2, 10);
        }
    }

    public final String b(x2 x2Var, int i2, int i3, androidx.compose.runtime.m mVar, int i4) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        in.swiggy.android.widget.dynamic.widget.compose.factory.i iVar = this.f25504a.f71219a;
        x2Var.getClass();
        if (x2Var instanceof q2) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(2019426496);
            i0Var.s(false);
            return ((q2) x2Var).b;
        }
        if (!(x2Var instanceof t2)) {
            if (!(x2Var instanceof w2)) {
                throw w.y(2019427051, (i0) mVar, false);
            }
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-1821089137);
            Integer numValueOf = i2 <= 0 ? null : Integer.valueOf(i2);
            Integer numValueOf2 = i3 <= 0 ? null : Integer.valueOf(i3);
            w2 w2Var = (w2) x2Var;
            boolean z = w2Var.f26281f;
            Float f2 = w2Var.f26279d;
            if (f2 == null) {
                i0Var2.j0(-1820929116);
                i0Var2.s(false);
                fValueOf = null;
            } else {
                i0Var2.j0(-1820929115);
                float fFloatValue = f2.floatValue();
                if (z) {
                    i0Var2.j0(689466442);
                    fFloatValue = d(fFloatValue, i0Var2);
                } else {
                    i0Var2.j0(689466884);
                }
                i0Var2.s(false);
                i0Var2.s(false);
                fValueOf = Float.valueOf(fFloatValue);
            }
            Integer numValueOf3 = fValueOf != null ? Integer.valueOf((int) fValueOf.floatValue()) : null;
            Float f3 = w2Var.f26280e;
            if (f3 == null) {
                i0Var2.j0(-1820774364);
                i0Var2.s(false);
                fValueOf2 = null;
            } else {
                i0Var2.j0(-1820774363);
                float fFloatValue2 = f3.floatValue();
                if (z) {
                    i0Var2.j0(-579454255);
                    fFloatValue2 = d(fFloatValue2, i0Var2);
                } else {
                    i0Var2.j0(-579453813);
                }
                i0Var2.s(false);
                i0Var2.s(false);
                fValueOf2 = Float.valueOf(fFloatValue2);
            }
            String strA = this.b.f71219a.f71221c.a(RemoteSettings.FORWARD_SLASH_STRING.concat(in.swiggy.android.widget.rxcards.viewmodels.rig.o.Z(w2Var.b, w2Var.f26282g, w2Var.f26278c, numValueOf3, fValueOf2 != null ? Integer.valueOf((int) fValueOf2.floatValue()) : null, numValueOf, numValueOf2)), w2Var.f26283h);
            i0Var2.s(false);
            return strA;
        }
        i0 i0Var3 = (i0) mVar;
        i0Var3.j0(-1822211027);
        t2 t2Var = (t2) x2Var;
        boolean z2 = t2Var.f26260e;
        Map map = t2Var.f26261f;
        String str = t2Var.b;
        Float f4 = t2Var.f26259d;
        Float f5 = t2Var.f26258c;
        if (f5 == null && f4 == null) {
            Integer numValueOf4 = i2 <= 0 ? null : Integer.valueOf(i2);
            Integer numValueOf5 = i3 <= 0 ? null : Integer.valueOf(i3);
            str.getClass();
            iVar.b.a(str, numValueOf4, numValueOf5, map);
        }
        if (f5 == null) {
            i0Var3.j0(-1821685020);
            i0Var3.s(false);
            fValueOf3 = null;
        } else {
            i0Var3.j0(-1821685019);
            float fFloatValue3 = f5.floatValue();
            if (z2) {
                i0Var3.j0(-1233066180);
                fFloatValue3 = d(fFloatValue3, i0Var3);
            } else {
                i0Var3.j0(-1233065738);
            }
            i0Var3.s(false);
            i0Var3.s(false);
            fValueOf3 = Float.valueOf(fFloatValue3);
        }
        Integer numValueOf6 = fValueOf3 != null ? Integer.valueOf((int) fValueOf3.floatValue()) : null;
        if (f4 == null) {
            i0Var3.j0(-1821530268);
            i0Var3.s(false);
            fValueOf4 = null;
        } else {
            i0Var3.j0(-1821530267);
            float fFloatValue4 = f4.floatValue();
            if (z2) {
                i0Var3.j0(679881853);
                fFloatValue4 = d(fFloatValue4, i0Var3);
            } else {
                i0Var3.j0(679882295);
            }
            i0Var3.s(false);
            i0Var3.s(false);
            fValueOf4 = Float.valueOf(fFloatValue4);
        }
        Integer numValueOf7 = fValueOf4 != null ? Integer.valueOf((int) fValueOf4.floatValue()) : null;
        str.getClass();
        String strA2 = iVar.b.a(str, numValueOf6, numValueOf7, map);
        i0Var3.s(false);
        return strA2;
    }

    public final in.swiggy.android.nux.fragments.b c(s4 s4Var, int i2, int i3, androidx.compose.runtime.m mVar) {
        s4Var.getClass();
        if (s4Var.equals(q4.INSTANCE)) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-1802129558);
            i0Var.s(false);
            return com.swiggy.android.dw.renderer.compose.utils.res.g.b;
        }
        if (s4Var.equals(r4.INSTANCE)) {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-1802126674);
            i0Var2.s(false);
            return com.swiggy.android.dw.renderer.compose.utils.res.h.b;
        }
        if (s4Var instanceof p4) {
            i0 i0Var3 = (i0) mVar;
            i0Var3.j0(-1802122683);
            com.swiggy.android.dw.renderer.compose.utils.res.f fVar = new com.swiggy.android.dw.renderer.compose.utils.res.f(b(((p4) s4Var).b, i2, i3, i0Var3, 0));
            i0Var3.s(false);
            return fVar;
        }
        if (!(s4Var instanceof l4)) {
            throw w.y(-1802130860, (i0) mVar, false);
        }
        i0 i0Var4 = (i0) mVar;
        i0Var4.j0(-1802114254);
        i0Var4.s(false);
        return new com.swiggy.android.dw.renderer.compose.utils.res.e(((l4) s4Var).b);
    }
}

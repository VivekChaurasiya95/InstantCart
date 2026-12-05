package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.l0;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.o;
import androidx.compose.ui.node.v;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.model.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends p implements androidx.compose.ui.node.h, o, v {
    public final l o;
    public final boolean p;
    public final float q;
    public final d0 r;
    public final Function0 s;
    public androidx.browser.customtabs.d t;
    public float u;
    public boolean w;
    public c y;
    public e z;
    public long v = 0;
    public final l0 x = new l0();

    public a(l lVar, boolean z, float f2, d0 d0Var, Function0 function0) {
        this.o = lVar;
        this.p = z;
        this.q = f2;
        this.r = d0Var;
        this.s = function0;
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        n.w(O0(), null, null, new RippleNode$onAttach$1(this, null), 3);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        c cVar = this.y;
        if (cVar != null) {
            this.z = null;
            k.f(this);
            d dVar = cVar.f5949d;
            e eVar = (e) dVar.f5951a.get(this);
            if (eVar != null) {
                eVar.c();
                LinkedHashMap linkedHashMap = dVar.f5951a;
                e eVar2 = (e) linkedHashMap.get(this);
                if (eVar2 != null) {
                }
                linkedHashMap.remove(this);
                cVar.f5948c.add(eVar);
            }
        }
    }

    @Override // androidx.compose.ui.node.v, androidx.compose.ui.node.x0
    public final void a(long j2) {
        float fV0;
        this.w = true;
        androidx.compose.ui.unit.d dVar = k.j(this).z;
        this.v = com.facebook.appevents.cloudbridge.c.g0(j2);
        float f2 = this.q;
        if (Float.isNaN(f2)) {
            long j3 = this.v;
            fV0 = androidx.compose.ui.geometry.b.c(androidx.transition.h.m(androidx.compose.ui.geometry.e.d(j3), androidx.compose.ui.geometry.e.b(j3))) / 2.0f;
            if (this.p) {
                fV0 += dVar.v0(10.0f);
            }
        } else {
            fV0 = dVar.v0(f2);
        }
        this.u = fV0;
        l0 l0Var = this.x;
        Object[] objArr = l0Var.f2162a;
        int i2 = l0Var.b;
        for (int i3 = 0; i3 < i2; i3++) {
            a1((androidx.compose.foundation.interaction.p) objArr[i3]);
        }
        l0Var.d();
    }

    public final void a1(androidx.compose.foundation.interaction.p pVar) {
        e eVar;
        if (!(pVar instanceof androidx.compose.foundation.interaction.n)) {
            if (pVar instanceof androidx.compose.foundation.interaction.o) {
                e eVar2 = this.z;
                if (eVar2 != null) {
                    eVar2.d();
                    return;
                }
                return;
            }
            if (!(pVar instanceof m) || (eVar = this.z) == null) {
                return;
            }
            eVar.d();
            return;
        }
        androidx.compose.foundation.interaction.n nVar = (androidx.compose.foundation.interaction.n) pVar;
        long j2 = this.v;
        float f2 = this.u;
        c cVar = this.y;
        if (cVar == null) {
            Object obj = (View) c0.a(this, AndroidCompositionLocals_androidKt.f7936f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.m(obj, "Couldn't find a valid parent for ", ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"));
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    c cVar2 = new c(viewGroup.getContext());
                    viewGroup.addView(cVar2);
                    cVar = cVar2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt instanceof c) {
                        cVar = (c) childAt;
                        break;
                    }
                    i2++;
                }
            }
            this.y = cVar;
        }
        ArrayList arrayList = cVar.b;
        d dVar = cVar.f5949d;
        LinkedHashMap linkedHashMap = dVar.f5951a;
        LinkedHashMap linkedHashMap2 = dVar.f5951a;
        LinkedHashMap linkedHashMap3 = dVar.b;
        e eVar3 = (e) linkedHashMap.get(this);
        if (eVar3 == null) {
            ArrayList arrayList2 = cVar.f5948c;
            arrayList2.getClass();
            eVar3 = (e) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (eVar3 == null) {
                if (cVar.f5950e > a0.i(arrayList)) {
                    eVar3 = new e(cVar.getContext());
                    cVar.addView(eVar3);
                    arrayList.add(eVar3);
                } else {
                    eVar3 = (e) arrayList.get(cVar.f5950e);
                    a aVar = (a) linkedHashMap3.get(eVar3);
                    if (aVar != null) {
                        aVar.z = null;
                        k.f(aVar);
                        e eVar4 = (e) linkedHashMap2.get(aVar);
                        if (eVar4 != null) {
                        }
                        linkedHashMap2.remove(aVar);
                        eVar3.c();
                    }
                }
                int i3 = cVar.f5950e;
                if (i3 < cVar.f5947a - 1) {
                    cVar.f5950e = i3 + 1;
                } else {
                    cVar.f5950e = 0;
                }
            }
            linkedHashMap2.put(this, eVar3);
            linkedHashMap3.put(eVar3, this);
        }
        e eVar5 = eVar3;
        eVar5.b(nVar, this.p, j2, kotlin.math.c.b(f2), this.r.a(), ((b) this.s.invoke()).f5946d, new androidx.activity.e(this, 18));
        this.z = eVar5;
        k.f(this);
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        h0Var.a();
        androidx.browser.customtabs.d dVar = this.t;
        if (dVar != null) {
            float f2 = this.u;
            long jA = this.r.a();
            float fFloatValue = ((Number) ((androidx.compose.animation.core.b) dVar.f897d).d()).floatValue();
            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                long jC = androidx.compose.ui.graphics.a0.c(fFloatValue, jA, 14);
                if (dVar.b) {
                    float fD = androidx.compose.ui.geometry.e.d(bVar.h());
                    float fB = androidx.compose.ui.geometry.e.b(bVar.h());
                    z zVar = bVar.b;
                    long jY = zVar.y();
                    zVar.k().save();
                    try {
                        ((androidx.appcompat.app.v) zVar.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD, fB, 1);
                        androidx.compose.ui.graphics.drawscope.d.I(h0Var, jC, f2, 0L, null, 124);
                        w.C(zVar, jY);
                    } catch (Throwable th) {
                        w.C(zVar, jY);
                        throw th;
                    }
                } else {
                    androidx.compose.ui.graphics.drawscope.d.I(h0Var, jC, f2, 0L, null, 124);
                }
            }
        }
        y yVarK = bVar.b.k();
        e eVar = this.z;
        if (eVar != null) {
            eVar.e(this.v, kotlin.math.c.b(this.u), this.r.a(), ((b) this.s.invoke()).f5946d);
            eVar.draw(androidx.compose.ui.graphics.d.a(yVarK));
        }
    }
}

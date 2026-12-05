package androidx.compose.animation;

import androidx.compose.runtime.f2;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements l0, f2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.graphics.l f2881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y0 f2882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u0 f2883l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2873a = androidx.compose.runtime.t.p(Boolean.FALSE);
    public final q2 b = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2874c = androidx.compose.runtime.t.p(Boolean.TRUE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2884m = androidx.compose.runtime.t.p(null);

    public y0(x0 x0Var, r rVar, d1 d1Var, boolean z, h1 h1Var, e1 e1Var) {
        this.f2875d = androidx.compose.runtime.t.p(x0Var);
        this.f2876e = androidx.compose.runtime.t.p(rVar);
        this.f2877f = androidx.compose.runtime.t.p(d1Var);
        this.f2878g = androidx.compose.runtime.t.p(Boolean.valueOf(z));
        this.f2879h = androidx.compose.runtime.t.p(h1Var);
        this.f2880i = androidx.compose.runtime.t.p(e1Var);
    }

    @Override // androidx.compose.animation.l0
    public final float a() {
        return this.b.i();
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        g1 g1Var = e().b;
        x0 x0VarE = e();
        ((w2) x0VarE.f2857d).setValue(CollectionsKt.k0(this, x0VarE.b()));
        x0VarE.e();
        g1Var.g();
        SnapshotStateList snapshotStateList = g1Var.f2719h;
        ListIterator listIterator = snapshotStateList.listIterator();
        int i2 = 0;
        while (true) {
            androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
            if (!yVar.hasNext()) {
                i2 = -1;
                break;
            }
            l0 l0Var = (l0) yVar.next();
            y0 y0Var = l0Var instanceof y0 ? (y0) l0Var : null;
            if (Intrinsics.e(y0Var != null ? y0Var.e() : null, e())) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == snapshotStateList.size() - 1 || i2 == -1) {
            snapshotStateList.add(this);
        } else {
            snapshotStateList.add(i2 + 1, this);
        }
        e().f2856c.b();
    }

    @Override // androidx.compose.animation.l0
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        androidx.compose.ui.geometry.c cVarC;
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        androidx.compose.ui.graphics.layer.b bVar2 = (androidx.compose.ui.graphics.layer.b) ((w2) this.f2884m).getValue();
        if (bVar2 == null || (cVarC = e().f2856c.a().c()) == null || !i()) {
            return;
        }
        long jD = cVarC.d();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        androidx.compose.ui.graphics.l lVar = this.f2881j;
        if (lVar == null) {
            ((androidx.appcompat.app.v) bVar.b.b).B(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                com.facebook.appevents.internal.e.o(h0Var, bVar2);
                return;
            } finally {
                ((androidx.appcompat.app.v) bVar.b.b).B(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
        androidx.work.impl.model.z zVar = bVar.b;
        long jY = zVar.y();
        zVar.k().save();
        try {
            ((androidx.work.impl.model.z) ((androidx.appcompat.app.v) zVar.b).b).k().b(lVar);
            ((androidx.appcompat.app.v) bVar.b.b).B(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                com.facebook.appevents.internal.e.o(h0Var, bVar2);
                ((androidx.appcompat.app.v) bVar.b.b).B(-fIntBitsToFloat, -fIntBitsToFloat2);
                defpackage.w.C(zVar, jY);
            } catch (Throwable th) {
                ((androidx.appcompat.app.v) bVar.b.b).B(-fIntBitsToFloat, -fIntBitsToFloat2);
                throw th;
            }
        } catch (Throwable th2) {
            defpackage.w.C(zVar, jY);
            throw th2;
        }
    }

    public final r d() {
        return (r) ((w2) this.f2876e).getValue();
    }

    public final x0 e() {
        return (x0) ((w2) this.f2875d).getValue();
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        g1 g1Var = e().b;
        x0 x0VarE = e();
        ((w2) x0VarE.f2857d).setValue(CollectionsKt.h0(x0VarE.b(), this));
        ((w2) x0VarE.f2858e).setValue(CollectionsKt.h0(x0VarE.c(), this));
        x0VarE.e();
        g1Var.g();
        g1Var.f2719h.remove(this);
        if (x0VarE.b().isEmpty()) {
            kotlinx.coroutines.n.w(x0VarE.b.b, null, null, new SharedTransitionScopeImpl$onEntryRemoved$2$1(x0VarE, this, null), 3);
        }
        e().f2856c.b();
    }

    public final boolean h() {
        if (d().b()) {
            return true;
        }
        return (e().f2856c.a().d() && !e().f2856c.a().b()) || !((Boolean) ((w2) this.f2878g).getValue()).booleanValue();
    }

    public final boolean i() {
        return h() && e().f2856c.a().d() && j() && ((Boolean) ((w2) this.f2874c).getValue()).booleanValue() && e().b.c();
    }

    public final boolean j() {
        e1 e1Var = (e1) ((w2) this.f2880i).getValue();
        if (!((Boolean) ((w2) this.f2873a).getValue()).booleanValue()) {
            return false;
        }
        ((a1) ((w2) e1Var.b).getValue()).getClass();
        return true;
    }
}

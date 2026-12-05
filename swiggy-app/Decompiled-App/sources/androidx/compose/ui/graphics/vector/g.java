package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b0 {
    public androidx.compose.ui.graphics.w b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.ui.graphics.w f7323g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7327k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7329m;
    public boolean p;
    public androidx.compose.ui.graphics.drawscope.h q;
    public final androidx.compose.ui.graphics.l r;
    public androidx.compose.ui.graphics.l s;
    public androidx.compose.ui.graphics.l t;
    public final Lazy u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7319c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f7320d = i0.f7348a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7321e = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7324h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7325i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7326j = 4.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7328l = 1.0f;
    public boolean n = true;
    public boolean o = true;

    public g() {
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        this.r = lVarA;
        this.s = lVarA;
        this.u = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) PathComponent$pathMeasure$2.b);
    }

    @Override // androidx.compose.ui.graphics.vector.b0
    public final void a(androidx.compose.ui.graphics.drawscope.d dVar) {
        androidx.compose.ui.graphics.drawscope.h hVar;
        if (this.n) {
            m0.h(this.f7320d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        androidx.compose.ui.graphics.w wVar = this.b;
        if (wVar != null) {
            androidx.compose.ui.graphics.drawscope.d.i0(dVar, this.s, wVar, this.f7319c, null, 56);
        }
        androidx.compose.ui.graphics.w wVar2 = this.f7323g;
        if (wVar2 != null) {
            androidx.compose.ui.graphics.drawscope.h hVar2 = this.q;
            if (this.o || hVar2 == null) {
                androidx.compose.ui.graphics.drawscope.h hVar3 = new androidx.compose.ui.graphics.drawscope.h(this.f7322f, this.f7326j, this.f7324h, this.f7325i, null, 16);
                this.q = hVar3;
                this.o = false;
                hVar = hVar3;
            } else {
                hVar = hVar2;
            }
            androidx.compose.ui.graphics.drawscope.d.i0(dVar, this.s, wVar2, this.f7321e, hVar, 48);
        }
    }

    public final void e() {
        float f2 = this.f7327k;
        androidx.compose.ui.graphics.l lVar = this.r;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.f7328l == 1.0f) {
            this.s = lVar;
            return;
        }
        if (Intrinsics.e(this.s, lVar)) {
            this.s = androidx.compose.ui.graphics.p.a();
        } else {
            int i2 = this.s.f7125a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.f7125a.rewind();
            this.s.m(i2);
        }
        Lazy lazy = this.u;
        ((androidx.compose.ui.graphics.n) lazy.getF87262a()).c(lVar);
        float fA = ((androidx.compose.ui.graphics.n) lazy.getF87262a()).a();
        float f3 = this.f7327k;
        float f4 = this.f7329m;
        float f5 = ((f3 + f4) % 1.0f) * fA;
        float f6 = ((this.f7328l + f4) % 1.0f) * fA;
        if (f5 <= f6) {
            ((androidx.compose.ui.graphics.n) lazy.getF87262a()).b(f5, f6, this.s);
            return;
        }
        androidx.compose.ui.graphics.l lVarA = this.t;
        if (lVarA == null) {
            lVarA = androidx.compose.ui.graphics.p.a();
            this.t = lVarA;
        }
        lVarA.l();
        ((androidx.compose.ui.graphics.n) lazy.getF87262a()).b(f5, fA, lVarA);
        this.s.a(lVarA, 0L);
        lVarA.l();
        ((androidx.compose.ui.graphics.n) lazy.getF87262a()).b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, lVarA);
        this.s.a(lVarA, 0L);
    }

    public final String toString() {
        return this.r.toString();
    }
}

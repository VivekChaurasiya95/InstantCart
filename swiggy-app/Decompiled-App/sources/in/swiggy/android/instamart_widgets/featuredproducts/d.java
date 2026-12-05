package in.swiggy.android.instamart_widgets.featuredproducts;

import androidx.databinding.ObservableBoolean;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commons.utils.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f54537a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f54538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f54539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f54540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f54541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f54542g = kotlinx.coroutines.flow.i.a(Boolean.TRUE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f54543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f54544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f54545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.databinding.b f54546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f54547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f54548m;
    public u1 n;
    public boolean o;
    public Integer p;
    public r q;
    public c r;
    public boolean s;

    public d(g gVar, boolean z, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, g gVar2, g gVar3) {
        this.f54537a = gVar;
        this.b = z;
        this.f54538c = observableBoolean;
        this.f54539d = observableBoolean2;
        this.f54540e = gVar2;
        this.f54541f = gVar3;
        Boolean bool = Boolean.FALSE;
        this.f54543h = kotlinx.coroutines.flow.i.a(bool);
        this.f54544i = kotlinx.coroutines.flow.i.a(0);
        this.f54545j = kotlinx.coroutines.flow.i.a(bool);
    }

    public final void a(in.swiggy.android.mxn.feature.dynamicwidget.e eVar) {
        if (this.o) {
            if (eVar == null && (eVar = this.f54540e.b.z()) == null) {
                return;
            }
            if (!b()) {
                e(eVar, 0);
                g();
                return;
            }
            if (this.r == null) {
                try {
                    in.swiggy.android.mxn.feature.dynamicwidget.h hVar = eVar.C0;
                    if (hVar == null) {
                        Intrinsics.l("dwVideoRequirementsProvider");
                        throw null;
                    }
                    r rVar = hVar.f58803a;
                    c cVar = new c(this);
                    this.r = cVar;
                    this.q = rVar;
                    rVar.W(cVar);
                } catch (Throwable th) {
                    this.r = null;
                    this.q = null;
                    w.i("FPDwVideo", "DW player listener attach failed", th);
                }
            }
            e(eVar, ((Number) this.f54544i.getValue()).intValue());
        }
    }

    public final boolean b() {
        return ((Boolean) this.f54543h.getValue()).booleanValue() && ((Boolean) this.f54542g.getValue()).booleanValue() && ((Boolean) this.f54545j.getValue()).booleanValue() && ((Number) this.f54544i.getValue()).intValue() > 0;
    }

    public final void c() {
        this.f54539d.f(this.f54538c.b && ((Boolean) this.f54542g.getValue()).booleanValue());
    }

    public final void d(in.swiggy.android.mxn.feature.dynamicwidget.e eVar) {
        this.o = true;
        this.f54547l = b() ? 100 : 0;
        if (((Boolean) this.f54543h.getValue()).booleanValue()) {
            eVar.C1(true);
        }
        a(eVar);
    }

    public final void e(in.swiggy.android.mxn.feature.dynamicwidget.e eVar, int i2) {
        Integer num = this.p;
        if (num != null && num.intValue() == i2) {
            return;
        }
        this.p = Integer.valueOf(i2);
        eVar.T = i2 > 0;
        eVar.U = kotlin.ranges.r.d(i2, 0, 100);
        eVar.X0();
    }

    public final void f(int i2) {
        int iD = kotlin.ranges.r.d(i2, 0, 100);
        q0 q0Var = this.f54544i;
        if (((Number) q0Var.getValue()).intValue() == iD) {
            return;
        }
        Integer numValueOf = Integer.valueOf(iD);
        q0Var.getClass();
        q0Var.l(null, numValueOf);
    }

    public final void g() {
        c cVar = this.r;
        if (cVar != null) {
            try {
                r rVar = this.q;
                if (rVar != null) {
                    rVar.l(cVar);
                }
            } catch (Throwable th) {
                w.i("FPDwVideo", "DW player listener detach failed", th);
            }
        }
        this.r = null;
        this.q = null;
    }
}

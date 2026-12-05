package in.swiggy.android.food.utils;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.discovery.overlay.OverlayState;
import in.swiggy.android.food.pageviewmodels.s;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f51105a;
    public final in.swiggy.android.discovery.overlay.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.food.pageviewmodels.e f51107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f51108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f51109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f51110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f51111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f51112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f51113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.food.pageviewmodels.d f51114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f51115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f51116m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean t;
    public in.swiggy.android.composer.common.m u;
    public ObservableBoolean v;
    public ObservableBoolean w;

    public m(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.overlay.a aVar, boolean z, in.swiggy.android.food.pageviewmodels.e eVar, s sVar, s sVar2, s sVar3, s sVar4, s sVar5, s sVar6, in.swiggy.android.food.pageviewmodels.d dVar) {
        kVar.getClass();
        aVar.getClass();
        this.f51105a = kVar;
        this.b = aVar;
        this.f51106c = z;
        this.f51107d = eVar;
        this.f51108e = sVar;
        this.f51109f = sVar2;
        this.f51110g = sVar3;
        this.f51111h = sVar4;
        this.f51112i = sVar5;
        this.f51113j = sVar6;
        this.f51114k = dVar;
        this.f51115l = new ObservableBoolean(false);
        this.f51116m = new ObservableInt(0);
        this.s = -1;
    }

    public final void a() {
        if (this.n && this.f51115l.b) {
            this.r = true;
        }
    }

    public final int b() {
        if (!((Boolean) this.f51108e.invoke()).booleanValue() || this.f51115l.b) {
            return 0;
        }
        return ((Number) this.f51112i.invoke()).intValue();
    }

    public final void c(boolean z) {
        s sVar = this.f51113j;
        in.swiggy.android.discovery.overlay.a aVar = this.b;
        boolean z2 = this.f51106c;
        if (!z2) {
            sVar.invoke();
            aVar.a(z);
            return;
        }
        if (!z || !this.n || !this.f51115l.b || !((Boolean) this.f51110g.invoke()).booleanValue()) {
            if (!z) {
                this.p = false;
            }
            sVar.invoke();
            aVar.a(z);
            return;
        }
        this.p = true;
        if (!z2 || this.q) {
            return;
        }
        this.q = true;
        this.f51107d.invoke(Boolean.TRUE, Boolean.FALSE);
    }

    public final void d(int i2, int i3) {
        if (!((Boolean) this.f51108e.invoke()).booleanValue() || !this.n) {
            h(false);
            return;
        }
        if (!((Boolean) this.f51110g.invoke()).booleanValue()) {
            if (j()) {
                i();
            }
        } else {
            if (i2 <= 0 || !this.o || i3 <= this.s) {
                return;
            }
            this.o = false;
            this.f51115l.f(true);
        }
    }

    public final boolean e() {
        return this.f51106c;
    }

    public final boolean f() {
        return this.q;
    }

    public final void g() {
        if (((Boolean) this.f51108e.invoke()).booleanValue() && this.n && !this.f51115l.b) {
            this.o = true;
            this.s = ((Number) this.f51111h.invoke()).intValue();
        }
    }

    public final void h(boolean z) {
        if (this.q) {
            this.q = false;
            this.f51107d.invoke(Boolean.FALSE, Boolean.valueOf(z));
        }
        this.o = false;
        this.p = false;
        this.r = false;
        this.s = -1;
        this.f51115l.f(false);
    }

    public final void i() {
        boolean z = this.f51106c;
        in.swiggy.android.discovery.overlay.a aVar = this.b;
        boolean z2 = z && this.n && this.f51115l.b && (this.p || aVar.b == OverlayState.HIDDEN);
        h(z2);
        if (z2) {
            this.f51113j.invoke();
            in.swiggy.android.discovery.overlay.a.b(aVar);
        }
    }

    public final boolean j() {
        if (!this.f51115l.b) {
            return true;
        }
        if (this.r) {
            return false;
        }
        return this.s == -1 || ((Number) this.f51111h.invoke()).intValue() <= this.s;
    }

    public final void k(boolean z) {
        this.n = z;
        this.f51114k.invoke(Boolean.valueOf(z));
        if (!z) {
            h(false);
        } else if (((Boolean) this.f51110g.invoke()).booleanValue()) {
            g();
        }
    }

    public final void l() {
        this.f51116m.f((((Boolean) this.f51109f.invoke()).booleanValue() && ((Boolean) this.f51108e.invoke()).booleanValue() && !this.f51115l.b) ? this.f51105a.n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : 0);
    }
}

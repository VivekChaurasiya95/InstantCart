package in.swiggy.android.mxn.grid.nativemxn;

import android.os.Handler;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.rv.c f59466a;
    public final in.swiggy.android.widget.instamart.grid.viewModel.section.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59467c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f59469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f59470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f59471g;

    public k(in.swiggy.android.listingkit.rv.c cVar, in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar) {
        this.f59466a = cVar;
        this.b = gVar;
        cVar.n = new in.swiggy.android.menupage.service.a(this, 16);
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void a() {
        this.f59467c = true;
        j(100);
        this.f59466a.k();
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final in.swiggy.android.listingkit.rv.b b() {
        return this.f59466a;
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void c() {
        this.f59467c = false;
        j(0);
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void d() {
        long jQ0;
        if (this.f59471g) {
            return;
        }
        this.f59471g = true;
        in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar = this.b;
        if (gVar != null) {
            gVar.x = false;
            in.swiggy.android.widget.instamart.item.autoplay.b bVar = gVar.s;
            in.swiggy.android.widget.instamart.item.autoplay.a aVar = bVar.x;
            in.swiggy.android.commonsui.exoplayerpool.c cVar = bVar.f73739a;
            bVar.f73750m = true;
            bVar.v = false;
            bVar.u = false;
            Handler handler = bVar.w;
            handler.removeCallbacks(bVar.z);
            bVar.q = false;
            handler.removeCallbacks(bVar.y);
            int i2 = bVar.f73742e;
            if (i2 < 0) {
                bVar.g();
                bVar.f73748k = false;
                bVar.n = -1;
                bVar.p = false;
                handler.removeCallbacks(aVar);
                bVar.f73741d = null;
                cVar.c(bVar);
                cVar.e(bVar);
                return;
            }
            bVar.r = i2;
            in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d dVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d) CollectionsKt.W(i2, bVar.f73740c);
            bVar.s = dVar != null ? dVar.M0() : null;
            com.google.android.exoplayer2.r rVar = bVar.f73741d;
            if (rVar != null) {
                jQ0 = rVar.q0();
                if (jQ0 < 0) {
                    jQ0 = 0;
                }
            } else {
                jQ0 = -1;
            }
            bVar.t = jQ0;
            bVar.f73748k = false;
            bVar.j();
            bVar.f73742e = -1;
            bVar.f73741d = null;
            bVar.n = -1;
            bVar.p = false;
            handler.removeCallbacks(aVar);
            cVar.c(bVar);
            cVar.e(bVar);
        }
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final boolean e() {
        return this.b != null;
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void f(int i2) {
        this.f59468d = i2;
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void g() {
        this.f59471g = false;
        in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar = this.b;
        if (gVar != null) {
            gVar.x = false;
            in.swiggy.android.widget.instamart.item.autoplay.b bVar = gVar.s;
            bVar.f73750m = false;
            bVar.q = true;
            Handler handler = bVar.w;
            in.swiggy.android.widget.instamart.item.autoplay.a aVar = bVar.y;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, 500L);
        }
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void h(int i2) {
        if (this.f59467c) {
            if (i2 == 100 && this.f59468d < 100) {
                i2 = 0;
            }
            j(i2);
            this.f59466a.k();
        }
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.f
    public final void i(int i2) {
        Integer num = this.f59470f;
        if (num != null && num.intValue() == i2) {
            return;
        }
        this.f59470f = Integer.valueOf(i2);
        in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar = this.b;
        if (gVar != null) {
            gVar.x = false;
            in.swiggy.android.widget.instamart.item.autoplay.b bVar = gVar.s;
            bVar.getClass();
            if (i2 == 0) {
                bVar.f73746i = false;
                if (bVar.f73747j == 100) {
                    bVar.d();
                    bVar.q();
                    return;
                }
                return;
            }
            if (i2 == 1 || i2 == 2) {
                bVar.f73746i = true;
                if (bVar.f73747j != 100 || bVar.f73742e < 0) {
                    return;
                }
                bVar.m();
            }
        }
    }

    public final void j(int i2) {
        Integer num = this.f59469e;
        if (num != null && num.intValue() == i2) {
            return;
        }
        this.f59469e = Integer.valueOf(i2);
        this.f59466a.b = i2;
        in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar = this.b;
        if (gVar != null) {
            gVar.x = false;
            if (i2 == 100 && gVar.z == null) {
                gVar.c();
            }
            in.swiggy.android.widget.instamart.item.autoplay.b bVar = gVar.s;
            if (i2 == 0) {
                bVar.f73747j = 0;
                bVar.v = true;
                boolean z = bVar.u;
                if (z) {
                    return;
                }
                if (bVar.f73742e >= 0 || bVar.f73741d != null || bVar.f73748k) {
                    bVar.h();
                    return;
                }
                bVar.v = true;
                if (z) {
                    return;
                }
                bVar.u = true;
                bVar.w.postDelayed(bVar.z, 300L);
                return;
            }
            if (i2 != bVar.f73747j || bVar.v || bVar.u || (i2 == 100 && bVar.f73749l && !bVar.f73746i)) {
                bVar.v = false;
                boolean z2 = bVar.u;
                if (z2) {
                    bVar.v = false;
                    if (z2) {
                        bVar.u = false;
                        bVar.w.removeCallbacks(bVar.z);
                    }
                }
                bVar.f73747j = i2;
                if (i2 != 100 || !bVar.f73749l) {
                    if (i2 == 100) {
                        bVar.d();
                    }
                } else {
                    bVar.f73749l = false;
                    if (bVar.f73746i) {
                        return;
                    }
                    bVar.n();
                }
            }
        }
    }
}

package in.swiggy.android.feature.home.viewmodel;

import in.swiggy.android.commonapp.f;
import in.swiggy.android.commons.utils.contextservice.b;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49089a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f49091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f49092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f49094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f49095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f49096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f49097j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f49098k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f49099l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.feature.listing.decorations.a f49100m;
    public final ArrayList n;
    public final ArrayList o;

    public a(c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        j jVar = ((b) cVar).b;
        int iD = jVar.d();
        int iC = ((jVar.c() - kVar.n(f.default_status_bar_height)) - kVar.n(f.action_bar_size)) - kVar.n(g.bottom_bar_height);
        this.f49089a = iC;
        int iN = kVar.n(g.dimen_16dp);
        int i2 = iD - (iN * 2);
        this.b = i2;
        int i3 = (int) (i2 * 0.342f);
        this.f49090c = i3;
        this.f49091d = new ArrayList();
        this.f49093f = kVar.n(g.dimen_96dp);
        int iD2 = jVar.d() - (iN * 4);
        this.f49095h = iD2;
        this.f49096i = (int) (((double) iD2) / 1.952d);
        this.f49097j = new ArrayList();
        this.f49098k = 2;
        this.f49099l = i2 / 2;
        int i4 = g.dimen_16dp;
        this.f49100m = new in.swiggy.android.feature.listing.decorations.a(kVar, i4, i4, g.dimen_12dp);
        this.n = new ArrayList();
        this.o = new ArrayList();
        int iN2 = (i3 * 2) + kVar.n(g.dimen_80dp) + (kVar.n(g.dimen_16dp) * 2) + kVar.n(g.dimen_8dp);
        int i5 = 0;
        this.f49092e = iC - iN2 > 0;
        int iN3 = (iD - kVar.n(g.dimen_16dp)) / kVar.n(g.dimen_92dp);
        if (iN3 >= 0) {
            int i6 = 0;
            while (true) {
                this.f49091d.add(Integer.valueOf(i6));
                this.n.add(new in.swiggy.android.feature.listing.viewmodel.b());
                if (i6 == iN3) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.f49094g = (this.f49089a - iN2) - this.f49093f > 0;
        int i7 = this.f49098k;
        if (i7 < 0) {
            return;
        }
        while (true) {
            this.f49097j.add(Integer.valueOf(i5));
            this.o.add(new in.swiggy.android.feature.listing.viewmodel.a(this.f49095h, this.f49096i));
            if (i5 == i7) {
                return;
            } else {
                i5++;
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}

package in.swiggy.android.widget.instamart.item.autoplay;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.databinding.ObservableBoolean;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.android.commonsui.exoplayerpool.c;
import in.swiggy.android.widget.instamart.grid.viewModel.section.f;
import in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.commonsui.exoplayerpool.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f73739a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f73740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f73741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f73743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f73744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f73745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f73747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f73748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f73749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f73750m;
    public int n;
    public long o;
    public boolean p;
    public boolean q;
    public int r;
    public String s;
    public long t;
    public boolean u;
    public boolean v;
    public final Handler w;
    public final a x;
    public final a y;
    public final a z;

    /* JADX WARN: Type inference failed for: r3v5, types: [in.swiggy.android.widget.instamart.item.autoplay.a] */
    /* JADX WARN: Type inference failed for: r3v6, types: [in.swiggy.android.widget.instamart.item.autoplay.a] */
    /* JADX WARN: Type inference failed for: r3v7, types: [in.swiggy.android.widget.instamart.item.autoplay.a] */
    public b(c cVar, f fVar) {
        cVar.getClass();
        this.f73739a = cVar;
        this.b = fVar;
        this.f73740c = EmptyList.f87280a;
        this.f73742e = -1;
        this.f73743f = new LinkedHashSet();
        this.f73744g = new LinkedHashSet();
        this.f73747j = 100;
        this.n = -1;
        this.o = -400L;
        this.r = -1;
        this.t = -1L;
        this.w = new Handler(Looper.getMainLooper());
        final int i2 = 0;
        this.x = new Runnable(this) { // from class: in.swiggy.android.widget.instamart.item.autoplay.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                int i4 = i2;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        bVar.p = false;
                        bVar.d();
                        break;
                    case 1:
                        bVar.q = false;
                        LinkedHashSet linkedHashSet = bVar.f73743f;
                        if (bVar.f() && (i3 = bVar.r) >= 0) {
                            d dVar = (d) CollectionsKt.W(i3, bVar.f73740c);
                            if (dVar == null) {
                                bVar.g();
                            } else {
                                String str = bVar.s;
                                String strM0 = dVar.M0();
                                if ((str != null && !Intrinsics.e(strM0, str)) || !bVar.f73744g.contains(Integer.valueOf(i3)) || linkedHashSet.contains(Integer.valueOf(i3))) {
                                    bVar.g();
                                } else if (dVar.P0()) {
                                    bVar.o(i3);
                                } else {
                                    bVar.g();
                                    linkedHashSet.add(Integer.valueOf(i3));
                                }
                            }
                        }
                        bVar.d();
                        bVar.q();
                        break;
                    default:
                        bVar.u = false;
                        if (bVar.v) {
                            bVar.h();
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.y = new Runnable(this) { // from class: in.swiggy.android.widget.instamart.item.autoplay.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4;
                int i5 = i3;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        bVar.p = false;
                        bVar.d();
                        break;
                    case 1:
                        bVar.q = false;
                        LinkedHashSet linkedHashSet = bVar.f73743f;
                        if (bVar.f() && (i4 = bVar.r) >= 0) {
                            d dVar = (d) CollectionsKt.W(i4, bVar.f73740c);
                            if (dVar == null) {
                                bVar.g();
                            } else {
                                String str = bVar.s;
                                String strM0 = dVar.M0();
                                if ((str != null && !Intrinsics.e(strM0, str)) || !bVar.f73744g.contains(Integer.valueOf(i4)) || linkedHashSet.contains(Integer.valueOf(i4))) {
                                    bVar.g();
                                } else if (dVar.P0()) {
                                    bVar.o(i4);
                                } else {
                                    bVar.g();
                                    linkedHashSet.add(Integer.valueOf(i4));
                                }
                            }
                        }
                        bVar.d();
                        bVar.q();
                        break;
                    default:
                        bVar.u = false;
                        if (bVar.v) {
                            bVar.h();
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.z = new Runnable(this) { // from class: in.swiggy.android.widget.instamart.item.autoplay.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5;
                int i6 = i4;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        bVar.p = false;
                        bVar.d();
                        break;
                    case 1:
                        bVar.q = false;
                        LinkedHashSet linkedHashSet = bVar.f73743f;
                        if (bVar.f() && (i5 = bVar.r) >= 0) {
                            d dVar = (d) CollectionsKt.W(i5, bVar.f73740c);
                            if (dVar == null) {
                                bVar.g();
                            } else {
                                String str = bVar.s;
                                String strM0 = dVar.M0();
                                if ((str != null && !Intrinsics.e(strM0, str)) || !bVar.f73744g.contains(Integer.valueOf(i5)) || linkedHashSet.contains(Integer.valueOf(i5))) {
                                    bVar.g();
                                } else if (dVar.P0()) {
                                    bVar.o(i5);
                                } else {
                                    bVar.g();
                                    linkedHashSet.add(Integer.valueOf(i5));
                                }
                            }
                        }
                        bVar.d();
                        bVar.q();
                        break;
                    default:
                        bVar.u = false;
                        if (bVar.v) {
                            bVar.h();
                            break;
                        }
                        break;
                }
            }
        };
    }

    public final void b(d dVar, int i2) {
        if (i2 != this.r) {
            return;
        }
        String str = this.s;
        String strM0 = dVar.M0();
        if (str != null && !Intrinsics.e(strM0, str)) {
            g();
            return;
        }
        long j2 = this.t;
        g();
        if (j2 <= 0) {
            return;
        }
        ObservableBoolean observableBoolean = dVar.z;
        if (j2 <= 0) {
            observableBoolean.f(false);
            return;
        }
        dVar.H = Long.valueOf(j2);
        r rVar = dVar.G;
        if (rVar == null) {
            in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) dVar.D.b;
            rVar = aVar != null ? aVar.f74027a : null;
        }
        if ((rVar != null ? rVar.i() : null) != null) {
            dVar.I = true;
            dVar.J = true;
            observableBoolean.f(true);
            rVar.seekTo(j2);
            dVar.H = null;
        }
    }

    public final void d() {
        int i2 = this.n;
        if (i2 < 0 || !f()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.o;
        long j3 = jElapsedRealtime - j2;
        a aVar = this.x;
        Handler handler = this.w;
        if (j3 < 400) {
            if (this.p) {
                return;
            }
            long j4 = (j2 + 400) - jElapsedRealtime;
            if (j4 < 1) {
                j4 = 1;
            }
            this.p = true;
            handler.postDelayed(aVar, j4);
            return;
        }
        this.o = jElapsedRealtime;
        this.n = -1;
        this.p = false;
        handler.removeCallbacks(aVar);
        if (!this.f73744g.contains(Integer.valueOf(i2)) || this.f73743f.contains(Integer.valueOf(i2))) {
            p();
        } else {
            o(i2);
        }
    }

    public final boolean f() {
        return (!((Boolean) this.b.invoke()).booleanValue() || this.f73747j != 100 || this.v || this.f73745h || this.f73746i || this.f73749l || this.f73750m || this.q) ? false : true;
    }

    public final void g() {
        this.r = -1;
        this.s = null;
        this.t = -1L;
    }

    public final void h() {
        this.v = false;
        this.f73747j = 0;
        this.f73745h = false;
        if (!this.f73750m) {
            g();
        }
        i();
        this.f73748k = false;
        this.n = -1;
        this.p = false;
        this.w.removeCallbacks(this.x);
        this.f73741d = null;
        c cVar = this.f73739a;
        cVar.c(this);
        cVar.e(this);
    }

    public final void i() {
        this.f73749l = false;
        j();
        this.f73742e = -1;
    }

    public final void j() {
        d dVar = (d) CollectionsKt.W(this.f73742e, this.f73740c);
        if (dVar != null) {
            dVar.R0();
            dVar.z.f(false);
            in.swiggy.android.discovery.b.x(dVar.y, true);
        }
    }

    public final boolean k() {
        d dVar;
        int i2 = this.f73742e;
        if (i2 < 0 || (dVar = (d) CollectionsKt.W(i2, this.f73740c)) == null || dVar.P0()) {
            return true;
        }
        i();
        this.f73743f.add(Integer.valueOf(i2));
        return false;
    }

    public final void l(int i2) {
        int i3;
        d dVar;
        d();
        if (this.f73742e == -1 && f()) {
            p();
            return;
        }
        if (f() && (i3 = this.f73742e) >= 0 && i2 < i3 && !this.f73743f.contains(Integer.valueOf(i2)) && (dVar = (d) CollectionsKt.W(i2, this.f73740c)) != null && dVar.P0()) {
            i();
            o(i2);
        }
    }

    public final void m() {
        d dVar = (d) CollectionsKt.W(this.f73742e, this.f73740c);
        if (dVar != null) {
            in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) dVar.D.b;
            if (aVar != null) {
                aVar.f74027a.v(false);
            }
            dVar.z.f(false);
            in.swiggy.android.discovery.b.x(dVar.y, true);
        }
    }

    public final void n() {
        if (f()) {
            if (!k()) {
                p();
                return;
            }
            r rVar = this.f73741d;
            if (rVar == null) {
                if (this.f73748k) {
                    return;
                }
                this.f73748k = true;
                this.f73739a.f(this, ExoPlayerProvider$Priority.Default);
                return;
            }
            d dVar = (d) CollectionsKt.W(this.f73742e, this.f73740c);
            if (dVar == null) {
                return;
            }
            in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) dVar.D.b;
            if ((aVar != null ? aVar.f74027a : null) != rVar) {
                dVar.F0(rVar);
            } else if (aVar != null) {
                aVar.f74027a.v(true);
            }
        }
    }

    public final void o(int i2) {
        if (f()) {
            if (i2 == this.f73742e) {
                n();
                return;
            }
            d dVar = (d) CollectionsKt.W(i2, this.f73740c);
            if (dVar != null && !dVar.P0()) {
                this.f73743f.add(Integer.valueOf(i2));
                p();
                return;
            }
            j();
            this.f73742e = i2;
            r rVar = this.f73741d;
            if (rVar == null) {
                if (this.f73748k) {
                    return;
                }
                this.f73748k = true;
                this.f73739a.f(this, ExoPlayerProvider$Priority.Default);
                return;
            }
            d dVar2 = (d) CollectionsKt.W(i2, this.f73740c);
            if (dVar2 != null) {
                dVar2.F0(rVar);
                b(dVar2, this.f73742e);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(r rVar) {
        boolean z = this.f73748k;
        c cVar = this.f73739a;
        if (!z) {
            cVar.e(this);
            return;
        }
        if (!f()) {
            this.f73748k = false;
            cVar.e(this);
            return;
        }
        this.f73748k = false;
        this.f73741d = rVar;
        int i2 = this.f73742e;
        if (i2 < 0) {
            p();
            return;
        }
        d dVar = (d) CollectionsKt.W(i2, this.f73740c);
        if (dVar == null || dVar.P0()) {
            if (dVar != null) {
                dVar.F0(rVar);
                b(dVar, this.f73742e);
                return;
            }
            return;
        }
        this.f73743f.add(Integer.valueOf(this.f73742e));
        i();
        p();
    }

    public final void p() {
        if (f()) {
            ArrayList arrayListP = s.p(s.f(CollectionsKt.L(this.f73744g), new in.swiggy.android.widget.faq.compose.a(this, 15)));
            e0.s(arrayListP);
            Iterator it = arrayListP.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                d dVar = (d) CollectionsKt.W(iIntValue, this.f73740c);
                if (dVar != null) {
                    if (dVar.P0()) {
                        o(iIntValue);
                        return;
                    }
                    this.f73743f.add(Integer.valueOf(iIntValue));
                }
            }
        }
    }

    public final void q() {
        LinkedHashSet linkedHashSet;
        if (f()) {
            int i2 = this.f73742e;
            if (i2 >= 0) {
                Integer numValueOf = Integer.valueOf(i2);
                LinkedHashSet linkedHashSet2 = this.f73744g;
                if (linkedHashSet2.contains(numValueOf)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = linkedHashSet2.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        linkedHashSet = this.f73743f;
                        if (!zHasNext) {
                            break;
                        }
                        Object next = it.next();
                        int iIntValue = ((Number) next).intValue();
                        if (iIntValue < this.f73742e && !linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = CollectionsKt.r0(arrayList).iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        d dVar = (d) CollectionsKt.W(iIntValue2, this.f73740c);
                        if (dVar != null) {
                            if (dVar.P0()) {
                                i();
                                o(iIntValue2);
                                return;
                            }
                            linkedHashSet.add(Integer.valueOf(iIntValue2));
                        }
                    }
                    if (k()) {
                        n();
                        return;
                    } else {
                        p();
                        return;
                    }
                }
            }
            if (this.f73742e >= 0) {
                i();
            }
            p();
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        int i2 = this.f73742e;
        boolean z = f() && i2 >= 0 && this.f73744g.contains(Integer.valueOf(i2)) && !this.f73743f.contains(Integer.valueOf(i2));
        this.f73748k = false;
        i();
        this.f73741d = null;
        c cVar = this.f73739a;
        cVar.c(this);
        cVar.e(this);
        if (!z) {
            i2 = -1;
        }
        this.n = i2;
        if (z) {
            d();
        } else {
            this.p = false;
            this.w.removeCallbacks(this.x);
        }
    }
}

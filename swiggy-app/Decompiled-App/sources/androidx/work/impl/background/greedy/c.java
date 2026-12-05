package androidx.work.impl.background.greedy;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.appcompat.app.v;
import androidx.emoji.text.h;
import androidx.work.WorkInfo$State;
import androidx.work.impl.constraints.j;
import androidx.work.impl.constraints.trackers.k;
import androidx.work.impl.e;
import androidx.work.impl.g;
import androidx.work.impl.l;
import androidx.work.impl.model.m;
import androidx.work.impl.model.o;
import androidx.work.impl.model.s;
import androidx.work.r;
import java.util.HashMap;
import java.util.HashSet;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g, androidx.work.impl.constraints.g, androidx.work.impl.a {
    public static final String o = r.g("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12436a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f12437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12438d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f12441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f12442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.b f12443i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f12445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f12446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.a f12447m;
    public final o n;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12439e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.model.e f12440f = new androidx.work.impl.model.e(new l(0));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f12444j = new HashMap();

    public c(Context context, androidx.work.b bVar, k kVar, e eVar, m mVar, androidx.work.impl.utils.taskexecutor.a aVar) {
        this.f12436a = context;
        v vVar = bVar.f12356g;
        this.f12437c = new a(this, vVar, bVar.f12353d);
        this.n = new o(vVar, mVar);
        this.f12447m = aVar;
        this.f12446l = new j(kVar);
        this.f12443i = bVar;
        this.f12441g = eVar;
        this.f12442h = mVar;
    }

    @Override // androidx.work.impl.g
    public final void a(String str) {
        Runnable runnable;
        if (this.f12445k == null) {
            this.f12445k = Boolean.valueOf(androidx.work.impl.utils.m.a(this.f12436a, this.f12443i));
        }
        boolean zBooleanValue = this.f12445k.booleanValue();
        String str2 = o;
        if (!zBooleanValue) {
            r.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f12438d) {
            this.f12441g.a(this);
            this.f12438d = true;
        }
        r.e().a(str2, "Cancelling work ID " + str);
        a aVar = this.f12437c;
        if (aVar != null && (runnable = (Runnable) aVar.f12434d.remove(str)) != null) {
            ((Handler) aVar.b.b).removeCallbacks(runnable);
        }
        for (androidx.work.impl.k kVar : this.f12440f.o(str)) {
            this.n.a(kVar);
            m mVar = this.f12442h;
            mVar.getClass();
            mVar.o(kVar, -512);
        }
    }

    @Override // androidx.work.impl.g
    public final void b(s... sVarArr) {
        long jMax;
        if (this.f12445k == null) {
            this.f12445k = Boolean.valueOf(androidx.work.impl.utils.m.a(this.f12436a, this.f12443i));
        }
        if (!this.f12445k.booleanValue()) {
            r.e().f(o, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f12438d) {
            this.f12441g.a(this);
            this.f12438d = true;
        }
        HashSet<s> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (s sVar : sVarArr) {
            if (!this.f12440f.c(in.swiggy.android.feature.logout.a.E(sVar))) {
                synchronized (this.f12439e) {
                    try {
                        androidx.work.impl.model.k kVarE = in.swiggy.android.feature.logout.a.E(sVar);
                        b bVar = (b) this.f12444j.get(kVarE);
                        if (bVar == null) {
                            int i2 = sVar.f12663k;
                            this.f12443i.f12353d.getClass();
                            bVar = new b(i2, System.currentTimeMillis());
                            this.f12444j.put(kVarE, bVar);
                        }
                        jMax = (((long) Math.max((sVar.f12663k - bVar.f12435a) - 5, 0)) * 30000) + bVar.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(sVar.a(), jMax);
                this.f12443i.f12353d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (sVar.b == WorkInfo$State.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        a aVar = this.f12437c;
                        if (aVar != null) {
                            v vVar = aVar.b;
                            HashMap map = aVar.f12434d;
                            Runnable runnable = (Runnable) map.remove(sVar.f12654a);
                            if (runnable != null) {
                                ((Handler) vVar.b).removeCallbacks(runnable);
                            }
                            h hVar = new h(1, aVar, sVar);
                            map.put(sVar.f12654a, hVar);
                            aVar.f12433c.getClass();
                            ((Handler) vVar.b).postDelayed(hVar, jMax2 - System.currentTimeMillis());
                        }
                    } else if (sVar.c()) {
                        androidx.work.e eVar = sVar.f12662j;
                        if (eVar.f12380d) {
                            r.e().a(o, "Ignoring " + sVar + ". Requires device idle.");
                        } else if (eVar.b()) {
                            r.e().a(o, "Ignoring " + sVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(sVar);
                            hashSet2.add(sVar.f12654a);
                        }
                    } else if (!this.f12440f.c(in.swiggy.android.feature.logout.a.E(sVar))) {
                        r.e().a(o, "Starting work for " + sVar.f12654a);
                        androidx.work.impl.model.e eVar2 = this.f12440f;
                        eVar2.getClass();
                        androidx.work.impl.k kVarP = eVar2.p(in.swiggy.android.feature.logout.a.E(sVar));
                        this.n.k(kVarP);
                        m mVar = this.f12442h;
                        mVar.getClass();
                        mVar.n(kVarP, null);
                    }
                }
            }
        }
        synchronized (this.f12439e) {
            try {
                if (!hashSet.isEmpty()) {
                    r.e().a(o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (s sVar2 : hashSet) {
                        androidx.work.impl.model.k kVarE2 = in.swiggy.android.feature.logout.a.E(sVar2);
                        if (!this.b.containsKey(kVarE2)) {
                            this.b.put(kVarE2, androidx.work.impl.constraints.l.a(this.f12446l, sVar2, ((androidx.work.impl.utils.taskexecutor.c) this.f12447m).b, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.a
    public final void c(androidx.work.impl.model.k kVar, boolean z) {
        g1 g1Var;
        androidx.work.impl.k kVarN = this.f12440f.n(kVar);
        if (kVarN != null) {
            this.n.a(kVarN);
        }
        synchronized (this.f12439e) {
            g1Var = (g1) this.b.remove(kVar);
        }
        if (g1Var != null) {
            r.e().a(o, "Stopping tracking for " + kVar);
            g1Var.e(null);
        }
        if (z) {
            return;
        }
        synchronized (this.f12439e) {
            this.f12444j.remove(kVar);
        }
    }

    @Override // androidx.work.impl.g
    public final boolean d() {
        return false;
    }

    @Override // androidx.work.impl.constraints.g
    public final void e(s sVar, androidx.work.impl.constraints.c cVar) {
        androidx.work.impl.model.k kVarE = in.swiggy.android.feature.logout.a.E(sVar);
        boolean z = cVar instanceof androidx.work.impl.constraints.a;
        m mVar = this.f12442h;
        o oVar = this.n;
        String str = o;
        androidx.work.impl.model.e eVar = this.f12440f;
        if (z) {
            if (eVar.c(kVarE)) {
                return;
            }
            r.e().a(str, "Constraints met: Scheduling work ID " + kVarE);
            androidx.work.impl.k kVarP = eVar.p(kVarE);
            oVar.k(kVarP);
            mVar.getClass();
            mVar.n(kVarP, null);
            return;
        }
        r.e().a(str, "Constraints not met: Cancelling work ID " + kVarE);
        androidx.work.impl.k kVarN = eVar.n(kVarE);
        if (kVarN != null) {
            oVar.a(kVarN);
            int iA = ((androidx.work.impl.constraints.b) cVar).a();
            mVar.getClass();
            mVar.o(kVarN, iA);
        }
    }
}

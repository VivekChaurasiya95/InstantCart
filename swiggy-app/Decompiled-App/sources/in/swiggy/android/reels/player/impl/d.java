package in.swiggy.android.reels.player.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.b0;
import androidx.compose.foundation.lazy.layout.p1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.appevents.j;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.cache.n;
import com.google.android.exoplayer2.upstream.cache.p;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.address.e;
import in.swiggy.android.pnrscan_kit.l;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f62484a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f62485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f62486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.exoplayer.b f62487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.reels.view.c f62488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewPager2 f62489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f62490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f62491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f62492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f62493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f62494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.dogallery.ui.gallery.tab.a f62495m;
    public final Handler n;
    public boolean o;
    public final LinkedHashMap p;
    public final LinkedHashMap q;
    public final int r;
    public final List s;
    public final LinkedHashMap t;
    public r u;
    public final HashMap v;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    public d(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, Context context, BusinessLine businessLine, IFeatureFlags iFeatureFlags, in.swiggy.android.exoplayer.b bVar) {
        cVar.getClass();
        kVar.getClass();
        context.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        this.f62484a = cVar;
        this.b = context;
        this.f62485c = businessLine;
        this.f62486d = iFeatureFlags;
        this.f62487e = bVar;
        final int i2 = 0;
        this.f62490h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.reels.player.impl.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                boolean z = false;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        String value = dVar.f62486d.getValue("force_mp4_for_food_bites");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        if (j.O(value, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, true)) && ((dVar.f62485c == BusinessLine.Food || ((Boolean) dVar.f62491i.getF87262a()).booleanValue()) && com.google.android.play.core.appupdate.b.t0((String) dVar.f62492j.getF87262a()))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        String value2 = dVar.f62486d.getValue("allow_bucketisation_for_bites");
                        if (value2 == null) {
                            value2 = "true";
                        }
                        if (j.O(value2, j.O("true", true)) && dVar.f62485c == BusinessLine.Dineout && com.google.android.play.core.appupdate.b.t0((String) dVar.f62492j.getF87262a())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i3 = 1;
        this.f62491i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.reels.player.impl.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                boolean z = false;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        String value = dVar.f62486d.getValue("force_mp4_for_food_bites");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        if (j.O(value, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, true)) && ((dVar.f62485c == BusinessLine.Food || ((Boolean) dVar.f62491i.getF87262a()).booleanValue()) && com.google.android.play.core.appupdate.b.t0((String) dVar.f62492j.getF87262a()))) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        String value2 = dVar.f62486d.getValue("allow_bucketisation_for_bites");
                        if (value2 == null) {
                            value2 = "true";
                        }
                        if (j.O(value2, j.O("true", true)) && dVar.f62485c == BusinessLine.Dineout && com.google.android.play.core.appupdate.b.t0((String) dVar.f62492j.getF87262a())) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        this.f62492j = LazyKt.lazy(new l(4));
        this.n = new Handler(Looper.getMainLooper());
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
        this.r = 3;
        this.s = a0.j(1000L, Long.valueOf(UIConstant.DOUBLE_CLICK_TIME_INTERVAL), 4000L);
        this.t = new LinkedHashMap();
        this.v = new HashMap();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
    }

    public static void r(d dVar) {
        dVar.o = false;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        com.google.android.exoplayer2.source.a aVarB;
        ArrayList arrayList3 = this.x;
        if (arrayList3.isEmpty()) {
            return;
        }
        int size = d().size();
        int[] iArrF = f();
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String str = (String) obj;
            g gVar = g.f31990a;
            String strS = g.s(str, this.b, iArrF[1], iArrF[0], false, this.f62485c, ((Boolean) this.f62490h.getF87262a()).booleanValue(), 16);
            i(CLConstants.MODE_INITIAL, str, strS);
            com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) arrayList3.get((i2 + size) % 3);
            q0 q0Var = new q0();
            ImmutableMap.k();
            ImmutableList.m();
            List list = Collections.EMPTY_LIST;
            ImmutableList immutableListM = ImmutableList.m();
            Uri uri = Uri.parse(strS);
            x0 x0Var = new x0(str, new s0(q0Var), uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
            if (x.z(str) == 2) {
                r rVar2 = this.u;
                rVar2.getClass();
                aVarB = new HlsMediaSource$Factory(rVar2).a(x0Var);
            } else {
                aVarB = b(strS, str);
            }
            rVar.r(aVarB);
            i2 = i3;
        }
        in.swiggy.android.reels.view.c cVar = this.f62488f;
        if (cVar != null) {
            cVar.z(arrayList2);
        }
    }

    public final com.google.android.exoplayer2.source.z0 b(String str, String str2) {
        r rVar = this.u;
        if (rVar == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        b0 b0Var = new b0(new h(), 25);
        w wVar = new w();
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        str2.getClass();
        Uri uri = Uri.parse(str);
        v0 v0Var = uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null;
        x0 x0Var = new x0(str2, new s0(q0Var), v0Var, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
        v0Var.getClass();
        v0 v0Var2 = x0Var.b;
        v0Var2.getClass();
        v0Var2.getClass();
        return new com.google.android.exoplayer2.source.z0(x0Var, rVar, b0Var, com.google.android.exoplayer2.drm.g.f17176a, wVar, 1048576);
    }

    public final void c() {
        Handler handler;
        int i2 = 0;
        this.o = false;
        LinkedHashMap linkedHashMap = this.p;
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            handler = this.n;
            if (!zHasNext) {
                break;
            } else {
                handler.removeCallbacks((Runnable) it.next());
            }
        }
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.t;
        Iterator it2 = linkedHashMap2.values().iterator();
        while (it2.hasNext()) {
            handler.removeCallbacks((Runnable) it2.next());
        }
        linkedHashMap2.clear();
        this.q.clear();
        ArrayList arrayList = this.y;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((f) it3.next()).a();
        }
        arrayList.clear();
        ArrayList arrayList2 = this.x;
        Iterator it4 = arrayList2.iterator();
        while (true) {
            boolean zHasNext2 = it4.hasNext();
            ArrayList arrayList3 = this.w;
            if (!zHasNext2) {
                arrayList3.clear();
                arrayList2.clear();
                this.u = null;
                this.f62493k = null;
                int i3 = _COROUTINE.a.f35c - 1;
                _COROUTINE.a.f35c = i3;
                if (i3 == 0) {
                    p pVar = _COROUTINE.a.f36d;
                    if (pVar != null) {
                        pVar.k();
                    }
                    _COROUTINE.a.f36d = null;
                    return;
                }
                return;
            }
            Object next = it4.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) next;
            rVar.l((m1) arrayList3.get(i2));
            rVar.release();
            i2 = i4;
        }
    }

    public final ArrayList d() {
        ArrayList<com.google.android.exoplayer2.r> arrayList = this.x;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        for (com.google.android.exoplayer2.r rVar : arrayList) {
            rVar.getClass();
            int iQ = rVar.q();
            ArrayList arrayList3 = new ArrayList(iQ);
            for (int i2 = 0; i2 < iQ; i2++) {
                arrayList3.add(rVar.K(i2));
            }
            arrayList2.add(arrayList3);
        }
        return kotlin.collections.b0.r(arrayList2);
    }

    public final long e(int i2) {
        Long l2 = (Long) this.v.get(Integer.valueOf(i2));
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    public final int[] f() {
        BusinessLine businessLine = BusinessLine.Food;
        Lazy lazy = this.f62491i;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f62484a;
        BusinessLine businessLine2 = this.f62485c;
        return new int[]{(businessLine2 == businessLine || ((Boolean) lazy.getF87262a()).booleanValue()) ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() : -1, (businessLine2 == businessLine || ((Boolean) lazy.getF87262a()).booleanValue()) ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c() : -1};
    }

    public final void g(int i2, String str) {
        in.swiggy.android.commons.utils.w.g("Video failed to load after all retries: ".concat(str));
        e eVar = this.f62494l;
        if (eVar != null) {
            eVar.invoke(Integer.valueOf(i2), Boolean.FALSE);
        }
        int[] iArrF = f();
        p pVar = this.f62493k;
        if (pVar != null) {
            g gVar = g.f31990a;
            int i3 = iArrF[0];
            pVar.m(g.s(str, this.b, iArrF[1], i3, false, this.f62485c, ((Boolean) this.f62490h.getF87262a()).booleanValue(), 16));
        }
    }

    public final void h(Context context) {
        ArrayList arrayList;
        context.getClass();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            arrayList = this.x;
            if (i3 >= 3) {
                break;
            }
            com.google.android.exoplayer2.k kVar = new com.google.android.exoplayer2.k(context);
            kVar.f17877c = true;
            arrayList.add(new q(context, kVar).a());
            i3++;
        }
        if (this.u == null) {
            File file = new File(context.getCacheDir(), "exo_cache");
            n nVar = new n(104857600L);
            p pVar = _COROUTINE.a.f36d;
            if (pVar == null) {
                pVar = new p(file, nVar, new com.google.android.exoplayer2.database.a(context), false);
                _COROUTINE.a.f36d = pVar;
            }
            this.f62493k = pVar;
            _COROUTINE.a.f35c++;
            r rVar = new r(4, false);
            p pVar2 = this.f62493k;
            pVar2.getClass();
            rVar.b = pVar2;
            p1 p1Var = new p1();
            p1Var.f4044c = true;
            rVar.f19748d = p1Var;
            rVar.f19746a = 2;
            this.u = rVar;
        }
        this.u.getClass();
        for (Object obj : arrayList) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            com.google.android.exoplayer2.r rVar2 = (com.google.android.exoplayer2.r) obj;
            f fVar = new f(rVar2, new e(this, 11));
            this.y.add(fVar);
            b bVar = new b(rVar2, i2, this, fVar);
            rVar2.W(bVar);
            this.w.add(bVar);
            i2 = i4;
        }
    }

    public final void i(String str, String str2, String str3) {
        if ((this.b.getApplicationInfo().flags & 2) != 0) {
            StringBuilder sbW = defpackage.w.w("stage=", str, " videoId=", str2, " url=");
            sbW.append(str3);
            LogInstrumentation.d("BitesVideoUrl", sbW.toString());
        }
    }

    public final void j() {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((com.google.android.exoplayer2.r) it.next()).pause();
        }
    }

    public final void k() {
        RecyclerView recyclerView;
        ViewPager2 viewPager2 = this.f62489g;
        int currentItem = viewPager2 != null ? viewPager2.getCurrentItem() : 0;
        int i2 = currentItem % 3;
        in.swiggy.android.reels.view.c cVar = this.f62488f;
        if (cVar == null || (recyclerView = cVar.f62511i) == null) {
            return;
        }
        if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new c(this, currentItem, i2));
        } else {
            l(currentItem, true);
            ((com.google.android.exoplayer2.r) this.x.get(i2)).v(true);
        }
    }

    public final void l(int i2, boolean z) {
        ArrayList arrayList = this.x;
        Iterator it = arrayList.iterator();
        int iQ = 0;
        while (it.hasNext()) {
            iQ += ((com.google.android.exoplayer2.r) it.next()).q();
        }
        if (i2 >= iQ || i2 < 0) {
            return;
        }
        com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) arrayList.get(i2 % 3);
        int i3 = i2 / 3;
        if (rVar.e0() == i3 && rVar.a0() && z) {
            return;
        }
        in.swiggy.android.reels.view.c cVar = this.f62488f;
        if (cVar != null) {
            defpackage.b0 b0VarW = Intrinsics.e(cVar.f62506d, "BUSINESS_LINE_REGULAR") ? cVar.w(i2) : cVar.w(i2);
            if (b0VarW != null) {
                if (!z) {
                    b0VarW.b(null);
                }
                if (z) {
                    b0VarW.e();
                } else {
                    b0VarW.c();
                }
                b0VarW.b(rVar);
                b0VarW.a(cVar.f62509g);
            }
        }
        rVar.v(z);
        rVar.b();
        if (i3 != rVar.e0() && i3 < rVar.q()) {
            rVar.F(i3, -9223372036854775807L);
        }
        if (z) {
            Integer numValueOf = Integer.valueOf(i2);
            LinkedHashMap linkedHashMap = this.p;
            Runnable runnable = (Runnable) linkedHashMap.get(numValueOf);
            Handler handler = this.n;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            androidx.appcompat.widget.s0 s0Var = new androidx.appcompat.widget.s0(this, rVar, i2, 6);
            linkedHashMap.put(Integer.valueOf(i2), s0Var);
            handler.post(s0Var);
        }
    }

    public final void m() {
        for (com.google.android.exoplayer2.r rVar : this.x) {
            rVar.b();
            rVar.f0(1);
        }
    }

    public final void n(in.swiggy.android.reels.view.c cVar) {
        this.f62488f = cVar;
    }

    public final void o(boolean z) {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((com.google.android.exoplayer2.r) it.next()).T(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
        }
    }

    public final void p(in.swiggy.android.dogallery.ui.gallery.tab.a aVar) {
        this.f62495m = aVar;
    }

    public final void q(e eVar) {
        this.f62494l = eVar;
    }

    public final void s(ViewPager2 viewPager2) {
        this.f62489g = viewPager2;
    }
}

package in.swiggy.android.compose.search.result;

import android.content.SharedPreferences;
import com.google.gson.JsonObject;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.dagger.x9;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.y0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public List A;
    public List B;
    public List C;
    public final LinkedHashMap D;
    public String E;
    public i F;
    public in.swiggy.android.widget.compose.kit.h0 G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Pair K;
    public final LinkedHashMap L;
    public Map M;
    public b0 N;
    public String O;
    public boolean P;
    public String Q;
    public boolean R;
    public u1 S;
    public h T;
    public androidx.compose.foundation.lazy.staggeredgrid.t U;
    public in.swiggy.android.commonapp.search.compose.result.overlays.q V;
    public Map W;
    public androidx.compose.foundation.lazy.staggeredgrid.t X;
    public final q0 Y;
    public final kotlinx.coroutines.flow.e0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f36916a;
    public final q0 a0;
    public final q0 b;
    public final kotlinx.coroutines.flow.e0 b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.n0 f36917c;
    public final q0 c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f36918d;
    public final kotlinx.coroutines.flow.e0 d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.i0 f36919e;
    public final kotlinx.coroutines.flow.e0 e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.d0 f36920f;
    public final kotlinx.coroutines.flow.e0 f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.q f36921g;
    public final kotlinx.coroutines.flow.e0 g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.q f36922h;
    public final q0 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.h0 f36923i;
    public final kotlinx.coroutines.flow.e0 i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x9 f36924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.filters.l f36925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.filters.k f36926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.a f36927m;
    public final in.swiggy.android.commonapp.search.compose.result.overlays.o n;
    public final in.swiggy.android.commonapp.search.compose.result.overlays.f o;
    public final in.swiggy.android.commonapp.search.compose.result.veg.b p;
    public final in.swiggy.android.commonapp.search.compose.result.g q;
    public final Function0 r;
    public final Function2 s;
    public final Function0 t;
    public final Function1 u;
    public u1 v;
    public u1 w;
    public final LinkedHashMap x;
    public a0 y;
    public b0 z;

    public m(kotlinx.coroutines.d0 d0Var, q0 q0Var, in.swiggy.android.commonapp.search.compose.result.n0 n0Var, d0 d0Var2, in.swiggy.android.commonapp.search.compose.result.i0 i0Var, in.swiggy.android.commonapp.search.compose.result.d0 d0Var3, in.swiggy.android.commonapp.search.compose.result.q qVar, in.swiggy.android.commonapp.search.compose.result.q qVar2, in.swiggy.android.commonapp.search.compose.result.h0 h0Var, x9 x9Var, in.swiggy.android.commonapp.search.compose.result.filters.l lVar, in.swiggy.android.commonapp.search.compose.result.filters.k kVar, in.swiggy.android.commonapp.search.compose.result.overlays.a aVar, in.swiggy.android.commonapp.search.compose.result.overlays.o oVar, in.swiggy.android.commonapp.search.compose.result.overlays.f fVar, in.swiggy.android.commonapp.search.compose.result.veg.b bVar, in.swiggy.android.commonapp.search.compose.result.g gVar, Function0 function0, Function2 function2, Function0 function1, Function1 function3) {
        d0Var.getClass();
        n0Var.getClass();
        d0Var2.getClass();
        i0Var.getClass();
        d0Var3.getClass();
        qVar.getClass();
        qVar2.getClass();
        h0Var.getClass();
        x9Var.getClass();
        lVar.getClass();
        kVar.getClass();
        aVar.getClass();
        oVar.getClass();
        fVar.getClass();
        bVar.getClass();
        gVar.getClass();
        this.f36916a = d0Var;
        this.b = q0Var;
        this.f36917c = n0Var;
        this.f36918d = d0Var2;
        this.f36919e = i0Var;
        this.f36920f = d0Var3;
        this.f36921g = qVar;
        this.f36922h = qVar2;
        this.f36923i = h0Var;
        this.f36924j = x9Var;
        this.f36925k = lVar;
        this.f36926l = kVar;
        this.f36927m = aVar;
        this.n = oVar;
        this.o = fVar;
        this.p = bVar;
        this.q = gVar;
        this.r = function0;
        this.s = function2;
        this.t = function1;
        this.u = function3;
        this.x = new LinkedHashMap();
        EmptyList emptyList = EmptyList.f87280a;
        this.A = emptyList;
        this.B = emptyList;
        this.C = emptyList;
        this.D = new LinkedHashMap();
        this.E = "";
        this.H = true;
        this.L = new LinkedHashMap();
        this.O = "";
        this.Q = "";
        this.R = true;
        this.W = p0.c();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(emptyList);
        this.Y = q0VarA;
        this.Z = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        this.a0 = q0VarA2;
        this.b0 = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.c0 = q0VarA3;
        this.d0 = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.e0 = lVar.f31548m;
        this.f0 = lVar.o;
        this.g0 = aVar.f31612e;
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(new in.swiggy.android.compose.mrocart.a());
        this.h0 = q0VarA4;
        this.i0 = kotlinx.coroutines.flow.i.d(q0VarA4);
    }

    public static /* synthetic */ Object H(m mVar, b0 b0Var, c0 c0Var, t tVar, kotlin.coroutines.d dVar, int i2) {
        if ((i2 & 2) != 0) {
            c0Var = null;
        }
        if ((i2 & 4) != 0) {
            tVar = null;
        }
        return mVar.G(b0Var, c0Var, tVar, (ContinuationImpl) dVar);
    }

    public static void J(m mVar, f0 f0Var, Map map, int i2) {
        boolean z = (i2 & 2) == 0;
        if ((i2 & 4) != 0) {
            map = null;
        }
        in.swiggy.android.commonapp.search.compose.result.i0 i0Var = mVar.f36919e;
        g0 g0Var = f0Var.b;
        b0 b0Var = f0Var.f36592c;
        b0 b0VarA = i0Var.a(g0Var, b0Var);
        if (b0VarA == null) {
            return;
        }
        if (z && Intrinsics.e(b0VarA.f36560c, b0Var.f36560c)) {
            return;
        }
        if (map == null) {
            map = b0VarA.D;
        }
        mVar.W(f0Var, b0VarA, z, false, map);
    }

    public static void L(List list) throws Throwable {
        Iterator it = list.iterator();
        Throwable th = null;
        while (it.hasNext()) {
            try {
                ((in.swiggy.android.widget.compose.kit.h0) it.next()).w.invoke();
            } catch (Throwable th2) {
                if ((th2 instanceof CancellationException) || !(th2 instanceof Exception)) {
                    if (th == null) {
                        th = th2;
                    } else if (th != th2) {
                        kotlin.e.a(th, th2);
                    }
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public static void S(in.swiggy.android.widget.compose.kit.h0 h0Var, String str) {
        Object value = h0Var.f69889a.getValue();
        in.swiggy.android.widget.primary.filters.compose.kit.l lVar = value instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) value : null;
        if (lVar != null) {
            List<in.swiggy.android.widget.primary.filters.compose.kit.b> list = lVar.f76394h;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.widget.primary.filters.compose.kit.b bVar : list) {
                arrayList.add(in.swiggy.android.widget.primary.filters.compose.kit.b.a(bVar, Intrinsics.e(bVar.f76356a, str)));
            }
            h0Var.f(in.swiggy.android.widget.primary.filters.compose.kit.l.n(lVar, arrayList, null, null, 0, 64479));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    public static void d(m mVar, boolean z, boolean z2, boolean z3, boolean z4, int i2) throws Throwable {
        boolean z5;
        ?? arrayList;
        CancellationException cancellationException;
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        Map map;
        Collection collectionValues;
        c0 c0Var;
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        c0 c0Var2;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2;
        boolean z6 = (i2 & 1) != 0 ? true : z;
        boolean z7 = (i2 & 2) != 0 ? false : z2;
        boolean z8 = (i2 & 4) == 0;
        boolean z9 = (i2 & 8) == 0 ? z3 : false;
        boolean z10 = (i2 & 16) == 0 ? z4 : true;
        q0 q0Var = mVar.b;
        LinkedHashMap linkedHashMap = mVar.D;
        q0 q0Var2 = mVar.Y;
        mVar.g();
        u1 u1Var = mVar.w;
        if (u1Var != null) {
            u1Var.e(null);
        }
        mVar.w = null;
        mVar.n.e();
        if (z6) {
            q0 q0Var3 = mVar.h0;
            in.swiggy.android.compose.mrocart.a aVar = new in.swiggy.android.compose.mrocart.a();
            q0Var3.getClass();
            q0Var3.l(null, aVar);
            mVar.f36925k.reset();
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar2 = mVar.f36927m;
            if (!aVar2.f31610c) {
                aVar2.f31609a.d();
            }
        }
        u1 u1Var2 = mVar.S;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        mVar.S = null;
        mVar.f((in.swiggy.android.compose.search.result.loading.g) mVar.a0.getValue());
        f0 f0Var = ((f1) q0Var.getValue()).f36101g;
        b0 b0Var = f0Var != null ? f0Var.f36592c : null;
        u1 u1Var3 = mVar.v;
        mVar.v = null;
        List list = (List) q0Var2.getValue();
        h hVar = mVar.T;
        if (hVar != null && (c0Var2 = hVar.b) != null && (i0Var2 = c0Var2.f36578f) != null) {
            i0Var2.b();
        }
        h hVar2 = mVar.T;
        if (hVar2 != null && (c0Var = hVar2.b) != null && (i0Var = c0Var.f36579g) != null) {
            i0Var.b();
        }
        h hVar3 = mVar.T;
        if (hVar3 != null && (map = hVar3.f36873f) != null && (collectionValues = map.values()) != null) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.compose.search.result.filters.i0) it.next()).b();
            }
        }
        if (!z8) {
            mVar.T = null;
        }
        mVar.c0.k(null);
        mVar.X = null;
        if (z8) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                c2 c2Var = (c2) ((in.swiggy.android.widget.compose.kit.h0) obj).f69889a.getValue();
                boolean z11 = z6;
                if ((c2Var instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) || (c2Var instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) || ((c2Var instanceof in.swiggy.android.compose.search.result.filters.f) && (z10 || !((in.swiggy.android.compose.search.result.filters.f) c2Var).f36705d.f36742d))) {
                    arrayList2.add(obj);
                }
                z6 = z11;
            }
            z5 = z6;
            q0Var2.k(CollectionsKt.E0(CollectionsKt.H0(arrayList2)));
        } else {
            z5 = z6;
            q0Var2.k(EmptyList.f87280a);
        }
        if (z5) {
            List list2 = list;
            Collection collectionValues2 = linkedHashMap.values();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                kotlin.collections.f0.u(((h) it2.next()).b(), arrayList3);
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(arrayList3, list2);
            List<h> listE0 = CollectionsKt.E0(linkedHashMap.values());
            linkedHashMap.clear();
            mVar.G = null;
            mVar.F = null;
            mVar.L.clear();
            if (!z7) {
                mVar.U = null;
                mVar.V = null;
            }
            for (h hVar4 : listE0) {
                hVar4.getClass();
                hVar4.a();
            }
            arrayList = CollectionsKt.E0(CollectionsKt.H0(arrayListJ0));
        } else if (z8) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((List) q0Var2.getValue()).contains((in.swiggy.android.widget.compose.kit.h0) obj2)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj3;
                Collection collectionValues3 = linkedHashMap.values();
                if (!(collectionValues3 instanceof Collection) || !collectionValues3.isEmpty()) {
                    Iterator it3 = collectionValues3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            ArrayList arrayListB = ((h) it3.next()).b();
                            if (!arrayListB.isEmpty()) {
                                Iterator it4 = arrayListB.iterator();
                                while (it4.hasNext()) {
                                    if (((in.swiggy.android.widget.compose.kit.h0) it4.next()) == h0Var2) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList.add(obj3);
            }
        }
        if (!z5 && !z8 && (h0Var = mVar.G) != null) {
            q0Var2.k(kotlin.collections.z.c(h0Var));
        }
        L(arrayList);
        if (!z5 || z9) {
            cancellationException = null;
        } else {
            try {
                cancellationException = null;
                mVar.f36920f.p = null;
            } catch (Throwable th) {
                th = th;
                try {
                    f1 f1Var = (f1) q0Var.getValue();
                    f0 f0Var2 = f1Var.f36101g;
                    if (f0Var2 != null && f0Var2.f36592c == b0Var) {
                        q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                    }
                    throw th;
                } catch (Throwable th2) {
                    if (u1Var3 != null) {
                        u1Var3.e(null);
                    }
                    throw th2;
                }
            }
        }
        if (u1Var3 != null) {
            u1Var3.e(cancellationException);
        }
    }

    public final void A(b0 b0Var, in.swiggy.android.widget.compose.kit.h0 h0Var, boolean z) {
        b0Var.getClass();
        h hVar = this.T;
        if (hVar != null && hVar.f36869a == b0Var && q(hVar) && h0Var != null) {
            Iterator it = hVar.f36870c.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((in.swiggy.android.widget.compose.kit.h0) it.next()) == h0Var) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            List<in.swiggy.android.widget.compose.kit.h0> listW0 = CollectionsKt.w0(hVar.f36870c, i3 + 1);
            if (!(listW0 instanceof Collection) || !listW0.isEmpty()) {
                for (in.swiggy.android.widget.compose.kit.h0 h0Var2 : listW0) {
                    List list = hVar.f36874g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((in.swiggy.android.widget.compose.kit.h0) it2.next()) == h0Var2) {
                                i2++;
                                if (i2 >= 0) {
                                    break;
                                }
                                kotlin.collections.a0.o();
                                throw null;
                            }
                        }
                    }
                }
            }
            boolean z2 = this.H;
            this.H = z;
            if (!z) {
                if (z2) {
                    k(b0Var);
                }
            } else {
                in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
                if (lVar.a()) {
                    lVar.f31538c.f64476m.l(i2, true);
                }
            }
        }
    }

    public final void B(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = this.f36920f;
        kotlinx.coroutines.d0 d0Var2 = this.f36916a;
        d0Var.getClass();
        d0Var2.getClass();
        in.swiggy.android.commonapp.search.compose.result.t tVar = d0Var.f31485f;
        tVar.getClass();
        synchronized (tVar.f31693c) {
            IdentityHashMap identityHashMap = tVar.f31693c;
            try {
                if (z) {
                    identityHashMap.put(d0Var2, Boolean.TRUE);
                } else {
                    identityHashMap.remove(d0Var2);
                }
                Collection collectionValues = tVar.f31693c.values();
                collectionValues.getClass();
                Collection collection = collectionValues;
                z2 = true;
                z3 = false;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z4 = false;
                            break;
                        }
                        Boolean bool = (Boolean) it.next();
                        bool.getClass();
                        if (bool.booleanValue()) {
                            z4 = true;
                            break;
                        }
                    }
                } else {
                    z4 = false;
                    break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tVar.b.onNext(Boolean.valueOf(z4));
        in.swiggy.android.commonapp.search.compose.result.p pVar = d0Var.f31483d;
        pVar.getClass();
        synchronized (pVar.n) {
            try {
                in.swiggy.android.commonapp.search.compose.result.n nVar = (in.swiggy.android.commonapp.search.compose.result.n) pVar.o.get(d0Var2);
                if (z) {
                    if (nVar == null) {
                        nVar = new in.swiggy.android.commonapp.search.compose.result.n();
                        nVar.f31594a = false;
                        nVar.b = null;
                        nVar.f31595c = false;
                        pVar.o.put(d0Var2, nVar);
                    }
                    boolean z5 = !nVar.f31594a;
                    nVar.f31594a = true;
                    z2 = false;
                    z3 = z5;
                } else {
                    if (nVar != null) {
                        nVar.f31594a = false;
                        u1 u1Var = nVar.b;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        nVar.b = null;
                        nVar.f31595c = false;
                        pVar.o.remove(d0Var2);
                    }
                    Collection collectionValues2 = pVar.o.values();
                    collectionValues2.getClass();
                    Collection collection2 = collectionValues2;
                    if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            if (((in.swiggy.android.commonapp.search.compose.result.n) it2.next()).f31594a) {
                                z2 = false;
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z3) {
            pVar.d();
        }
        if (z2) {
            pVar.f31674i.f36021a.k(null);
        }
    }

    public final boolean C(in.swiggy.android.compose.search.result.filters.i0 i0Var) {
        f0 f0Var = ((f1) this.b.getValue()).f36101g;
        if (f0Var == null) {
            return false;
        }
        if (f0Var.f36601l == i0Var || f0Var.f36602m == i0Var) {
            return true;
        }
        h hVar = this.T;
        if (hVar == null || !n(hVar)) {
            return false;
        }
        Map map = hVar.f36873f;
        if (map.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (((in.swiggy.android.compose.search.result.filters.i0) entry.getValue()) == i0Var) {
                List list = hVar.f36870c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean D(in.swiggy.android.compose.search.result.filters.i0 i0Var) {
        return Intrinsics.e(((f1) this.b.getValue()).b, c1.f36085a) && C(i0Var);
    }

    public final void E(h hVar, boolean z) throws Throwable {
        RemoteLottieItem data;
        AnalyticsData analyticsData;
        if (!n(hVar)) {
            return;
        }
        Map mapC = this.M;
        if (mapC == null) {
            mapC = p0.c();
        }
        ArrayList arrayListR = kotlin.collections.b0.r(mapC.values());
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListR, 10));
        Iterator it = arrayListR.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.compose.search.result.filters.a0) it.next()).f36667c);
        }
        String string = arrayList.toString();
        c0 c0Var = hVar.b;
        Iterator it2 = CollectionsKt.j0(z ? hVar.f36873f.values() : EmptyList.f87280a, kotlin.collections.x.v(new in.swiggy.android.compose.search.result.filters.i0[]{c0Var.f36578f, c0Var.f36579g})).iterator();
        while (true) {
            String fallbackImage = null;
            if (!it2.hasNext()) {
                if (n(hVar)) {
                    c0 c0Var2 = hVar.b;
                    in.swiggy.android.compose.search.result.filters.i0 i0Var = c0Var2.f36579g;
                    in.swiggy.android.commonapp.search.compose.result.filters.m mVar = c0Var2.f36581i;
                    in.swiggy.android.accounts.components.ui.header.m mVar2 = new in.swiggy.android.accounts.components.ui.header.m(17, i0Var, this, hVar);
                    androidx.navigation.p0 p0Var = new androidx.navigation.p0(27, i0Var, this);
                    in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
                    in.swiggy.android.smart_filters.j jVar = lVar.f31538c;
                    string.getClass();
                    if (lVar.f31542g || !((Boolean) mVar2.invoke()).booleanValue()) {
                        return;
                    }
                    lVar.reset();
                    if (mVar == null) {
                        mVar = null;
                    }
                    if (mVar == null) {
                        p0Var.invoke(Boolean.FALSE);
                        return;
                    }
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar = mVar.b;
                    lVar.f31545j = mVar2;
                    lVar.f31543h = mVar.f31550c;
                    RemoteLottieEntity remoteLottieEntityJ = bVar.a().j();
                    if (remoteLottieEntityJ != null && (data = remoteLottieEntityJ.getData()) != null) {
                        fallbackImage = data.getFallbackImage();
                    }
                    lVar.f31544i = fallbackImage;
                    lVar.f31546k = p0Var;
                    p0Var.invoke(Boolean.FALSE);
                    if (lVar.a()) {
                        in.swiggy.android.smart_filters.g gVar = lVar.b;
                        String str = mVar.f31551d;
                        gVar.getClass();
                        str.getClass();
                        gVar.b = str;
                        lVar.b.e(mVar.f31549a, bVar, "explore", new Pair(mVar.f31552e, string), mVar.f31553f, "");
                        jVar.n = mVar.f31549a != null;
                        in.swiggy.android.tejas.feature.listing.facets.model.m mVarH = bVar.a().h();
                        if (mVarH != null) {
                            jVar.j(mVarH);
                        } else {
                            jVar.b();
                        }
                        jVar.h(bVar.a().j(), lVar.r);
                        lVar.d();
                        return;
                    }
                    return;
                }
                return;
            }
            in.swiggy.android.compose.search.result.filters.i0 i0Var2 = (in.swiggy.android.compose.search.result.filters.i0) it2.next();
            if (this.T != hVar || !o(hVar.f36869a)) {
                return;
            }
            in.swiggy.android.web.utility.c cVar = i0Var2.f36740a;
            string.getClass();
            if (cVar.b) {
                for (in.swiggy.android.commonapp.search.compose.result.filters.c cVar2 : ((LinkedHashMap) cVar.f68653i).values()) {
                    cVar2.getClass();
                    AnalyticsData analyticsData2 = cVar2.f31519c;
                    if (analyticsData2 != null && !Intrinsics.e(analyticsData2.getScreenName(), "DO-srp")) {
                        Map<String, String> extraData = analyticsData2.getExtraData();
                        if (extraData == null) {
                            extraData = p0.c();
                        }
                        analyticsData2.setExtraData(p0.l(extraData, new Pair("primary_facet_enabled", string)));
                    }
                }
            }
            if (!((List) cVar.f68649e).isEmpty() && (analyticsData = (AnalyticsData) cVar.f68648d) != null) {
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) cVar.f68647c;
                String screenName = analyticsData.getScreenName();
                String impressionObjectName = analyticsData.getImpressionObjectName();
                String value = analyticsData.getValue();
                if (value == null) {
                    value = "-";
                }
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() : 9999;
                String context = analyticsData.getContext();
                aVar.a(aVar.s(screenName, impressionObjectName, value, iIntValue, context == null ? "-" : context, (Map) cVar.f68650f));
            }
            Iterator it3 = i0Var2.f36741c.values().iterator();
            while (it3.hasNext()) {
                androidx.navigation.p0 p0Var2 = ((in.swiggy.android.compose.search.result.filters.u) it3.next()).f36839d;
                AnalyticsData analyticsData3 = (AnalyticsData) p0Var2.b;
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) p0Var2.f11079c;
                if (C(i0Var2) && analyticsData3 != null) {
                    Integer position2 = analyticsData3.getPosition();
                    kVar.E(analyticsData3, position2 != null ? position2.intValue() : 9999, true);
                }
            }
            if (!C(i0Var2)) {
                return;
            }
            androidx.camera.core.imagecapture.k kVar2 = i0Var2.b;
            if (kVar2 != null && i0Var2.f36749k.f87960a.getValue() == null) {
                Function0 function0 = (Function0) kVar2.f1367e;
                in.swiggy.android.compose.search.result.filters.c cVar3 = new in.swiggy.android.compose.search.result.filters.c(this.f36916a, function0 != null ? (in.swiggy.android.commonapp.search.compose.result.filters.h) function0.invoke() : null, (List) kVar2.f1366d, ((in.swiggy.android.commonapp.search.compose.result.filters.e) kVar2.f1368f) == null ? null : new SearchResultDelegate$populateFilters$1$2(this, kVar2, null), (io.ktor.client.plugins.api.c) kVar2.b, new in.swiggy.android.accounts.components.ui.header.m(20, kVar2, this, i0Var2), new f(kVar2, this, i0Var2), new in.swiggy.android.commonapp.search.compose.result.r(11, this, i0Var2), new SearchResultDelegate$populateFilters$1$6(1, i0Var2, in.swiggy.android.compose.search.result.filters.i0.class, "replaceMoreChip", "replaceMoreChip(Lin/swiggy/android/compose/search/result/filters/SearchFilterSuggestion;)V", 0), new f(i0Var2, kVar2, this));
                q0 q0Var = i0Var2.f36748j;
                in.swiggy.android.compose.search.result.filters.c cVar4 = (in.swiggy.android.compose.search.result.filters.c) q0Var.getValue();
                if (cVar4 != null) {
                    cVar4.close();
                }
                q0Var.l(null, cVar3);
            }
        }
    }

    public final void F(h hVar) {
        if (q(hVar)) {
            this.Y.k(hVar.f36870c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:1001:0x0a08 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1004:0x09f5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1008:0x0b35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1011:0x0b22 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1014:0x0bd3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1018:0x0bc0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1022:0x0c80 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1025:0x0c6d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1029:0x0d86 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1032:0x0d73 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0228 A[PHI: r0
  0x0228: PHI (r0v17 java.lang.String) = (r0v16 java.lang.String), (r0v80 java.lang.String) binds: [B:111:0x021a, B:115:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x0272  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c4 A[Catch: all -> 0x057b, TRY_LEAVE, TryCatch #14 {all -> 0x057b, blocks: (B:206:0x03be, B:208:0x03c4, B:218:0x03e0, B:227:0x0424), top: B:920:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:217:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:220:0x03e6 A[Catch: all -> 0x03d6, TRY_ENTER, TryCatch #28 {all -> 0x03d6, blocks: (B:210:0x03ce, B:220:0x03e6, B:223:0x03ee), top: B:935:0x03ce }] */
    /* JADX WARN: Code duplicated, block: B:222:0x03ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x03ee A[Catch: all -> 0x03d6, TRY_LEAVE, TryCatch #28 {all -> 0x03d6, blocks: (B:210:0x03ce, B:220:0x03e6, B:223:0x03ee), top: B:935:0x03ce }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0420  */
    /* JADX WARN: Code duplicated, block: B:233:0x0441  */
    /* JADX WARN: Code duplicated, block: B:234:0x0446  */
    /* JADX WARN: Code duplicated, block: B:236:0x0449  */
    /* JADX WARN: Code duplicated, block: B:239:0x0459  */
    /* JADX WARN: Code duplicated, block: B:240:0x045e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0478  */
    /* JADX WARN: Code duplicated, block: B:252:0x049b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x049d  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:256:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:261:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:267:0x04c1 A[Catch: all -> 0x055c, TRY_ENTER, TryCatch #32 {all -> 0x055c, blocks: (B:228:0x042c, B:267:0x04c1, B:269:0x04c7, B:274:0x04d1), top: B:943:0x042c }] */
    /* JADX WARN: Code duplicated, block: B:271:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:274:0x04d1 A[Catch: all -> 0x055c, TRY_LEAVE, TryCatch #32 {all -> 0x055c, blocks: (B:228:0x042c, B:267:0x04c1, B:269:0x04c7, B:274:0x04d1), top: B:943:0x042c }] */
    /* JADX WARN: Code duplicated, block: B:279:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:280:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:282:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:285:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:286:0x0500  */
    /* JADX WARN: Code duplicated, block: B:290:0x051a  */
    /* JADX WARN: Code duplicated, block: B:298:0x053d  */
    /* JADX WARN: Code duplicated, block: B:302:0x0549  */
    /* JADX WARN: Code duplicated, block: B:305:0x0552  */
    /* JADX WARN: Code duplicated, block: B:318:0x0582  */
    /* JADX WARN: Code duplicated, block: B:380:0x0672 A[Catch: all -> 0x06f3, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x06f3, blocks: (B:380:0x0672, B:417:0x0704, B:452:0x078b), top: B:914:0x0670 }] */
    /* JADX WARN: Code duplicated, block: B:383:0x067a  */
    /* JADX WARN: Code duplicated, block: B:384:0x067f  */
    /* JADX WARN: Code duplicated, block: B:386:0x0682  */
    /* JADX WARN: Code duplicated, block: B:389:0x0692  */
    /* JADX WARN: Code duplicated, block: B:390:0x0697  */
    /* JADX WARN: Code duplicated, block: B:394:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:402:0x06d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:404:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:406:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:408:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:411:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:415:0x06f8 A[Catch: all -> 0x08d9, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x08d9, blocks: (B:378:0x0665, B:415:0x06f8, B:450:0x0785, B:488:0x0811, B:490:0x0817, B:499:0x0831, B:506:0x0845, B:516:0x0868), top: B:939:0x0665 }] */
    /* JADX WARN: Code duplicated, block: B:417:0x0704 A[Catch: all -> 0x06f3, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x06f3, blocks: (B:380:0x0672, B:417:0x0704, B:452:0x078b), top: B:914:0x0670 }] */
    /* JADX WARN: Code duplicated, block: B:420:0x070c  */
    /* JADX WARN: Code duplicated, block: B:421:0x0711  */
    /* JADX WARN: Code duplicated, block: B:423:0x0714  */
    /* JADX WARN: Code duplicated, block: B:426:0x0724  */
    /* JADX WARN: Code duplicated, block: B:427:0x0729  */
    /* JADX WARN: Code duplicated, block: B:431:0x0745  */
    /* JADX WARN: Code duplicated, block: B:439:0x0768 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x076a  */
    /* JADX WARN: Code duplicated, block: B:441:0x076f  */
    /* JADX WARN: Code duplicated, block: B:443:0x0772  */
    /* JADX WARN: Code duplicated, block: B:445:0x0778  */
    /* JADX WARN: Code duplicated, block: B:448:0x0781  */
    /* JADX WARN: Code duplicated, block: B:450:0x0785 A[Catch: all -> 0x08d9, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x08d9, blocks: (B:378:0x0665, B:415:0x06f8, B:450:0x0785, B:488:0x0811, B:490:0x0817, B:499:0x0831, B:506:0x0845, B:516:0x0868), top: B:939:0x0665 }] */
    /* JADX WARN: Code duplicated, block: B:452:0x078b A[Catch: all -> 0x06f3, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x06f3, blocks: (B:380:0x0672, B:417:0x0704, B:452:0x078b), top: B:914:0x0670 }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0793  */
    /* JADX WARN: Code duplicated, block: B:456:0x0798  */
    /* JADX WARN: Code duplicated, block: B:458:0x079b  */
    /* JADX WARN: Code duplicated, block: B:461:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:462:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:466:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:474:0x07ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:475:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:476:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:478:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:480:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:483:0x0808  */
    /* JADX WARN: Code duplicated, block: B:485:0x080c  */
    /* JADX WARN: Code duplicated, block: B:487:0x0810  */
    /* JADX WARN: Code duplicated, block: B:490:0x0817 A[Catch: all -> 0x08d9, TRY_LEAVE, TryCatch #30 {all -> 0x08d9, blocks: (B:378:0x0665, B:415:0x06f8, B:450:0x0785, B:488:0x0811, B:490:0x0817, B:499:0x0831, B:506:0x0845, B:516:0x0868), top: B:939:0x0665 }] */
    /* JADX WARN: Code duplicated, block: B:495:0x0828  */
    /* JADX WARN: Code duplicated, block: B:497:0x082b A[Catch: all -> 0x0822, TRY_LEAVE, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:501:0x0837 A[Catch: all -> 0x0822, TRY_ENTER, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:502:0x083c  */
    /* JADX WARN: Code duplicated, block: B:504:0x083f A[Catch: all -> 0x0822, TRY_LEAVE, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:508:0x084b A[Catch: all -> 0x0822, TRY_ENTER, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:510:0x0857 A[Catch: all -> 0x0822, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:511:0x085a  */
    /* JADX WARN: Code duplicated, block: B:513:0x085d A[Catch: all -> 0x0822, TRY_LEAVE, TryCatch #2 {all -> 0x0822, blocks: (B:492:0x081d, B:497:0x082b, B:501:0x0837, B:504:0x083f, B:508:0x084b, B:510:0x0857, B:513:0x085d), top: B:902:0x081d }] */
    /* JADX WARN: Code duplicated, block: B:514:0x085f A[PHI: r11
  0x085f: PHI (r11v31 in.swiggy.android.commonapp.search.compose.result.overlays.q) = 
  (r11v30 in.swiggy.android.commonapp.search.compose.result.overlays.q)
  (r11v34 in.swiggy.android.commonapp.search.compose.result.overlays.q)
 binds: [B:507:0x0849, B:513:0x085d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:515:0x0864  */
    /* JADX WARN: Code duplicated, block: B:522:0x0885 A[Catch: all -> 0x08cf, TryCatch #22 {all -> 0x08cf, blocks: (B:520:0x0881, B:522:0x0885, B:523:0x0889, B:550:0x08e2, B:551:0x08e9, B:552:0x08ea, B:554:0x08f8, B:559:0x0902), top: B:930:0x080e }] */
    /* JADX WARN: Code duplicated, block: B:529:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:531:0x08a6 A[Catch: all -> 0x089d, TRY_LEAVE, TryCatch #33 {all -> 0x089d, blocks: (B:525:0x0898, B:531:0x08a6), top: B:945:0x0898 }] */
    /* JADX WARN: Code duplicated, block: B:534:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:535:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:538:0x08c4 A[Catch: all -> 0x08c9, TryCatch #18 {all -> 0x08c9, blocks: (B:532:0x08aa, B:536:0x08b5, B:538:0x08c4, B:541:0x08cb, B:561:0x0917), top: B:922:0x08aa }] */
    /* JADX WARN: Code duplicated, block: B:549:0x08de  */
    /* JADX WARN: Code duplicated, block: B:552:0x08ea A[Catch: all -> 0x08cf, TryCatch #22 {all -> 0x08cf, blocks: (B:520:0x0881, B:522:0x0885, B:523:0x0889, B:550:0x08e2, B:551:0x08e9, B:552:0x08ea, B:554:0x08f8, B:559:0x0902), top: B:930:0x080e }] */
    /* JADX WARN: Code duplicated, block: B:554:0x08f8 A[Catch: all -> 0x08cf, TryCatch #22 {all -> 0x08cf, blocks: (B:520:0x0881, B:522:0x0885, B:523:0x0889, B:550:0x08e2, B:551:0x08e9, B:552:0x08ea, B:554:0x08f8, B:559:0x0902), top: B:930:0x080e }] */
    /* JADX WARN: Code duplicated, block: B:556:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:557:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:559:0x0902 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #22 {all -> 0x08cf, blocks: (B:520:0x0881, B:522:0x0885, B:523:0x0889, B:550:0x08e2, B:551:0x08e9, B:552:0x08ea, B:554:0x08f8, B:559:0x0902), top: B:930:0x080e }] */
    /* JADX WARN: Code duplicated, block: B:564:0x092e A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:567:0x0936  */
    /* JADX WARN: Code duplicated, block: B:568:0x093b  */
    /* JADX WARN: Code duplicated, block: B:570:0x093e  */
    /* JADX WARN: Code duplicated, block: B:573:0x094e  */
    /* JADX WARN: Code duplicated, block: B:574:0x0953  */
    /* JADX WARN: Code duplicated, block: B:578:0x096d  */
    /* JADX WARN: Code duplicated, block: B:586:0x0990 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:587:0x0992  */
    /* JADX WARN: Code duplicated, block: B:588:0x0997  */
    /* JADX WARN: Code duplicated, block: B:590:0x099a  */
    /* JADX WARN: Code duplicated, block: B:592:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:595:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:597:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:601:0x09b6 A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:603:0x09bc A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:606:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:607:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:609:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:612:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:613:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:617:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:625:0x0a1e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:626:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:629:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:631:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:634:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:636:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:638:0x0a40 A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:640:0x0a46 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:642:0x0a60 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:643:0x0a62 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:645:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:646:0x0a6c A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:648:0x0a70 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:649:0x0a72 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:651:0x0a79 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:652:0x0a7b A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:654:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:655:0x0a85 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:657:0x0a89 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:658:0x0a8b A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:662:0x0acf A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:667:0x0ae3 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:669:0x0ae9 A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:672:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:673:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:675:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:678:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:679:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:683:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:691:0x0b4b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:692:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:693:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:695:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:697:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:700:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:702:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b6d A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:706:0x0b87 A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:709:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:710:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:712:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:715:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:716:0x0bac  */
    /* JADX WARN: Code duplicated, block: B:720:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:728:0x0be9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:729:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:730:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:732:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:734:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:737:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:739:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:741:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:742:0x0c0d A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:744:0x0c17 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:745:0x0c1c A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:748:0x0c27 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:751:0x0c34 A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:754:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:755:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:757:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:760:0x0c54  */
    /* JADX WARN: Code duplicated, block: B:761:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:765:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:773:0x0c96 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:774:0x0c98  */
    /* JADX WARN: Code duplicated, block: B:775:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:777:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:779:0x0ca6  */
    /* JADX WARN: Code duplicated, block: B:782:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:784:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:786:0x0cb8 A[Catch: all -> 0x09b2, TRY_ENTER, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:788:0x0cbe A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:792:0x0cd1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:793:0x0cd3 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:794:0x0cd8  */
    /* JADX WARN: Code duplicated, block: B:796:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:800:0x0ce5 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:803:0x0cee A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:806:0x0cf9 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:808:0x0cff  */
    /* JADX WARN: Code duplicated, block: B:809:0x0d00  */
    /* JADX WARN: Code duplicated, block: B:811:0x0d03 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:816:0x0d1a A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:819:0x0d23 A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:822:0x0d2d A[Catch: all -> 0x09b2, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:824:0x0d33  */
    /* JADX WARN: Code duplicated, block: B:825:0x0d34  */
    /* JADX WARN: Code duplicated, block: B:827:0x0d37 A[Catch: all -> 0x09b2, TRY_LEAVE, TryCatch #9 {all -> 0x09b2, blocks: (B:562:0x091b, B:564:0x092e, B:601:0x09b6, B:603:0x09bc, B:638:0x0a40, B:640:0x0a46, B:643:0x0a62, B:652:0x0a7b, B:659:0x0a90, B:662:0x0acf, B:664:0x0ad5, B:665:0x0add, B:667:0x0ae3, B:669:0x0ae9, B:704:0x0b6d, B:706:0x0b87, B:742:0x0c0d, B:744:0x0c17, B:746:0x0c20, B:748:0x0c27, B:745:0x0c1c, B:749:0x0c2e, B:751:0x0c34, B:786:0x0cb8, B:788:0x0cbe, B:790:0x0cc4, B:793:0x0cd3, B:797:0x0cdd, B:798:0x0cdf, B:800:0x0ce5, B:801:0x0ce8, B:803:0x0cee, B:804:0x0cf2, B:806:0x0cf9, B:811:0x0d03, B:813:0x0d07, B:814:0x0d0d, B:816:0x0d1a, B:817:0x0d1d, B:819:0x0d23, B:820:0x0d26, B:822:0x0d2d, B:827:0x0d37, B:655:0x0a85, B:658:0x0a8b, B:646:0x0a6c, B:649:0x0a72), top: B:913:0x091b }] */
    /* JADX WARN: Code duplicated, block: B:830:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:831:0x0d47  */
    /* JADX WARN: Code duplicated, block: B:833:0x0d4a  */
    /* JADX WARN: Code duplicated, block: B:836:0x0d5a  */
    /* JADX WARN: Code duplicated, block: B:837:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:841:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:849:0x0d9c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:850:0x0d9e  */
    /* JADX WARN: Code duplicated, block: B:851:0x0da3  */
    /* JADX WARN: Code duplicated, block: B:853:0x0da6  */
    /* JADX WARN: Code duplicated, block: B:855:0x0dac  */
    /* JADX WARN: Code duplicated, block: B:858:0x0db5  */
    /* JADX WARN: Code duplicated, block: B:860:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:866:0x0dc7  */
    /* JADX WARN: Code duplicated, block: B:867:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:869:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:872:0x0ddf  */
    /* JADX WARN: Code duplicated, block: B:873:0x0de4  */
    /* JADX WARN: Code duplicated, block: B:877:0x0e00  */
    /* JADX WARN: Code duplicated, block: B:885:0x0e23 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:886:0x0e25  */
    /* JADX WARN: Code duplicated, block: B:887:0x0e2c  */
    /* JADX WARN: Code duplicated, block: B:889:0x0e30  */
    /* JADX WARN: Code duplicated, block: B:891:0x0e36  */
    /* JADX WARN: Code duplicated, block: B:894:0x0e3f  */
    /* JADX WARN: Code duplicated, block: B:896:0x0e44  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Code duplicated, block: B:902:0x081d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:918:0x0439 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:934:0x04bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:935:0x03ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:945:0x0898 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:952:0x0e0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:955:0x0dfa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:959:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:962:0x0472 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:966:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:969:0x0514 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:973:0x06c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:976:0x06ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:979:0x0752 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:983:0x073f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:987:0x07d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:990:0x07c6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:994:0x097a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:997:0x0967 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r28v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r29v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r29v14 */
    /* JADX WARN: Type inference failed for: r29v15 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v114 */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r4v116 */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v120 */
    /* JADX WARN: Type inference failed for: r4v121 */
    /* JADX WARN: Type inference failed for: r4v122 */
    /* JADX WARN: Type inference failed for: r4v123 */
    /* JADX WARN: Type inference failed for: r4v124 */
    /* JADX WARN: Type inference failed for: r4v125 */
    /* JADX WARN: Type inference failed for: r4v126 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r4v99, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r62v2 */
    /* JADX WARN: Type inference failed for: r62v3 */
    /* JADX WARN: Type inference failed for: r62v4 */
    /* JADX WARN: Type inference failed for: r62v5 */
    /* JADX WARN: Type inference failed for: r62v6 */
    /* JADX WARN: Type inference failed for: r9v109 */
    /* JADX WARN: Type inference failed for: r9v110 */
    /* JADX WARN: Type inference failed for: r9v156, types: [in.swiggy.android.compose.search.result.h] */
    /* JADX WARN: Type inference failed for: r9v189 */
    /* JADX WARN: Type inference failed for: r9v190 */
    /* JADX WARN: Type inference failed for: r9v191 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object G(b0 b0Var, c0 c0Var, t tVar, ContinuationImpl continuationImpl) throws Throwable {
        SearchResultDelegate$publishSearchResults$1 searchResultDelegate$publishSearchResults$1;
        f0 f0VarB;
        List list;
        androidx.compose.foundation.lazy.staggeredgrid.t tVarO;
        String str;
        String str2;
        String strB;
        Object next;
        Map mapF;
        m mVar;
        EmptyList emptyList;
        EmptyList emptyList2;
        m mVar2;
        Object obj;
        Ref$ObjectRef ref$ObjectRef;
        c0 c0Var2;
        ?? r11;
        ?? r4;
        ?? r9;
        m mVar3;
        f0 f0Var;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar2;
        EmptyList emptyList3;
        EmptyList emptyList4;
        Map map;
        String str3;
        Pair pair;
        Object obj2;
        b0 b0Var2;
        Ref$ObjectRef ref$ObjectRef2;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar3;
        Ref$ObjectRef ref$ObjectRef3;
        ?? r28;
        ?? r29;
        c0 c0Var3;
        ?? r12;
        ?? r5;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar4;
        String str4;
        String str5;
        in.swiggy.android.widget.compose.kit.h0 h0VarB;
        ?? r210;
        t tVar5;
        List listK;
        boolean zIsEmpty;
        b0 b0Var3;
        f0 f0Var2;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar6;
        ?? r6;
        String str6;
        Pair pair2;
        kotlinx.coroutines.flow.e0 e0Var;
        in.swiggy.android.compose.search.result.filters.h0 h0Var;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        kotlinx.coroutines.flow.p0 p0VarB;
        in.swiggy.android.widget.discovery.facets.compose.kit.i iVar;
        m mVar4;
        b0 b0Var4;
        c0 c0Var4;
        m mVar5;
        c0 c0Var5;
        List list2;
        f0 f0VarB2;
        in.swiggy.android.commonapp.search.compose.result.filters.k kVar2;
        List list3;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar7;
        i iVar2;
        ?? G;
        h hVar;
        b0 b0Var5;
        EmptyList emptyListG;
        List list4;
        f1 f1Var;
        f0 f0VarB3;
        x xVar;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG;
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2;
        String str7;
        q0 q0Var;
        h hVar2;
        h hVar3;
        h hVar4;
        h hVar5;
        h hVar6;
        h hVar7;
        h hVar8;
        h hVar9;
        Iterable iterableG;
        Set setI0;
        i iVar3;
        in.swiggy.android.widget.compose.kit.h0 h0VarD;
        a0 a0VarH;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG2;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ2;
        in.swiggy.android.widget.compose.kit.h0 h0Var2;
        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar;
        String str8;
        in.swiggy.android.commonapp.search.compose.result.overlays.a aVar;
        x xVar2;
        in.swiggy.android.compose.search.result.overlays.e eVarA;
        h hVar10;
        Iterable iterableG2;
        Set setI1;
        i iVar4;
        in.swiggy.android.widget.compose.kit.h0 h0VarD2;
        a0 a0VarH2;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG3;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ3;
        in.swiggy.android.widget.compose.kit.h0 h0Var3;
        String strD;
        h hVar11;
        Iterable iterableG3;
        Set setI2;
        i iVar5;
        in.swiggy.android.widget.compose.kit.h0 h0VarD3;
        a0 a0VarH3;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG4;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ4;
        in.swiggy.android.widget.compose.kit.h0 h0Var4;
        h hVar12;
        Iterable iterableG4;
        Set setI3;
        i iVar6;
        in.swiggy.android.widget.compose.kit.h0 h0VarD4;
        a0 a0VarH4;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG5;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ5;
        in.swiggy.android.widget.compose.kit.h0 h0Var5;
        h hVar13;
        Iterable iterableG5;
        Set setI4;
        i iVar7;
        in.swiggy.android.widget.compose.kit.h0 h0VarD5;
        a0 a0VarH5;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG6;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ6;
        in.swiggy.android.widget.compose.kit.h0 h0Var6;
        h hVar14;
        Iterable iterableG6;
        Set setI5;
        i iVar8;
        in.swiggy.android.widget.compose.kit.h0 h0VarD6;
        a0 a0VarH6;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG7;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ7;
        in.swiggy.android.widget.compose.kit.h0 h0Var7;
        ?? r7;
        x xVar3;
        Map mapE;
        x xVar4;
        List listG;
        in.swiggy.android.commonapp.search.compose.result.overlays.q qVarC;
        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar2;
        Map mapC;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar8;
        Map mapC2;
        h hVarL;
        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar3;
        h hVar15;
        Iterable iterableG7;
        Set setI6;
        i iVar9;
        in.swiggy.android.widget.compose.kit.h0 h0VarD7;
        a0 a0VarH7;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG8;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ8;
        in.swiggy.android.widget.compose.kit.h0 h0Var8;
        h hVar16;
        Iterable iterableG8;
        Set setI7;
        i iVar10;
        in.swiggy.android.widget.compose.kit.h0 h0VarD8;
        a0 a0VarH8;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG9;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ9;
        in.swiggy.android.widget.compose.kit.h0 h0Var9;
        h hVar17;
        Iterable iterableG9;
        Set setI8;
        i iVar11;
        in.swiggy.android.widget.compose.kit.h0 h0VarD9;
        a0 a0VarH9;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG10;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ10;
        in.swiggy.android.widget.compose.kit.h0 h0Var10;
        h hVar18;
        Iterable iterableG10;
        Set setI9;
        i iVar12;
        in.swiggy.android.widget.compose.kit.h0 h0VarD10;
        a0 a0VarH10;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG11;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ11;
        in.swiggy.android.widget.compose.kit.h0 h0Var11;
        c0 c0Var6;
        m mVar6;
        Object obj3;
        Object obj4;
        Object obj5;
        x xVarT;
        boolean z;
        x xVar5;
        List listH;
        EmptyList emptyList5;
        a0 a0VarH11;
        h hVar19;
        Iterable iterableG11;
        Set setI10;
        i iVar13;
        in.swiggy.android.widget.compose.kit.h0 h0VarD11;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG12;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ12;
        in.swiggy.android.widget.compose.kit.h0 h0Var12;
        h hVar20;
        Iterable iterableG12;
        Set setI11;
        i iVar14;
        in.swiggy.android.widget.compose.kit.h0 h0VarD12;
        a0 a0VarH12;
        in.swiggy.android.compose.search.result.filters.i0 i0VarG13;
        in.swiggy.android.compose.search.result.filters.i0 i0VarJ13;
        in.swiggy.android.widget.compose.kit.h0 h0Var13;
        x xVar6;
        boolean zD;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar9;
        c0 c0Var7 = c0Var;
        t tVar10 = tVar;
        LinkedHashMap linkedHashMap = this.x;
        in.swiggy.android.commonapp.search.compose.result.overlays.a aVar2 = this.f36927m;
        if (continuationImpl instanceof SearchResultDelegate$publishSearchResults$1) {
            searchResultDelegate$publishSearchResults$1 = (SearchResultDelegate$publishSearchResults$1) continuationImpl;
            int i2 = searchResultDelegate$publishSearchResults$1.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchResultDelegate$publishSearchResults$1.r = i2 - Integer.MIN_VALUE;
            } else {
                searchResultDelegate$publishSearchResults$1 = new SearchResultDelegate$publishSearchResults$1(this, continuationImpl);
            }
        } else {
            searchResultDelegate$publishSearchResults$1 = new SearchResultDelegate$publishSearchResults$1(this, continuationImpl);
        }
        SearchResultDelegate$publishSearchResults$1 searchResultDelegate$publishSearchResults$2 = searchResultDelegate$publishSearchResults$1;
        Object obj6 = searchResultDelegate$publishSearchResults$2.p;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchResultDelegate$publishSearchResults$2.r;
        q0 q0Var2 = this.b;
        if (i3 == 0) {
            kotlin.l.b(obj6);
            List listI = c0Var7 != null ? c0Var7.i() : null;
            if (listI == null) {
                listI = kotlin.collections.a0.g();
            }
            List list5 = listI;
            androidx.compose.foundation.lazy.staggeredgrid.t tVarE = c0Var7 != null ? c0Var7.e() : null;
            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
            if (o(b0Var) && (f0VarB = ((f1) q0Var2.getValue()).b()) != null) {
                androidx.compose.foundation.lazy.staggeredgrid.t tVar11 = f0VarB.f36596g;
                String str9 = f0VarB.f36597h;
                Pair pair3 = b0Var.e() ? this.K : null;
                list = list5;
                if (b0Var.t != null) {
                    this.K = null;
                    for (Triple triple : kotlin.collections.a0.j(new Triple(c0Var7 != null ? c0Var7.g() : null, f0VarB.f36601l, pair3 != null ? (in.swiggy.android.compose.search.result.filters.i0) pair3.f87263a : null), new Triple(c0Var7 != null ? c0Var7.j() : null, f0VarB.f36602m, pair3 != null ? (in.swiggy.android.compose.search.result.filters.i0) pair3.b : null))) {
                        in.swiggy.android.compose.search.result.filters.i0 i0Var3 = (in.swiggy.android.compose.search.result.filters.i0) triple.getF87271a();
                        in.swiggy.android.compose.search.result.filters.i0 i0Var4 = (in.swiggy.android.compose.search.result.filters.i0) triple.getB();
                        in.swiggy.android.compose.search.result.filters.i0 i0Var5 = (in.swiggy.android.compose.search.result.filters.i0) triple.getF87272c();
                        if (i0Var4 == null) {
                            i0Var4 = i0Var5;
                        }
                        if (i0Var4 != null && (e0Var = i0Var4.f36747i) != null && (h0Var = (in.swiggy.android.compose.search.result.filters.h0) e0Var.getValue()) != null && (kVar = h0Var.f36726a.f70692e) != null && (p0VarB = kVar.b()) != null && (iVar = (in.swiggy.android.widget.discovery.facets.compose.kit.i) p0VarB.getValue()) != null && i0Var3 != null) {
                            q0 q0Var3 = i0Var3.f36743e;
                            q0Var3.getClass();
                            q0Var3.l(null, iVar);
                        }
                    }
                }
                if (tVarE == null) {
                    h hVarL2 = l(str9, b0Var.c());
                    tVarO = hVarL2 != null ? hVarL2.f36871d : null;
                    if (tVarO == null) {
                        tVarO = this.U;
                    }
                } else {
                    tVarO = tVarE;
                }
                if (tVar10 != null) {
                    tVarO = tVar11;
                } else if (!StringsKt.T(b0Var.d())) {
                    tVarO = tVarO != null ? tVarO.o(b0Var.d()) : null;
                }
                if (tVarO == null) {
                    tVarO = null;
                } else if (!tVarO.f4233a && tVar10 == null && c0Var7 != null) {
                    if (c0Var7.d()) {
                        ArrayList arrayList = (ArrayList) tVarO.b;
                        String str10 = (String) tVarO.f4234c;
                        String str11 = (String) tVarO.f4235d;
                        r28 = (String) tVarO.f4236e;
                        r29 = (Map) tVarO.f4237f;
                        tVarO = new androidx.compose.foundation.lazy.staggeredgrid.t(arrayList, str10, true, str11, r28, r29, (String) tVarO.f4238g, (String) tVarO.f4239h);
                    }
                }
                String strD2 = b0Var.d();
                if (StringsKt.T(strD2)) {
                    strD2 = null;
                }
                if (strD2 != null) {
                    str = strD2;
                } else {
                    strD2 = tVarO != null ? (String) tVarO.f4234c : null;
                    if (strD2 == null) {
                        str = str9;
                    } else {
                        str = strD2;
                    }
                }
                if (c0Var7 == null || (strB = c0Var7.k()) == null) {
                    String strD3 = b0Var.d();
                    if (StringsKt.T(strD3)) {
                        strD3 = null;
                    }
                    if (strD3 != null) {
                        if (tVar11 != null) {
                            Iterator it = tVar11.j().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.e(((h0) next).a(), str9));
                            h0 h0Var14 = (h0) next;
                            if (h0Var14 != null) {
                                strB = h0Var14.b();
                            } else {
                                strB = null;
                            }
                        } else {
                            strB = null;
                        }
                        str2 = strB;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = strB;
                }
                if (c0Var7 == null || (mapF = c0Var7.f()) == null) {
                    mapF = this.W;
                }
                Map map2 = mapF;
                EmptyList emptyListG2 = kotlin.collections.a0.g();
                Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                EmptyList emptyListG3 = kotlin.collections.a0.g();
                Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
                if (tVar10 == null) {
                    try {
                        String str12 = str2;
                        try {
                            linkedHashMap.put(b0Var.d(), null);
                            if (c0Var7 != null) {
                                try {
                                    in.swiggy.android.commonapp.search.compose.result.overlays.r rVar = c0Var7.f36584l;
                                    if (rVar != null) {
                                        linkedHashMap.put(rVar.a(), rVar);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    mVar3 = this;
                                    ref$ObjectRef = ref$ObjectRef5;
                                    c0Var2 = c0Var7;
                                    r4 = emptyListG3;
                                    r9 = 0;
                                    r11 = emptyListG2;
                                }
                            }
                            U(c0Var7 != null ? c0Var7.f36584l : null, new in.swiggy.android.commonapp.search.compose.result.r(12, this, b0Var));
                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                            if (!o(b0Var)) {
                                Unit unit = Unit.f87273a;
                                h hVar21 = (h) ref$ObjectRef5.f87429a;
                                Iterable iterableB = hVar21 != null ? hVar21.b() : null;
                                if (iterableB == null) {
                                    iterableB = kotlin.collections.a0.g();
                                }
                                CollectionsKt.I0(iterableB);
                                in.swiggy.android.widget.compose.kit.h0 h0Var15 = this.G;
                                i iVar15 = this.F;
                                y0.f(h0Var15, iVar15 != null ? iVar15.d() : null);
                                ArrayList arrayList2 = new ArrayList();
                                emptyListG3.iterator().getClass();
                                L(CollectionsKt.j0(arrayList2, emptyListG2));
                                if (ref$ObjectRef5.f87429a == null) {
                                    if ((c0Var7 != null ? c0Var7.h() : null) != null) {
                                        in.swiggy.android.compose.search.result.filters.i0 i0VarG14 = c0Var7.g();
                                        if (i0VarG14 != null) {
                                            i0VarG14.a();
                                        }
                                        in.swiggy.android.compose.search.result.filters.i0 i0VarJ14 = c0Var7.j();
                                        if (i0VarJ14 != null) {
                                            i0VarJ14.a();
                                        }
                                    }
                                }
                                return unit;
                            }
                            String str13 = str;
                            List list6 = this.A;
                            androidx.compose.foundation.lazy.staggeredgrid.t tVar12 = tVarO;
                            List list7 = this.B;
                            androidx.compose.foundation.lazy.staggeredgrid.t tVar13 = tVarE;
                            List list8 = this.C;
                            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                            Pair pair4 = pair3;
                            f0Var = f0VarB;
                            tVar2 = tVar13;
                            try {
                                SearchResultDelegate$publishSearchResults$5 searchResultDelegate$publishSearchResults$5 = new SearchResultDelegate$publishSearchResults$5(this, list, b0Var, str12, map2, list6, list7, list8, ref$ObjectRef5, null);
                                mVar = this;
                                try {
                                    searchResultDelegate$publishSearchResults$2.f36495a = b0Var;
                                    searchResultDelegate$publishSearchResults$2.b = c0Var7;
                                    searchResultDelegate$publishSearchResults$2.f36496c = tVar10;
                                    try {
                                        searchResultDelegate$publishSearchResults$2.f36497d = list;
                                        searchResultDelegate$publishSearchResults$2.f36498e = tVar2;
                                        searchResultDelegate$publishSearchResults$2.f36499f = f0Var;
                                        searchResultDelegate$publishSearchResults$2.f36500g = pair4;
                                        searchResultDelegate$publishSearchResults$2.f36501h = tVar12;
                                        searchResultDelegate$publishSearchResults$2.f36502i = str13;
                                        searchResultDelegate$publishSearchResults$2.f36503j = map2;
                                        emptyList = emptyListG2;
                                        try {
                                            searchResultDelegate$publishSearchResults$2.f36504k = emptyList;
                                            searchResultDelegate$publishSearchResults$2.f36505l = ref$ObjectRef4;
                                            emptyList2 = emptyListG3;
                                            try {
                                                searchResultDelegate$publishSearchResults$2.f36506m = emptyList2;
                                                searchResultDelegate$publishSearchResults$2.n = ref$ObjectRef5;
                                                searchResultDelegate$publishSearchResults$2.o = ref$ObjectRef4;
                                                searchResultDelegate$publishSearchResults$2.r = 1;
                                                Object objD = kotlinx.coroutines.n.D(eVar, searchResultDelegate$publishSearchResults$5, searchResultDelegate$publishSearchResults$2);
                                                if (objD == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                emptyList3 = emptyList;
                                                emptyList4 = emptyList2;
                                                map = map2;
                                                str3 = str13;
                                                ref$ObjectRef = ref$ObjectRef5;
                                                pair = pair4;
                                                obj2 = objD;
                                                b0Var2 = b0Var;
                                                ref$ObjectRef2 = ref$ObjectRef4;
                                                tVar3 = tVar12;
                                                ref$ObjectRef3 = ref$ObjectRef2;
                                                mVar6 = mVar;
                                                c0Var6 = c0Var7;
                                                ref$ObjectRef3.f87429a = obj2;
                                                obj5 = ref$ObjectRef2.f87429a;
                                                if (obj5 == null) {
                                                    obj3 = null;
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                xVarT = mVar6.T((x) obj5, b0Var2);
                                                ref$ObjectRef2.f87429a = xVarT;
                                                if (tVar3 != null) {
                                                    x xVar7 = xVarT;
                                                    z = true;
                                                    xVar6 = xVar7;
                                                    xVar5 = xVar7;
                                                    if (!tVar3.f4233a) {
                                                    }
                                                    listH = ((x) ref$ObjectRef2.f87429a).h();
                                                    kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                    if (!mVar6.o(b0Var2)) {
                                                        Unit unit2 = Unit.f87273a;
                                                        hVar20 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar20 != null) {
                                                            iterableG12 = hVar20.b();
                                                        } else {
                                                            iterableG12 = null;
                                                        }
                                                        if (iterableG12 == null) {
                                                            iterableG12 = kotlin.collections.a0.g();
                                                        }
                                                        setI11 = CollectionsKt.I0(iterableG12);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var16 = mVar6.G;
                                                        iVar14 = mVar6.F;
                                                        if (iVar14 != null) {
                                                            h0VarD12 = iVar14.d();
                                                        } else {
                                                            h0VarD12 = null;
                                                        }
                                                        Set setF = y0.f(h0Var16, h0VarD12);
                                                        List list9 = listH;
                                                        ArrayList arrayList3 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var13 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI11.contains(h0Var13)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList3, list9));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var6 != null) {
                                                                a0VarH12 = c0Var6.h();
                                                            } else {
                                                                a0VarH12 = null;
                                                            }
                                                            if (a0VarH12 != null) {
                                                                i0VarG13 = c0Var6.g();
                                                                if (i0VarG13 != null) {
                                                                    i0VarG13.a();
                                                                }
                                                                i0VarJ13 = c0Var6.j();
                                                                if (i0VarJ13 != null) {
                                                                    i0VarJ13.a();
                                                                }
                                                            }
                                                        }
                                                        return unit2;
                                                    }
                                                    if (c0Var6 != null) {
                                                        if (b0Var2.b() == null) {
                                                            a0VarH11 = null;
                                                        }
                                                        if (a0VarH11 != null) {
                                                            mVar6.y = a0VarH11;
                                                            mVar6.z = null;
                                                            mVar6.s.invoke(b0Var2, a0VarH11);
                                                            Unit unit3 = Unit.f87273a;
                                                            hVar19 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar19 != null) {
                                                                iterableG11 = hVar19.b();
                                                            } else {
                                                                iterableG11 = null;
                                                            }
                                                            if (iterableG11 == null) {
                                                                iterableG11 = kotlin.collections.a0.g();
                                                            }
                                                            setI10 = CollectionsKt.I0(iterableG11);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var17 = mVar6.G;
                                                            iVar13 = mVar6.F;
                                                            if (iVar13 != null) {
                                                                h0VarD11 = iVar13.d();
                                                            } else {
                                                                h0VarD11 = null;
                                                            }
                                                            Set setF2 = y0.f(h0Var17, h0VarD11);
                                                            List list10 = listH;
                                                            ArrayList arrayList4 = new ArrayList();
                                                            while (r4.hasNext()) {
                                                                h0Var12 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                if (setI10.contains(h0Var12)) {
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList4, list10));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                i0VarG12 = c0Var6.g();
                                                                if (i0VarG12 != null) {
                                                                    i0VarG12.a();
                                                                }
                                                                i0VarJ12 = c0Var6.j();
                                                                if (i0VarJ12 != null) {
                                                                    i0VarJ12.a();
                                                                }
                                                            }
                                                            return unit3;
                                                        }
                                                    }
                                                    f0 f0Var3 = f0Var;
                                                    pair2 = pair;
                                                    f0Var2 = f0Var3;
                                                    listK = listH;
                                                    zIsEmpty = listH.isEmpty();
                                                    tVar6 = tVar3;
                                                    tVar5 = tVar10;
                                                    str6 = str3;
                                                    str5 = "";
                                                    b0Var3 = b0Var2;
                                                    r6 = emptyList4;
                                                    mVar5 = mVar6;
                                                    c0Var4 = c0Var6;
                                                    b0Var4 = xVar5;
                                                    c0Var5 = c0Var4;
                                                    list2 = list;
                                                    kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                    if (!mVar5.o(b0Var3)) {
                                                        Unit unit4 = Unit.f87273a;
                                                        hVar17 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar17 != null) {
                                                            iterableG9 = hVar17.b();
                                                        } else {
                                                            iterableG9 = null;
                                                        }
                                                        if (iterableG9 == null) {
                                                            iterableG9 = kotlin.collections.a0.g();
                                                        }
                                                        setI8 = CollectionsKt.I0(iterableG9);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var18 = mVar5.G;
                                                        iVar11 = mVar5.F;
                                                        if (iVar11 != null) {
                                                            h0VarD9 = iVar11.d();
                                                        } else {
                                                            h0VarD9 = null;
                                                        }
                                                        Set setF3 = y0.f(h0Var18, h0VarD9);
                                                        List list11 = listK;
                                                        ArrayList arrayList5 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI8.contains(h0Var10)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList5, list11));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH9 = c0Var5.h();
                                                            } else {
                                                                a0VarH9 = null;
                                                            }
                                                            if (a0VarH9 != null) {
                                                                i0VarG10 = c0Var5.g();
                                                                if (i0VarG10 != null) {
                                                                    i0VarG10.a();
                                                                }
                                                                i0VarJ10 = c0Var5.j();
                                                                if (i0VarJ10 != null) {
                                                                    i0VarJ10.a();
                                                                }
                                                            }
                                                        }
                                                        return unit4;
                                                    }
                                                    f0VarB2 = ((f1) q0Var2.getValue()).b();
                                                    if (f0VarB2 == null) {
                                                        Unit unit5 = Unit.f87273a;
                                                        hVar16 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar16 != null) {
                                                            iterableG8 = hVar16.b();
                                                        } else {
                                                            iterableG8 = null;
                                                        }
                                                        if (iterableG8 == null) {
                                                            iterableG8 = kotlin.collections.a0.g();
                                                        }
                                                        setI7 = CollectionsKt.I0(iterableG8);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var19 = mVar5.G;
                                                        iVar10 = mVar5.F;
                                                        if (iVar10 != null) {
                                                            h0VarD8 = iVar10.d();
                                                        } else {
                                                            h0VarD8 = null;
                                                        }
                                                        Set setF4 = y0.f(h0Var19, h0VarD8);
                                                        List list12 = listK;
                                                        ArrayList arrayList6 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI7.contains(h0Var9)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList6, list12));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH8 = c0Var5.h();
                                                            } else {
                                                                a0VarH8 = null;
                                                            }
                                                            if (a0VarH8 != null) {
                                                                i0VarG9 = c0Var5.g();
                                                                if (i0VarG9 != null) {
                                                                    i0VarG9.a();
                                                                }
                                                                i0VarJ9 = c0Var5.j();
                                                                if (i0VarJ9 != null) {
                                                                    i0VarJ9.a();
                                                                }
                                                            }
                                                        }
                                                        return unit5;
                                                    }
                                                    if (f0VarB2.c() != b0Var3) {
                                                        Unit unit6 = Unit.f87273a;
                                                        hVar15 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar15 != null) {
                                                            iterableG7 = hVar15.b();
                                                        } else {
                                                            iterableG7 = null;
                                                        }
                                                        if (iterableG7 == null) {
                                                            iterableG7 = kotlin.collections.a0.g();
                                                        }
                                                        setI6 = CollectionsKt.I0(iterableG7);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var20 = mVar5.G;
                                                        iVar9 = mVar5.F;
                                                        if (iVar9 != null) {
                                                            h0VarD7 = iVar9.d();
                                                        } else {
                                                            h0VarD7 = null;
                                                        }
                                                        Set setF5 = y0.f(h0Var20, h0VarD7);
                                                        List list13 = listK;
                                                        ArrayList arrayList7 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI6.contains(h0Var8)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList7, list13));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH7 = c0Var5.h();
                                                            } else {
                                                                a0VarH7 = null;
                                                            }
                                                            if (a0VarH7 != null) {
                                                                i0VarG8 = c0Var5.g();
                                                                if (i0VarG8 != null) {
                                                                    i0VarG8.a();
                                                                }
                                                                i0VarJ8 = c0Var5.j();
                                                                if (i0VarJ8 != null) {
                                                                    i0VarJ8.a();
                                                                }
                                                            }
                                                        }
                                                        return unit6;
                                                    }
                                                    kVar2 = mVar5.f36926l;
                                                    if (tVar5 == null) {
                                                        mVar5.F = null;
                                                        if (c0Var5 == null) {
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xVar3 = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar3 != null) {
                                                            mapE = xVar3.e();
                                                        } else {
                                                            mapE = null;
                                                        }
                                                        if (mapE == null) {
                                                            mapE = p0.c();
                                                        }
                                                        Map map3 = mapE;
                                                        xVar4 = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar4 != null) {
                                                            listG = xVar4.f();
                                                        } else {
                                                            listG = null;
                                                        }
                                                        if (listG == null) {
                                                            listG = kotlin.collections.a0.g();
                                                        }
                                                        List list14 = listG;
                                                        qVarC = c0Var5.c();
                                                        if (qVarC != null) {
                                                            qVar2 = qVarC;
                                                        } else {
                                                            hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                                            if (hVarL != null) {
                                                                qVar3 = hVarL.f36875h;
                                                            } else {
                                                                qVar3 = null;
                                                            }
                                                            if (qVar3 == null) {
                                                                qVarC = mVar5.V;
                                                                qVar2 = qVarC;
                                                            } else {
                                                                qVar2 = qVar3;
                                                            }
                                                        }
                                                        h hVar22 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map3, list14, qVar2);
                                                        b0 b0Var6 = b0Var3;
                                                        list3 = listK;
                                                        tVar7 = tVar6;
                                                        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar4 = qVar2;
                                                        ref$ObjectRef.f87429a = hVar22;
                                                        LinkedHashMap linkedHashMap2 = mVar5.D;
                                                        mapC = b0Var6.c();
                                                        ?? r62 = r6;
                                                        if (mapC == null) {
                                                            mapC = p0.c();
                                                        }
                                                        hVar = (h) linkedHashMap2.put(new k(str6, mapC), hVar22);
                                                        if (hVar != null) {
                                                            G = hVar.b();
                                                        } else {
                                                            G = 0;
                                                        }
                                                        if (G == 0) {
                                                            G = kotlin.collections.a0.g();
                                                        }
                                                        mVar5.T = hVar22;
                                                        mVar5.U = tVar7;
                                                        mVar5.V = qVar4;
                                                        if (tVar2 != null) {
                                                            tVar8 = tVar7;
                                                        } else {
                                                            tVar8 = null;
                                                        }
                                                        mVar5.X = tVar8;
                                                        mVar5.P(c0Var5.j(), str6);
                                                        mapC2 = b0Var6.c();
                                                        if (mapC2 == null) {
                                                            mapC2 = p0.c();
                                                        }
                                                        kVar2.a(mapC2);
                                                        b0Var5 = b0Var6;
                                                        G = G;
                                                        list3 = list3;
                                                    } else {
                                                        ?? r63 = r6;
                                                        list3 = listK;
                                                        tVar7 = tVar6;
                                                        iVar2 = mVar5.F;
                                                        if (iVar2 != null) {
                                                            if (iVar2.a() != b0Var3) {
                                                                iVar2 = null;
                                                            }
                                                            if (iVar2 != null) {
                                                                S(iVar2.d(), iVar2.c());
                                                                kVar2.a(iVar2.b());
                                                            }
                                                        }
                                                        G = r63;
                                                        hVar = null;
                                                        b0Var5 = b0Var3;
                                                    }
                                                    emptyListG = kotlin.collections.a0.g();
                                                    mVar5.Y.k(list3);
                                                    f1Var = (f1) q0Var2.getValue();
                                                    f0VarB3 = f1Var.b();
                                                    if (f0VarB3 == null) {
                                                        Unit unit7 = Unit.f87273a;
                                                        hVar14 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar14 != null) {
                                                            iterableG6 = hVar14.b();
                                                        } else {
                                                            iterableG6 = null;
                                                        }
                                                        if (iterableG6 == null) {
                                                            iterableG6 = kotlin.collections.a0.g();
                                                        }
                                                        setI5 = CollectionsKt.I0(iterableG6);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var21 = mVar5.G;
                                                        iVar8 = mVar5.F;
                                                        if (iVar8 != null) {
                                                            h0VarD6 = iVar8.d();
                                                        } else {
                                                            h0VarD6 = null;
                                                        }
                                                        Set setF6 = y0.f(h0Var21, h0VarD6);
                                                        ArrayList arrayList8 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI5.contains(h0Var7)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList8, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH6 = c0Var5.h();
                                                            } else {
                                                                a0VarH6 = null;
                                                            }
                                                            if (a0VarH6 != null) {
                                                                i0VarG7 = c0Var5.g();
                                                                if (i0VarG7 != null) {
                                                                    i0VarG7.a();
                                                                }
                                                                i0VarJ7 = c0Var5.j();
                                                                if (i0VarJ7 != null) {
                                                                    i0VarJ7.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return unit7;
                                                    }
                                                    if (f0VarB3.c() != b0Var5) {
                                                        Unit unit8 = Unit.f87273a;
                                                        hVar13 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar13 != null) {
                                                            iterableG5 = hVar13.b();
                                                        } else {
                                                            iterableG5 = null;
                                                        }
                                                        if (iterableG5 == null) {
                                                            iterableG5 = kotlin.collections.a0.g();
                                                        }
                                                        setI4 = CollectionsKt.I0(iterableG5);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var22 = mVar5.G;
                                                        iVar7 = mVar5.F;
                                                        if (iVar7 != null) {
                                                            h0VarD5 = iVar7.d();
                                                        } else {
                                                            h0VarD5 = null;
                                                        }
                                                        Set setF7 = y0.f(h0Var22, h0VarD5);
                                                        ArrayList arrayList9 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI4.contains(h0Var6)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList9, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH5 = c0Var5.h();
                                                            } else {
                                                                a0VarH5 = null;
                                                            }
                                                            if (a0VarH5 != null) {
                                                                i0VarG6 = c0Var5.g();
                                                                if (i0VarG6 != null) {
                                                                    i0VarG6.a();
                                                                }
                                                                i0VarJ6 = c0Var5.j();
                                                                if (i0VarJ6 != null) {
                                                                    i0VarJ6.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return unit8;
                                                    }
                                                    xVar = (x) ref$ObjectRef2.f87429a;
                                                    if (xVar != null) {
                                                        mVar5.A = xVar.g();
                                                        mVar5.B = xVar.c();
                                                        mVar5.C = xVar.b();
                                                        mVar5.W = p0.o(map);
                                                    }
                                                    if (tVar5 != null) {
                                                        i0VarG = f0VarB3.f36601l;
                                                        if (i0VarG == null) {
                                                            if (pair2 != null) {
                                                                i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                                            } else {
                                                                i0Var = null;
                                                            }
                                                        }
                                                        i0Var = i0VarG;
                                                    } else if (c0Var5 != null) {
                                                        i0VarG = c0Var5.g();
                                                        i0Var = i0VarG;
                                                    } else {
                                                        i0Var = null;
                                                    }
                                                    if (tVar5 != null) {
                                                        i0VarJ = f0VarB3.f36602m;
                                                        if (i0VarJ == null) {
                                                            if (pair2 != null) {
                                                                i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                                            } else {
                                                                i0Var2 = null;
                                                            }
                                                        }
                                                        i0Var2 = i0VarJ;
                                                    } else if (c0Var5 != null) {
                                                        i0VarJ = c0Var5.j();
                                                        i0Var2 = i0VarJ;
                                                    } else {
                                                        i0Var2 = null;
                                                    }
                                                    str7 = str6;
                                                    q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                                                    q0Var = mVar5.h0;
                                                    if (tVar5 != null) {
                                                        q0Var.k(new in.swiggy.android.compose.mrocart.a());
                                                    }
                                                    hVar2 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar2 != null) {
                                                        if (!mVar5.n(hVar2)) {
                                                            Unit unit9 = Unit.f87273a;
                                                            hVar12 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar12 != null) {
                                                                iterableG4 = hVar12.b();
                                                            } else {
                                                                iterableG4 = null;
                                                            }
                                                            if (iterableG4 == null) {
                                                                iterableG4 = kotlin.collections.a0.g();
                                                            }
                                                            setI3 = CollectionsKt.I0(iterableG4);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var23 = mVar5.G;
                                                            iVar6 = mVar5.F;
                                                            if (iVar6 != null) {
                                                                h0VarD4 = iVar6.d();
                                                            } else {
                                                                h0VarD4 = null;
                                                            }
                                                            Set setF8 = y0.f(h0Var23, h0VarD4);
                                                            ArrayList arrayList10 = new ArrayList();
                                                            while (r4.hasNext()) {
                                                                h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                if (setI3.contains(h0Var5)) {
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList10, emptyListG));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                if (c0Var5 != null) {
                                                                    a0VarH4 = c0Var5.h();
                                                                } else {
                                                                    a0VarH4 = null;
                                                                }
                                                                if (a0VarH4 != null) {
                                                                    i0VarG5 = c0Var5.g();
                                                                    if (i0VarG5 != null) {
                                                                        i0VarG5.a();
                                                                    }
                                                                    i0VarJ5 = c0Var5.j();
                                                                    if (i0VarJ5 != null) {
                                                                        i0VarJ5.a();
                                                                    }
                                                                }
                                                            }
                                                            if (hVar != null) {
                                                                hVar.a();
                                                            }
                                                            return unit9;
                                                        }
                                                        q0Var.k(hVar2.b.b());
                                                        aVar = aVar2;
                                                        aVar.d(hVar2.b.a());
                                                        if (!mVar5.n(hVar2)) {
                                                            Unit unit10 = Unit.f87273a;
                                                            hVar11 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar11 != null) {
                                                                iterableG3 = hVar11.b();
                                                            } else {
                                                                iterableG3 = null;
                                                            }
                                                            if (iterableG3 == null) {
                                                                iterableG3 = kotlin.collections.a0.g();
                                                            }
                                                            setI2 = CollectionsKt.I0(iterableG3);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var24 = mVar5.G;
                                                            iVar5 = mVar5.F;
                                                            if (iVar5 != null) {
                                                                h0VarD3 = iVar5.d();
                                                            } else {
                                                                h0VarD3 = null;
                                                            }
                                                            Set setF9 = y0.f(h0Var24, h0VarD3);
                                                            ArrayList arrayList11 = new ArrayList();
                                                            while (r4.hasNext()) {
                                                                h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                if (setI2.contains(h0Var4)) {
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList11, emptyListG));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                if (c0Var5 != null) {
                                                                    a0VarH3 = c0Var5.h();
                                                                } else {
                                                                    a0VarH3 = null;
                                                                }
                                                                if (a0VarH3 != null) {
                                                                    i0VarG4 = c0Var5.g();
                                                                    if (i0VarG4 != null) {
                                                                        i0VarG4.a();
                                                                    }
                                                                    i0VarJ4 = c0Var5.j();
                                                                    if (i0VarJ4 != null) {
                                                                        i0VarJ4.a();
                                                                    }
                                                                }
                                                            }
                                                            if (hVar != null) {
                                                                hVar.a();
                                                            }
                                                            return unit10;
                                                        }
                                                        if (tVar2 != null) {
                                                            if (StringsKt.T((String) tVar2.f4239h)) {
                                                                strD = b0Var5.d();
                                                            } else {
                                                                strD = (String) tVar2.f4234c;
                                                            }
                                                            strD.getClass();
                                                            if (!aVar.f31610c) {
                                                                in.swiggy.android.searchresults.n nVar = aVar.f31609a;
                                                                nVar.getClass();
                                                                nVar.f64082m = strD;
                                                            }
                                                        }
                                                        if (!mVar5.n(hVar2)) {
                                                            Unit unit11 = Unit.f87273a;
                                                            hVar10 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar10 != null) {
                                                                iterableG2 = hVar10.b();
                                                            } else {
                                                                iterableG2 = null;
                                                            }
                                                            if (iterableG2 == null) {
                                                                iterableG2 = kotlin.collections.a0.g();
                                                            }
                                                            setI1 = CollectionsKt.I0(iterableG2);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var25 = mVar5.G;
                                                            iVar4 = mVar5.F;
                                                            if (iVar4 != null) {
                                                                h0VarD2 = iVar4.d();
                                                            } else {
                                                                h0VarD2 = null;
                                                            }
                                                            Set setF10 = y0.f(h0Var25, h0VarD2);
                                                            ArrayList arrayList12 = new ArrayList();
                                                            while (r4.hasNext()) {
                                                                h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                if (setI1.contains(h0Var3)) {
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList12, emptyListG));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                if (c0Var5 != null) {
                                                                    a0VarH2 = c0Var5.h();
                                                                } else {
                                                                    a0VarH2 = null;
                                                                }
                                                                if (a0VarH2 != null) {
                                                                    i0VarG3 = c0Var5.g();
                                                                    if (i0VarG3 != null) {
                                                                        i0VarG3.a();
                                                                    }
                                                                    i0VarJ3 = c0Var5.j();
                                                                    if (i0VarJ3 != null) {
                                                                        i0VarJ3.a();
                                                                    }
                                                                }
                                                            }
                                                            if (hVar != null) {
                                                                hVar.a();
                                                            }
                                                            return unit11;
                                                        }
                                                        xVar2 = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar2 != null) {
                                                            aVar.e(eVarA.a(), eVarA.b());
                                                        }
                                                    }
                                                    if (tVar2 != null) {
                                                        if (tVar7 != null) {
                                                            str8 = (String) tVar7.f4239h;
                                                        } else {
                                                            str8 = null;
                                                        }
                                                        if (str8 == null) {
                                                            str8 = str5;
                                                        }
                                                        mVar5.O = str8;
                                                    }
                                                    hVar3 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar3 != null) {
                                                        mVar5.O(hVar3, str7);
                                                    }
                                                    hVar4 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar4 != null) {
                                                        mVar5.E(hVar4, true);
                                                    }
                                                    hVar5 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar5 != null) {
                                                        if (!mVar5.n(hVar5)) {
                                                            hVar5 = null;
                                                        }
                                                        if (hVar5 != null) {
                                                            mVar5.o.e(qVar, true);
                                                        }
                                                    }
                                                    kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                    hVar6 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar6 != null) {
                                                        mVar5.e(hVar6);
                                                    }
                                                    hVar7 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar7 != null) {
                                                        mVar5.V(hVar7);
                                                    }
                                                    hVar8 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar8 != null) {
                                                        if (!mVar5.n(hVar8)) {
                                                            hVar8 = null;
                                                        }
                                                        if (hVar8 != null) {
                                                            mVar5.r.invoke();
                                                        }
                                                    }
                                                    hVar9 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar9 != null) {
                                                        iterableG = hVar9.b();
                                                    } else {
                                                        iterableG = null;
                                                    }
                                                    if (iterableG == null) {
                                                        iterableG = kotlin.collections.a0.g();
                                                    }
                                                    setI0 = CollectionsKt.I0(iterableG);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var26 = mVar5.G;
                                                    iVar3 = mVar5.F;
                                                    if (iVar3 != null) {
                                                        h0VarD = iVar3.d();
                                                    } else {
                                                        h0VarD = null;
                                                    }
                                                    Set setF11 = y0.f(h0Var26, h0VarD);
                                                    ArrayList arrayList13 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI0.contains(h0Var2)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList13, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH = c0Var5.h();
                                                        } else {
                                                            a0VarH = null;
                                                        }
                                                        if (a0VarH != null) {
                                                            i0VarG2 = c0Var5.g();
                                                            if (i0VarG2 != null) {
                                                                i0VarG2.a();
                                                            }
                                                            i0VarJ2 = c0Var5.j();
                                                            if (i0VarJ2 != null) {
                                                                i0VarJ2.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return Unit.f87273a;
                                                }
                                                xVar6 = xVarT;
                                                z = true;
                                                zD = xVar6.d();
                                                xVar5 = xVar6;
                                                if (zD == z) {
                                                    xVar5 = xVar6;
                                                    if (mVar6.o(b0Var2)) {
                                                        if (tVar3 != null) {
                                                            tVar9 = new androidx.compose.foundation.lazy.staggeredgrid.t((ArrayList) tVar3.b, (String) tVar3.f4234c, true, (String) tVar3.f4235d, (String) tVar3.f4236e, (Map) tVar3.f4237f, (String) tVar3.f4238g, (String) tVar3.f4239h);
                                                        } else {
                                                            tVar9 = null;
                                                        }
                                                        tVar3 = tVar9;
                                                        xVar5 = xVar6;
                                                    }
                                                }
                                                listH = ((x) ref$ObjectRef2.f87429a).h();
                                                kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                if (!mVar6.o(b0Var2)) {
                                                    Unit unit12 = Unit.f87273a;
                                                    hVar20 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar20 != null) {
                                                        iterableG12 = hVar20.b();
                                                    } else {
                                                        iterableG12 = null;
                                                    }
                                                    if (iterableG12 == null) {
                                                        iterableG12 = kotlin.collections.a0.g();
                                                    }
                                                    setI11 = CollectionsKt.I0(iterableG12);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var110 = mVar6.G;
                                                    iVar14 = mVar6.F;
                                                    if (iVar14 != null) {
                                                        h0VarD12 = iVar14.d();
                                                    } else {
                                                        h0VarD12 = null;
                                                    }
                                                    Set setF12 = y0.f(h0Var110, h0VarD12);
                                                    List list15 = listH;
                                                    ArrayList arrayList14 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var13 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI11.contains(h0Var13)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList14, list15));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var6 != null) {
                                                            a0VarH12 = c0Var6.h();
                                                        } else {
                                                            a0VarH12 = null;
                                                        }
                                                        if (a0VarH12 != null) {
                                                            i0VarG13 = c0Var6.g();
                                                            if (i0VarG13 != null) {
                                                                i0VarG13.a();
                                                            }
                                                            i0VarJ13 = c0Var6.j();
                                                            if (i0VarJ13 != null) {
                                                                i0VarJ13.a();
                                                            }
                                                        }
                                                    }
                                                    return unit12;
                                                }
                                                if (c0Var6 != null) {
                                                    if (b0Var2.b() == null) {
                                                        a0VarH11 = null;
                                                    }
                                                    if (a0VarH11 != null) {
                                                        mVar6.y = a0VarH11;
                                                        mVar6.z = null;
                                                        mVar6.s.invoke(b0Var2, a0VarH11);
                                                        Unit unit13 = Unit.f87273a;
                                                        hVar19 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar19 != null) {
                                                            iterableG11 = hVar19.b();
                                                        } else {
                                                            iterableG11 = null;
                                                        }
                                                        if (iterableG11 == null) {
                                                            iterableG11 = kotlin.collections.a0.g();
                                                        }
                                                        setI10 = CollectionsKt.I0(iterableG11);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var111 = mVar6.G;
                                                        iVar13 = mVar6.F;
                                                        if (iVar13 != null) {
                                                            h0VarD11 = iVar13.d();
                                                        } else {
                                                            h0VarD11 = null;
                                                        }
                                                        Set setF13 = y0.f(h0Var111, h0VarD11);
                                                        List list16 = listH;
                                                        ArrayList arrayList15 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var12 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI10.contains(h0Var12)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList15, list16));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            i0VarG12 = c0Var6.g();
                                                            if (i0VarG12 != null) {
                                                                i0VarG12.a();
                                                            }
                                                            i0VarJ12 = c0Var6.j();
                                                            if (i0VarJ12 != null) {
                                                                i0VarJ12.a();
                                                            }
                                                        }
                                                        return unit13;
                                                    }
                                                }
                                                f0 f0Var4 = f0Var;
                                                pair2 = pair;
                                                f0Var2 = f0Var4;
                                                listK = listH;
                                                zIsEmpty = listH.isEmpty();
                                                tVar6 = tVar3;
                                                tVar5 = tVar10;
                                                str6 = str3;
                                                str5 = "";
                                                b0Var3 = b0Var2;
                                                r6 = emptyList4;
                                                mVar5 = mVar6;
                                                c0Var4 = c0Var6;
                                                b0Var4 = xVar5;
                                                c0Var5 = c0Var4;
                                                list2 = list;
                                                kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                if (!mVar5.o(b0Var3)) {
                                                    Unit unit14 = Unit.f87273a;
                                                    hVar17 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar17 != null) {
                                                        iterableG9 = hVar17.b();
                                                    } else {
                                                        iterableG9 = null;
                                                    }
                                                    if (iterableG9 == null) {
                                                        iterableG9 = kotlin.collections.a0.g();
                                                    }
                                                    setI8 = CollectionsKt.I0(iterableG9);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var112 = mVar5.G;
                                                    iVar11 = mVar5.F;
                                                    if (iVar11 != null) {
                                                        h0VarD9 = iVar11.d();
                                                    } else {
                                                        h0VarD9 = null;
                                                    }
                                                    Set setF14 = y0.f(h0Var112, h0VarD9);
                                                    List list17 = listK;
                                                    ArrayList arrayList16 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI8.contains(h0Var10)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList16, list17));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH9 = c0Var5.h();
                                                        } else {
                                                            a0VarH9 = null;
                                                        }
                                                        if (a0VarH9 != null) {
                                                            i0VarG10 = c0Var5.g();
                                                            if (i0VarG10 != null) {
                                                                i0VarG10.a();
                                                            }
                                                            i0VarJ10 = c0Var5.j();
                                                            if (i0VarJ10 != null) {
                                                                i0VarJ10.a();
                                                            }
                                                        }
                                                    }
                                                    return unit14;
                                                }
                                                f0VarB2 = ((f1) q0Var2.getValue()).b();
                                                if (f0VarB2 == null) {
                                                    Unit unit15 = Unit.f87273a;
                                                    hVar16 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar16 != null) {
                                                        iterableG8 = hVar16.b();
                                                    } else {
                                                        iterableG8 = null;
                                                    }
                                                    if (iterableG8 == null) {
                                                        iterableG8 = kotlin.collections.a0.g();
                                                    }
                                                    setI7 = CollectionsKt.I0(iterableG8);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var113 = mVar5.G;
                                                    iVar10 = mVar5.F;
                                                    if (iVar10 != null) {
                                                        h0VarD8 = iVar10.d();
                                                    } else {
                                                        h0VarD8 = null;
                                                    }
                                                    Set setF15 = y0.f(h0Var113, h0VarD8);
                                                    List list18 = listK;
                                                    ArrayList arrayList17 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI7.contains(h0Var9)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList17, list18));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH8 = c0Var5.h();
                                                        } else {
                                                            a0VarH8 = null;
                                                        }
                                                        if (a0VarH8 != null) {
                                                            i0VarG9 = c0Var5.g();
                                                            if (i0VarG9 != null) {
                                                                i0VarG9.a();
                                                            }
                                                            i0VarJ9 = c0Var5.j();
                                                            if (i0VarJ9 != null) {
                                                                i0VarJ9.a();
                                                            }
                                                        }
                                                    }
                                                    return unit15;
                                                }
                                                if (f0VarB2.c() != b0Var3) {
                                                    Unit unit16 = Unit.f87273a;
                                                    hVar15 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar15 != null) {
                                                        iterableG7 = hVar15.b();
                                                    } else {
                                                        iterableG7 = null;
                                                    }
                                                    if (iterableG7 == null) {
                                                        iterableG7 = kotlin.collections.a0.g();
                                                    }
                                                    setI6 = CollectionsKt.I0(iterableG7);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var27 = mVar5.G;
                                                    iVar9 = mVar5.F;
                                                    if (iVar9 != null) {
                                                        h0VarD7 = iVar9.d();
                                                    } else {
                                                        h0VarD7 = null;
                                                    }
                                                    Set setF16 = y0.f(h0Var27, h0VarD7);
                                                    List list19 = listK;
                                                    ArrayList arrayList18 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI6.contains(h0Var8)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList18, list19));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH7 = c0Var5.h();
                                                        } else {
                                                            a0VarH7 = null;
                                                        }
                                                        if (a0VarH7 != null) {
                                                            i0VarG8 = c0Var5.g();
                                                            if (i0VarG8 != null) {
                                                                i0VarG8.a();
                                                            }
                                                            i0VarJ8 = c0Var5.j();
                                                            if (i0VarJ8 != null) {
                                                                i0VarJ8.a();
                                                            }
                                                        }
                                                    }
                                                    return unit16;
                                                }
                                                kVar2 = mVar5.f36926l;
                                                if (tVar5 == null) {
                                                    mVar5.F = null;
                                                    if (c0Var5 == null) {
                                                        throw new IllegalArgumentException("Required value was null.");
                                                    }
                                                    xVar3 = (x) ref$ObjectRef2.f87429a;
                                                    if (xVar3 != null) {
                                                        mapE = xVar3.e();
                                                    } else {
                                                        mapE = null;
                                                    }
                                                    if (mapE == null) {
                                                        mapE = p0.c();
                                                    }
                                                    Map map4 = mapE;
                                                    xVar4 = (x) ref$ObjectRef2.f87429a;
                                                    if (xVar4 != null) {
                                                        listG = xVar4.f();
                                                    } else {
                                                        listG = null;
                                                    }
                                                    if (listG == null) {
                                                        listG = kotlin.collections.a0.g();
                                                    }
                                                    List list110 = listG;
                                                    qVarC = c0Var5.c();
                                                    if (qVarC != null) {
                                                        qVar2 = qVarC;
                                                    } else {
                                                        hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                                        if (hVarL != null) {
                                                            qVar3 = hVarL.f36875h;
                                                        } else {
                                                            qVar3 = null;
                                                        }
                                                        if (qVar3 == null) {
                                                            qVarC = mVar5.V;
                                                            qVar2 = qVarC;
                                                        } else {
                                                            qVar2 = qVar3;
                                                        }
                                                    }
                                                    h hVar23 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map4, list110, qVar2);
                                                    b0 b0Var7 = b0Var3;
                                                    list3 = listK;
                                                    tVar7 = tVar6;
                                                    in.swiggy.android.commonapp.search.compose.result.overlays.q qVar5 = qVar2;
                                                    ref$ObjectRef.f87429a = hVar23;
                                                    LinkedHashMap linkedHashMap3 = mVar5.D;
                                                    mapC = b0Var7.c();
                                                    ?? r64 = r6;
                                                    if (mapC == null) {
                                                        mapC = p0.c();
                                                    }
                                                    hVar = (h) linkedHashMap3.put(new k(str6, mapC), hVar23);
                                                    if (hVar != null) {
                                                        G = hVar.b();
                                                    } else {
                                                        G = 0;
                                                    }
                                                    if (G == 0) {
                                                        G = kotlin.collections.a0.g();
                                                    }
                                                    mVar5.T = hVar23;
                                                    mVar5.U = tVar7;
                                                    mVar5.V = qVar5;
                                                    if (tVar2 != null) {
                                                        tVar8 = tVar7;
                                                    } else {
                                                        tVar8 = null;
                                                    }
                                                    mVar5.X = tVar8;
                                                    mVar5.P(c0Var5.j(), str6);
                                                    mapC2 = b0Var7.c();
                                                    if (mapC2 == null) {
                                                        mapC2 = p0.c();
                                                    }
                                                    kVar2.a(mapC2);
                                                    b0Var5 = b0Var7;
                                                    G = G;
                                                    list3 = list3;
                                                } else {
                                                    ?? r65 = r6;
                                                    list3 = listK;
                                                    tVar7 = tVar6;
                                                    iVar2 = mVar5.F;
                                                    if (iVar2 != null) {
                                                        if (iVar2.a() != b0Var3) {
                                                            iVar2 = null;
                                                        }
                                                        if (iVar2 != null) {
                                                            S(iVar2.d(), iVar2.c());
                                                            kVar2.a(iVar2.b());
                                                        }
                                                    }
                                                    G = r65;
                                                    hVar = null;
                                                    b0Var5 = b0Var3;
                                                }
                                                emptyListG = kotlin.collections.a0.g();
                                                mVar5.Y.k(list3);
                                                f1Var = (f1) q0Var2.getValue();
                                                f0VarB3 = f1Var.b();
                                                if (f0VarB3 == null) {
                                                    Unit unit17 = Unit.f87273a;
                                                    hVar14 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar14 != null) {
                                                        iterableG6 = hVar14.b();
                                                    } else {
                                                        iterableG6 = null;
                                                    }
                                                    if (iterableG6 == null) {
                                                        iterableG6 = kotlin.collections.a0.g();
                                                    }
                                                    setI5 = CollectionsKt.I0(iterableG6);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var28 = mVar5.G;
                                                    iVar8 = mVar5.F;
                                                    if (iVar8 != null) {
                                                        h0VarD6 = iVar8.d();
                                                    } else {
                                                        h0VarD6 = null;
                                                    }
                                                    Set setF17 = y0.f(h0Var28, h0VarD6);
                                                    ArrayList arrayList19 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI5.contains(h0Var7)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList19, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH6 = c0Var5.h();
                                                        } else {
                                                            a0VarH6 = null;
                                                        }
                                                        if (a0VarH6 != null) {
                                                            i0VarG7 = c0Var5.g();
                                                            if (i0VarG7 != null) {
                                                                i0VarG7.a();
                                                            }
                                                            i0VarJ7 = c0Var5.j();
                                                            if (i0VarJ7 != null) {
                                                                i0VarJ7.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return unit17;
                                                }
                                                if (f0VarB3.c() != b0Var5) {
                                                    Unit unit18 = Unit.f87273a;
                                                    hVar13 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar13 != null) {
                                                        iterableG5 = hVar13.b();
                                                    } else {
                                                        iterableG5 = null;
                                                    }
                                                    if (iterableG5 == null) {
                                                        iterableG5 = kotlin.collections.a0.g();
                                                    }
                                                    setI4 = CollectionsKt.I0(iterableG5);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var29 = mVar5.G;
                                                    iVar7 = mVar5.F;
                                                    if (iVar7 != null) {
                                                        h0VarD5 = iVar7.d();
                                                    } else {
                                                        h0VarD5 = null;
                                                    }
                                                    Set setF18 = y0.f(h0Var29, h0VarD5);
                                                    ArrayList arrayList20 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI4.contains(h0Var6)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList20, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH5 = c0Var5.h();
                                                        } else {
                                                            a0VarH5 = null;
                                                        }
                                                        if (a0VarH5 != null) {
                                                            i0VarG6 = c0Var5.g();
                                                            if (i0VarG6 != null) {
                                                                i0VarG6.a();
                                                            }
                                                            i0VarJ6 = c0Var5.j();
                                                            if (i0VarJ6 != null) {
                                                                i0VarJ6.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return unit18;
                                                }
                                                xVar = (x) ref$ObjectRef2.f87429a;
                                                if (xVar != null) {
                                                    mVar5.A = xVar.g();
                                                    mVar5.B = xVar.c();
                                                    mVar5.C = xVar.b();
                                                    mVar5.W = p0.o(map);
                                                }
                                                if (tVar5 != null) {
                                                    i0VarG = f0VarB3.f36601l;
                                                    if (i0VarG == null) {
                                                        if (pair2 != null) {
                                                            i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                                        } else {
                                                            i0Var = null;
                                                        }
                                                    }
                                                    i0Var = i0VarG;
                                                } else if (c0Var5 != null) {
                                                    i0VarG = c0Var5.g();
                                                    i0Var = i0VarG;
                                                } else {
                                                    i0Var = null;
                                                }
                                                if (tVar5 != null) {
                                                    i0VarJ = f0VarB3.f36602m;
                                                    if (i0VarJ == null) {
                                                        if (pair2 != null) {
                                                            i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                                        } else {
                                                            i0Var2 = null;
                                                        }
                                                    }
                                                    i0Var2 = i0VarJ;
                                                } else if (c0Var5 != null) {
                                                    i0VarJ = c0Var5.j();
                                                    i0Var2 = i0VarJ;
                                                } else {
                                                    i0Var2 = null;
                                                }
                                                str7 = str6;
                                                q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                                                q0Var = mVar5.h0;
                                                if (tVar5 != null) {
                                                    q0Var.k(new in.swiggy.android.compose.mrocart.a());
                                                }
                                                hVar2 = (h) ref$ObjectRef.f87429a;
                                                if (hVar2 != null) {
                                                    if (!mVar5.n(hVar2)) {
                                                        Unit unit19 = Unit.f87273a;
                                                        hVar12 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar12 != null) {
                                                            iterableG4 = hVar12.b();
                                                        } else {
                                                            iterableG4 = null;
                                                        }
                                                        if (iterableG4 == null) {
                                                            iterableG4 = kotlin.collections.a0.g();
                                                        }
                                                        setI3 = CollectionsKt.I0(iterableG4);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var210 = mVar5.G;
                                                        iVar6 = mVar5.F;
                                                        if (iVar6 != null) {
                                                            h0VarD4 = iVar6.d();
                                                        } else {
                                                            h0VarD4 = null;
                                                        }
                                                        Set setF19 = y0.f(h0Var210, h0VarD4);
                                                        ArrayList arrayList110 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI3.contains(h0Var5)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList110, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH4 = c0Var5.h();
                                                            } else {
                                                                a0VarH4 = null;
                                                            }
                                                            if (a0VarH4 != null) {
                                                                i0VarG5 = c0Var5.g();
                                                                if (i0VarG5 != null) {
                                                                    i0VarG5.a();
                                                                }
                                                                i0VarJ5 = c0Var5.j();
                                                                if (i0VarJ5 != null) {
                                                                    i0VarJ5.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return unit19;
                                                    }
                                                    q0Var.k(hVar2.b.b());
                                                    aVar = aVar2;
                                                    aVar.d(hVar2.b.a());
                                                    if (!mVar5.n(hVar2)) {
                                                        Unit unit110 = Unit.f87273a;
                                                        hVar11 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar11 != null) {
                                                            iterableG3 = hVar11.b();
                                                        } else {
                                                            iterableG3 = null;
                                                        }
                                                        if (iterableG3 == null) {
                                                            iterableG3 = kotlin.collections.a0.g();
                                                        }
                                                        setI2 = CollectionsKt.I0(iterableG3);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var211 = mVar5.G;
                                                        iVar5 = mVar5.F;
                                                        if (iVar5 != null) {
                                                            h0VarD3 = iVar5.d();
                                                        } else {
                                                            h0VarD3 = null;
                                                        }
                                                        Set setF20 = y0.f(h0Var211, h0VarD3);
                                                        ArrayList arrayList111 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI2.contains(h0Var4)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList111, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH3 = c0Var5.h();
                                                            } else {
                                                                a0VarH3 = null;
                                                            }
                                                            if (a0VarH3 != null) {
                                                                i0VarG4 = c0Var5.g();
                                                                if (i0VarG4 != null) {
                                                                    i0VarG4.a();
                                                                }
                                                                i0VarJ4 = c0Var5.j();
                                                                if (i0VarJ4 != null) {
                                                                    i0VarJ4.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return unit110;
                                                    }
                                                    if (tVar2 != null) {
                                                        if (StringsKt.T((String) tVar2.f4239h)) {
                                                            strD = b0Var5.d();
                                                        } else {
                                                            strD = (String) tVar2.f4234c;
                                                        }
                                                        strD.getClass();
                                                        if (!aVar.f31610c) {
                                                            in.swiggy.android.searchresults.n nVar2 = aVar.f31609a;
                                                            nVar2.getClass();
                                                            nVar2.f64082m = strD;
                                                        }
                                                    }
                                                    if (!mVar5.n(hVar2)) {
                                                        Unit unit111 = Unit.f87273a;
                                                        hVar10 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar10 != null) {
                                                            iterableG2 = hVar10.b();
                                                        } else {
                                                            iterableG2 = null;
                                                        }
                                                        if (iterableG2 == null) {
                                                            iterableG2 = kotlin.collections.a0.g();
                                                        }
                                                        setI1 = CollectionsKt.I0(iterableG2);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var212 = mVar5.G;
                                                        iVar4 = mVar5.F;
                                                        if (iVar4 != null) {
                                                            h0VarD2 = iVar4.d();
                                                        } else {
                                                            h0VarD2 = null;
                                                        }
                                                        Set setF110 = y0.f(h0Var212, h0VarD2);
                                                        ArrayList arrayList112 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI1.contains(h0Var3)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList112, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH2 = c0Var5.h();
                                                            } else {
                                                                a0VarH2 = null;
                                                            }
                                                            if (a0VarH2 != null) {
                                                                i0VarG3 = c0Var5.g();
                                                                if (i0VarG3 != null) {
                                                                    i0VarG3.a();
                                                                }
                                                                i0VarJ3 = c0Var5.j();
                                                                if (i0VarJ3 != null) {
                                                                    i0VarJ3.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return unit111;
                                                    }
                                                    xVar2 = (x) ref$ObjectRef2.f87429a;
                                                    if (xVar2 != null) {
                                                        aVar.e(eVarA.a(), eVarA.b());
                                                    }
                                                }
                                                if (tVar2 != null) {
                                                    if (tVar7 != null) {
                                                        str8 = (String) tVar7.f4239h;
                                                    } else {
                                                        str8 = null;
                                                    }
                                                    if (str8 == null) {
                                                        str8 = str5;
                                                    }
                                                    mVar5.O = str8;
                                                }
                                                hVar3 = (h) ref$ObjectRef.f87429a;
                                                if (hVar3 != null) {
                                                    mVar5.O(hVar3, str7);
                                                }
                                                hVar4 = (h) ref$ObjectRef.f87429a;
                                                if (hVar4 != null) {
                                                    mVar5.E(hVar4, true);
                                                }
                                                hVar5 = (h) ref$ObjectRef.f87429a;
                                                if (hVar5 != null) {
                                                    if (!mVar5.n(hVar5)) {
                                                        hVar5 = null;
                                                    }
                                                    if (hVar5 != null) {
                                                        mVar5.o.e(qVar, true);
                                                    }
                                                }
                                                kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                hVar6 = (h) ref$ObjectRef.f87429a;
                                                if (hVar6 != null) {
                                                    mVar5.e(hVar6);
                                                }
                                                hVar7 = (h) ref$ObjectRef.f87429a;
                                                if (hVar7 != null) {
                                                    mVar5.V(hVar7);
                                                }
                                                hVar8 = (h) ref$ObjectRef.f87429a;
                                                if (hVar8 != null) {
                                                    if (!mVar5.n(hVar8)) {
                                                        hVar8 = null;
                                                    }
                                                    if (hVar8 != null) {
                                                        mVar5.r.invoke();
                                                    }
                                                }
                                                hVar9 = (h) ref$ObjectRef.f87429a;
                                                if (hVar9 != null) {
                                                    iterableG = hVar9.b();
                                                } else {
                                                    iterableG = null;
                                                }
                                                if (iterableG == null) {
                                                    iterableG = kotlin.collections.a0.g();
                                                }
                                                setI0 = CollectionsKt.I0(iterableG);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var213 = mVar5.G;
                                                iVar3 = mVar5.F;
                                                if (iVar3 != null) {
                                                    h0VarD = iVar3.d();
                                                } else {
                                                    h0VarD = null;
                                                }
                                                Set setF111 = y0.f(h0Var213, h0VarD);
                                                ArrayList arrayList113 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI0.contains(h0Var2)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList113, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH = c0Var5.h();
                                                    } else {
                                                        a0VarH = null;
                                                    }
                                                    if (a0VarH != null) {
                                                        i0VarG2 = c0Var5.g();
                                                        if (i0VarG2 != null) {
                                                            i0VarG2.a();
                                                        }
                                                        i0VarJ2 = c0Var5.j();
                                                        if (i0VarJ2 != null) {
                                                            i0VarJ2.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return Unit.f87273a;
                                                r12 = listK;
                                                r5 = r6;
                                                mVar4 = mVar5;
                                                c0Var3 = c0Var5;
                                                r9 = 0;
                                                r4 = r5;
                                                mVar3 = mVar4;
                                                r11 = r12;
                                                c0Var2 = c0Var3;
                                                emptyList5 = emptyList3;
                                                r11 = listH;
                                                r4 = emptyList4;
                                                mVar3 = mVar6;
                                                r9 = emptyList5;
                                                c0Var2 = c0Var6;
                                                obj4 = obj3;
                                                r11 = emptyList3;
                                                r4 = emptyList4;
                                                mVar3 = mVar6;
                                                r9 = obj4;
                                                c0Var2 = c0Var6;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = null;
                                                mVar2 = mVar;
                                                ref$ObjectRef = ref$ObjectRef5;
                                                c0Var2 = c0Var7;
                                                r11 = emptyList;
                                                r4 = emptyList2;
                                                r9 = obj;
                                                mVar3 = mVar2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            emptyList2 = emptyListG3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        emptyList2 = emptyListG3;
                                        emptyList = emptyListG2;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    emptyList2 = emptyListG3;
                                    emptyList = emptyListG2;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                mVar = this;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            mVar2 = this;
                            obj = null;
                            emptyList = emptyListG2;
                            emptyList2 = emptyListG3;
                            ref$ObjectRef = ref$ObjectRef5;
                            c0Var2 = c0Var7;
                            r11 = emptyList;
                            r4 = emptyList2;
                            r9 = obj;
                            mVar3 = mVar2;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        mVar = this;
                        emptyList = emptyListG2;
                        emptyList2 = emptyListG3;
                    }
                    obj = null;
                    mVar2 = mVar;
                    ref$ObjectRef = ref$ObjectRef5;
                    c0Var2 = c0Var7;
                    r11 = emptyList;
                    r4 = emptyList2;
                    r9 = obj;
                    mVar3 = mVar2;
                } else {
                    androidx.compose.foundation.lazy.staggeredgrid.t tVar14 = tVarO;
                    String str14 = str;
                    tVar2 = tVarE;
                    m mVar7 = this;
                    Pair pair5 = pair3;
                    try {
                        try {
                            Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
                            in.swiggy.android.accounts.components.ui.header.m mVar8 = new in.swiggy.android.accounts.components.ui.header.m(18, ref$ObjectRef6, mVar7, b0Var);
                            try {
                                try {
                                    tVar4 = tVar14;
                                    try {
                                        str4 = str14;
                                        try {
                                            r29 = emptyListG3;
                                            try {
                                                pair5 = pair5;
                                                try {
                                                    h0VarB = mVar7.f36921g.b(tVar10, b0Var.f36559a, b0Var.f36566i, (String) mVar7.t.invoke(), mVar8, new in.swiggy.android.accounts.components.ui.header.m(19, mVar8, mVar7, b0Var));
                                                    str5 = "";
                                                    r210 = r29;
                                                } catch (CancellationException e2) {
                                                    throw e2;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str5 = "";
                                                    in.swiggy.android.commons.utils.w.i("SearchResultDelegate", str5, e);
                                                    h0VarB = null;
                                                    r210 = r29;
                                                }
                                            } catch (CancellationException e4) {
                                                throw e4;
                                            } catch (Exception e5) {
                                                e = e5;
                                                pair5 = pair5;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                r28 = emptyListG2;
                                                ref$ObjectRef = ref$ObjectRef5;
                                                c0Var3 = c0Var7;
                                                r12 = r28;
                                                r5 = r29;
                                                mVar4 = mVar7;
                                                r9 = 0;
                                                r4 = r5;
                                                mVar3 = mVar4;
                                                r11 = r12;
                                                c0Var2 = c0Var3;
                                                hVar18 = (h) ref$ObjectRef.f87429a;
                                                if (hVar18 != null) {
                                                    iterableG10 = hVar18.b();
                                                } else {
                                                    iterableG10 = null;
                                                }
                                                if (iterableG10 == null) {
                                                    iterableG10 = kotlin.collections.a0.g();
                                                }
                                                setI9 = CollectionsKt.I0(iterableG10);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var30 = mVar3.G;
                                                iVar12 = mVar3.F;
                                                if (iVar12 != null) {
                                                    h0VarD10 = iVar12.d();
                                                } else {
                                                    h0VarD10 = null;
                                                }
                                                Set setF21 = y0.f(h0Var30, h0VarD10);
                                                Collection collection = (Collection) r11;
                                                ArrayList arrayList21 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI9.contains(h0Var11)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList21, collection));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var2 != null) {
                                                        a0VarH10 = c0Var2.h();
                                                    } else {
                                                        a0VarH10 = null;
                                                    }
                                                    if (a0VarH10 != null) {
                                                        i0VarG11 = c0Var2.g();
                                                        if (i0VarG11 != null) {
                                                            i0VarG11.a();
                                                        }
                                                        i0VarJ11 = c0Var2.j();
                                                        if (i0VarJ11 != null) {
                                                            i0VarJ11.a();
                                                        }
                                                    }
                                                }
                                                if (r9 != 0) {
                                                    r9.a();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            pair5 = pair5;
                                            r29 = emptyListG3;
                                            str5 = "";
                                            in.swiggy.android.commons.utils.w.i("SearchResultDelegate", str5, e);
                                            h0VarB = null;
                                            r210 = r29;
                                            ref$ObjectRef6.f87429a = h0VarB;
                                            tVar5 = tVar;
                                            map = map2;
                                            listK = kotlin.collections.a0.k(h0VarB);
                                            zIsEmpty = false;
                                            ref$ObjectRef = ref$ObjectRef5;
                                            b0Var3 = b0Var;
                                            f0Var2 = f0VarB;
                                            tVar6 = tVar4;
                                            ref$ObjectRef2 = ref$ObjectRef4;
                                            r6 = r210;
                                            str6 = str4;
                                            pair2 = pair5;
                                            mVar5 = mVar7;
                                            c0Var4 = c0Var7;
                                            b0Var4 = b0Var;
                                            c0Var5 = c0Var4;
                                            list2 = list;
                                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                            if (!mVar5.o(b0Var3)) {
                                                Unit unit112 = Unit.f87273a;
                                                hVar17 = (h) ref$ObjectRef.f87429a;
                                                if (hVar17 != null) {
                                                    iterableG9 = hVar17.b();
                                                } else {
                                                    iterableG9 = null;
                                                }
                                                if (iterableG9 == null) {
                                                    iterableG9 = kotlin.collections.a0.g();
                                                }
                                                setI8 = CollectionsKt.I0(iterableG9);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var114 = mVar5.G;
                                                iVar11 = mVar5.F;
                                                if (iVar11 != null) {
                                                    h0VarD9 = iVar11.d();
                                                } else {
                                                    h0VarD9 = null;
                                                }
                                                Set setF112 = y0.f(h0Var114, h0VarD9);
                                                List list111 = listK;
                                                ArrayList arrayList114 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI8.contains(h0Var10)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList114, list111));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH9 = c0Var5.h();
                                                    } else {
                                                        a0VarH9 = null;
                                                    }
                                                    if (a0VarH9 != null) {
                                                        i0VarG10 = c0Var5.g();
                                                        if (i0VarG10 != null) {
                                                            i0VarG10.a();
                                                        }
                                                        i0VarJ10 = c0Var5.j();
                                                        if (i0VarJ10 != null) {
                                                            i0VarJ10.a();
                                                        }
                                                    }
                                                }
                                                return unit112;
                                            }
                                            f0VarB2 = ((f1) q0Var2.getValue()).b();
                                            if (f0VarB2 == null) {
                                                Unit unit113 = Unit.f87273a;
                                                hVar16 = (h) ref$ObjectRef.f87429a;
                                                if (hVar16 != null) {
                                                    iterableG8 = hVar16.b();
                                                } else {
                                                    iterableG8 = null;
                                                }
                                                if (iterableG8 == null) {
                                                    iterableG8 = kotlin.collections.a0.g();
                                                }
                                                setI7 = CollectionsKt.I0(iterableG8);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var115 = mVar5.G;
                                                iVar10 = mVar5.F;
                                                if (iVar10 != null) {
                                                    h0VarD8 = iVar10.d();
                                                } else {
                                                    h0VarD8 = null;
                                                }
                                                Set setF113 = y0.f(h0Var115, h0VarD8);
                                                List list112 = listK;
                                                ArrayList arrayList115 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI7.contains(h0Var9)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList115, list112));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH8 = c0Var5.h();
                                                    } else {
                                                        a0VarH8 = null;
                                                    }
                                                    if (a0VarH8 != null) {
                                                        i0VarG9 = c0Var5.g();
                                                        if (i0VarG9 != null) {
                                                            i0VarG9.a();
                                                        }
                                                        i0VarJ9 = c0Var5.j();
                                                        if (i0VarJ9 != null) {
                                                            i0VarJ9.a();
                                                        }
                                                    }
                                                }
                                                return unit113;
                                            }
                                            if (f0VarB2.c() != b0Var3) {
                                                Unit unit114 = Unit.f87273a;
                                                hVar15 = (h) ref$ObjectRef.f87429a;
                                                if (hVar15 != null) {
                                                    iterableG7 = hVar15.b();
                                                } else {
                                                    iterableG7 = null;
                                                }
                                                if (iterableG7 == null) {
                                                    iterableG7 = kotlin.collections.a0.g();
                                                }
                                                setI6 = CollectionsKt.I0(iterableG7);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var214 = mVar5.G;
                                                iVar9 = mVar5.F;
                                                if (iVar9 != null) {
                                                    h0VarD7 = iVar9.d();
                                                } else {
                                                    h0VarD7 = null;
                                                }
                                                Set setF114 = y0.f(h0Var214, h0VarD7);
                                                List list113 = listK;
                                                ArrayList arrayList116 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI6.contains(h0Var8)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList116, list113));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH7 = c0Var5.h();
                                                    } else {
                                                        a0VarH7 = null;
                                                    }
                                                    if (a0VarH7 != null) {
                                                        i0VarG8 = c0Var5.g();
                                                        if (i0VarG8 != null) {
                                                            i0VarG8.a();
                                                        }
                                                        i0VarJ8 = c0Var5.j();
                                                        if (i0VarJ8 != null) {
                                                            i0VarJ8.a();
                                                        }
                                                    }
                                                }
                                                return unit114;
                                            }
                                            kVar2 = mVar5.f36926l;
                                            if (tVar5 == null) {
                                                mVar5.F = null;
                                                if (c0Var5 == null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                xVar3 = (x) ref$ObjectRef2.f87429a;
                                                if (xVar3 != null) {
                                                    mapE = xVar3.e();
                                                } else {
                                                    mapE = null;
                                                }
                                                if (mapE == null) {
                                                    mapE = p0.c();
                                                }
                                                Map map5 = mapE;
                                                xVar4 = (x) ref$ObjectRef2.f87429a;
                                                if (xVar4 != null) {
                                                    listG = xVar4.f();
                                                } else {
                                                    listG = null;
                                                }
                                                if (listG == null) {
                                                    listG = kotlin.collections.a0.g();
                                                }
                                                List list114 = listG;
                                                qVarC = c0Var5.c();
                                                if (qVarC != null) {
                                                    qVar2 = qVarC;
                                                } else {
                                                    hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                                    if (hVarL != null) {
                                                        qVar3 = hVarL.f36875h;
                                                    } else {
                                                        qVar3 = null;
                                                    }
                                                    if (qVar3 == null) {
                                                        qVarC = mVar5.V;
                                                        qVar2 = qVarC;
                                                    } else {
                                                        qVar2 = qVar3;
                                                    }
                                                }
                                                h hVar24 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map5, list114, qVar2);
                                                b0 b0Var8 = b0Var3;
                                                list3 = listK;
                                                tVar7 = tVar6;
                                                in.swiggy.android.commonapp.search.compose.result.overlays.q qVar6 = qVar2;
                                                ref$ObjectRef.f87429a = hVar24;
                                                LinkedHashMap linkedHashMap4 = mVar5.D;
                                                mapC = b0Var8.c();
                                                ?? r66 = r6;
                                                if (mapC == null) {
                                                    mapC = p0.c();
                                                }
                                                hVar = (h) linkedHashMap4.put(new k(str6, mapC), hVar24);
                                                if (hVar != null) {
                                                    G = hVar.b();
                                                } else {
                                                    G = 0;
                                                }
                                                if (G == 0) {
                                                    G = kotlin.collections.a0.g();
                                                }
                                                mVar5.T = hVar24;
                                                mVar5.U = tVar7;
                                                mVar5.V = qVar6;
                                                if (tVar2 != null) {
                                                    tVar8 = tVar7;
                                                } else {
                                                    tVar8 = null;
                                                }
                                                mVar5.X = tVar8;
                                                mVar5.P(c0Var5.j(), str6);
                                                mapC2 = b0Var8.c();
                                                if (mapC2 == null) {
                                                    mapC2 = p0.c();
                                                }
                                                kVar2.a(mapC2);
                                                b0Var5 = b0Var8;
                                                G = G;
                                                list3 = list3;
                                            } else {
                                                ?? r67 = r6;
                                                list3 = listK;
                                                tVar7 = tVar6;
                                                iVar2 = mVar5.F;
                                                if (iVar2 != null) {
                                                    if (iVar2.a() != b0Var3) {
                                                        iVar2 = null;
                                                    }
                                                    if (iVar2 != null) {
                                                        S(iVar2.d(), iVar2.c());
                                                        kVar2.a(iVar2.b());
                                                    }
                                                }
                                                G = r67;
                                                hVar = null;
                                                b0Var5 = b0Var3;
                                            }
                                            emptyListG = kotlin.collections.a0.g();
                                            mVar5.Y.k(list3);
                                            f1Var = (f1) q0Var2.getValue();
                                            f0VarB3 = f1Var.b();
                                            if (f0VarB3 == null) {
                                                Unit unit115 = Unit.f87273a;
                                                hVar14 = (h) ref$ObjectRef.f87429a;
                                                if (hVar14 != null) {
                                                    iterableG6 = hVar14.b();
                                                } else {
                                                    iterableG6 = null;
                                                }
                                                if (iterableG6 == null) {
                                                    iterableG6 = kotlin.collections.a0.g();
                                                }
                                                setI5 = CollectionsKt.I0(iterableG6);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var215 = mVar5.G;
                                                iVar8 = mVar5.F;
                                                if (iVar8 != null) {
                                                    h0VarD6 = iVar8.d();
                                                } else {
                                                    h0VarD6 = null;
                                                }
                                                Set setF115 = y0.f(h0Var215, h0VarD6);
                                                ArrayList arrayList117 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI5.contains(h0Var7)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList117, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH6 = c0Var5.h();
                                                    } else {
                                                        a0VarH6 = null;
                                                    }
                                                    if (a0VarH6 != null) {
                                                        i0VarG7 = c0Var5.g();
                                                        if (i0VarG7 != null) {
                                                            i0VarG7.a();
                                                        }
                                                        i0VarJ7 = c0Var5.j();
                                                        if (i0VarJ7 != null) {
                                                            i0VarJ7.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return unit115;
                                            }
                                            if (f0VarB3.c() != b0Var5) {
                                                Unit unit116 = Unit.f87273a;
                                                hVar13 = (h) ref$ObjectRef.f87429a;
                                                if (hVar13 != null) {
                                                    iterableG5 = hVar13.b();
                                                } else {
                                                    iterableG5 = null;
                                                }
                                                if (iterableG5 == null) {
                                                    iterableG5 = kotlin.collections.a0.g();
                                                }
                                                setI4 = CollectionsKt.I0(iterableG5);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var216 = mVar5.G;
                                                iVar7 = mVar5.F;
                                                if (iVar7 != null) {
                                                    h0VarD5 = iVar7.d();
                                                } else {
                                                    h0VarD5 = null;
                                                }
                                                Set setF116 = y0.f(h0Var216, h0VarD5);
                                                ArrayList arrayList22 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI4.contains(h0Var6)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList22, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH5 = c0Var5.h();
                                                    } else {
                                                        a0VarH5 = null;
                                                    }
                                                    if (a0VarH5 != null) {
                                                        i0VarG6 = c0Var5.g();
                                                        if (i0VarG6 != null) {
                                                            i0VarG6.a();
                                                        }
                                                        i0VarJ6 = c0Var5.j();
                                                        if (i0VarJ6 != null) {
                                                            i0VarJ6.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return unit116;
                                            }
                                            xVar = (x) ref$ObjectRef2.f87429a;
                                            if (xVar != null) {
                                                mVar5.A = xVar.g();
                                                mVar5.B = xVar.c();
                                                mVar5.C = xVar.b();
                                                mVar5.W = p0.o(map);
                                            }
                                            if (tVar5 != null) {
                                                i0VarG = f0VarB3.f36601l;
                                                if (i0VarG == null) {
                                                    if (pair2 != null) {
                                                        i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                                    } else {
                                                        i0Var = null;
                                                    }
                                                }
                                                i0Var = i0VarG;
                                            } else if (c0Var5 != null) {
                                                i0VarG = c0Var5.g();
                                                i0Var = i0VarG;
                                            } else {
                                                i0Var = null;
                                            }
                                            if (tVar5 != null) {
                                                i0VarJ = f0VarB3.f36602m;
                                                if (i0VarJ == null) {
                                                    if (pair2 != null) {
                                                        i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                                    } else {
                                                        i0Var2 = null;
                                                    }
                                                }
                                                i0Var2 = i0VarJ;
                                            } else if (c0Var5 != null) {
                                                i0VarJ = c0Var5.j();
                                                i0Var2 = i0VarJ;
                                            } else {
                                                i0Var2 = null;
                                            }
                                            str7 = str6;
                                            q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                                            q0Var = mVar5.h0;
                                            if (tVar5 != null) {
                                                q0Var.k(new in.swiggy.android.compose.mrocart.a());
                                            }
                                            hVar2 = (h) ref$ObjectRef.f87429a;
                                            if (hVar2 != null) {
                                                if (!mVar5.n(hVar2)) {
                                                    Unit unit117 = Unit.f87273a;
                                                    hVar12 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar12 != null) {
                                                        iterableG4 = hVar12.b();
                                                    } else {
                                                        iterableG4 = null;
                                                    }
                                                    if (iterableG4 == null) {
                                                        iterableG4 = kotlin.collections.a0.g();
                                                    }
                                                    setI3 = CollectionsKt.I0(iterableG4);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var217 = mVar5.G;
                                                    iVar6 = mVar5.F;
                                                    if (iVar6 != null) {
                                                        h0VarD4 = iVar6.d();
                                                    } else {
                                                        h0VarD4 = null;
                                                    }
                                                    Set setF117 = y0.f(h0Var217, h0VarD4);
                                                    ArrayList arrayList118 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI3.contains(h0Var5)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList118, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH4 = c0Var5.h();
                                                        } else {
                                                            a0VarH4 = null;
                                                        }
                                                        if (a0VarH4 != null) {
                                                            i0VarG5 = c0Var5.g();
                                                            if (i0VarG5 != null) {
                                                                i0VarG5.a();
                                                            }
                                                            i0VarJ5 = c0Var5.j();
                                                            if (i0VarJ5 != null) {
                                                                i0VarJ5.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return unit117;
                                                }
                                                q0Var.k(hVar2.b.b());
                                                aVar = aVar2;
                                                aVar.d(hVar2.b.a());
                                                if (!mVar5.n(hVar2)) {
                                                    Unit unit118 = Unit.f87273a;
                                                    hVar11 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar11 != null) {
                                                        iterableG3 = hVar11.b();
                                                    } else {
                                                        iterableG3 = null;
                                                    }
                                                    if (iterableG3 == null) {
                                                        iterableG3 = kotlin.collections.a0.g();
                                                    }
                                                    setI2 = CollectionsKt.I0(iterableG3);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var218 = mVar5.G;
                                                    iVar5 = mVar5.F;
                                                    if (iVar5 != null) {
                                                        h0VarD3 = iVar5.d();
                                                    } else {
                                                        h0VarD3 = null;
                                                    }
                                                    Set setF22 = y0.f(h0Var218, h0VarD3);
                                                    ArrayList arrayList119 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI2.contains(h0Var4)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList119, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH3 = c0Var5.h();
                                                        } else {
                                                            a0VarH3 = null;
                                                        }
                                                        if (a0VarH3 != null) {
                                                            i0VarG4 = c0Var5.g();
                                                            if (i0VarG4 != null) {
                                                                i0VarG4.a();
                                                            }
                                                            i0VarJ4 = c0Var5.j();
                                                            if (i0VarJ4 != null) {
                                                                i0VarJ4.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return unit118;
                                                }
                                                if (tVar2 != null) {
                                                    if (StringsKt.T((String) tVar2.f4239h)) {
                                                        strD = b0Var5.d();
                                                    } else {
                                                        strD = (String) tVar2.f4234c;
                                                    }
                                                    strD.getClass();
                                                    if (!aVar.f31610c) {
                                                        in.swiggy.android.searchresults.n nVar3 = aVar.f31609a;
                                                        nVar3.getClass();
                                                        nVar3.f64082m = strD;
                                                    }
                                                }
                                                if (!mVar5.n(hVar2)) {
                                                    Unit unit119 = Unit.f87273a;
                                                    hVar10 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar10 != null) {
                                                        iterableG2 = hVar10.b();
                                                    } else {
                                                        iterableG2 = null;
                                                    }
                                                    if (iterableG2 == null) {
                                                        iterableG2 = kotlin.collections.a0.g();
                                                    }
                                                    setI1 = CollectionsKt.I0(iterableG2);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var219 = mVar5.G;
                                                    iVar4 = mVar5.F;
                                                    if (iVar4 != null) {
                                                        h0VarD2 = iVar4.d();
                                                    } else {
                                                        h0VarD2 = null;
                                                    }
                                                    Set setF118 = y0.f(h0Var219, h0VarD2);
                                                    ArrayList arrayList1110 = new ArrayList();
                                                    while (r4.hasNext()) {
                                                        h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                        if (setI1.contains(h0Var3)) {
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList1110, emptyListG));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH2 = c0Var5.h();
                                                        } else {
                                                            a0VarH2 = null;
                                                        }
                                                        if (a0VarH2 != null) {
                                                            i0VarG3 = c0Var5.g();
                                                            if (i0VarG3 != null) {
                                                                i0VarG3.a();
                                                            }
                                                            i0VarJ3 = c0Var5.j();
                                                            if (i0VarJ3 != null) {
                                                                i0VarJ3.a();
                                                            }
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        hVar.a();
                                                    }
                                                    return unit119;
                                                }
                                                xVar2 = (x) ref$ObjectRef2.f87429a;
                                                if (xVar2 != null) {
                                                    aVar.e(eVarA.a(), eVarA.b());
                                                }
                                            }
                                            if (tVar2 != null) {
                                                if (tVar7 != null) {
                                                    str8 = (String) tVar7.f4239h;
                                                } else {
                                                    str8 = null;
                                                }
                                                if (str8 == null) {
                                                    str8 = str5;
                                                }
                                                mVar5.O = str8;
                                            }
                                            hVar3 = (h) ref$ObjectRef.f87429a;
                                            if (hVar3 != null) {
                                                mVar5.O(hVar3, str7);
                                            }
                                            hVar4 = (h) ref$ObjectRef.f87429a;
                                            if (hVar4 != null) {
                                                mVar5.E(hVar4, true);
                                            }
                                            hVar5 = (h) ref$ObjectRef.f87429a;
                                            if (hVar5 != null) {
                                                if (!mVar5.n(hVar5)) {
                                                    hVar5 = null;
                                                }
                                                if (hVar5 != null) {
                                                    mVar5.o.e(qVar, true);
                                                }
                                            }
                                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                            hVar6 = (h) ref$ObjectRef.f87429a;
                                            if (hVar6 != null) {
                                                mVar5.e(hVar6);
                                            }
                                            hVar7 = (h) ref$ObjectRef.f87429a;
                                            if (hVar7 != null) {
                                                mVar5.V(hVar7);
                                            }
                                            hVar8 = (h) ref$ObjectRef.f87429a;
                                            if (hVar8 != null) {
                                                if (!mVar5.n(hVar8)) {
                                                    hVar8 = null;
                                                }
                                                if (hVar8 != null) {
                                                    mVar5.r.invoke();
                                                }
                                            }
                                            hVar9 = (h) ref$ObjectRef.f87429a;
                                            if (hVar9 != null) {
                                                iterableG = hVar9.b();
                                            } else {
                                                iterableG = null;
                                            }
                                            if (iterableG == null) {
                                                iterableG = kotlin.collections.a0.g();
                                            }
                                            setI0 = CollectionsKt.I0(iterableG);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var2110 = mVar5.G;
                                            iVar3 = mVar5.F;
                                            if (iVar3 != null) {
                                                h0VarD = iVar3.d();
                                            } else {
                                                h0VarD = null;
                                            }
                                            Set setF119 = y0.f(h0Var2110, h0VarD);
                                            ArrayList arrayList1111 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI0.contains(h0Var2)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList1111, emptyListG));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH = c0Var5.h();
                                                } else {
                                                    a0VarH = null;
                                                }
                                                if (a0VarH != null) {
                                                    i0VarG2 = c0Var5.g();
                                                    if (i0VarG2 != null) {
                                                        i0VarG2.a();
                                                    }
                                                    i0VarJ2 = c0Var5.j();
                                                    if (i0VarJ2 != null) {
                                                        i0VarJ2.a();
                                                    }
                                                }
                                            }
                                            if (hVar != null) {
                                                hVar.a();
                                            }
                                            return Unit.f87273a;
                                            r12 = listK;
                                            r5 = r6;
                                            mVar4 = mVar5;
                                            c0Var3 = c0Var5;
                                            r9 = 0;
                                            r4 = r5;
                                            mVar3 = mVar4;
                                            r11 = r12;
                                            c0Var2 = c0Var3;
                                            hVar18 = (h) ref$ObjectRef.f87429a;
                                            if (hVar18 != null) {
                                                iterableG10 = hVar18.b();
                                            } else {
                                                iterableG10 = null;
                                            }
                                            if (iterableG10 == null) {
                                                iterableG10 = kotlin.collections.a0.g();
                                            }
                                            setI9 = CollectionsKt.I0(iterableG10);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var31 = mVar3.G;
                                            iVar12 = mVar3.F;
                                            if (iVar12 != null) {
                                                h0VarD10 = iVar12.d();
                                            } else {
                                                h0VarD10 = null;
                                            }
                                            Set setF23 = y0.f(h0Var31, h0VarD10);
                                            Collection collection2 = (Collection) r11;
                                            ArrayList arrayList23 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI9.contains(h0Var11)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList23, collection2));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var2 != null) {
                                                    a0VarH10 = c0Var2.h();
                                                } else {
                                                    a0VarH10 = null;
                                                }
                                                if (a0VarH10 != null) {
                                                    i0VarG11 = c0Var2.g();
                                                    if (i0VarG11 != null) {
                                                        i0VarG11.a();
                                                    }
                                                    i0VarJ11 = c0Var2.j();
                                                    if (i0VarJ11 != null) {
                                                        i0VarJ11.a();
                                                    }
                                                }
                                            }
                                            if (r9 != 0) {
                                                r9.a();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        str4 = str14;
                                        r29 = emptyListG3;
                                        str5 = "";
                                        in.swiggy.android.commons.utils.w.i("SearchResultDelegate", str5, e);
                                        h0VarB = null;
                                        r210 = r29;
                                        ref$ObjectRef6.f87429a = h0VarB;
                                        tVar5 = tVar;
                                        map = map2;
                                        listK = kotlin.collections.a0.k(h0VarB);
                                        zIsEmpty = false;
                                        ref$ObjectRef = ref$ObjectRef5;
                                        b0Var3 = b0Var;
                                        f0Var2 = f0VarB;
                                        tVar6 = tVar4;
                                        ref$ObjectRef2 = ref$ObjectRef4;
                                        r6 = r210;
                                        str6 = str4;
                                        pair2 = pair5;
                                        mVar5 = mVar7;
                                        c0Var4 = c0Var7;
                                        b0Var4 = b0Var;
                                        c0Var5 = c0Var4;
                                        list2 = list;
                                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                        if (!mVar5.o(b0Var3)) {
                                            Unit unit1110 = Unit.f87273a;
                                            hVar17 = (h) ref$ObjectRef.f87429a;
                                            if (hVar17 != null) {
                                                iterableG9 = hVar17.b();
                                            } else {
                                                iterableG9 = null;
                                            }
                                            if (iterableG9 == null) {
                                                iterableG9 = kotlin.collections.a0.g();
                                            }
                                            setI8 = CollectionsKt.I0(iterableG9);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var116 = mVar5.G;
                                            iVar11 = mVar5.F;
                                            if (iVar11 != null) {
                                                h0VarD9 = iVar11.d();
                                            } else {
                                                h0VarD9 = null;
                                            }
                                            Set setF1110 = y0.f(h0Var116, h0VarD9);
                                            List list115 = listK;
                                            ArrayList arrayList1112 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI8.contains(h0Var10)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList1112, list115));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH9 = c0Var5.h();
                                                } else {
                                                    a0VarH9 = null;
                                                }
                                                if (a0VarH9 != null) {
                                                    i0VarG10 = c0Var5.g();
                                                    if (i0VarG10 != null) {
                                                        i0VarG10.a();
                                                    }
                                                    i0VarJ10 = c0Var5.j();
                                                    if (i0VarJ10 != null) {
                                                        i0VarJ10.a();
                                                    }
                                                }
                                            }
                                            return unit1110;
                                        }
                                        f0VarB2 = ((f1) q0Var2.getValue()).b();
                                        if (f0VarB2 == null) {
                                            Unit unit1111 = Unit.f87273a;
                                            hVar16 = (h) ref$ObjectRef.f87429a;
                                            if (hVar16 != null) {
                                                iterableG8 = hVar16.b();
                                            } else {
                                                iterableG8 = null;
                                            }
                                            if (iterableG8 == null) {
                                                iterableG8 = kotlin.collections.a0.g();
                                            }
                                            setI7 = CollectionsKt.I0(iterableG8);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var117 = mVar5.G;
                                            iVar10 = mVar5.F;
                                            if (iVar10 != null) {
                                                h0VarD8 = iVar10.d();
                                            } else {
                                                h0VarD8 = null;
                                            }
                                            Set setF1111 = y0.f(h0Var117, h0VarD8);
                                            List list116 = listK;
                                            ArrayList arrayList1113 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI7.contains(h0Var9)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList1113, list116));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH8 = c0Var5.h();
                                                } else {
                                                    a0VarH8 = null;
                                                }
                                                if (a0VarH8 != null) {
                                                    i0VarG9 = c0Var5.g();
                                                    if (i0VarG9 != null) {
                                                        i0VarG9.a();
                                                    }
                                                    i0VarJ9 = c0Var5.j();
                                                    if (i0VarJ9 != null) {
                                                        i0VarJ9.a();
                                                    }
                                                }
                                            }
                                            return unit1111;
                                        }
                                        if (f0VarB2.c() != b0Var3) {
                                            Unit unit1112 = Unit.f87273a;
                                            hVar15 = (h) ref$ObjectRef.f87429a;
                                            if (hVar15 != null) {
                                                iterableG7 = hVar15.b();
                                            } else {
                                                iterableG7 = null;
                                            }
                                            if (iterableG7 == null) {
                                                iterableG7 = kotlin.collections.a0.g();
                                            }
                                            setI6 = CollectionsKt.I0(iterableG7);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var2111 = mVar5.G;
                                            iVar9 = mVar5.F;
                                            if (iVar9 != null) {
                                                h0VarD7 = iVar9.d();
                                            } else {
                                                h0VarD7 = null;
                                            }
                                            Set setF1112 = y0.f(h0Var2111, h0VarD7);
                                            List list117 = listK;
                                            ArrayList arrayList1114 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI6.contains(h0Var8)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList1114, list117));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH7 = c0Var5.h();
                                                } else {
                                                    a0VarH7 = null;
                                                }
                                                if (a0VarH7 != null) {
                                                    i0VarG8 = c0Var5.g();
                                                    if (i0VarG8 != null) {
                                                        i0VarG8.a();
                                                    }
                                                    i0VarJ8 = c0Var5.j();
                                                    if (i0VarJ8 != null) {
                                                        i0VarJ8.a();
                                                    }
                                                }
                                            }
                                            return unit1112;
                                        }
                                        kVar2 = mVar5.f36926l;
                                        if (tVar5 == null) {
                                            mVar5.F = null;
                                            if (c0Var5 == null) {
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            xVar3 = (x) ref$ObjectRef2.f87429a;
                                            if (xVar3 != null) {
                                                mapE = xVar3.e();
                                            } else {
                                                mapE = null;
                                            }
                                            if (mapE == null) {
                                                mapE = p0.c();
                                            }
                                            Map map6 = mapE;
                                            xVar4 = (x) ref$ObjectRef2.f87429a;
                                            if (xVar4 != null) {
                                                listG = xVar4.f();
                                            } else {
                                                listG = null;
                                            }
                                            if (listG == null) {
                                                listG = kotlin.collections.a0.g();
                                            }
                                            List list118 = listG;
                                            qVarC = c0Var5.c();
                                            if (qVarC != null) {
                                                qVar2 = qVarC;
                                            } else {
                                                hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                                if (hVarL != null) {
                                                    qVar3 = hVarL.f36875h;
                                                } else {
                                                    qVar3 = null;
                                                }
                                                if (qVar3 == null) {
                                                    qVarC = mVar5.V;
                                                    qVar2 = qVarC;
                                                } else {
                                                    qVar2 = qVar3;
                                                }
                                            }
                                            h hVar25 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map6, list118, qVar2);
                                            b0 b0Var9 = b0Var3;
                                            list3 = listK;
                                            tVar7 = tVar6;
                                            in.swiggy.android.commonapp.search.compose.result.overlays.q qVar7 = qVar2;
                                            ref$ObjectRef.f87429a = hVar25;
                                            LinkedHashMap linkedHashMap5 = mVar5.D;
                                            mapC = b0Var9.c();
                                            ?? r68 = r6;
                                            if (mapC == null) {
                                                mapC = p0.c();
                                            }
                                            hVar = (h) linkedHashMap5.put(new k(str6, mapC), hVar25);
                                            if (hVar != null) {
                                                G = hVar.b();
                                            } else {
                                                G = 0;
                                            }
                                            if (G == 0) {
                                                G = kotlin.collections.a0.g();
                                            }
                                            mVar5.T = hVar25;
                                            mVar5.U = tVar7;
                                            mVar5.V = qVar7;
                                            if (tVar2 != null) {
                                                tVar8 = tVar7;
                                            } else {
                                                tVar8 = null;
                                            }
                                            mVar5.X = tVar8;
                                            mVar5.P(c0Var5.j(), str6);
                                            mapC2 = b0Var9.c();
                                            if (mapC2 == null) {
                                                mapC2 = p0.c();
                                            }
                                            kVar2.a(mapC2);
                                            b0Var5 = b0Var9;
                                            G = G;
                                            list3 = list3;
                                        } else {
                                            ?? r69 = r6;
                                            list3 = listK;
                                            tVar7 = tVar6;
                                            iVar2 = mVar5.F;
                                            if (iVar2 != null) {
                                                if (iVar2.a() != b0Var3) {
                                                    iVar2 = null;
                                                }
                                                if (iVar2 != null) {
                                                    S(iVar2.d(), iVar2.c());
                                                    kVar2.a(iVar2.b());
                                                }
                                            }
                                            G = r69;
                                            hVar = null;
                                            b0Var5 = b0Var3;
                                        }
                                        emptyListG = kotlin.collections.a0.g();
                                        mVar5.Y.k(list3);
                                        f1Var = (f1) q0Var2.getValue();
                                        f0VarB3 = f1Var.b();
                                        if (f0VarB3 == null) {
                                            Unit unit1113 = Unit.f87273a;
                                            hVar14 = (h) ref$ObjectRef.f87429a;
                                            if (hVar14 != null) {
                                                iterableG6 = hVar14.b();
                                            } else {
                                                iterableG6 = null;
                                            }
                                            if (iterableG6 == null) {
                                                iterableG6 = kotlin.collections.a0.g();
                                            }
                                            setI5 = CollectionsKt.I0(iterableG6);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var2112 = mVar5.G;
                                            iVar8 = mVar5.F;
                                            if (iVar8 != null) {
                                                h0VarD6 = iVar8.d();
                                            } else {
                                                h0VarD6 = null;
                                            }
                                            Set setF1113 = y0.f(h0Var2112, h0VarD6);
                                            ArrayList arrayList1115 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI5.contains(h0Var7)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList1115, emptyListG));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH6 = c0Var5.h();
                                                } else {
                                                    a0VarH6 = null;
                                                }
                                                if (a0VarH6 != null) {
                                                    i0VarG7 = c0Var5.g();
                                                    if (i0VarG7 != null) {
                                                        i0VarG7.a();
                                                    }
                                                    i0VarJ7 = c0Var5.j();
                                                    if (i0VarJ7 != null) {
                                                        i0VarJ7.a();
                                                    }
                                                }
                                            }
                                            if (hVar != null) {
                                                hVar.a();
                                            }
                                            return unit1113;
                                        }
                                        if (f0VarB3.c() != b0Var5) {
                                            Unit unit1114 = Unit.f87273a;
                                            hVar13 = (h) ref$ObjectRef.f87429a;
                                            if (hVar13 != null) {
                                                iterableG5 = hVar13.b();
                                            } else {
                                                iterableG5 = null;
                                            }
                                            if (iterableG5 == null) {
                                                iterableG5 = kotlin.collections.a0.g();
                                            }
                                            setI4 = CollectionsKt.I0(iterableG5);
                                            in.swiggy.android.widget.compose.kit.h0 h0Var2113 = mVar5.G;
                                            iVar7 = mVar5.F;
                                            if (iVar7 != null) {
                                                h0VarD5 = iVar7.d();
                                            } else {
                                                h0VarD5 = null;
                                            }
                                            Set setF1114 = y0.f(h0Var2113, h0VarD5);
                                            ArrayList arrayList24 = new ArrayList();
                                            while (r4.hasNext()) {
                                                h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                if (setI4.contains(h0Var6)) {
                                                }
                                            }
                                            L(CollectionsKt.j0(arrayList24, emptyListG));
                                            if (ref$ObjectRef.f87429a == null) {
                                                if (c0Var5 != null) {
                                                    a0VarH5 = c0Var5.h();
                                                } else {
                                                    a0VarH5 = null;
                                                }
                                                if (a0VarH5 != null) {
                                                    i0VarG6 = c0Var5.g();
                                                    if (i0VarG6 != null) {
                                                        i0VarG6.a();
                                                    }
                                                    i0VarJ6 = c0Var5.j();
                                                    if (i0VarJ6 != null) {
                                                        i0VarJ6.a();
                                                    }
                                                }
                                            }
                                            if (hVar != null) {
                                                hVar.a();
                                            }
                                            return unit1114;
                                        }
                                        xVar = (x) ref$ObjectRef2.f87429a;
                                        if (xVar != null) {
                                            mVar5.A = xVar.g();
                                            mVar5.B = xVar.c();
                                            mVar5.C = xVar.b();
                                            mVar5.W = p0.o(map);
                                        }
                                        if (tVar5 != null) {
                                            i0VarG = f0VarB3.f36601l;
                                            if (i0VarG == null) {
                                                if (pair2 != null) {
                                                    i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                                } else {
                                                    i0Var = null;
                                                }
                                            }
                                            i0Var = i0VarG;
                                        } else if (c0Var5 != null) {
                                            i0VarG = c0Var5.g();
                                            i0Var = i0VarG;
                                        } else {
                                            i0Var = null;
                                        }
                                        if (tVar5 != null) {
                                            i0VarJ = f0VarB3.f36602m;
                                            if (i0VarJ == null) {
                                                if (pair2 != null) {
                                                    i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                                } else {
                                                    i0Var2 = null;
                                                }
                                            }
                                            i0Var2 = i0VarJ;
                                        } else if (c0Var5 != null) {
                                            i0VarJ = c0Var5.j();
                                            i0Var2 = i0VarJ;
                                        } else {
                                            i0Var2 = null;
                                        }
                                        str7 = str6;
                                        q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                                        q0Var = mVar5.h0;
                                        if (tVar5 != null) {
                                            q0Var.k(new in.swiggy.android.compose.mrocart.a());
                                        }
                                        hVar2 = (h) ref$ObjectRef.f87429a;
                                        if (hVar2 != null) {
                                            if (!mVar5.n(hVar2)) {
                                                Unit unit1115 = Unit.f87273a;
                                                hVar12 = (h) ref$ObjectRef.f87429a;
                                                if (hVar12 != null) {
                                                    iterableG4 = hVar12.b();
                                                } else {
                                                    iterableG4 = null;
                                                }
                                                if (iterableG4 == null) {
                                                    iterableG4 = kotlin.collections.a0.g();
                                                }
                                                setI3 = CollectionsKt.I0(iterableG4);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2114 = mVar5.G;
                                                iVar6 = mVar5.F;
                                                if (iVar6 != null) {
                                                    h0VarD4 = iVar6.d();
                                                } else {
                                                    h0VarD4 = null;
                                                }
                                                Set setF1115 = y0.f(h0Var2114, h0VarD4);
                                                ArrayList arrayList1116 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI3.contains(h0Var5)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList1116, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH4 = c0Var5.h();
                                                    } else {
                                                        a0VarH4 = null;
                                                    }
                                                    if (a0VarH4 != null) {
                                                        i0VarG5 = c0Var5.g();
                                                        if (i0VarG5 != null) {
                                                            i0VarG5.a();
                                                        }
                                                        i0VarJ5 = c0Var5.j();
                                                        if (i0VarJ5 != null) {
                                                            i0VarJ5.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return unit1115;
                                            }
                                            q0Var.k(hVar2.b.b());
                                            aVar = aVar2;
                                            aVar.d(hVar2.b.a());
                                            if (!mVar5.n(hVar2)) {
                                                Unit unit1116 = Unit.f87273a;
                                                hVar11 = (h) ref$ObjectRef.f87429a;
                                                if (hVar11 != null) {
                                                    iterableG3 = hVar11.b();
                                                } else {
                                                    iterableG3 = null;
                                                }
                                                if (iterableG3 == null) {
                                                    iterableG3 = kotlin.collections.a0.g();
                                                }
                                                setI2 = CollectionsKt.I0(iterableG3);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2115 = mVar5.G;
                                                iVar5 = mVar5.F;
                                                if (iVar5 != null) {
                                                    h0VarD3 = iVar5.d();
                                                } else {
                                                    h0VarD3 = null;
                                                }
                                                Set setF24 = y0.f(h0Var2115, h0VarD3);
                                                ArrayList arrayList1117 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI2.contains(h0Var4)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList1117, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH3 = c0Var5.h();
                                                    } else {
                                                        a0VarH3 = null;
                                                    }
                                                    if (a0VarH3 != null) {
                                                        i0VarG4 = c0Var5.g();
                                                        if (i0VarG4 != null) {
                                                            i0VarG4.a();
                                                        }
                                                        i0VarJ4 = c0Var5.j();
                                                        if (i0VarJ4 != null) {
                                                            i0VarJ4.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return unit1116;
                                            }
                                            if (tVar2 != null) {
                                                if (StringsKt.T((String) tVar2.f4239h)) {
                                                    strD = b0Var5.d();
                                                } else {
                                                    strD = (String) tVar2.f4234c;
                                                }
                                                strD.getClass();
                                                if (!aVar.f31610c) {
                                                    in.swiggy.android.searchresults.n nVar4 = aVar.f31609a;
                                                    nVar4.getClass();
                                                    nVar4.f64082m = strD;
                                                }
                                            }
                                            if (!mVar5.n(hVar2)) {
                                                Unit unit1117 = Unit.f87273a;
                                                hVar10 = (h) ref$ObjectRef.f87429a;
                                                if (hVar10 != null) {
                                                    iterableG2 = hVar10.b();
                                                } else {
                                                    iterableG2 = null;
                                                }
                                                if (iterableG2 == null) {
                                                    iterableG2 = kotlin.collections.a0.g();
                                                }
                                                setI1 = CollectionsKt.I0(iterableG2);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2116 = mVar5.G;
                                                iVar4 = mVar5.F;
                                                if (iVar4 != null) {
                                                    h0VarD2 = iVar4.d();
                                                } else {
                                                    h0VarD2 = null;
                                                }
                                                Set setF1116 = y0.f(h0Var2116, h0VarD2);
                                                ArrayList arrayList1118 = new ArrayList();
                                                while (r4.hasNext()) {
                                                    h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                    if (setI1.contains(h0Var3)) {
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList1118, emptyListG));
                                                if (ref$ObjectRef.f87429a == null) {
                                                    if (c0Var5 != null) {
                                                        a0VarH2 = c0Var5.h();
                                                    } else {
                                                        a0VarH2 = null;
                                                    }
                                                    if (a0VarH2 != null) {
                                                        i0VarG3 = c0Var5.g();
                                                        if (i0VarG3 != null) {
                                                            i0VarG3.a();
                                                        }
                                                        i0VarJ3 = c0Var5.j();
                                                        if (i0VarJ3 != null) {
                                                            i0VarJ3.a();
                                                        }
                                                    }
                                                }
                                                if (hVar != null) {
                                                    hVar.a();
                                                }
                                                return unit1117;
                                            }
                                            xVar2 = (x) ref$ObjectRef2.f87429a;
                                            if (xVar2 != null) {
                                                aVar.e(eVarA.a(), eVarA.b());
                                            }
                                        }
                                        if (tVar2 != null) {
                                            if (tVar7 != null) {
                                                str8 = (String) tVar7.f4239h;
                                            } else {
                                                str8 = null;
                                            }
                                            if (str8 == null) {
                                                str8 = str5;
                                            }
                                            mVar5.O = str8;
                                        }
                                        hVar3 = (h) ref$ObjectRef.f87429a;
                                        if (hVar3 != null) {
                                            mVar5.O(hVar3, str7);
                                        }
                                        hVar4 = (h) ref$ObjectRef.f87429a;
                                        if (hVar4 != null) {
                                            mVar5.E(hVar4, true);
                                        }
                                        hVar5 = (h) ref$ObjectRef.f87429a;
                                        if (hVar5 != null) {
                                            if (!mVar5.n(hVar5)) {
                                                hVar5 = null;
                                            }
                                            if (hVar5 != null) {
                                                mVar5.o.e(qVar, true);
                                            }
                                        }
                                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                        hVar6 = (h) ref$ObjectRef.f87429a;
                                        if (hVar6 != null) {
                                            mVar5.e(hVar6);
                                        }
                                        hVar7 = (h) ref$ObjectRef.f87429a;
                                        if (hVar7 != null) {
                                            mVar5.V(hVar7);
                                        }
                                        hVar8 = (h) ref$ObjectRef.f87429a;
                                        if (hVar8 != null) {
                                            if (!mVar5.n(hVar8)) {
                                                hVar8 = null;
                                            }
                                            if (hVar8 != null) {
                                                mVar5.r.invoke();
                                            }
                                        }
                                        hVar9 = (h) ref$ObjectRef.f87429a;
                                        if (hVar9 != null) {
                                            iterableG = hVar9.b();
                                        } else {
                                            iterableG = null;
                                        }
                                        if (iterableG == null) {
                                            iterableG = kotlin.collections.a0.g();
                                        }
                                        setI0 = CollectionsKt.I0(iterableG);
                                        in.swiggy.android.widget.compose.kit.h0 h0Var2117 = mVar5.G;
                                        iVar3 = mVar5.F;
                                        if (iVar3 != null) {
                                            h0VarD = iVar3.d();
                                        } else {
                                            h0VarD = null;
                                        }
                                        Set setF1117 = y0.f(h0Var2117, h0VarD);
                                        ArrayList arrayList1119 = new ArrayList();
                                        while (r4.hasNext()) {
                                            h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                            if (setI0.contains(h0Var2)) {
                                            }
                                        }
                                        L(CollectionsKt.j0(arrayList1119, emptyListG));
                                        if (ref$ObjectRef.f87429a == null) {
                                            if (c0Var5 != null) {
                                                a0VarH = c0Var5.h();
                                            } else {
                                                a0VarH = null;
                                            }
                                            if (a0VarH != null) {
                                                i0VarG2 = c0Var5.g();
                                                if (i0VarG2 != null) {
                                                    i0VarG2.a();
                                                }
                                                i0VarJ2 = c0Var5.j();
                                                if (i0VarJ2 != null) {
                                                    i0VarJ2.a();
                                                }
                                            }
                                        }
                                        if (hVar != null) {
                                            hVar.a();
                                        }
                                        return Unit.f87273a;
                                        r12 = listK;
                                        r5 = r6;
                                        mVar4 = mVar5;
                                        c0Var3 = c0Var5;
                                        r9 = 0;
                                        r4 = r5;
                                        mVar3 = mVar4;
                                        r11 = r12;
                                        c0Var2 = c0Var3;
                                        hVar18 = (h) ref$ObjectRef.f87429a;
                                        if (hVar18 != null) {
                                            iterableG10 = hVar18.b();
                                        } else {
                                            iterableG10 = null;
                                        }
                                        if (iterableG10 == null) {
                                            iterableG10 = kotlin.collections.a0.g();
                                        }
                                        setI9 = CollectionsKt.I0(iterableG10);
                                        in.swiggy.android.widget.compose.kit.h0 h0Var32 = mVar3.G;
                                        iVar12 = mVar3.F;
                                        if (iVar12 != null) {
                                            h0VarD10 = iVar12.d();
                                        } else {
                                            h0VarD10 = null;
                                        }
                                        Set setF25 = y0.f(h0Var32, h0VarD10);
                                        Collection collection3 = (Collection) r11;
                                        ArrayList arrayList25 = new ArrayList();
                                        while (r4.hasNext()) {
                                            h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                            if (setI9.contains(h0Var11)) {
                                            }
                                        }
                                        L(CollectionsKt.j0(arrayList25, collection3));
                                        if (ref$ObjectRef.f87429a == null) {
                                            if (c0Var2 != null) {
                                                a0VarH10 = c0Var2.h();
                                            } else {
                                                a0VarH10 = null;
                                            }
                                            if (a0VarH10 != null) {
                                                i0VarG11 = c0Var2.g();
                                                if (i0VarG11 != null) {
                                                    i0VarG11.a();
                                                }
                                                i0VarJ11 = c0Var2.j();
                                                if (i0VarJ11 != null) {
                                                    i0VarJ11.a();
                                                }
                                            }
                                        }
                                        if (r9 != 0) {
                                            r9.a();
                                        }
                                        throw th;
                                    }
                                } catch (CancellationException e8) {
                                    throw e8;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                tVar4 = tVar14;
                            }
                            ref$ObjectRef6.f87429a = h0VarB;
                            tVar5 = tVar;
                            map = map2;
                            listK = kotlin.collections.a0.k(h0VarB);
                            zIsEmpty = false;
                            ref$ObjectRef = ref$ObjectRef5;
                            b0Var3 = b0Var;
                            f0Var2 = f0VarB;
                            tVar6 = tVar4;
                            ref$ObjectRef2 = ref$ObjectRef4;
                            r6 = r210;
                            str6 = str4;
                            pair2 = pair5;
                            mVar5 = mVar7;
                            c0Var4 = c0Var7;
                            b0Var4 = b0Var;
                            c0Var5 = c0Var4;
                            list2 = list;
                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                            if (!mVar5.o(b0Var3)) {
                                Unit unit1118 = Unit.f87273a;
                                hVar17 = (h) ref$ObjectRef.f87429a;
                                if (hVar17 != null) {
                                    iterableG9 = hVar17.b();
                                } else {
                                    iterableG9 = null;
                                }
                                if (iterableG9 == null) {
                                    iterableG9 = kotlin.collections.a0.g();
                                }
                                setI8 = CollectionsKt.I0(iterableG9);
                                in.swiggy.android.widget.compose.kit.h0 h0Var118 = mVar5.G;
                                iVar11 = mVar5.F;
                                if (iVar11 != null) {
                                    h0VarD9 = iVar11.d();
                                } else {
                                    h0VarD9 = null;
                                }
                                Set setF1118 = y0.f(h0Var118, h0VarD9);
                                List list119 = listK;
                                ArrayList arrayList11110 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                    if (setI8.contains(h0Var10)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList11110, list119));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH9 = c0Var5.h();
                                    } else {
                                        a0VarH9 = null;
                                    }
                                    if (a0VarH9 != null) {
                                        i0VarG10 = c0Var5.g();
                                        if (i0VarG10 != null) {
                                            i0VarG10.a();
                                        }
                                        i0VarJ10 = c0Var5.j();
                                        if (i0VarJ10 != null) {
                                            i0VarJ10.a();
                                        }
                                    }
                                }
                                return unit1118;
                            }
                            f0VarB2 = ((f1) q0Var2.getValue()).b();
                            if (f0VarB2 == null) {
                                Unit unit1119 = Unit.f87273a;
                                hVar16 = (h) ref$ObjectRef.f87429a;
                                if (hVar16 != null) {
                                    iterableG8 = hVar16.b();
                                } else {
                                    iterableG8 = null;
                                }
                                if (iterableG8 == null) {
                                    iterableG8 = kotlin.collections.a0.g();
                                }
                                setI7 = CollectionsKt.I0(iterableG8);
                                in.swiggy.android.widget.compose.kit.h0 h0Var119 = mVar5.G;
                                iVar10 = mVar5.F;
                                if (iVar10 != null) {
                                    h0VarD8 = iVar10.d();
                                } else {
                                    h0VarD8 = null;
                                }
                                Set setF1119 = y0.f(h0Var119, h0VarD8);
                                List list1110 = listK;
                                ArrayList arrayList11111 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                    if (setI7.contains(h0Var9)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList11111, list1110));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH8 = c0Var5.h();
                                    } else {
                                        a0VarH8 = null;
                                    }
                                    if (a0VarH8 != null) {
                                        i0VarG9 = c0Var5.g();
                                        if (i0VarG9 != null) {
                                            i0VarG9.a();
                                        }
                                        i0VarJ9 = c0Var5.j();
                                        if (i0VarJ9 != null) {
                                            i0VarJ9.a();
                                        }
                                    }
                                }
                                return unit1119;
                            }
                            if (f0VarB2.c() != b0Var3) {
                                Unit unit11110 = Unit.f87273a;
                                hVar15 = (h) ref$ObjectRef.f87429a;
                                if (hVar15 != null) {
                                    iterableG7 = hVar15.b();
                                } else {
                                    iterableG7 = null;
                                }
                                if (iterableG7 == null) {
                                    iterableG7 = kotlin.collections.a0.g();
                                }
                                setI6 = CollectionsKt.I0(iterableG7);
                                in.swiggy.android.widget.compose.kit.h0 h0Var2118 = mVar5.G;
                                iVar9 = mVar5.F;
                                if (iVar9 != null) {
                                    h0VarD7 = iVar9.d();
                                } else {
                                    h0VarD7 = null;
                                }
                                Set setF11110 = y0.f(h0Var2118, h0VarD7);
                                List list1111 = listK;
                                ArrayList arrayList11112 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                    if (setI6.contains(h0Var8)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList11112, list1111));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH7 = c0Var5.h();
                                    } else {
                                        a0VarH7 = null;
                                    }
                                    if (a0VarH7 != null) {
                                        i0VarG8 = c0Var5.g();
                                        if (i0VarG8 != null) {
                                            i0VarG8.a();
                                        }
                                        i0VarJ8 = c0Var5.j();
                                        if (i0VarJ8 != null) {
                                            i0VarJ8.a();
                                        }
                                    }
                                }
                                return unit11110;
                            }
                            kVar2 = mVar5.f36926l;
                            if (tVar5 == null) {
                                mVar5.F = null;
                                if (c0Var5 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                xVar3 = (x) ref$ObjectRef2.f87429a;
                                if (xVar3 != null) {
                                    mapE = xVar3.e();
                                } else {
                                    mapE = null;
                                }
                                if (mapE == null) {
                                    mapE = p0.c();
                                }
                                Map map7 = mapE;
                                xVar4 = (x) ref$ObjectRef2.f87429a;
                                if (xVar4 != null) {
                                    listG = xVar4.f();
                                } else {
                                    listG = null;
                                }
                                if (listG == null) {
                                    listG = kotlin.collections.a0.g();
                                }
                                List list1112 = listG;
                                qVarC = c0Var5.c();
                                if (qVarC != null) {
                                    qVar2 = qVarC;
                                } else {
                                    hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                    if (hVarL != null) {
                                        qVar3 = hVarL.f36875h;
                                    } else {
                                        qVar3 = null;
                                    }
                                    if (qVar3 == null) {
                                        qVarC = mVar5.V;
                                        qVar2 = qVarC;
                                    } else {
                                        qVar2 = qVar3;
                                    }
                                }
                                h hVar26 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map7, list1112, qVar2);
                                b0 b0Var10 = b0Var3;
                                list3 = listK;
                                tVar7 = tVar6;
                                in.swiggy.android.commonapp.search.compose.result.overlays.q qVar8 = qVar2;
                                ref$ObjectRef.f87429a = hVar26;
                                LinkedHashMap linkedHashMap6 = mVar5.D;
                                mapC = b0Var10.c();
                                ?? r610 = r6;
                                if (mapC == null) {
                                    mapC = p0.c();
                                }
                                hVar = (h) linkedHashMap6.put(new k(str6, mapC), hVar26);
                                if (hVar != null) {
                                    G = hVar.b();
                                } else {
                                    G = 0;
                                }
                                if (G == 0) {
                                    G = kotlin.collections.a0.g();
                                }
                                mVar5.T = hVar26;
                                mVar5.U = tVar7;
                                mVar5.V = qVar8;
                                if (tVar2 != null) {
                                    tVar8 = tVar7;
                                } else {
                                    tVar8 = null;
                                }
                                mVar5.X = tVar8;
                                mVar5.P(c0Var5.j(), str6);
                                mapC2 = b0Var10.c();
                                if (mapC2 == null) {
                                    mapC2 = p0.c();
                                }
                                kVar2.a(mapC2);
                                b0Var5 = b0Var10;
                                G = G;
                                list3 = list3;
                            } else {
                                ?? r611 = r6;
                                list3 = listK;
                                tVar7 = tVar6;
                                iVar2 = mVar5.F;
                                if (iVar2 != null) {
                                    if (iVar2.a() != b0Var3) {
                                        iVar2 = null;
                                    }
                                    if (iVar2 != null) {
                                        S(iVar2.d(), iVar2.c());
                                        kVar2.a(iVar2.b());
                                    }
                                }
                                G = r611;
                                hVar = null;
                                b0Var5 = b0Var3;
                            }
                            emptyListG = kotlin.collections.a0.g();
                            mVar5.Y.k(list3);
                            f1Var = (f1) q0Var2.getValue();
                            f0VarB3 = f1Var.b();
                            if (f0VarB3 == null) {
                                Unit unit11111 = Unit.f87273a;
                                hVar14 = (h) ref$ObjectRef.f87429a;
                                if (hVar14 != null) {
                                    iterableG6 = hVar14.b();
                                } else {
                                    iterableG6 = null;
                                }
                                if (iterableG6 == null) {
                                    iterableG6 = kotlin.collections.a0.g();
                                }
                                setI5 = CollectionsKt.I0(iterableG6);
                                in.swiggy.android.widget.compose.kit.h0 h0Var2119 = mVar5.G;
                                iVar8 = mVar5.F;
                                if (iVar8 != null) {
                                    h0VarD6 = iVar8.d();
                                } else {
                                    h0VarD6 = null;
                                }
                                Set setF11111 = y0.f(h0Var2119, h0VarD6);
                                ArrayList arrayList11113 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                    if (setI5.contains(h0Var7)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList11113, emptyListG));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH6 = c0Var5.h();
                                    } else {
                                        a0VarH6 = null;
                                    }
                                    if (a0VarH6 != null) {
                                        i0VarG7 = c0Var5.g();
                                        if (i0VarG7 != null) {
                                            i0VarG7.a();
                                        }
                                        i0VarJ7 = c0Var5.j();
                                        if (i0VarJ7 != null) {
                                            i0VarJ7.a();
                                        }
                                    }
                                }
                                if (hVar != null) {
                                    hVar.a();
                                }
                                return unit11111;
                            }
                            if (f0VarB3.c() != b0Var5) {
                                Unit unit11112 = Unit.f87273a;
                                hVar13 = (h) ref$ObjectRef.f87429a;
                                if (hVar13 != null) {
                                    iterableG5 = hVar13.b();
                                } else {
                                    iterableG5 = null;
                                }
                                if (iterableG5 == null) {
                                    iterableG5 = kotlin.collections.a0.g();
                                }
                                setI4 = CollectionsKt.I0(iterableG5);
                                in.swiggy.android.widget.compose.kit.h0 h0Var21110 = mVar5.G;
                                iVar7 = mVar5.F;
                                if (iVar7 != null) {
                                    h0VarD5 = iVar7.d();
                                } else {
                                    h0VarD5 = null;
                                }
                                Set setF11112 = y0.f(h0Var21110, h0VarD5);
                                ArrayList arrayList26 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                    if (setI4.contains(h0Var6)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList26, emptyListG));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH5 = c0Var5.h();
                                    } else {
                                        a0VarH5 = null;
                                    }
                                    if (a0VarH5 != null) {
                                        i0VarG6 = c0Var5.g();
                                        if (i0VarG6 != null) {
                                            i0VarG6.a();
                                        }
                                        i0VarJ6 = c0Var5.j();
                                        if (i0VarJ6 != null) {
                                            i0VarJ6.a();
                                        }
                                    }
                                }
                                if (hVar != null) {
                                    hVar.a();
                                }
                                return unit11112;
                            }
                            xVar = (x) ref$ObjectRef2.f87429a;
                            if (xVar != null) {
                                mVar5.A = xVar.g();
                                mVar5.B = xVar.c();
                                mVar5.C = xVar.b();
                                mVar5.W = p0.o(map);
                            }
                            if (tVar5 != null) {
                                i0VarG = f0VarB3.f36601l;
                                if (i0VarG == null) {
                                    if (pair2 != null) {
                                        i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                    } else {
                                        i0Var = null;
                                    }
                                }
                                i0Var = i0VarG;
                            } else if (c0Var5 != null) {
                                i0VarG = c0Var5.g();
                                i0Var = i0VarG;
                            } else {
                                i0Var = null;
                            }
                            if (tVar5 != null) {
                                i0VarJ = f0VarB3.f36602m;
                                if (i0VarJ == null) {
                                    if (pair2 != null) {
                                        i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                    } else {
                                        i0Var2 = null;
                                    }
                                }
                                i0Var2 = i0VarJ;
                            } else if (c0Var5 != null) {
                                i0VarJ = c0Var5.j();
                                i0Var2 = i0VarJ;
                            } else {
                                i0Var2 = null;
                            }
                            str7 = str6;
                            q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                            q0Var = mVar5.h0;
                            if (tVar5 != null) {
                                q0Var.k(new in.swiggy.android.compose.mrocart.a());
                            }
                            hVar2 = (h) ref$ObjectRef.f87429a;
                            if (hVar2 != null) {
                                if (!mVar5.n(hVar2)) {
                                    Unit unit11113 = Unit.f87273a;
                                    hVar12 = (h) ref$ObjectRef.f87429a;
                                    if (hVar12 != null) {
                                        iterableG4 = hVar12.b();
                                    } else {
                                        iterableG4 = null;
                                    }
                                    if (iterableG4 == null) {
                                        iterableG4 = kotlin.collections.a0.g();
                                    }
                                    setI3 = CollectionsKt.I0(iterableG4);
                                    in.swiggy.android.widget.compose.kit.h0 h0Var21111 = mVar5.G;
                                    iVar6 = mVar5.F;
                                    if (iVar6 != null) {
                                        h0VarD4 = iVar6.d();
                                    } else {
                                        h0VarD4 = null;
                                    }
                                    Set setF11113 = y0.f(h0Var21111, h0VarD4);
                                    ArrayList arrayList11114 = new ArrayList();
                                    while (r4.hasNext()) {
                                        h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                        if (setI3.contains(h0Var5)) {
                                        }
                                    }
                                    L(CollectionsKt.j0(arrayList11114, emptyListG));
                                    if (ref$ObjectRef.f87429a == null) {
                                        if (c0Var5 != null) {
                                            a0VarH4 = c0Var5.h();
                                        } else {
                                            a0VarH4 = null;
                                        }
                                        if (a0VarH4 != null) {
                                            i0VarG5 = c0Var5.g();
                                            if (i0VarG5 != null) {
                                                i0VarG5.a();
                                            }
                                            i0VarJ5 = c0Var5.j();
                                            if (i0VarJ5 != null) {
                                                i0VarJ5.a();
                                            }
                                        }
                                    }
                                    if (hVar != null) {
                                        hVar.a();
                                    }
                                    return unit11113;
                                }
                                q0Var.k(hVar2.b.b());
                                aVar = aVar2;
                                aVar.d(hVar2.b.a());
                                if (!mVar5.n(hVar2)) {
                                    Unit unit11114 = Unit.f87273a;
                                    hVar11 = (h) ref$ObjectRef.f87429a;
                                    if (hVar11 != null) {
                                        iterableG3 = hVar11.b();
                                    } else {
                                        iterableG3 = null;
                                    }
                                    if (iterableG3 == null) {
                                        iterableG3 = kotlin.collections.a0.g();
                                    }
                                    setI2 = CollectionsKt.I0(iterableG3);
                                    in.swiggy.android.widget.compose.kit.h0 h0Var21112 = mVar5.G;
                                    iVar5 = mVar5.F;
                                    if (iVar5 != null) {
                                        h0VarD3 = iVar5.d();
                                    } else {
                                        h0VarD3 = null;
                                    }
                                    Set setF26 = y0.f(h0Var21112, h0VarD3);
                                    ArrayList arrayList11115 = new ArrayList();
                                    while (r4.hasNext()) {
                                        h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                        if (setI2.contains(h0Var4)) {
                                        }
                                    }
                                    L(CollectionsKt.j0(arrayList11115, emptyListG));
                                    if (ref$ObjectRef.f87429a == null) {
                                        if (c0Var5 != null) {
                                            a0VarH3 = c0Var5.h();
                                        } else {
                                            a0VarH3 = null;
                                        }
                                        if (a0VarH3 != null) {
                                            i0VarG4 = c0Var5.g();
                                            if (i0VarG4 != null) {
                                                i0VarG4.a();
                                            }
                                            i0VarJ4 = c0Var5.j();
                                            if (i0VarJ4 != null) {
                                                i0VarJ4.a();
                                            }
                                        }
                                    }
                                    if (hVar != null) {
                                        hVar.a();
                                    }
                                    return unit11114;
                                }
                                if (tVar2 != null) {
                                    if (StringsKt.T((String) tVar2.f4239h)) {
                                        strD = b0Var5.d();
                                    } else {
                                        strD = (String) tVar2.f4234c;
                                    }
                                    strD.getClass();
                                    if (!aVar.f31610c) {
                                        in.swiggy.android.searchresults.n nVar5 = aVar.f31609a;
                                        nVar5.getClass();
                                        nVar5.f64082m = strD;
                                    }
                                }
                                if (!mVar5.n(hVar2)) {
                                    Unit unit11115 = Unit.f87273a;
                                    hVar10 = (h) ref$ObjectRef.f87429a;
                                    if (hVar10 != null) {
                                        iterableG2 = hVar10.b();
                                    } else {
                                        iterableG2 = null;
                                    }
                                    if (iterableG2 == null) {
                                        iterableG2 = kotlin.collections.a0.g();
                                    }
                                    setI1 = CollectionsKt.I0(iterableG2);
                                    in.swiggy.android.widget.compose.kit.h0 h0Var21113 = mVar5.G;
                                    iVar4 = mVar5.F;
                                    if (iVar4 != null) {
                                        h0VarD2 = iVar4.d();
                                    } else {
                                        h0VarD2 = null;
                                    }
                                    Set setF11114 = y0.f(h0Var21113, h0VarD2);
                                    ArrayList arrayList11116 = new ArrayList();
                                    while (r4.hasNext()) {
                                        h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                        if (setI1.contains(h0Var3)) {
                                        }
                                    }
                                    L(CollectionsKt.j0(arrayList11116, emptyListG));
                                    if (ref$ObjectRef.f87429a == null) {
                                        if (c0Var5 != null) {
                                            a0VarH2 = c0Var5.h();
                                        } else {
                                            a0VarH2 = null;
                                        }
                                        if (a0VarH2 != null) {
                                            i0VarG3 = c0Var5.g();
                                            if (i0VarG3 != null) {
                                                i0VarG3.a();
                                            }
                                            i0VarJ3 = c0Var5.j();
                                            if (i0VarJ3 != null) {
                                                i0VarJ3.a();
                                            }
                                        }
                                    }
                                    if (hVar != null) {
                                        hVar.a();
                                    }
                                    return unit11115;
                                }
                                xVar2 = (x) ref$ObjectRef2.f87429a;
                                if (xVar2 != null) {
                                    aVar.e(eVarA.a(), eVarA.b());
                                }
                            }
                            if (tVar2 != null) {
                                if (tVar7 != null) {
                                    str8 = (String) tVar7.f4239h;
                                } else {
                                    str8 = null;
                                }
                                if (str8 == null) {
                                    str8 = str5;
                                }
                                mVar5.O = str8;
                            }
                            hVar3 = (h) ref$ObjectRef.f87429a;
                            if (hVar3 != null) {
                                mVar5.O(hVar3, str7);
                            }
                            hVar4 = (h) ref$ObjectRef.f87429a;
                            if (hVar4 != null) {
                                mVar5.E(hVar4, true);
                            }
                            hVar5 = (h) ref$ObjectRef.f87429a;
                            if (hVar5 != null) {
                                if (!mVar5.n(hVar5)) {
                                    hVar5 = null;
                                }
                                if (hVar5 != null) {
                                    mVar5.o.e(qVar, true);
                                }
                            }
                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                            hVar6 = (h) ref$ObjectRef.f87429a;
                            if (hVar6 != null) {
                                mVar5.e(hVar6);
                            }
                            hVar7 = (h) ref$ObjectRef.f87429a;
                            if (hVar7 != null) {
                                mVar5.V(hVar7);
                            }
                            hVar8 = (h) ref$ObjectRef.f87429a;
                            if (hVar8 != null) {
                                if (!mVar5.n(hVar8)) {
                                    hVar8 = null;
                                }
                                if (hVar8 != null) {
                                    mVar5.r.invoke();
                                }
                            }
                            hVar9 = (h) ref$ObjectRef.f87429a;
                            if (hVar9 != null) {
                                iterableG = hVar9.b();
                            } else {
                                iterableG = null;
                            }
                            if (iterableG == null) {
                                iterableG = kotlin.collections.a0.g();
                            }
                            setI0 = CollectionsKt.I0(iterableG);
                            in.swiggy.android.widget.compose.kit.h0 h0Var21114 = mVar5.G;
                            iVar3 = mVar5.F;
                            if (iVar3 != null) {
                                h0VarD = iVar3.d();
                            } else {
                                h0VarD = null;
                            }
                            Set setF11115 = y0.f(h0Var21114, h0VarD);
                            ArrayList arrayList11117 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                if (setI0.contains(h0Var2)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList11117, emptyListG));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH = c0Var5.h();
                                } else {
                                    a0VarH = null;
                                }
                                if (a0VarH != null) {
                                    i0VarG2 = c0Var5.g();
                                    if (i0VarG2 != null) {
                                        i0VarG2.a();
                                    }
                                    i0VarJ2 = c0Var5.j();
                                    if (i0VarJ2 != null) {
                                        i0VarJ2.a();
                                    }
                                }
                            }
                            if (hVar != null) {
                                hVar.a();
                            }
                            return Unit.f87273a;
                            r12 = listK;
                            r5 = r6;
                            mVar4 = mVar5;
                            c0Var3 = c0Var5;
                        } catch (Throwable th10) {
                            th = th10;
                            r28 = emptyListG2;
                            r29 = emptyListG3;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                    }
                    r9 = 0;
                    r4 = r5;
                    mVar3 = mVar4;
                    r11 = r12;
                    c0Var2 = c0Var3;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref$ObjectRef ref$ObjectRef7 = searchResultDelegate$publishSearchResults$2.o;
        ref$ObjectRef = searchResultDelegate$publishSearchResults$2.n;
        EmptyList emptyList6 = searchResultDelegate$publishSearchResults$2.f36506m;
        ref$ObjectRef2 = searchResultDelegate$publishSearchResults$2.f36505l;
        EmptyList emptyList7 = searchResultDelegate$publishSearchResults$2.f36504k;
        Map map8 = searchResultDelegate$publishSearchResults$2.f36503j;
        String str15 = searchResultDelegate$publishSearchResults$2.f36502i;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar15 = searchResultDelegate$publishSearchResults$2.f36501h;
        pair = searchResultDelegate$publishSearchResults$2.f36500g;
        f0 f0Var5 = searchResultDelegate$publishSearchResults$2.f36499f;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar16 = searchResultDelegate$publishSearchResults$2.f36498e;
        List list20 = searchResultDelegate$publishSearchResults$2.f36497d;
        t tVar17 = searchResultDelegate$publishSearchResults$2.f36496c;
        c0 c0Var8 = searchResultDelegate$publishSearchResults$2.b;
        b0 b0Var11 = searchResultDelegate$publishSearchResults$2.f36495a;
        try {
            kotlin.l.b(obj6);
            q0Var2 = q0Var2;
            tVar3 = tVar15;
            emptyList3 = emptyList7;
            map = map8;
            str3 = str15;
            tVar10 = tVar17;
            tVar2 = tVar16;
            list = list20;
            mVar6 = this;
            c0Var6 = c0Var8;
            obj2 = obj6;
            ref$ObjectRef3 = ref$ObjectRef7;
            aVar2 = aVar2;
            f0Var = f0Var5;
            b0Var2 = b0Var11;
            emptyList4 = emptyList6;
            try {
                ref$ObjectRef3.f87429a = obj2;
                obj5 = ref$ObjectRef2.f87429a;
                if (obj5 == null) {
                    xVarT = mVar6.T((x) obj5, b0Var2);
                    ref$ObjectRef2.f87429a = xVarT;
                    try {
                        if (tVar3 != null) {
                            try {
                                x xVar8 = xVarT;
                                z = true;
                                xVar6 = xVar8;
                                xVar5 = xVar8;
                                if (!tVar3.f4233a) {
                                }
                                listH = ((x) ref$ObjectRef2.f87429a).h();
                                kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                if (!mVar6.o(b0Var2)) {
                                    try {
                                        Unit unit120 = Unit.f87273a;
                                        hVar20 = (h) ref$ObjectRef.f87429a;
                                        if (hVar20 != null) {
                                            iterableG12 = hVar20.b();
                                        } else {
                                            iterableG12 = null;
                                        }
                                        if (iterableG12 == null) {
                                            iterableG12 = kotlin.collections.a0.g();
                                        }
                                        setI11 = CollectionsKt.I0(iterableG12);
                                        in.swiggy.android.widget.compose.kit.h0 h0Var1110 = mVar6.G;
                                        iVar14 = mVar6.F;
                                        if (iVar14 != null) {
                                            h0VarD12 = iVar14.d();
                                        } else {
                                            h0VarD12 = null;
                                        }
                                        Set setF120 = y0.f(h0Var1110, h0VarD12);
                                        List list120 = listH;
                                        ArrayList arrayList120 = new ArrayList();
                                        for (Object obj7 : emptyList4) {
                                            h0Var13 = (in.swiggy.android.widget.compose.kit.h0) obj7;
                                            if (setI11.contains(h0Var13) && !setF120.contains(h0Var13)) {
                                                arrayList120.add(obj7);
                                            }
                                        }
                                        L(CollectionsKt.j0(arrayList120, list120));
                                        if (ref$ObjectRef.f87429a == null) {
                                            if (c0Var6 != null) {
                                                a0VarH12 = c0Var6.h();
                                            } else {
                                                a0VarH12 = null;
                                            }
                                            if (a0VarH12 != null) {
                                                i0VarG13 = c0Var6.g();
                                                if (i0VarG13 != null) {
                                                    i0VarG13.a();
                                                }
                                                i0VarJ13 = c0Var6.j();
                                                if (i0VarJ13 != null) {
                                                    i0VarJ13.a();
                                                }
                                            }
                                        }
                                        return unit120;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        emptyList5 = null;
                                    }
                                } else {
                                    try {
                                        if (c0Var6 != null && (a0VarH11 = c0Var6.h()) != null) {
                                            if (b0Var2.b() == null) {
                                                a0VarH11 = null;
                                            }
                                            if (a0VarH11 != null) {
                                                mVar6.y = a0VarH11;
                                                mVar6.z = null;
                                                mVar6.s.invoke(b0Var2, a0VarH11);
                                                Unit unit121 = Unit.f87273a;
                                                hVar19 = (h) ref$ObjectRef.f87429a;
                                                if (hVar19 != null) {
                                                    iterableG11 = hVar19.b();
                                                } else {
                                                    iterableG11 = null;
                                                }
                                                if (iterableG11 == null) {
                                                    iterableG11 = kotlin.collections.a0.g();
                                                }
                                                setI10 = CollectionsKt.I0(iterableG11);
                                                in.swiggy.android.widget.compose.kit.h0 h0Var1111 = mVar6.G;
                                                iVar13 = mVar6.F;
                                                if (iVar13 != null) {
                                                    h0VarD11 = iVar13.d();
                                                } else {
                                                    h0VarD11 = null;
                                                }
                                                Set setF121 = y0.f(h0Var1111, h0VarD11);
                                                List list121 = listH;
                                                ArrayList arrayList121 = new ArrayList();
                                                for (Object obj8 : emptyList4) {
                                                    h0Var12 = (in.swiggy.android.widget.compose.kit.h0) obj8;
                                                    if (setI10.contains(h0Var12) && !setF121.contains(h0Var12)) {
                                                        arrayList121.add(obj8);
                                                    }
                                                }
                                                L(CollectionsKt.j0(arrayList121, list121));
                                                if (ref$ObjectRef.f87429a == null && c0Var6.h() != null) {
                                                    i0VarG12 = c0Var6.g();
                                                    if (i0VarG12 != null) {
                                                        i0VarG12.a();
                                                    }
                                                    i0VarJ12 = c0Var6.j();
                                                    if (i0VarJ12 != null) {
                                                        i0VarJ12.a();
                                                    }
                                                }
                                                return unit121;
                                            }
                                        }
                                        f0 f0Var6 = f0Var;
                                        pair2 = pair;
                                        f0Var2 = f0Var6;
                                        listK = listH;
                                        zIsEmpty = listH.isEmpty();
                                        tVar6 = tVar3;
                                        tVar5 = tVar10;
                                        str6 = str3;
                                        str5 = "";
                                        b0Var3 = b0Var2;
                                        r6 = emptyList4;
                                        mVar5 = mVar6;
                                        c0Var4 = c0Var6;
                                        b0Var4 = xVar5;
                                        c0Var5 = c0Var4;
                                        list2 = list;
                                        try {
                                            kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                            try {
                                                if (!mVar5.o(b0Var3)) {
                                                    Unit unit11116 = Unit.f87273a;
                                                    hVar17 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar17 != null) {
                                                        iterableG9 = hVar17.b();
                                                    } else {
                                                        iterableG9 = null;
                                                    }
                                                    if (iterableG9 == null) {
                                                        iterableG9 = kotlin.collections.a0.g();
                                                    }
                                                    setI8 = CollectionsKt.I0(iterableG9);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var1112 = mVar5.G;
                                                    iVar11 = mVar5.F;
                                                    if (iVar11 != null) {
                                                        h0VarD9 = iVar11.d();
                                                    } else {
                                                        h0VarD9 = null;
                                                    }
                                                    Set setF11116 = y0.f(h0Var1112, h0VarD9);
                                                    List list1113 = listK;
                                                    ArrayList arrayList11118 = new ArrayList();
                                                    for (Object obj9 : r6) {
                                                        h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj9;
                                                        if (setI8.contains(h0Var10) && !setF11116.contains(h0Var10)) {
                                                            arrayList11118.add(obj9);
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList11118, list1113));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH9 = c0Var5.h();
                                                        } else {
                                                            a0VarH9 = null;
                                                        }
                                                        if (a0VarH9 != null) {
                                                            i0VarG10 = c0Var5.g();
                                                            if (i0VarG10 != null) {
                                                                i0VarG10.a();
                                                            }
                                                            i0VarJ10 = c0Var5.j();
                                                            if (i0VarJ10 != null) {
                                                                i0VarJ10.a();
                                                            }
                                                        }
                                                    }
                                                    return unit11116;
                                                }
                                                f0VarB2 = ((f1) q0Var2.getValue()).b();
                                                if (f0VarB2 == null) {
                                                    Unit unit11117 = Unit.f87273a;
                                                    hVar16 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar16 != null) {
                                                        iterableG8 = hVar16.b();
                                                    } else {
                                                        iterableG8 = null;
                                                    }
                                                    if (iterableG8 == null) {
                                                        iterableG8 = kotlin.collections.a0.g();
                                                    }
                                                    setI7 = CollectionsKt.I0(iterableG8);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var1113 = mVar5.G;
                                                    iVar10 = mVar5.F;
                                                    if (iVar10 != null) {
                                                        h0VarD8 = iVar10.d();
                                                    } else {
                                                        h0VarD8 = null;
                                                    }
                                                    Set setF11117 = y0.f(h0Var1113, h0VarD8);
                                                    List list1114 = listK;
                                                    ArrayList arrayList11119 = new ArrayList();
                                                    for (Object obj10 : r6) {
                                                        h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj10;
                                                        if (setI7.contains(h0Var9) && !setF11117.contains(h0Var9)) {
                                                            arrayList11119.add(obj10);
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList11119, list1114));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH8 = c0Var5.h();
                                                        } else {
                                                            a0VarH8 = null;
                                                        }
                                                        if (a0VarH8 != null) {
                                                            i0VarG9 = c0Var5.g();
                                                            if (i0VarG9 != null) {
                                                                i0VarG9.a();
                                                            }
                                                            i0VarJ9 = c0Var5.j();
                                                            if (i0VarJ9 != null) {
                                                                i0VarJ9.a();
                                                            }
                                                        }
                                                    }
                                                    return unit11117;
                                                }
                                                if (f0VarB2.c() != b0Var3) {
                                                    Unit unit11118 = Unit.f87273a;
                                                    hVar15 = (h) ref$ObjectRef.f87429a;
                                                    if (hVar15 != null) {
                                                        iterableG7 = hVar15.b();
                                                    } else {
                                                        iterableG7 = null;
                                                    }
                                                    if (iterableG7 == null) {
                                                        iterableG7 = kotlin.collections.a0.g();
                                                    }
                                                    setI6 = CollectionsKt.I0(iterableG7);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var21115 = mVar5.G;
                                                    iVar9 = mVar5.F;
                                                    if (iVar9 != null) {
                                                        h0VarD7 = iVar9.d();
                                                    } else {
                                                        h0VarD7 = null;
                                                    }
                                                    Set setF11118 = y0.f(h0Var21115, h0VarD7);
                                                    List list1115 = listK;
                                                    ArrayList arrayList111110 = new ArrayList();
                                                    for (Object obj11 : r6) {
                                                        h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj11;
                                                        if (setI6.contains(h0Var8) && !setF11118.contains(h0Var8)) {
                                                            arrayList111110.add(obj11);
                                                        }
                                                    }
                                                    L(CollectionsKt.j0(arrayList111110, list1115));
                                                    if (ref$ObjectRef.f87429a == null) {
                                                        if (c0Var5 != null) {
                                                            a0VarH7 = c0Var5.h();
                                                        } else {
                                                            a0VarH7 = null;
                                                        }
                                                        if (a0VarH7 != null) {
                                                            i0VarG8 = c0Var5.g();
                                                            if (i0VarG8 != null) {
                                                                i0VarG8.a();
                                                            }
                                                            i0VarJ8 = c0Var5.j();
                                                            if (i0VarJ8 != null) {
                                                                i0VarJ8.a();
                                                            }
                                                        }
                                                    }
                                                    return unit11118;
                                                }
                                                kVar2 = mVar5.f36926l;
                                                try {
                                                    if (tVar5 == null) {
                                                        mVar5.F = null;
                                                        if (c0Var5 == null) {
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        xVar3 = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar3 != null) {
                                                            try {
                                                                mapE = xVar3.e();
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                r9 = 0;
                                                                r11 = listK;
                                                                r4 = r6;
                                                                mVar3 = mVar5;
                                                                c0Var2 = c0Var5;
                                                            }
                                                        } else {
                                                            mapE = null;
                                                        }
                                                        if (mapE == null) {
                                                            mapE = p0.c();
                                                        }
                                                        Map map9 = mapE;
                                                        xVar4 = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar4 != null) {
                                                            listG = xVar4.f();
                                                        } else {
                                                            listG = null;
                                                        }
                                                        if (listG == null) {
                                                            listG = kotlin.collections.a0.g();
                                                        }
                                                        List list1116 = listG;
                                                        qVarC = c0Var5.c();
                                                        if (qVarC != null) {
                                                            qVar2 = qVarC;
                                                        } else {
                                                            hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                                            if (hVarL != null) {
                                                                qVar3 = hVarL.f36875h;
                                                            } else {
                                                                qVar3 = null;
                                                            }
                                                            if (qVar3 == null) {
                                                                qVarC = mVar5.V;
                                                                qVar2 = qVarC;
                                                            } else {
                                                                qVar2 = qVar3;
                                                            }
                                                        }
                                                        h hVar27 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map9, list1116, qVar2);
                                                        b0 b0Var12 = b0Var3;
                                                        list3 = listK;
                                                        tVar7 = tVar6;
                                                        in.swiggy.android.commonapp.search.compose.result.overlays.q qVar9 = qVar2;
                                                        try {
                                                            ref$ObjectRef.f87429a = hVar27;
                                                            LinkedHashMap linkedHashMap7 = mVar5.D;
                                                            mapC = b0Var12.c();
                                                            ?? r612 = r6;
                                                            if (mapC == null) {
                                                                mapC = p0.c();
                                                            }
                                                            hVar = (h) linkedHashMap7.put(new k(str6, mapC), hVar27);
                                                            if (hVar != null) {
                                                                try {
                                                                    G = hVar.b();
                                                                } catch (Throwable th14) {
                                                                    th = th14;
                                                                    r7 = r612;
                                                                    list4 = list3;
                                                                    r9 = hVar;
                                                                    r4 = r7;
                                                                    mVar3 = mVar5;
                                                                    r11 = list4;
                                                                    c0Var2 = c0Var5;
                                                                    hVar18 = (h) ref$ObjectRef.f87429a;
                                                                    if (hVar18 != null) {
                                                                        iterableG10 = hVar18.b();
                                                                    } else {
                                                                        iterableG10 = null;
                                                                    }
                                                                    if (iterableG10 == null) {
                                                                        iterableG10 = kotlin.collections.a0.g();
                                                                    }
                                                                    setI9 = CollectionsKt.I0(iterableG10);
                                                                    in.swiggy.android.widget.compose.kit.h0 h0Var33 = mVar3.G;
                                                                    iVar12 = mVar3.F;
                                                                    if (iVar12 != null) {
                                                                        h0VarD10 = iVar12.d();
                                                                    } else {
                                                                        h0VarD10 = null;
                                                                    }
                                                                    Set setF27 = y0.f(h0Var33, h0VarD10);
                                                                    Collection collection4 = (Collection) r11;
                                                                    ArrayList arrayList27 = new ArrayList();
                                                                    while (r4.hasNext()) {
                                                                        h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                        if (setI9.contains(h0Var11)) {
                                                                        }
                                                                    }
                                                                    L(CollectionsKt.j0(arrayList27, collection4));
                                                                    if (ref$ObjectRef.f87429a == null) {
                                                                        if (c0Var2 != null) {
                                                                            a0VarH10 = c0Var2.h();
                                                                        } else {
                                                                            a0VarH10 = null;
                                                                        }
                                                                        if (a0VarH10 != null) {
                                                                            i0VarG11 = c0Var2.g();
                                                                            if (i0VarG11 != null) {
                                                                                i0VarG11.a();
                                                                            }
                                                                            i0VarJ11 = c0Var2.j();
                                                                            if (i0VarJ11 != null) {
                                                                                i0VarJ11.a();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (r9 != 0) {
                                                                        r9.a();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } else {
                                                                G = 0;
                                                            }
                                                            if (G == 0) {
                                                                G = kotlin.collections.a0.g();
                                                            }
                                                            try {
                                                                mVar5.T = hVar27;
                                                                mVar5.U = tVar7;
                                                                mVar5.V = qVar9;
                                                                if (tVar2 != null) {
                                                                    tVar8 = tVar7;
                                                                } else {
                                                                    tVar8 = null;
                                                                }
                                                                mVar5.X = tVar8;
                                                                mVar5.P(c0Var5.j(), str6);
                                                                mapC2 = b0Var12.c();
                                                                if (mapC2 == null) {
                                                                    mapC2 = p0.c();
                                                                }
                                                                kVar2.a(mapC2);
                                                                b0Var5 = b0Var12;
                                                                G = G;
                                                                list3 = list3;
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                                r7 = G;
                                                                list4 = list3;
                                                                r9 = hVar;
                                                                r4 = r7;
                                                                mVar3 = mVar5;
                                                                r11 = list4;
                                                                c0Var2 = c0Var5;
                                                                hVar18 = (h) ref$ObjectRef.f87429a;
                                                                if (hVar18 != null) {
                                                                    iterableG10 = hVar18.b();
                                                                } else {
                                                                    iterableG10 = null;
                                                                }
                                                                if (iterableG10 == null) {
                                                                    iterableG10 = kotlin.collections.a0.g();
                                                                }
                                                                setI9 = CollectionsKt.I0(iterableG10);
                                                                in.swiggy.android.widget.compose.kit.h0 h0Var34 = mVar3.G;
                                                                iVar12 = mVar3.F;
                                                                if (iVar12 != null) {
                                                                    h0VarD10 = iVar12.d();
                                                                } else {
                                                                    h0VarD10 = null;
                                                                }
                                                                Set setF28 = y0.f(h0Var34, h0VarD10);
                                                                Collection collection5 = (Collection) r11;
                                                                ArrayList arrayList28 = new ArrayList();
                                                                while (r4.hasNext()) {
                                                                    h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                                    if (setI9.contains(h0Var11)) {
                                                                    }
                                                                }
                                                                L(CollectionsKt.j0(arrayList28, collection5));
                                                                if (ref$ObjectRef.f87429a == null) {
                                                                    if (c0Var2 != null) {
                                                                        a0VarH10 = c0Var2.h();
                                                                    } else {
                                                                        a0VarH10 = null;
                                                                    }
                                                                    if (a0VarH10 != null) {
                                                                        i0VarG11 = c0Var2.g();
                                                                        if (i0VarG11 != null) {
                                                                            i0VarG11.a();
                                                                        }
                                                                        i0VarJ11 = c0Var2.j();
                                                                        if (i0VarJ11 != null) {
                                                                            i0VarJ11.a();
                                                                        }
                                                                    }
                                                                }
                                                                if (r9 != 0) {
                                                                    r9.a();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                            r5 = r6;
                                                            mVar4 = mVar5;
                                                            r12 = list3;
                                                            c0Var3 = c0Var5;
                                                        }
                                                    } else {
                                                        ?? r613 = r6;
                                                        list3 = listK;
                                                        tVar7 = tVar6;
                                                        iVar2 = mVar5.F;
                                                        if (iVar2 != null) {
                                                            if (iVar2.a() != b0Var3) {
                                                                iVar2 = null;
                                                            }
                                                            if (iVar2 != null) {
                                                                S(iVar2.d(), iVar2.c());
                                                                kVar2.a(iVar2.b());
                                                            }
                                                        }
                                                        G = r613;
                                                        hVar = null;
                                                        b0Var5 = b0Var3;
                                                    }
                                                    emptyListG = kotlin.collections.a0.g();
                                                    try {
                                                        mVar5.Y.k(list3);
                                                        f1Var = (f1) q0Var2.getValue();
                                                        f0VarB3 = f1Var.b();
                                                        if (f0VarB3 == null) {
                                                            Unit unit11119 = Unit.f87273a;
                                                            hVar14 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar14 != null) {
                                                                iterableG6 = hVar14.b();
                                                            } else {
                                                                iterableG6 = null;
                                                            }
                                                            if (iterableG6 == null) {
                                                                iterableG6 = kotlin.collections.a0.g();
                                                            }
                                                            setI5 = CollectionsKt.I0(iterableG6);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var21116 = mVar5.G;
                                                            iVar8 = mVar5.F;
                                                            if (iVar8 != null) {
                                                                h0VarD6 = iVar8.d();
                                                            } else {
                                                                h0VarD6 = null;
                                                            }
                                                            Set setF11119 = y0.f(h0Var21116, h0VarD6);
                                                            ArrayList arrayList111111 = new ArrayList();
                                                            for (Object obj12 : (Iterable) G) {
                                                                h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj12;
                                                                if (setI5.contains(h0Var7) && !setF11119.contains(h0Var7)) {
                                                                    arrayList111111.add(obj12);
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList111111, emptyListG));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                if (c0Var5 != null) {
                                                                    a0VarH6 = c0Var5.h();
                                                                } else {
                                                                    a0VarH6 = null;
                                                                }
                                                                if (a0VarH6 != null) {
                                                                    i0VarG7 = c0Var5.g();
                                                                    if (i0VarG7 != null) {
                                                                        i0VarG7.a();
                                                                    }
                                                                    i0VarJ7 = c0Var5.j();
                                                                    if (i0VarJ7 != null) {
                                                                        i0VarJ7.a();
                                                                    }
                                                                }
                                                            }
                                                            if (hVar != null) {
                                                                hVar.a();
                                                            }
                                                            return unit11119;
                                                        }
                                                        if (f0VarB3.c() != b0Var5) {
                                                            Unit unit111110 = Unit.f87273a;
                                                            hVar13 = (h) ref$ObjectRef.f87429a;
                                                            if (hVar13 != null) {
                                                                iterableG5 = hVar13.b();
                                                            } else {
                                                                iterableG5 = null;
                                                            }
                                                            if (iterableG5 == null) {
                                                                iterableG5 = kotlin.collections.a0.g();
                                                            }
                                                            setI4 = CollectionsKt.I0(iterableG5);
                                                            in.swiggy.android.widget.compose.kit.h0 h0Var21117 = mVar5.G;
                                                            iVar7 = mVar5.F;
                                                            if (iVar7 != null) {
                                                                h0VarD5 = iVar7.d();
                                                            } else {
                                                                h0VarD5 = null;
                                                            }
                                                            Set setF111110 = y0.f(h0Var21117, h0VarD5);
                                                            ArrayList arrayList29 = new ArrayList();
                                                            for (Object obj13 : (Iterable) G) {
                                                                h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj13;
                                                                if (setI4.contains(h0Var6) && !setF111110.contains(h0Var6)) {
                                                                    arrayList29.add(obj13);
                                                                }
                                                            }
                                                            L(CollectionsKt.j0(arrayList29, emptyListG));
                                                            if (ref$ObjectRef.f87429a == null) {
                                                                if (c0Var5 != null) {
                                                                    a0VarH5 = c0Var5.h();
                                                                } else {
                                                                    a0VarH5 = null;
                                                                }
                                                                if (a0VarH5 != null) {
                                                                    i0VarG6 = c0Var5.g();
                                                                    if (i0VarG6 != null) {
                                                                        i0VarG6.a();
                                                                    }
                                                                    i0VarJ6 = c0Var5.j();
                                                                    if (i0VarJ6 != null) {
                                                                        i0VarJ6.a();
                                                                    }
                                                                }
                                                            }
                                                            if (hVar != null) {
                                                                hVar.a();
                                                            }
                                                            return unit111110;
                                                        }
                                                        xVar = (x) ref$ObjectRef2.f87429a;
                                                        if (xVar != null) {
                                                            mVar5.A = xVar.g();
                                                            mVar5.B = xVar.c();
                                                            mVar5.C = xVar.b();
                                                            mVar5.W = p0.o(map);
                                                        }
                                                        if (tVar5 != null) {
                                                            i0VarG = f0VarB3.f36601l;
                                                            if (i0VarG == null) {
                                                                if (pair2 != null) {
                                                                    i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                                                } else {
                                                                    i0Var = null;
                                                                }
                                                            }
                                                            i0Var = i0VarG;
                                                        } else if (c0Var5 != null) {
                                                            i0VarG = c0Var5.g();
                                                            i0Var = i0VarG;
                                                        } else {
                                                            i0Var = null;
                                                        }
                                                        if (tVar5 != null) {
                                                            i0VarJ = f0VarB3.f36602m;
                                                            if (i0VarJ == null) {
                                                                if (pair2 != null) {
                                                                    i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                                                } else {
                                                                    i0Var2 = null;
                                                                }
                                                            }
                                                            i0Var2 = i0VarJ;
                                                        } else if (c0Var5 != null) {
                                                            i0VarJ = c0Var5.j();
                                                            i0Var2 = i0VarJ;
                                                        } else {
                                                            i0Var2 = null;
                                                        }
                                                        str7 = str6;
                                                        q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                                                        q0Var = mVar5.h0;
                                                        if (tVar5 != null && mVar5.o(b0Var5)) {
                                                            q0Var.k(new in.swiggy.android.compose.mrocart.a());
                                                        }
                                                        hVar2 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar2 != null) {
                                                            if (!mVar5.n(hVar2)) {
                                                                Unit unit111111 = Unit.f87273a;
                                                                hVar12 = (h) ref$ObjectRef.f87429a;
                                                                if (hVar12 != null) {
                                                                    iterableG4 = hVar12.b();
                                                                } else {
                                                                    iterableG4 = null;
                                                                }
                                                                if (iterableG4 == null) {
                                                                    iterableG4 = kotlin.collections.a0.g();
                                                                }
                                                                setI3 = CollectionsKt.I0(iterableG4);
                                                                in.swiggy.android.widget.compose.kit.h0 h0Var21118 = mVar5.G;
                                                                iVar6 = mVar5.F;
                                                                if (iVar6 != null) {
                                                                    h0VarD4 = iVar6.d();
                                                                } else {
                                                                    h0VarD4 = null;
                                                                }
                                                                Set setF111111 = y0.f(h0Var21118, h0VarD4);
                                                                ArrayList arrayList111112 = new ArrayList();
                                                                for (Object obj14 : (Iterable) G) {
                                                                    h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj14;
                                                                    if (setI3.contains(h0Var5) && !setF111111.contains(h0Var5)) {
                                                                        arrayList111112.add(obj14);
                                                                    }
                                                                }
                                                                L(CollectionsKt.j0(arrayList111112, emptyListG));
                                                                if (ref$ObjectRef.f87429a == null) {
                                                                    if (c0Var5 != null) {
                                                                        a0VarH4 = c0Var5.h();
                                                                    } else {
                                                                        a0VarH4 = null;
                                                                    }
                                                                    if (a0VarH4 != null) {
                                                                        i0VarG5 = c0Var5.g();
                                                                        if (i0VarG5 != null) {
                                                                            i0VarG5.a();
                                                                        }
                                                                        i0VarJ5 = c0Var5.j();
                                                                        if (i0VarJ5 != null) {
                                                                            i0VarJ5.a();
                                                                        }
                                                                    }
                                                                }
                                                                if (hVar != null) {
                                                                    hVar.a();
                                                                }
                                                                return unit111111;
                                                            }
                                                            q0Var.k(hVar2.b.b());
                                                            aVar = aVar2;
                                                            aVar.d(hVar2.b.a());
                                                            if (!mVar5.n(hVar2)) {
                                                                Unit unit111112 = Unit.f87273a;
                                                                hVar11 = (h) ref$ObjectRef.f87429a;
                                                                if (hVar11 != null) {
                                                                    iterableG3 = hVar11.b();
                                                                } else {
                                                                    iterableG3 = null;
                                                                }
                                                                if (iterableG3 == null) {
                                                                    iterableG3 = kotlin.collections.a0.g();
                                                                }
                                                                setI2 = CollectionsKt.I0(iterableG3);
                                                                in.swiggy.android.widget.compose.kit.h0 h0Var21119 = mVar5.G;
                                                                iVar5 = mVar5.F;
                                                                if (iVar5 != null) {
                                                                    h0VarD3 = iVar5.d();
                                                                } else {
                                                                    h0VarD3 = null;
                                                                }
                                                                Set setF29 = y0.f(h0Var21119, h0VarD3);
                                                                ArrayList arrayList111113 = new ArrayList();
                                                                for (Object obj15 : (Iterable) G) {
                                                                    h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj15;
                                                                    if (setI2.contains(h0Var4) && !setF29.contains(h0Var4)) {
                                                                        arrayList111113.add(obj15);
                                                                    }
                                                                }
                                                                L(CollectionsKt.j0(arrayList111113, emptyListG));
                                                                if (ref$ObjectRef.f87429a == null) {
                                                                    if (c0Var5 != null) {
                                                                        a0VarH3 = c0Var5.h();
                                                                    } else {
                                                                        a0VarH3 = null;
                                                                    }
                                                                    if (a0VarH3 != null) {
                                                                        i0VarG4 = c0Var5.g();
                                                                        if (i0VarG4 != null) {
                                                                            i0VarG4.a();
                                                                        }
                                                                        i0VarJ4 = c0Var5.j();
                                                                        if (i0VarJ4 != null) {
                                                                            i0VarJ4.a();
                                                                        }
                                                                    }
                                                                }
                                                                if (hVar != null) {
                                                                    hVar.a();
                                                                }
                                                                return unit111112;
                                                            }
                                                            if (tVar2 != null) {
                                                                if (StringsKt.T((String) tVar2.f4239h)) {
                                                                    strD = b0Var5.d();
                                                                } else {
                                                                    strD = (String) tVar2.f4234c;
                                                                }
                                                                strD.getClass();
                                                                if (!aVar.f31610c) {
                                                                    in.swiggy.android.searchresults.n nVar6 = aVar.f31609a;
                                                                    nVar6.getClass();
                                                                    nVar6.f64082m = strD;
                                                                }
                                                            }
                                                            if (!mVar5.n(hVar2)) {
                                                                Unit unit111113 = Unit.f87273a;
                                                                hVar10 = (h) ref$ObjectRef.f87429a;
                                                                if (hVar10 != null) {
                                                                    iterableG2 = hVar10.b();
                                                                } else {
                                                                    iterableG2 = null;
                                                                }
                                                                if (iterableG2 == null) {
                                                                    iterableG2 = kotlin.collections.a0.g();
                                                                }
                                                                setI1 = CollectionsKt.I0(iterableG2);
                                                                in.swiggy.android.widget.compose.kit.h0 h0Var211110 = mVar5.G;
                                                                iVar4 = mVar5.F;
                                                                if (iVar4 != null) {
                                                                    h0VarD2 = iVar4.d();
                                                                } else {
                                                                    h0VarD2 = null;
                                                                }
                                                                Set setF111112 = y0.f(h0Var211110, h0VarD2);
                                                                ArrayList arrayList111114 = new ArrayList();
                                                                for (Object obj16 : (Iterable) G) {
                                                                    h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj16;
                                                                    if (setI1.contains(h0Var3) && !setF111112.contains(h0Var3)) {
                                                                        arrayList111114.add(obj16);
                                                                    }
                                                                }
                                                                L(CollectionsKt.j0(arrayList111114, emptyListG));
                                                                if (ref$ObjectRef.f87429a == null) {
                                                                    if (c0Var5 != null) {
                                                                        a0VarH2 = c0Var5.h();
                                                                    } else {
                                                                        a0VarH2 = null;
                                                                    }
                                                                    if (a0VarH2 != null) {
                                                                        i0VarG3 = c0Var5.g();
                                                                        if (i0VarG3 != null) {
                                                                            i0VarG3.a();
                                                                        }
                                                                        i0VarJ3 = c0Var5.j();
                                                                        if (i0VarJ3 != null) {
                                                                            i0VarJ3.a();
                                                                        }
                                                                    }
                                                                }
                                                                if (hVar != null) {
                                                                    hVar.a();
                                                                }
                                                                return unit111113;
                                                            }
                                                            xVar2 = (x) ref$ObjectRef2.f87429a;
                                                            if (xVar2 != null && (eVarA = xVar2.a()) != null) {
                                                                aVar.e(eVarA.a(), eVarA.b());
                                                            }
                                                        }
                                                        if (tVar2 != null) {
                                                            if (tVar7 != null) {
                                                                str8 = (String) tVar7.f4239h;
                                                            } else {
                                                                str8 = null;
                                                            }
                                                            if (str8 == null) {
                                                                str8 = str5;
                                                            }
                                                            mVar5.O = str8;
                                                        }
                                                        hVar3 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar3 != null) {
                                                            mVar5.O(hVar3, str7);
                                                        }
                                                        hVar4 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar4 != null) {
                                                            mVar5.E(hVar4, true);
                                                        }
                                                        hVar5 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar5 != null) {
                                                            if (!mVar5.n(hVar5)) {
                                                                hVar5 = null;
                                                            }
                                                            if (hVar5 != null && (qVar = hVar5.f36875h) != null) {
                                                                mVar5.o.e(qVar, true);
                                                            }
                                                        }
                                                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                                                        hVar6 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar6 != null) {
                                                            mVar5.e(hVar6);
                                                        }
                                                        hVar7 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar7 != null) {
                                                            mVar5.V(hVar7);
                                                        }
                                                        hVar8 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar8 != null) {
                                                            if (!mVar5.n(hVar8)) {
                                                                hVar8 = null;
                                                            }
                                                            if (hVar8 != null) {
                                                                mVar5.r.invoke();
                                                            }
                                                        }
                                                        hVar9 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar9 != null) {
                                                            iterableG = hVar9.b();
                                                        } else {
                                                            iterableG = null;
                                                        }
                                                        if (iterableG == null) {
                                                            iterableG = kotlin.collections.a0.g();
                                                        }
                                                        setI0 = CollectionsKt.I0(iterableG);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var211111 = mVar5.G;
                                                        iVar3 = mVar5.F;
                                                        if (iVar3 != null) {
                                                            h0VarD = iVar3.d();
                                                        } else {
                                                            h0VarD = null;
                                                        }
                                                        Set setF111113 = y0.f(h0Var211111, h0VarD);
                                                        ArrayList arrayList111115 = new ArrayList();
                                                        for (Object obj17 : (Iterable) G) {
                                                            h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj17;
                                                            if (setI0.contains(h0Var2) && !setF111113.contains(h0Var2)) {
                                                                arrayList111115.add(obj17);
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList111115, emptyListG));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var5 != null) {
                                                                a0VarH = c0Var5.h();
                                                            } else {
                                                                a0VarH = null;
                                                            }
                                                            if (a0VarH != null) {
                                                                i0VarG2 = c0Var5.g();
                                                                if (i0VarG2 != null) {
                                                                    i0VarG2.a();
                                                                }
                                                                i0VarJ2 = c0Var5.j();
                                                                if (i0VarJ2 != null) {
                                                                    i0VarJ2.a();
                                                                }
                                                            }
                                                        }
                                                        if (hVar != null) {
                                                            hVar.a();
                                                        }
                                                        return Unit.f87273a;
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        list4 = emptyListG;
                                                        r7 = G;
                                                        r9 = hVar;
                                                        r4 = r7;
                                                        mVar3 = mVar5;
                                                        r11 = list4;
                                                        c0Var2 = c0Var5;
                                                        hVar18 = (h) ref$ObjectRef.f87429a;
                                                        if (hVar18 != null) {
                                                            iterableG10 = hVar18.b();
                                                        } else {
                                                            iterableG10 = null;
                                                        }
                                                        if (iterableG10 == null) {
                                                            iterableG10 = kotlin.collections.a0.g();
                                                        }
                                                        setI9 = CollectionsKt.I0(iterableG10);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var35 = mVar3.G;
                                                        iVar12 = mVar3.F;
                                                        if (iVar12 != null) {
                                                            h0VarD10 = iVar12.d();
                                                        } else {
                                                            h0VarD10 = null;
                                                        }
                                                        Set setF210 = y0.f(h0Var35, h0VarD10);
                                                        Collection collection6 = (Collection) r11;
                                                        ArrayList arrayList210 = new ArrayList();
                                                        while (r4.hasNext()) {
                                                            h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj;
                                                            if (setI9.contains(h0Var11)) {
                                                            }
                                                        }
                                                        L(CollectionsKt.j0(arrayList210, collection6));
                                                        if (ref$ObjectRef.f87429a == null) {
                                                            if (c0Var2 != null) {
                                                                a0VarH10 = c0Var2.h();
                                                            } else {
                                                                a0VarH10 = null;
                                                            }
                                                            if (a0VarH10 != null) {
                                                                i0VarG11 = c0Var2.g();
                                                                if (i0VarG11 != null) {
                                                                    i0VarG11.a();
                                                                }
                                                                i0VarJ11 = c0Var2.j();
                                                                if (i0VarJ11 != null) {
                                                                    i0VarJ11.a();
                                                                }
                                                            }
                                                        }
                                                        if (r9 != 0) {
                                                            r9.a();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    r5 = b0Var4;
                                                    mVar4 = mVar5;
                                                    r12 = c0Var4;
                                                    c0Var3 = c0Var5;
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                r12 = listK;
                                                r5 = r6;
                                                mVar4 = mVar5;
                                                c0Var3 = c0Var5;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                        }
                                    } catch (Throwable th21) {
                                        th = th21;
                                        emptyList5 = emptyList3;
                                        r11 = listH;
                                        r4 = emptyList4;
                                        mVar3 = mVar6;
                                        r9 = emptyList5;
                                        c0Var2 = c0Var6;
                                    }
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                obj4 = null;
                                r11 = emptyList3;
                                r4 = emptyList4;
                                mVar3 = mVar6;
                                r9 = obj4;
                                c0Var2 = c0Var6;
                            }
                        } else {
                            xVar6 = xVarT;
                            z = true;
                        }
                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                        if (!mVar6.o(b0Var2)) {
                            Unit unit122 = Unit.f87273a;
                            hVar20 = (h) ref$ObjectRef.f87429a;
                            if (hVar20 != null) {
                                iterableG12 = hVar20.b();
                            } else {
                                iterableG12 = null;
                            }
                            if (iterableG12 == null) {
                                iterableG12 = kotlin.collections.a0.g();
                            }
                            setI11 = CollectionsKt.I0(iterableG12);
                            in.swiggy.android.widget.compose.kit.h0 h0Var1114 = mVar6.G;
                            iVar14 = mVar6.F;
                            if (iVar14 != null) {
                                h0VarD12 = iVar14.d();
                            } else {
                                h0VarD12 = null;
                            }
                            Set setF122 = y0.f(h0Var1114, h0VarD12);
                            List list122 = listH;
                            ArrayList arrayList122 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var13 = (in.swiggy.android.widget.compose.kit.h0) obj7;
                                if (setI11.contains(h0Var13)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList122, list122));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var6 != null) {
                                    a0VarH12 = c0Var6.h();
                                } else {
                                    a0VarH12 = null;
                                }
                                if (a0VarH12 != null) {
                                    i0VarG13 = c0Var6.g();
                                    if (i0VarG13 != null) {
                                        i0VarG13.a();
                                    }
                                    i0VarJ13 = c0Var6.j();
                                    if (i0VarJ13 != null) {
                                        i0VarJ13.a();
                                    }
                                }
                            }
                            return unit122;
                        }
                        if (c0Var6 != null) {
                            if (b0Var2.b() == null) {
                                a0VarH11 = null;
                            }
                            if (a0VarH11 != null) {
                                mVar6.y = a0VarH11;
                                mVar6.z = null;
                                mVar6.s.invoke(b0Var2, a0VarH11);
                                Unit unit123 = Unit.f87273a;
                                hVar19 = (h) ref$ObjectRef.f87429a;
                                if (hVar19 != null) {
                                    iterableG11 = hVar19.b();
                                } else {
                                    iterableG11 = null;
                                }
                                if (iterableG11 == null) {
                                    iterableG11 = kotlin.collections.a0.g();
                                }
                                setI10 = CollectionsKt.I0(iterableG11);
                                in.swiggy.android.widget.compose.kit.h0 h0Var1115 = mVar6.G;
                                iVar13 = mVar6.F;
                                if (iVar13 != null) {
                                    h0VarD11 = iVar13.d();
                                } else {
                                    h0VarD11 = null;
                                }
                                Set setF123 = y0.f(h0Var1115, h0VarD11);
                                List list123 = listH;
                                ArrayList arrayList123 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var12 = (in.swiggy.android.widget.compose.kit.h0) obj8;
                                    if (setI10.contains(h0Var12)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList123, list123));
                                if (ref$ObjectRef.f87429a == null) {
                                    i0VarG12 = c0Var6.g();
                                    if (i0VarG12 != null) {
                                        i0VarG12.a();
                                    }
                                    i0VarJ12 = c0Var6.j();
                                    if (i0VarJ12 != null) {
                                        i0VarJ12.a();
                                    }
                                }
                                return unit123;
                            }
                        }
                        f0 f0Var7 = f0Var;
                        pair2 = pair;
                        f0Var2 = f0Var7;
                        listK = listH;
                        zIsEmpty = listH.isEmpty();
                        tVar6 = tVar3;
                        tVar5 = tVar10;
                        str6 = str3;
                        str5 = "";
                        b0Var3 = b0Var2;
                        r6 = emptyList4;
                        mVar5 = mVar6;
                        c0Var4 = c0Var6;
                        b0Var4 = xVar5;
                        c0Var5 = c0Var4;
                        list2 = list;
                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                        if (!mVar5.o(b0Var3)) {
                            Unit unit111114 = Unit.f87273a;
                            hVar17 = (h) ref$ObjectRef.f87429a;
                            if (hVar17 != null) {
                                iterableG9 = hVar17.b();
                            } else {
                                iterableG9 = null;
                            }
                            if (iterableG9 == null) {
                                iterableG9 = kotlin.collections.a0.g();
                            }
                            setI8 = CollectionsKt.I0(iterableG9);
                            in.swiggy.android.widget.compose.kit.h0 h0Var1116 = mVar5.G;
                            iVar11 = mVar5.F;
                            if (iVar11 != null) {
                                h0VarD9 = iVar11.d();
                            } else {
                                h0VarD9 = null;
                            }
                            Set setF111114 = y0.f(h0Var1116, h0VarD9);
                            List list1117 = listK;
                            ArrayList arrayList111116 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var10 = (in.swiggy.android.widget.compose.kit.h0) obj9;
                                if (setI8.contains(h0Var10)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList111116, list1117));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH9 = c0Var5.h();
                                } else {
                                    a0VarH9 = null;
                                }
                                if (a0VarH9 != null) {
                                    i0VarG10 = c0Var5.g();
                                    if (i0VarG10 != null) {
                                        i0VarG10.a();
                                    }
                                    i0VarJ10 = c0Var5.j();
                                    if (i0VarJ10 != null) {
                                        i0VarJ10.a();
                                    }
                                }
                            }
                            return unit111114;
                        }
                        f0VarB2 = ((f1) q0Var2.getValue()).b();
                        if (f0VarB2 == null) {
                            Unit unit111115 = Unit.f87273a;
                            hVar16 = (h) ref$ObjectRef.f87429a;
                            if (hVar16 != null) {
                                iterableG8 = hVar16.b();
                            } else {
                                iterableG8 = null;
                            }
                            if (iterableG8 == null) {
                                iterableG8 = kotlin.collections.a0.g();
                            }
                            setI7 = CollectionsKt.I0(iterableG8);
                            in.swiggy.android.widget.compose.kit.h0 h0Var1117 = mVar5.G;
                            iVar10 = mVar5.F;
                            if (iVar10 != null) {
                                h0VarD8 = iVar10.d();
                            } else {
                                h0VarD8 = null;
                            }
                            Set setF111115 = y0.f(h0Var1117, h0VarD8);
                            List list1118 = listK;
                            ArrayList arrayList111117 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var9 = (in.swiggy.android.widget.compose.kit.h0) obj10;
                                if (setI7.contains(h0Var9)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList111117, list1118));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH8 = c0Var5.h();
                                } else {
                                    a0VarH8 = null;
                                }
                                if (a0VarH8 != null) {
                                    i0VarG9 = c0Var5.g();
                                    if (i0VarG9 != null) {
                                        i0VarG9.a();
                                    }
                                    i0VarJ9 = c0Var5.j();
                                    if (i0VarJ9 != null) {
                                        i0VarJ9.a();
                                    }
                                }
                            }
                            return unit111115;
                        }
                        if (f0VarB2.c() != b0Var3) {
                            Unit unit111116 = Unit.f87273a;
                            hVar15 = (h) ref$ObjectRef.f87429a;
                            if (hVar15 != null) {
                                iterableG7 = hVar15.b();
                            } else {
                                iterableG7 = null;
                            }
                            if (iterableG7 == null) {
                                iterableG7 = kotlin.collections.a0.g();
                            }
                            setI6 = CollectionsKt.I0(iterableG7);
                            in.swiggy.android.widget.compose.kit.h0 h0Var211112 = mVar5.G;
                            iVar9 = mVar5.F;
                            if (iVar9 != null) {
                                h0VarD7 = iVar9.d();
                            } else {
                                h0VarD7 = null;
                            }
                            Set setF111116 = y0.f(h0Var211112, h0VarD7);
                            List list1119 = listK;
                            ArrayList arrayList111118 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var8 = (in.swiggy.android.widget.compose.kit.h0) obj11;
                                if (setI6.contains(h0Var8)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList111118, list1119));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH7 = c0Var5.h();
                                } else {
                                    a0VarH7 = null;
                                }
                                if (a0VarH7 != null) {
                                    i0VarG8 = c0Var5.g();
                                    if (i0VarG8 != null) {
                                        i0VarG8.a();
                                    }
                                    i0VarJ8 = c0Var5.j();
                                    if (i0VarJ8 != null) {
                                        i0VarJ8.a();
                                    }
                                }
                            }
                            return unit111116;
                        }
                        kVar2 = mVar5.f36926l;
                        if (tVar5 == null) {
                            mVar5.F = null;
                            if (c0Var5 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            xVar3 = (x) ref$ObjectRef2.f87429a;
                            if (xVar3 != null) {
                                mapE = xVar3.e();
                            } else {
                                mapE = null;
                            }
                            if (mapE == null) {
                                mapE = p0.c();
                            }
                            Map map10 = mapE;
                            xVar4 = (x) ref$ObjectRef2.f87429a;
                            if (xVar4 != null) {
                                listG = xVar4.f();
                            } else {
                                listG = null;
                            }
                            if (listG == null) {
                                listG = kotlin.collections.a0.g();
                            }
                            List list11110 = listG;
                            qVarC = c0Var5.c();
                            if (qVarC != null) {
                                qVar2 = qVarC;
                            } else {
                                hVarL = mVar5.l(f0Var2.f36597h, b0Var3.c());
                                if (hVarL != null) {
                                    qVar3 = hVarL.f36875h;
                                } else {
                                    qVar3 = null;
                                }
                                if (qVar3 == null) {
                                    qVarC = mVar5.V;
                                    qVar2 = qVarC;
                                } else {
                                    qVar2 = qVar3;
                                }
                            }
                            h hVar28 = new h(b0Var3, c0Var5, listK, tVar6, zIsEmpty, map10, list11110, qVar2);
                            b0 b0Var13 = b0Var3;
                            list3 = listK;
                            tVar7 = tVar6;
                            in.swiggy.android.commonapp.search.compose.result.overlays.q qVar10 = qVar2;
                            ref$ObjectRef.f87429a = hVar28;
                            LinkedHashMap linkedHashMap8 = mVar5.D;
                            mapC = b0Var13.c();
                            ?? r614 = r6;
                            if (mapC == null) {
                                mapC = p0.c();
                            }
                            hVar = (h) linkedHashMap8.put(new k(str6, mapC), hVar28);
                            if (hVar != null) {
                                G = hVar.b();
                            } else {
                                G = 0;
                            }
                            if (G == 0) {
                                G = kotlin.collections.a0.g();
                            }
                            mVar5.T = hVar28;
                            mVar5.U = tVar7;
                            mVar5.V = qVar10;
                            if (tVar2 != null) {
                                tVar8 = tVar7;
                            } else {
                                tVar8 = null;
                            }
                            mVar5.X = tVar8;
                            mVar5.P(c0Var5.j(), str6);
                            mapC2 = b0Var13.c();
                            if (mapC2 == null) {
                                mapC2 = p0.c();
                            }
                            kVar2.a(mapC2);
                            b0Var5 = b0Var13;
                            G = G;
                            list3 = list3;
                        } else {
                            ?? r615 = r6;
                            list3 = listK;
                            tVar7 = tVar6;
                            iVar2 = mVar5.F;
                            if (iVar2 != null) {
                                if (iVar2.a() != b0Var3) {
                                    iVar2 = null;
                                }
                                if (iVar2 != null) {
                                    S(iVar2.d(), iVar2.c());
                                    kVar2.a(iVar2.b());
                                }
                            }
                            G = r615;
                            hVar = null;
                            b0Var5 = b0Var3;
                        }
                        emptyListG = kotlin.collections.a0.g();
                        mVar5.Y.k(list3);
                        f1Var = (f1) q0Var2.getValue();
                        f0VarB3 = f1Var.b();
                        if (f0VarB3 == null) {
                            Unit unit111117 = Unit.f87273a;
                            hVar14 = (h) ref$ObjectRef.f87429a;
                            if (hVar14 != null) {
                                iterableG6 = hVar14.b();
                            } else {
                                iterableG6 = null;
                            }
                            if (iterableG6 == null) {
                                iterableG6 = kotlin.collections.a0.g();
                            }
                            setI5 = CollectionsKt.I0(iterableG6);
                            in.swiggy.android.widget.compose.kit.h0 h0Var211113 = mVar5.G;
                            iVar8 = mVar5.F;
                            if (iVar8 != null) {
                                h0VarD6 = iVar8.d();
                            } else {
                                h0VarD6 = null;
                            }
                            Set setF111117 = y0.f(h0Var211113, h0VarD6);
                            ArrayList arrayList111119 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var7 = (in.swiggy.android.widget.compose.kit.h0) obj12;
                                if (setI5.contains(h0Var7)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList111119, emptyListG));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH6 = c0Var5.h();
                                } else {
                                    a0VarH6 = null;
                                }
                                if (a0VarH6 != null) {
                                    i0VarG7 = c0Var5.g();
                                    if (i0VarG7 != null) {
                                        i0VarG7.a();
                                    }
                                    i0VarJ7 = c0Var5.j();
                                    if (i0VarJ7 != null) {
                                        i0VarJ7.a();
                                    }
                                }
                            }
                            if (hVar != null) {
                                hVar.a();
                            }
                            return unit111117;
                        }
                        if (f0VarB3.c() != b0Var5) {
                            Unit unit111118 = Unit.f87273a;
                            hVar13 = (h) ref$ObjectRef.f87429a;
                            if (hVar13 != null) {
                                iterableG5 = hVar13.b();
                            } else {
                                iterableG5 = null;
                            }
                            if (iterableG5 == null) {
                                iterableG5 = kotlin.collections.a0.g();
                            }
                            setI4 = CollectionsKt.I0(iterableG5);
                            in.swiggy.android.widget.compose.kit.h0 h0Var211114 = mVar5.G;
                            iVar7 = mVar5.F;
                            if (iVar7 != null) {
                                h0VarD5 = iVar7.d();
                            } else {
                                h0VarD5 = null;
                            }
                            Set setF111118 = y0.f(h0Var211114, h0VarD5);
                            ArrayList arrayList211 = new ArrayList();
                            while (r4.hasNext()) {
                                h0Var6 = (in.swiggy.android.widget.compose.kit.h0) obj13;
                                if (setI4.contains(h0Var6)) {
                                }
                            }
                            L(CollectionsKt.j0(arrayList211, emptyListG));
                            if (ref$ObjectRef.f87429a == null) {
                                if (c0Var5 != null) {
                                    a0VarH5 = c0Var5.h();
                                } else {
                                    a0VarH5 = null;
                                }
                                if (a0VarH5 != null) {
                                    i0VarG6 = c0Var5.g();
                                    if (i0VarG6 != null) {
                                        i0VarG6.a();
                                    }
                                    i0VarJ6 = c0Var5.j();
                                    if (i0VarJ6 != null) {
                                        i0VarJ6.a();
                                    }
                                }
                            }
                            if (hVar != null) {
                                hVar.a();
                            }
                            return unit111118;
                        }
                        xVar = (x) ref$ObjectRef2.f87429a;
                        if (xVar != null) {
                            mVar5.A = xVar.g();
                            mVar5.B = xVar.c();
                            mVar5.C = xVar.b();
                            mVar5.W = p0.o(map);
                        }
                        if (tVar5 != null) {
                            i0VarG = f0VarB3.f36601l;
                            if (i0VarG == null) {
                                if (pair2 != null) {
                                    i0VarG = (in.swiggy.android.compose.search.result.filters.i0) pair2.f87263a;
                                } else {
                                    i0Var = null;
                                }
                            }
                            i0Var = i0VarG;
                        } else if (c0Var5 != null) {
                            i0VarG = c0Var5.g();
                            i0Var = i0VarG;
                        } else {
                            i0Var = null;
                        }
                        if (tVar5 != null) {
                            i0VarJ = f0VarB3.f36602m;
                            if (i0VarJ == null) {
                                if (pair2 != null) {
                                    i0VarJ = (in.swiggy.android.compose.search.result.filters.i0) pair2.b;
                                } else {
                                    i0Var2 = null;
                                }
                            }
                            i0Var2 = i0VarJ;
                        } else if (c0Var5 != null) {
                            i0VarJ = c0Var5.j();
                            i0Var2 = i0VarJ;
                        } else {
                            i0Var2 = null;
                        }
                        str7 = str6;
                        q0Var2.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB3, null, list2, tVar5, false, tVar7, str7, 0, 0, zIsEmpty, i0Var, i0Var2, 775), null, null, null, 0L, null, null, false, 32703));
                        q0Var = mVar5.h0;
                        if (tVar5 != null) {
                            q0Var.k(new in.swiggy.android.compose.mrocart.a());
                        }
                        hVar2 = (h) ref$ObjectRef.f87429a;
                        if (hVar2 != null) {
                            if (!mVar5.n(hVar2)) {
                                Unit unit111119 = Unit.f87273a;
                                hVar12 = (h) ref$ObjectRef.f87429a;
                                if (hVar12 != null) {
                                    iterableG4 = hVar12.b();
                                } else {
                                    iterableG4 = null;
                                }
                                if (iterableG4 == null) {
                                    iterableG4 = kotlin.collections.a0.g();
                                }
                                setI3 = CollectionsKt.I0(iterableG4);
                                in.swiggy.android.widget.compose.kit.h0 h0Var211115 = mVar5.G;
                                iVar6 = mVar5.F;
                                if (iVar6 != null) {
                                    h0VarD4 = iVar6.d();
                                } else {
                                    h0VarD4 = null;
                                }
                                Set setF111119 = y0.f(h0Var211115, h0VarD4);
                                ArrayList arrayList1111110 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var5 = (in.swiggy.android.widget.compose.kit.h0) obj14;
                                    if (setI3.contains(h0Var5)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList1111110, emptyListG));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH4 = c0Var5.h();
                                    } else {
                                        a0VarH4 = null;
                                    }
                                    if (a0VarH4 != null) {
                                        i0VarG5 = c0Var5.g();
                                        if (i0VarG5 != null) {
                                            i0VarG5.a();
                                        }
                                        i0VarJ5 = c0Var5.j();
                                        if (i0VarJ5 != null) {
                                            i0VarJ5.a();
                                        }
                                    }
                                }
                                if (hVar != null) {
                                    hVar.a();
                                }
                                return unit111119;
                            }
                            q0Var.k(hVar2.b.b());
                            aVar = aVar2;
                            aVar.d(hVar2.b.a());
                            if (!mVar5.n(hVar2)) {
                                Unit unit1111110 = Unit.f87273a;
                                hVar11 = (h) ref$ObjectRef.f87429a;
                                if (hVar11 != null) {
                                    iterableG3 = hVar11.b();
                                } else {
                                    iterableG3 = null;
                                }
                                if (iterableG3 == null) {
                                    iterableG3 = kotlin.collections.a0.g();
                                }
                                setI2 = CollectionsKt.I0(iterableG3);
                                in.swiggy.android.widget.compose.kit.h0 h0Var211116 = mVar5.G;
                                iVar5 = mVar5.F;
                                if (iVar5 != null) {
                                    h0VarD3 = iVar5.d();
                                } else {
                                    h0VarD3 = null;
                                }
                                Set setF211 = y0.f(h0Var211116, h0VarD3);
                                ArrayList arrayList1111111 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj15;
                                    if (setI2.contains(h0Var4)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList1111111, emptyListG));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH3 = c0Var5.h();
                                    } else {
                                        a0VarH3 = null;
                                    }
                                    if (a0VarH3 != null) {
                                        i0VarG4 = c0Var5.g();
                                        if (i0VarG4 != null) {
                                            i0VarG4.a();
                                        }
                                        i0VarJ4 = c0Var5.j();
                                        if (i0VarJ4 != null) {
                                            i0VarJ4.a();
                                        }
                                    }
                                }
                                if (hVar != null) {
                                    hVar.a();
                                }
                                return unit1111110;
                            }
                            if (tVar2 != null) {
                                if (StringsKt.T((String) tVar2.f4239h)) {
                                    strD = b0Var5.d();
                                } else {
                                    strD = (String) tVar2.f4234c;
                                }
                                strD.getClass();
                                if (!aVar.f31610c) {
                                    in.swiggy.android.searchresults.n nVar7 = aVar.f31609a;
                                    nVar7.getClass();
                                    nVar7.f64082m = strD;
                                }
                            }
                            if (!mVar5.n(hVar2)) {
                                Unit unit1111111 = Unit.f87273a;
                                hVar10 = (h) ref$ObjectRef.f87429a;
                                if (hVar10 != null) {
                                    iterableG2 = hVar10.b();
                                } else {
                                    iterableG2 = null;
                                }
                                if (iterableG2 == null) {
                                    iterableG2 = kotlin.collections.a0.g();
                                }
                                setI1 = CollectionsKt.I0(iterableG2);
                                in.swiggy.android.widget.compose.kit.h0 h0Var211117 = mVar5.G;
                                iVar4 = mVar5.F;
                                if (iVar4 != null) {
                                    h0VarD2 = iVar4.d();
                                } else {
                                    h0VarD2 = null;
                                }
                                Set setF1111110 = y0.f(h0Var211117, h0VarD2);
                                ArrayList arrayList1111112 = new ArrayList();
                                while (r4.hasNext()) {
                                    h0Var3 = (in.swiggy.android.widget.compose.kit.h0) obj16;
                                    if (setI1.contains(h0Var3)) {
                                    }
                                }
                                L(CollectionsKt.j0(arrayList1111112, emptyListG));
                                if (ref$ObjectRef.f87429a == null) {
                                    if (c0Var5 != null) {
                                        a0VarH2 = c0Var5.h();
                                    } else {
                                        a0VarH2 = null;
                                    }
                                    if (a0VarH2 != null) {
                                        i0VarG3 = c0Var5.g();
                                        if (i0VarG3 != null) {
                                            i0VarG3.a();
                                        }
                                        i0VarJ3 = c0Var5.j();
                                        if (i0VarJ3 != null) {
                                            i0VarJ3.a();
                                        }
                                    }
                                }
                                if (hVar != null) {
                                    hVar.a();
                                }
                                return unit1111111;
                            }
                            xVar2 = (x) ref$ObjectRef2.f87429a;
                            if (xVar2 != null) {
                                aVar.e(eVarA.a(), eVarA.b());
                            }
                        }
                        if (tVar2 != null) {
                            if (tVar7 != null) {
                                str8 = (String) tVar7.f4239h;
                            } else {
                                str8 = null;
                            }
                            if (str8 == null) {
                                str8 = str5;
                            }
                            mVar5.O = str8;
                        }
                        hVar3 = (h) ref$ObjectRef.f87429a;
                        if (hVar3 != null) {
                            mVar5.O(hVar3, str7);
                        }
                        hVar4 = (h) ref$ObjectRef.f87429a;
                        if (hVar4 != null) {
                            mVar5.E(hVar4, true);
                        }
                        hVar5 = (h) ref$ObjectRef.f87429a;
                        if (hVar5 != null) {
                            if (!mVar5.n(hVar5)) {
                                hVar5 = null;
                            }
                            if (hVar5 != null) {
                                mVar5.o.e(qVar, true);
                            }
                        }
                        kotlinx.coroutines.n.n(searchResultDelegate$publishSearchResults$2.getContext());
                        hVar6 = (h) ref$ObjectRef.f87429a;
                        if (hVar6 != null) {
                            mVar5.e(hVar6);
                        }
                        hVar7 = (h) ref$ObjectRef.f87429a;
                        if (hVar7 != null) {
                            mVar5.V(hVar7);
                        }
                        hVar8 = (h) ref$ObjectRef.f87429a;
                        if (hVar8 != null) {
                            if (!mVar5.n(hVar8)) {
                                hVar8 = null;
                            }
                            if (hVar8 != null) {
                                mVar5.r.invoke();
                            }
                        }
                        hVar9 = (h) ref$ObjectRef.f87429a;
                        if (hVar9 != null) {
                            iterableG = hVar9.b();
                        } else {
                            iterableG = null;
                        }
                        if (iterableG == null) {
                            iterableG = kotlin.collections.a0.g();
                        }
                        setI0 = CollectionsKt.I0(iterableG);
                        in.swiggy.android.widget.compose.kit.h0 h0Var211118 = mVar5.G;
                        iVar3 = mVar5.F;
                        if (iVar3 != null) {
                            h0VarD = iVar3.d();
                        } else {
                            h0VarD = null;
                        }
                        Set setF1111111 = y0.f(h0Var211118, h0VarD);
                        ArrayList arrayList1111113 = new ArrayList();
                        while (r4.hasNext()) {
                            h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj17;
                            if (setI0.contains(h0Var2)) {
                            }
                        }
                        L(CollectionsKt.j0(arrayList1111113, emptyListG));
                        if (ref$ObjectRef.f87429a == null) {
                            if (c0Var5 != null) {
                                a0VarH = c0Var5.h();
                            } else {
                                a0VarH = null;
                            }
                            if (a0VarH != null) {
                                i0VarG2 = c0Var5.g();
                                if (i0VarG2 != null) {
                                    i0VarG2.a();
                                }
                                i0VarJ2 = c0Var5.j();
                                if (i0VarJ2 != null) {
                                    i0VarJ2.a();
                                }
                            }
                        }
                        if (hVar != null) {
                            hVar.a();
                        }
                        return Unit.f87273a;
                        r12 = listK;
                        r5 = r6;
                        mVar4 = mVar5;
                        c0Var3 = c0Var5;
                        r9 = 0;
                        r4 = r5;
                        mVar3 = mVar4;
                        r11 = r12;
                        c0Var2 = c0Var3;
                    } catch (Throwable th23) {
                        th = th23;
                        emptyList3 = null;
                    }
                    zD = xVar6.d();
                    xVar5 = xVar6;
                    if (zD == z) {
                        xVar5 = xVar6;
                        if (mVar6.o(b0Var2)) {
                            if (tVar3 != null) {
                                tVar9 = new androidx.compose.foundation.lazy.staggeredgrid.t((ArrayList) tVar3.b, (String) tVar3.f4234c, true, (String) tVar3.f4235d, (String) tVar3.f4236e, (Map) tVar3.f4237f, (String) tVar3.f4238g, (String) tVar3.f4239h);
                            } else {
                                tVar9 = null;
                            }
                            tVar3 = tVar9;
                            xVar5 = xVar6;
                        }
                    }
                    listH = ((x) ref$ObjectRef2.f87429a).h();
                    emptyList5 = emptyList3;
                    r11 = listH;
                    r4 = emptyList4;
                    mVar3 = mVar6;
                    r9 = emptyList5;
                    c0Var2 = c0Var6;
                } else {
                    obj3 = null;
                    try {
                        throw new IllegalArgumentException("Required value was null.");
                    } catch (Throwable th24) {
                        th = th24;
                    }
                }
            } catch (Throwable th25) {
                th = th25;
                obj3 = null;
            }
            obj4 = obj3;
            r11 = emptyList3;
            r4 = emptyList4;
            mVar3 = mVar6;
            r9 = obj4;
            c0Var2 = c0Var6;
        } catch (Throwable th26) {
            th = th26;
            mVar3 = this;
            c0Var2 = c0Var8;
            r9 = 0;
            r4 = emptyList6;
            r11 = emptyList7;
        }
        hVar18 = (h) ref$ObjectRef.f87429a;
        if (hVar18 != null) {
            iterableG10 = hVar18.b();
        } else {
            iterableG10 = null;
        }
        if (iterableG10 == null) {
            iterableG10 = kotlin.collections.a0.g();
        }
        setI9 = CollectionsKt.I0(iterableG10);
        in.swiggy.android.widget.compose.kit.h0 h0Var36 = mVar3.G;
        iVar12 = mVar3.F;
        if (iVar12 != null) {
            h0VarD10 = iVar12.d();
        } else {
            h0VarD10 = null;
        }
        Set setF212 = y0.f(h0Var36, h0VarD10);
        Collection collection7 = (Collection) r11;
        ArrayList arrayList212 = new ArrayList();
        for (Object obj18 : (Iterable) r4) {
            h0Var11 = (in.swiggy.android.widget.compose.kit.h0) obj18;
            if (setI9.contains(h0Var11) && !setF212.contains(h0Var11)) {
                arrayList212.add(obj18);
            }
        }
        L(CollectionsKt.j0(arrayList212, collection7));
        if (ref$ObjectRef.f87429a == null) {
            if (c0Var2 != null) {
                a0VarH10 = c0Var2.h();
            } else {
                a0VarH10 = null;
            }
            if (a0VarH10 != null) {
                i0VarG11 = c0Var2.g();
                if (i0VarG11 != null) {
                    i0VarG11.a();
                }
                i0VarJ11 = c0Var2.j();
                if (i0VarJ11 != null) {
                    i0VarJ11.a();
                }
            }
        }
        if (r9 != 0) {
            r9.a();
        }
        throw th;
    }

    public final boolean I() throws Throwable {
        f0 f0Var = ((f1) this.b.getValue()).f36101g;
        if (f0Var != null) {
            b0 b0VarA = b0.a(f0Var.f36592c, null, null, false, null, null, null, null, null, null, null, null, p0.c(), false, null, null, null, null, false, 1602748415);
            b0 b0VarA2 = this.f36919e.a(f0Var.b, b0VarA);
            if (b0VarA2 != null) {
                this.f36920f.p = null;
                Map mapC = p0.c();
                in.swiggy.android.commonapp.search.compose.result.filters.k kVar = this.f36926l;
                kVar.b("", mapC, false);
                kVar.a(p0.c());
                this.I = true;
                W(f0Var, b0VarA2, true, false, null);
                return true;
            }
        }
        return false;
    }

    public final void K() {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        boolean zIsTerminated3;
        boolean zIsTerminated4;
        boolean zIsTerminated5;
        boolean zIsTerminated6;
        boolean zIsTerminated7;
        boolean zIsTerminated8;
        in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
        in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = this.f36927m;
        TimeUnit timeUnit = TimeUnit.DAYS;
        AutoCloseable autoCloseable = this.n;
        boolean z = false;
        try {
            d(this, false, false, false, false, 31);
            try {
                o6.x(lVar);
                try {
                    o6.x(aVar);
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        return;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService == ForkJoinPool.commonPool() || (zIsTerminated8 = executorService.isTerminated())) {
                        return;
                    }
                    executorService.shutdown();
                    while (!zIsTerminated8) {
                        try {
                            zIsTerminated8 = executorService.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                } catch (Throwable th) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService2 = (ExecutorService) autoCloseable;
                    if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated7 = executorService2.isTerminated())) {
                        throw th;
                    }
                    executorService2.shutdown();
                    while (!zIsTerminated7) {
                        try {
                            zIsTerminated7 = executorService2.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused2) {
                            if (!z) {
                                executorService2.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th;
                    }
                    Thread.currentThread().interrupt();
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    o6.x(aVar);
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th2;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService3 = (ExecutorService) autoCloseable;
                    if (executorService3 == ForkJoinPool.commonPool() || (zIsTerminated6 = executorService3.isTerminated())) {
                        throw th2;
                    }
                    executorService3.shutdown();
                    while (!zIsTerminated6) {
                        try {
                            zIsTerminated6 = executorService3.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused3) {
                            if (!z) {
                                executorService3.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th2;
                    }
                    Thread.currentThread().interrupt();
                    throw th2;
                } catch (Throwable th3) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th3;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService4 = (ExecutorService) autoCloseable;
                    if (executorService4 == ForkJoinPool.commonPool() || (zIsTerminated5 = executorService4.isTerminated())) {
                        throw th3;
                    }
                    executorService4.shutdown();
                    while (!zIsTerminated5) {
                        try {
                            zIsTerminated5 = executorService4.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused4) {
                            if (!z) {
                                executorService4.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th3;
                    }
                    Thread.currentThread().interrupt();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                o6.x(lVar);
                try {
                    o6.x(aVar);
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th4;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService5 = (ExecutorService) autoCloseable;
                    if (executorService5 == ForkJoinPool.commonPool() || (zIsTerminated4 = executorService5.isTerminated())) {
                        throw th4;
                    }
                    executorService5.shutdown();
                    while (!zIsTerminated4) {
                        try {
                            zIsTerminated4 = executorService5.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused5) {
                            if (!z) {
                                executorService5.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th4;
                    }
                    Thread.currentThread().interrupt();
                    throw th4;
                } catch (Throwable th5) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th5;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService6 = (ExecutorService) autoCloseable;
                    if (executorService6 == ForkJoinPool.commonPool() || (zIsTerminated3 = executorService6.isTerminated())) {
                        throw th5;
                    }
                    executorService6.shutdown();
                    while (!zIsTerminated3) {
                        try {
                            zIsTerminated3 = executorService6.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused6) {
                            if (!z) {
                                executorService6.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th5;
                    }
                    Thread.currentThread().interrupt();
                    throw th5;
                }
            } catch (Throwable th6) {
                try {
                    o6.x(aVar);
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th6;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService7 = (ExecutorService) autoCloseable;
                    if (executorService7 == ForkJoinPool.commonPool() || (zIsTerminated2 = executorService7.isTerminated())) {
                        throw th6;
                    }
                    executorService7.shutdown();
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService7.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused7) {
                            if (!z) {
                                executorService7.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th6;
                    }
                    Thread.currentThread().interrupt();
                    throw th6;
                } catch (Throwable th7) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                        throw th7;
                    }
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                        return;
                    }
                    ExecutorService executorService8 = (ExecutorService) autoCloseable;
                    if (executorService8 == ForkJoinPool.commonPool() || (zIsTerminated = executorService8.isTerminated())) {
                        throw th7;
                    }
                    executorService8.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService8.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused8) {
                            if (!z) {
                                executorService8.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        throw th7;
                    }
                    Thread.currentThread().interrupt();
                    throw th7;
                }
            }
        }
    }

    public final void M(b0 b0Var, int i2) throws Exception {
        b0Var.getClass();
        if (Intrinsics.e(((f1) this.b.getValue()).b, c1.f36085a) && o(b0Var)) {
            in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
            if (lVar.f31542g || i2 <= 0) {
                return;
            }
            lVar.f31539d.f64463l.invoke(Integer.valueOf(i2));
        }
    }

    public final void N(f0 f0Var, h hVar, String str, h0 h0Var) {
        androidx.compose.foundation.lazy.staggeredgrid.t tVar;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar2;
        String str2;
        this.u.invoke(new in.swiggy.android.compose.search.contract.f(f0Var.b.f36864a, f0Var.f36592c.f36566i, (hVar == null || (tVar2 = hVar.f36871d) == null || (str2 = (String) tVar2.f4238g) == null) ? str : str2, h0Var.f36880a, (hVar == null || (tVar = hVar.f36871d) == null) ? null : (String) tVar.f4235d, h0Var.f36883e, h0Var.f36884f));
    }

    public final void O(h hVar, String str) {
        androidx.compose.foundation.lazy.staggeredgrid.t tVar;
        f0 f0Var = ((f1) this.b.getValue()).f36101g;
        if (f0Var == null) {
            return;
        }
        g0 g0Var = f0Var.b;
        if (f0Var.f36592c == hVar.f36869a && this.T == hVar && (tVar = hVar.f36871d) != null) {
            in.swiggy.android.compose.search.contract.e eVar = new in.swiggy.android.compose.search.contract.e(g0Var.f36864a, str, (hVar.f36872e || hVar.f36870c.isEmpty()) ? false : true, CollectionsKt.E0(this.A), CollectionsKt.E0(this.B), CollectionsKt.E0(this.C));
            Function1 function1 = this.u;
            function1.invoke(eVar);
            function1.invoke(new in.swiggy.android.compose.search.contract.i(g0Var.f36864a, hVar.f36869a.f36566i, str, (String) tVar.f4235d, (String) tVar.f4236e, hVar.b.f36575c, (String) tVar.f4238g));
        }
    }

    public final void P(in.swiggy.android.compose.search.result.filters.i0 i0Var, String str) {
        kotlinx.coroutines.flow.e0 e0Var;
        in.swiggy.android.compose.search.result.filters.h0 h0Var;
        boolean z = i0Var != null;
        Map mapC = (i0Var == null || (e0Var = i0Var.f36747i) == null || (h0Var = (in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue()) == null) ? null : h0Var.f36727c;
        if (mapC == null) {
            mapC = p0.c();
        }
        this.f36926l.b(str, mapC, z);
    }

    public final void Q(in.swiggy.android.compose.search.core.g0 g0Var) {
        androidx.compose.foundation.lazy.staggeredgrid.t tVar;
        Object next;
        j0 j0Var;
        g0Var.getClass();
        q0 q0Var = this.b;
        f0 f0Var = ((f1) q0Var.getValue()).f36101g;
        if (f0Var == null || (tVar = f0Var.f36596g) == null || !Intrinsics.e(((f1) q0Var.getValue()).b, c1.f36085a) || tVar.f4233a) {
            return;
        }
        if (!(f0Var.f36595f && StringsKt.T(f0Var.f36597h)) && g0Var.f36109a == tVar && this.X == tVar) {
            for (String str : CollectionsKt.O(g0Var.b)) {
                Iterator it = ((ArrayList) tVar.b).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((h0) next).f36880a, str));
                h0 h0Var = (h0) next;
                if (h0Var != null && (j0Var = h0Var.f36885g) != null) {
                    this.u.invoke(new in.swiggy.android.compose.search.contract.h(j0Var));
                }
            }
        }
    }

    public final boolean R(f1 f1Var, h hVar, String str) throws Throwable {
        b0 b0Var = hVar.f36869a;
        f0 f0Var = f1Var.f36101g;
        if (f0Var != null) {
            q0 q0Var = this.b;
            if (q0Var.getValue() == f1Var) {
                boolean z = l(str, b0Var.D) == hVar;
                c0 c0Var = hVar.b;
                if (z) {
                    Y(hVar.f36870c, b0Var.D);
                    b0 b0Var2 = hVar.f36869a;
                    List list = c0Var.f36574a;
                    in.swiggy.android.compose.search.result.filters.i0 i0Var = c0Var.f36579g;
                    q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0Var2, list, null, false, hVar.f36871d, str, hVar.f36876i, hVar.f36877j, hVar.f36872e, c0Var.f36578f, c0Var.f36579g, 3), null, null, null, 0L, null, null, false, 32703));
                    d(this, false, false, false, false, 30);
                    f0 f0Var2 = ((f1) q0Var.getValue()).f36101g;
                    if ((f0Var2 != null ? f0Var2.f36592c : null) != b0Var || l(str, b0Var.D) != hVar) {
                        return false;
                    }
                    this.T = hVar;
                    in.swiggy.android.compose.search.result.filters.i0 i0Var2 = c0Var.f36578f;
                    if (i0Var2 != null) {
                        i0Var2.c();
                    }
                    if (i0Var != null) {
                        i0Var.c();
                    }
                    if (i0Var != null) {
                        androidx.compose.foundation.lazy.staggeredgrid.t tVar = hVar.f36871d;
                        String str2 = tVar != null ? (String) tVar.f4239h : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        this.O = str2;
                    }
                    P(i0Var, str);
                    Map mapC = b0Var.D;
                    if (mapC == null) {
                        mapC = p0.c();
                    }
                    this.f36926l.a(mapC);
                    this.Y.k(hVar.f36872e ? EmptyList.f87280a : hVar.f36870c);
                    O(hVar, str);
                    E(hVar, false);
                    if (!n(hVar)) {
                        return false;
                    }
                    in.swiggy.android.commonapp.search.compose.result.overlays.q qVar = hVar.f36875h;
                    if (qVar != null) {
                        this.o.e(qVar, false);
                    }
                    if (!n(hVar)) {
                        return false;
                    }
                    e(hVar);
                    if (this.T != hVar || !o(b0Var)) {
                        return false;
                    }
                    U((in.swiggy.android.commonapp.search.compose.result.overlays.r) this.x.get(str), new g(this, hVar, 1));
                    if (!n(hVar)) {
                        return false;
                    }
                    in.swiggy.android.compose.mrocart.a aVar = c0Var.n;
                    q0 q0Var2 = this.h0;
                    q0Var2.getClass();
                    q0Var2.l(null, aVar);
                    in.swiggy.android.commonapp.search.compose.result.overlays.p pVar = c0Var.f36582j;
                    int i2 = hVar.f36878k;
                    in.swiggy.android.commonapp.search.compose.result.overlays.a aVar2 = this.f36927m;
                    aVar2.getClass();
                    if (!aVar2.f31610c) {
                        in.swiggy.android.searchresults.n nVar = aVar2.f31609a;
                        if (pVar == null) {
                            pVar = null;
                        }
                        in.swiggy.android.tejas.feature.home.model.b bVar = pVar != null ? pVar.f31664a : null;
                        nVar.getClass();
                        if (bVar == null) {
                            nVar.f64073d = null;
                            nVar.f64076g.f(false);
                        } else {
                            nVar.f64082m = str;
                            nVar.e(bVar);
                            nVar.c(i2);
                        }
                    }
                    return n(hVar);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    public final x T(x xVar, b0 b0Var) {
        Object next;
        c2 c2Var;
        kotlinx.coroutines.flow.p0 p0Var;
        Iterator it = xVar.f37205a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) next;
        if (h0Var != null) {
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = this.G;
            if (h0Var2 == null) {
                c2Var = null;
            } else {
                if (h0Var2 == h0Var) {
                    h0Var2 = null;
                }
                if (h0Var2 == null || (p0Var = h0Var2.f69889a) == null) {
                    c2Var = null;
                } else {
                    c2Var = (c2) p0Var.getValue();
                }
            }
            in.swiggy.android.widget.primary.filters.compose.kit.l lVar = c2Var instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) c2Var : null;
            Y(kotlin.collections.z.c(h0Var), b0Var.D);
            Object value = h0Var.f69889a.getValue();
            in.swiggy.android.widget.primary.filters.compose.kit.l lVar2 = value instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) value : null;
            if (lVar != null && lVar2 != null) {
                h0Var.f(in.swiggy.android.widget.primary.filters.compose.kit.l.n(lVar2, null, lVar.f76397k, null, 0, 65279));
                return xVar;
            }
        } else {
            if (b0Var.D == null) {
                this.G = null;
                return xVar;
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var3 = this.G;
            if (h0Var3 != null) {
                Y(kotlin.collections.z.c(h0Var3), b0Var.D);
                ArrayList arrayListJ0 = CollectionsKt.j0(xVar.f37205a, kotlin.collections.z.c(h0Var3));
                List list = xVar.b;
                List list2 = xVar.f37206c;
                List list3 = xVar.f37207d;
                Map map = xVar.f37208e;
                List list4 = xVar.f37209f;
                in.swiggy.android.compose.search.result.overlays.e eVar = xVar.f37210g;
                boolean z = xVar.f37211h;
                list.getClass();
                list2.getClass();
                list3.getClass();
                map.getClass();
                list4.getClass();
                return new x(arrayListJ0, list, list2, list3, map, list4, eVar, z);
            }
        }
        return xVar;
    }

    public final void U(in.swiggy.android.commonapp.search.compose.result.overlays.r rVar, Function0 function0) {
        u1 u1Var = this.w;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.w = null;
        if (((Boolean) function0.invoke()).booleanValue()) {
            u1 u1VarW = kotlinx.coroutines.n.w(this.f36916a, null, CoroutineStart.UNDISPATCHED, new SearchResultDelegate$setNextQueryPrediction$job$1(this, rVar, function0, null), 1);
            if (((Boolean) function0.invoke()).booleanValue()) {
                this.w = u1VarW;
            } else {
                u1VarW.e(null);
            }
        }
    }

    public final void V(h hVar) {
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        Object next;
        if (!q(hVar) || this.P || (i0Var = hVar.b.f36578f) == null) {
            return;
        }
        this.R = false;
        Iterator it = i0Var.f36741c.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.compose.search.result.filters.u uVar = (in.swiggy.android.compose.search.result.filters.u) next;
            if (Intrinsics.e(uVar.f36837a.f70642c, this.Q) && uVar.f36837a.f70645f) {
                break;
            }
        }
        in.swiggy.android.compose.search.result.filters.u uVar2 = (in.swiggy.android.compose.search.result.filters.u) next;
        if (uVar2 == null) {
            return;
        }
        this.Q = "";
        this.P = true;
        u1 u1Var = this.S;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.S = kotlinx.coroutines.n.w(this.f36916a, null, null, new SearchResultDelegate$showToolTipForFacet$1(this, hVar, uVar2, i0Var, null), 3);
    }

    public final void W(f0 f0Var, b0 b0Var, boolean z, boolean z2, Map map) throws Throwable {
        Map mapO;
        q0 q0Var = this.b;
        f1 f1Var = (f1) q0Var.getValue();
        f0 f0Var2 = f1Var.f36101g;
        b0 b0Var2 = f0Var2 != null ? f0Var2.f36592c : null;
        b0 b0Var3 = f0Var.f36592c;
        String str = f0Var.f36597h;
        if (b0Var2 != b0Var3) {
            return;
        }
        String str2 = z ? "" : str;
        Map map2 = z2 ? b0Var.t : null;
        Map map3 = z2 ? b0Var.u : null;
        String str3 = z2 ? b0Var.v : null;
        Map map4 = (map == null || map.isEmpty()) ? null : map;
        if (z) {
            mapO = p0.c();
        } else {
            Map mapC = (Map) this.L.get(str2);
            if (mapC == null) {
                mapC = p0.c();
            }
            mapO = p0.o(mapC);
        }
        b0 b0VarA = b0.a(b0Var, str2, null, false, null, null, null, null, null, map2, map3, str3, mapO, false, null, null, null, map4, false, 520617981);
        q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0VarA, EmptyList.f87280a, null, true, null, z ? "" : str, 0, 0, false, null, null, 67), null, null, null, 0L, null, null, false, 32703));
        this.K = null;
        if (o(b0VarA)) {
            d(this, z, z, z2, false, 20);
            X(b0VarA);
        }
    }

    public final void X(b0 b0Var) {
        if (o(b0Var)) {
            g();
            u1 u1Var = this.w;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.w = null;
            this.n.e();
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = this.f36927m;
            if (!aVar.f31610c) {
                aVar.f31609a.d();
            }
            if (o(b0Var)) {
                this.M = b0Var.t;
                u1 u1VarW = kotlinx.coroutines.n.w(this.f36916a, null, CoroutineStart.LAZY, new SearchResultDelegate$startResultApiCall$job$1(this, b0Var, null), 1);
                this.v = u1VarW;
                u1VarW.start();
            }
        }
    }

    public final void Y(List list, Map map) {
        Object next;
        List list2 = map != null ? (List) map.get("QUERY_SUBSTITUTIONS") : null;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((eh) it.next()).f34886a);
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) next;
        if (h0Var != null) {
            Object value = h0Var.f69889a.getValue();
            in.swiggy.android.widget.primary.filters.compose.kit.l lVar = value instanceof in.swiggy.android.widget.primary.filters.compose.kit.l ? (in.swiggy.android.widget.primary.filters.compose.kit.l) value : null;
            if (lVar == null) {
                return;
            }
            List<in.swiggy.android.widget.primary.filters.compose.kit.b> list3 = lVar.f76394h;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (in.swiggy.android.widget.primary.filters.compose.kit.b bVar : list3) {
                arrayList.add(in.swiggy.android.widget.primary.filters.compose.kit.b.a(bVar, linkedHashSet.contains(bVar.f76356a)));
            }
            h0Var.f(in.swiggy.android.widget.primary.filters.compose.kit.l.n(lVar, arrayList, null, null, 0, 64479));
            this.G = h0Var;
        }
    }

    public final void a(in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.h0 h0Var, boolean z) throws Throwable {
        in.swiggy.android.compose.search.result.filters.h0 h0Var2;
        in.swiggy.android.compose.search.result.filters.h0 h0Var3;
        kotlinx.coroutines.flow.e0 e0Var;
        kotlinx.coroutines.flow.e0 e0Var2;
        q0 q0Var = this.b;
        f1 f1Var = (f1) q0Var.getValue();
        f0 f0Var = f1Var.f36101g;
        if (f0Var == null) {
            return;
        }
        b0 b0Var = f0Var.f36592c;
        String str = f0Var.f36597h;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2 = f0Var.f36601l;
        in.swiggy.android.compose.search.result.filters.i0 i0Var3 = f0Var.f36602m;
        if (i0Var3 == i0Var) {
            this.f36926l.c(h0Var.f36727c);
        }
        boolean z2 = h0Var.f36729e;
        boolean z3 = h0Var.f36730f;
        if (z2) {
            h0Var2 = (i0Var2 == null || (e0Var2 = i0Var2.f36747i) == null) ? null : (in.swiggy.android.compose.search.result.filters.h0) e0Var2.f87960a.getValue();
        } else {
            h0Var2 = h0Var;
        }
        if (z2) {
            h0Var3 = h0Var;
        } else {
            h0Var3 = (i0Var3 == null || (e0Var = i0Var3.f36747i) == null) ? null : (in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue();
        }
        LinkedHashMap linkedHashMap = this.L;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(str, linkedHashMap2);
            obj = linkedHashMap2;
        }
        ((Map) obj).putAll(h0Var.f36731g);
        String str2 = (z2 || !z3) ? str : "";
        b0 b0VarA = this.f36919e.a(f0Var.b, b0Var);
        if (b0VarA != null) {
            Map mapC = h0Var2 != null ? h0Var2.f36727c : null;
            if (mapC == null) {
                mapC = p0.c();
            }
            Map map = mapC;
            Map mapC2 = h0Var3 != null ? h0Var3.f36727c : null;
            if (mapC2 == null) {
                mapC2 = p0.c();
            }
            Map map2 = mapC2;
            String str3 = h0Var2 != null ? h0Var2.f36728d : null;
            Map map3 = b0Var.D;
            String str4 = z ? null : b0Var.p;
            Map map4 = b0Var.r;
            String str5 = b0Var.s;
            boolean z4 = false;
            boolean z5 = !z2 && z3;
            Map mapC3 = (Map) linkedHashMap.get(str2);
            if (mapC3 == null) {
                mapC3 = p0.c();
            }
            b0 b0VarA2 = b0.a(b0VarA, str2, null, false, null, null, str4, map4, str5, map, map2, str3, p0.o(mapC3), z5, null, null, null, map3, true, 520191997);
            if (q0Var.getValue() == f1Var && D(i0Var)) {
                in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = h0Var.f36726a.f70692e;
                boolean z6 = (kVar != null ? kVar.f70688f : null) == FilterUiSize.Compact;
                boolean z7 = z2 || i0Var.f36742d;
                if (z6 && z7) {
                    z4 = true;
                }
                this.K = z4 ? null : new Pair(i0Var2, i0Var3);
                List list = f0Var.f36593d;
                in.swiggy.android.compose.search.result.filters.i0 i0Var4 = z6 ? i0Var2 : null;
                if (!z4) {
                    i0Var3 = null;
                }
                q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0VarA2, list, null, true, null, null, 0, 0, false, i0Var4, i0Var3, 195), null, null, null, 0L, null, null, false, 32703));
                d(this, false, false, false, z7, 10);
                X(b0VarA2);
            }
        }
    }

    public final in.swiggy.android.commonapp.search.compose.result.r b(in.swiggy.android.listingkit.interfaces.x xVar) {
        xVar.getClass();
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = this.f36920f;
        d0Var.getClass();
        in.swiggy.android.commonapp.search.compose.result.t tVar = d0Var.f31485f;
        tVar.getClass();
        in.swiggy.android.commonapp.search.compose.result.s sVar = new in.swiggy.android.commonapp.search.compose.result.s();
        sVar.f31691a = xVar;
        synchronized (tVar.f31692a) {
            tVar.f31692a.add(sVar);
        }
        return new in.swiggy.android.commonapp.search.compose.result.r(0, tVar, sVar);
    }

    public final void c(b0 b0Var, int i2, int i3) {
        b0Var.getClass();
        h hVar = this.T;
        if (hVar != null && hVar.f36869a == b0Var && q(hVar)) {
            if (i2 < 0) {
                i2 = 0;
            }
            hVar.f36876i = i2;
            if (i3 < 0) {
                i3 = 0;
            }
            hVar.f36877j = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[Catch: all -> 0x0037, TryCatch #2 {all -> 0x0037, blocks: (B:12:0x002f, B:18:0x003c, B:20:0x0040, B:23:0x0047), top: B:70:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00b3 A[SYNTHETIC] */
    public final void e(h hVar) throws Throwable {
        List list;
        Set setF;
        ArrayList arrayList;
        Set setF2;
        ArrayList arrayList2;
        Set setF3;
        ArrayList arrayList3;
        boolean z = hVar.f36872e;
        b0 b0Var = hVar.f36869a;
        if (z && this.T == hVar && o(b0Var)) {
            u1 u1Var = this.v;
            List list2 = EmptyList.f87280a;
            try {
                List listC = kotlin.collections.z.c(this.f36922h.a(b0Var.f36559a, b0Var.f36566i, (String) this.t.invoke()));
                if (u1Var == null) {
                    if (this.T == hVar) {
                        list = hVar.f36870c;
                        listC.getClass();
                        hVar.f36870c = listC;
                        q0 q0Var = this.Y;
                        q0Var.getClass();
                        q0Var.l(null, listC);
                        in.swiggy.android.widget.compose.kit.h0 h0Var = this.G;
                        i iVar = this.F;
                        setF3 = y0.f(h0Var, iVar != null ? iVar.f36888d : null);
                        ArrayList arrayListJ0 = CollectionsKt.j0(list, list2);
                        arrayList3 = new ArrayList();
                        for (Object obj : arrayListJ0) {
                            if (!setF3.contains((in.swiggy.android.widget.compose.kit.h0) obj)) {
                                arrayList3.add(obj);
                            }
                        }
                        L(arrayList3);
                        return;
                    }
                    in.swiggy.android.widget.compose.kit.h0 h0Var2 = this.G;
                    i iVar2 = this.F;
                    setF2 = y0.f(h0Var2, iVar2 != null ? iVar2.f36888d : null);
                    ArrayList arrayListJ1 = CollectionsKt.j0(list2, listC);
                    arrayList2 = new ArrayList();
                    for (Object obj2 : arrayListJ1) {
                        if (!setF2.contains((in.swiggy.android.widget.compose.kit.h0) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    L(arrayList2);
                    return;
                }
                try {
                    if (!u1Var.isCancelled()) {
                        if (this.T == hVar && o(b0Var)) {
                            list = hVar.f36870c;
                            try {
                                listC.getClass();
                                hVar.f36870c = listC;
                                try {
                                    q0 q0Var2 = this.Y;
                                    q0Var2.getClass();
                                    q0Var2.l(null, listC);
                                    in.swiggy.android.widget.compose.kit.h0 h0Var3 = this.G;
                                    i iVar3 = this.F;
                                    setF3 = y0.f(h0Var3, iVar3 != null ? iVar3.f36888d : null);
                                    ArrayList arrayListJ2 = CollectionsKt.j0(list, list2);
                                    arrayList3 = new ArrayList();
                                    while (r9.hasNext()) {
                                        if (!setF3.contains((in.swiggy.android.widget.compose.kit.h0) obj)) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    L(arrayList3);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                list2 = listC;
                            }
                        }
                    }
                    in.swiggy.android.widget.compose.kit.h0 h0Var4 = this.G;
                    i iVar4 = this.F;
                    setF2 = y0.f(h0Var4, iVar4 != null ? iVar4.f36888d : null);
                    ArrayList arrayListJ3 = CollectionsKt.j0(list2, listC);
                    arrayList2 = new ArrayList();
                    while (r9.hasNext()) {
                        if (!setF2.contains((in.swiggy.android.widget.compose.kit.h0) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    L(arrayList2);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    list = list2;
                    list2 = listC;
                    in.swiggy.android.widget.compose.kit.h0 h0Var5 = this.G;
                    i iVar5 = this.F;
                    setF = y0.f(h0Var5, iVar5 != null ? iVar5.f36888d : null);
                    ArrayList arrayListJ4 = CollectionsKt.j0(list, list2);
                    arrayList = new ArrayList();
                    for (Object obj3 : arrayListJ4) {
                        if (!setF.contains((in.swiggy.android.widget.compose.kit.h0) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    L(arrayList);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                list = list2;
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var6 = this.G;
            i iVar6 = this.F;
            setF = y0.f(h0Var6, iVar6 != null ? iVar6.f36888d : null);
            ArrayList arrayListJ5 = CollectionsKt.j0(list, list2);
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (!setF.contains((in.swiggy.android.widget.compose.kit.h0) obj3)) {
                    arrayList.add(obj3);
                }
            }
            L(arrayList);
            throw th;
        }
    }

    public final void f(in.swiggy.android.compose.search.result.loading.g gVar) throws Throwable {
        if (gVar != null) {
            q0 q0Var = this.a0;
            if (q0Var.getValue() != gVar) {
                return;
            }
            q0Var.k(null);
            in.swiggy.android.compose.search.result.loading.e eVar = gVar instanceof in.swiggy.android.compose.search.result.loading.e ? (in.swiggy.android.compose.search.result.loading.e) gVar : null;
            if (eVar != null) {
                L(kotlin.collections.z.c(eVar.f36914a));
            }
            in.swiggy.android.compose.search.result.loading.d dVar = gVar instanceof in.swiggy.android.compose.search.result.loading.d ? (in.swiggy.android.compose.search.result.loading.d) gVar : null;
            if (dVar != null) {
                L(kotlin.collections.z.c(dVar.f36913a));
            }
        }
    }

    public final void g() {
        this.y = null;
        this.z = null;
    }

    public final void h() {
        boolean z;
        in.swiggy.android.commonapp.search.compose.result.g gVar = this.q;
        gVar.b = false;
        gVar.f31555c = true;
        this.x.clear();
        this.E = "";
        EmptyList emptyList = EmptyList.f87280a;
        this.A = emptyList;
        this.B = emptyList;
        this.C = emptyList;
        this.W = p0.c();
        this.N = null;
        this.O = "";
        x9 x9Var = this.f36924j;
        int i2 = x9Var.f40582a;
        SharedPreferences sharedPreferences = x9Var.b;
        switch (i2) {
            case 0:
                z = sharedPreferences.getBoolean("search_facet_tool_tip_shown", false);
                break;
            default:
                z = sharedPreferences.getBoolean("search_facet_tool_tip_shown", false);
                break;
        }
        this.P = z;
    }

    public final void i(in.swiggy.android.compose.search.result.filters.q0 q0Var) {
        in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
        lVar.getClass();
        if (lVar.a() && lVar.f31547l.getValue() == q0Var) {
            in.swiggy.android.smart_filters.j jVar = lVar.f31538c;
            if (jVar.f64473j.b) {
                jVar.q.invoke();
            }
        }
    }

    public final List j() {
        q0 q0Var = this.b;
        f0 f0Var = ((f1) q0Var.getValue()).f36101g;
        in.swiggy.android.compose.search.result.filters.i0 i0Var = f0Var != null ? f0Var.f36601l : null;
        f0 f0Var2 = ((f1) q0Var.getValue()).f36101g;
        return kotlin.collections.x.v(new in.swiggy.android.compose.search.result.filters.i0[]{i0Var, f0Var2 != null ? f0Var2.f36602m : null});
    }

    public final void k(b0 b0Var) {
        b0Var.getClass();
        if (Intrinsics.e(((f1) this.b.getValue()).b, c1.f36085a) && o(b0Var)) {
            in.swiggy.android.commonapp.search.compose.result.filters.l lVar = this.f36925k;
            if (lVar.a()) {
                lVar.f31538c.f64476m.a();
            }
        }
    }

    public final h l(String str, Map map) {
        if (map == null) {
            map = p0.c();
        }
        return (h) this.D.get(new k(str, map));
    }

    public final boolean m(List list) {
        list.getClass();
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = this.f36920f;
        d0Var.getClass();
        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.firstOrNull(list);
        if (h0Var != null) {
            kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
            List list2 = (List) d0Var.r.get(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class));
            in.swiggy.android.widget.compose.kit.f fVar = list2 != null ? (in.swiggy.android.widget.compose.kit.f) CollectionsKt.p0(list2) : null;
            boolean z = (fVar instanceof in.swiggy.android.widget.didyoumean.v3.compose.factory.c ? (in.swiggy.android.widget.didyoumean.v3.compose.factory.c) fVar : null) != null && (p0Var.getValue() instanceof in.swiggy.android.widget.didyoumean.v3.compose.kit.b);
            if (!(p0Var.getValue() instanceof in.swiggy.android.widget.restaurant.collection.header.compose.kit.f) && !z) {
                return true;
            }
        }
        return false;
    }

    public final boolean n(h hVar) {
        f0 f0Var;
        if (this.T != hVar || (f0Var = ((f1) this.b.getValue()).f36101g) == null) {
            return false;
        }
        b0 b0Var = f0Var.f36592c;
        b0 b0Var2 = hVar.f36869a;
        if (b0Var == b0Var2) {
            return true;
        }
        return f0Var.f36595f && b0Var.E && Intrinsics.e(b0Var.f36559a, b0Var2.f36559a) && Intrinsics.e(b0Var.b, hVar.f36869a.b);
    }

    public final boolean o(b0 b0Var) {
        f0 f0Var = ((f1) this.b.getValue()).f36101g;
        return (f0Var != null ? f0Var.f36592c : null) == b0Var;
    }

    public final boolean p(b0 b0Var, a0 a0Var) {
        b0Var.getClass();
        a0Var.getClass();
        return this.y == a0Var && o(b0Var);
    }

    public final boolean q(h hVar) {
        return n(hVar) && Intrinsics.e(((f1) this.b.getValue()).b, c1.f36085a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0146 A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0151 A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:107:0x0158 A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9 A[Catch: all -> 0x0137, CancellationException -> 0x013f, Exception -> 0x039a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x039a, blocks: (B:88:0x0129, B:115:0x01a9, B:124:0x01d5), top: B:256:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01bb A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TRY_ENTER, TRY_LEAVE, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d5 A[Catch: all -> 0x0137, CancellationException -> 0x013f, Exception -> 0x039a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x039a, blocks: (B:88:0x0129, B:115:0x01a9, B:124:0x01d5), top: B:256:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:130:0x0206 A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0214  */
    /* JADX WARN: Code duplicated, block: B:139:0x0217 A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TRY_LEAVE, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0229  */
    /* JADX WARN: Code duplicated, block: B:145:0x0231 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x0232 A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0257 A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0269  */
    /* JADX WARN: Code duplicated, block: B:156:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0272 A[Catch: all -> 0x02e5, CancellationException -> 0x02f0, Exception -> 0x0316, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x0316, blocks: (B:175:0x02c0, B:148:0x0236, B:157:0x0272, B:164:0x0285, B:171:0x0299, B:170:0x0296), top: B:263:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x027e A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0281  */
    /* JADX WARN: Code duplicated, block: B:163:0x0284  */
    /* JADX WARN: Code duplicated, block: B:166:0x028f A[Catch: all -> 0x020b, Exception -> 0x020e, CancellationException -> 0x0211, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x020e, blocks: (B:128:0x01f1, B:130:0x0206, B:139:0x0217, B:146:0x0232, B:150:0x0257, B:159:0x027e, B:166:0x028f), top: B:261:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0296 A[Catch: all -> 0x02e5, CancellationException -> 0x02f0, Exception -> 0x0316, TRY_ENTER, TryCatch #18 {Exception -> 0x0316, blocks: (B:175:0x02c0, B:148:0x0236, B:157:0x0272, B:164:0x0285, B:171:0x0299, B:170:0x0296), top: B:263:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:174:0x02be  */
    /* JADX WARN: Code duplicated, block: B:193:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:202:0x031d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0323 A[Catch: all -> 0x02e5, CancellationException -> 0x02f0, Exception -> 0x038f, TRY_LEAVE, TryCatch #12 {Exception -> 0x038f, blocks: (B:203:0x031f, B:205:0x0323), top: B:259:0x031f }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0342  */
    /* JADX WARN: Code duplicated, block: B:213:0x0354  */
    /* JADX WARN: Code duplicated, block: B:214:0x0359  */
    /* JADX WARN: Code duplicated, block: B:216:0x035c A[PHI: r11 r12
  0x035c: PHI (r11v3 in.swiggy.android.compose.search.core.f1) = (r11v5 in.swiggy.android.compose.search.core.f1), (r11v16 in.swiggy.android.compose.search.core.f1) binds: [B:240:0x03d6, B:215:0x035a] A[DONT_GENERATE, DONT_INLINE]
  0x035c: PHI (r12v14 in.swiggy.android.compose.search.result.f0) = (r12v16 in.swiggy.android.compose.search.result.f0), (r12v51 in.swiggy.android.compose.search.result.f0) binds: [B:240:0x03d6, B:215:0x035a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:221:0x0391  */
    /* JADX WARN: Code duplicated, block: B:235:0x03be  */
    /* JADX WARN: Code duplicated, block: B:238:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:239:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:247:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:248:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:250:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:254:0x02c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d4 A[Catch: all -> 0x00c2, Exception -> 0x00c6, CancellationException -> 0x00cb, TRY_ENTER, TryCatch #20 {CancellationException -> 0x00cb, Exception -> 0x00c6, all -> 0x00c2, blocks: (B:46:0x00b5, B:48:0x00b9, B:61:0x00d4, B:64:0x00da, B:73:0x00f8, B:75:0x010c, B:77:0x0110), top: B:268:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[Catch: all -> 0x00c2, Exception -> 0x00c6, CancellationException -> 0x00cb, TRY_LEAVE, TryCatch #20 {CancellationException -> 0x00cb, Exception -> 0x00c6, all -> 0x00c2, blocks: (B:46:0x00b5, B:48:0x00b9, B:61:0x00d4, B:64:0x00da, B:73:0x00f8, B:75:0x010c, B:77:0x0110), top: B:268:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee A[Catch: all -> 0x039e, Exception -> 0x03a1, CancellationException -> 0x03a5, TryCatch #19 {CancellationException -> 0x03a5, Exception -> 0x03a1, all -> 0x039e, blocks: (B:43:0x009d, B:59:0x00d0, B:67:0x00de, B:81:0x011a, B:87:0x0125, B:70:0x00ee, B:71:0x00f2), top: B:270:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8 A[Catch: all -> 0x00c2, Exception -> 0x00c6, CancellationException -> 0x00cb, TRY_ENTER, TryCatch #20 {CancellationException -> 0x00cb, Exception -> 0x00c6, all -> 0x00c2, blocks: (B:46:0x00b5, B:48:0x00b9, B:61:0x00d4, B:64:0x00da, B:73:0x00f8, B:75:0x010c, B:77:0x0110), top: B:268:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x012f A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TRY_ENTER, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0133 A[Catch: all -> 0x0137, Exception -> 0x013b, CancellationException -> 0x013f, TryCatch #24 {Exception -> 0x013b, blocks: (B:90:0x012f, B:92:0x0133, B:101:0x0146, B:102:0x014d, B:104:0x0151, B:107:0x0158, B:108:0x015f, B:117:0x01bb), top: B:267:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0143  */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02db, code lost:
    
        if (H(r28, r2, null, r8, r5, 2) == r7) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02df, code lost:
    
        r3 = r2;
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x030f, code lost:
    
        if (H(r28, r2, r0, null, r5, 4) == r7) goto L234;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0079: MOVE (r2 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:122), block:B:34:0x0079 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x007e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:127), block:B:36:0x007e */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0082: MOVE (r2 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:131), block:B:38:0x0082 */
    /* JADX WARN: Type inference failed for: r0v46, types: [in.swiggy.android.commonapp.search.compose.result.n0] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v39, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r1v0, types: [in.swiggy.android.compose.search.result.m] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.compose.search.result.m] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [in.swiggy.android.compose.search.result.m] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.compose.search.result.m] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v9, types: [in.swiggy.android.compose.search.result.m] */
    /* JADX WARN: Type inference failed for: r2v0, types: [in.swiggy.android.compose.search.result.b0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r2v12, types: [in.swiggy.android.compose.search.result.b0] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [in.swiggy.android.compose.search.result.b0] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26, types: [in.swiggy.android.compose.search.result.loading.g] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [in.swiggy.android.compose.search.result.b0] */
    /* JADX WARN: Type inference failed for: r3v16, types: [in.swiggy.android.commonapp.search.compose.result.veg.b] */
    /* JADX WARN: Type inference failed for: r3v17, types: [in.swiggy.android.commonapp.search.compose.result.g] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3, types: [in.swiggy.android.compose.search.result.SearchResultDelegate$makeSearchApiCall$1, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(b0 b0Var, ContinuationImpl continuationImpl) throws Throwable {
        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$1;
        Object obj;
        ?? r2;
        ?? r12;
        Object obj2;
        ?? r13;
        ?? r1;
        f1 f1Var;
        f0 f0VarB;
        b0 b0VarC;
        ?? r5;
        ?? r3;
        ?? r4;
        f0 f0VarB2;
        f1 f1Var2;
        ?? r6;
        b0 b0VarC2;
        int i2;
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2;
        List listV;
        Iterator it;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        List list;
        boolean z;
        in.swiggy.android.compose.search.result.loading.g gVarB;
        boolean z2;
        boolean z3;
        int i3;
        Unit unit;
        f1 f1Var3;
        f0 f0VarB3;
        in.swiggy.android.compose.search.result.loading.e eVar;
        in.swiggy.android.compose.search.result.loading.d dVar;
        w wVar;
        f0 f0VarB4;
        b0 b0VarC3;
        f0 f0VarB5;
        String str;
        h hVarL;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar;
        boolean z4;
        boolean z5;
        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$2;
        t tVar2;
        m mVar;
        ?? r7;
        ?? r8;
        c0 c0Var;
        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$3;
        ?? r9;
        b0 b0Var2;
        in.swiggy.android.compose.search.result.loading.g gVar;
        b0 b0VarC4;
        ?? r10 = this;
        ?? r11 = b0Var;
        if (continuationImpl instanceof SearchResultDelegate$makeSearchApiCall$1) {
            searchResultDelegate$makeSearchApiCall$1 = (SearchResultDelegate$makeSearchApiCall$1) continuationImpl;
            int i4 = searchResultDelegate$makeSearchApiCall$1.f36488h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                searchResultDelegate$makeSearchApiCall$1.f36488h = i4 - Integer.MIN_VALUE;
            } else {
                searchResultDelegate$makeSearchApiCall$1 = new SearchResultDelegate$makeSearchApiCall$1(r10, continuationImpl);
            }
        } else {
            searchResultDelegate$makeSearchApiCall$1 = new SearchResultDelegate$makeSearchApiCall$1(r10, continuationImpl);
        }
        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$4 = searchResultDelegate$makeSearchApiCall$1;
        Object objA = searchResultDelegate$makeSearchApiCall$4.f36486f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r14 = searchResultDelegate$makeSearchApiCall$4.f36488h;
        q qVar = q.f37164a;
        q0 q0Var = r10.b;
        try {
            try {
                try {
                    try {
                        try {
                            switch (r14) {
                                case 0:
                                    kotlin.l.b(objA);
                                    try {
                                        f0 f0VarB6 = ((f1) q0Var.getValue()).b();
                                        boolean z6 = r10.I;
                                        boolean z7 = false;
                                        r10.I = false;
                                        boolean z8 = r10.J;
                                        r10.J = false;
                                        if (r11.t != null) {
                                            i2 = 1;
                                            in.swiggy.android.commonapp.search.compose.result.h0 h0Var = r10.f36923i;
                                            if (f0VarB6 != null) {
                                                i0Var = f0VarB6.f36601l;
                                            } else {
                                                i0Var = null;
                                            }
                                            if (f0VarB6 != null) {
                                                i0Var2 = f0VarB6.f36602m;
                                            } else {
                                                i0Var2 = null;
                                            }
                                            listV = kotlin.collections.x.v(new in.swiggy.android.compose.search.result.filters.i0[]{i0Var, i0Var2});
                                            if (listV.isEmpty()) {
                                                z = false;
                                            } else {
                                                it = listV.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        kVar = ((in.swiggy.android.compose.search.result.filters.h0) ((in.swiggy.android.compose.search.result.filters.i0) it.next()).f36747i.getValue()).f36726a.f70692e;
                                                        if (kVar == null) {
                                                        }
                                                    } else {
                                                        z = false;
                                                    }
                                                }
                                            }
                                            if (r11.C) {
                                                z7 = true;
                                            }
                                            gVarB = h0Var.b(z, z7);
                                            if (!o(b0Var)) {
                                                if (gVarB instanceof in.swiggy.android.compose.search.result.loading.e) {
                                                    eVar = (in.swiggy.android.compose.search.result.loading.e) gVarB;
                                                } else {
                                                    eVar = null;
                                                }
                                                if (eVar != null) {
                                                    eVar.f36914a.w.invoke();
                                                }
                                                if (gVarB instanceof in.swiggy.android.compose.search.result.loading.d) {
                                                    dVar = (in.swiggy.android.compose.search.result.loading.d) gVarB;
                                                } else {
                                                    dVar = null;
                                                }
                                                if (dVar != null) {
                                                    dVar.f36913a.w.invoke();
                                                }
                                                unit = Unit.f87273a;
                                                r10.f(gVarB);
                                                f1Var3 = (f1) q0Var.getValue();
                                                f0VarB3 = f1Var3.b();
                                                if ((f0VarB3 != null ? f0VarB3.c() : null) == r11) {
                                                }
                                                return unit;
                                            }
                                            r10.a0.k(gVarB);
                                            kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                            if (!o(b0Var)) {
                                                r10.N = r11;
                                                ?? r0 = r10.f36917c;
                                                searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                searchResultDelegate$makeSearchApiCall$4.b = gVarB;
                                                searchResultDelegate$makeSearchApiCall$4.f36483c = z6;
                                                searchResultDelegate$makeSearchApiCall$4.f36484d = z8;
                                                searchResultDelegate$makeSearchApiCall$4.f36485e = i2;
                                                searchResultDelegate$makeSearchApiCall$4.f36488h = 1;
                                                objA = r0.a(r11, searchResultDelegate$makeSearchApiCall$4);
                                                if (objA != coroutineSingletons) {
                                                    z2 = z6;
                                                    z3 = z8;
                                                    i3 = i2;
                                                    r13 = gVarB;
                                                    r11 = r11;
                                                    wVar = (w) objA;
                                                    kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                                    f0VarB4 = ((f1) q0Var.getValue()).b();
                                                    if (f0VarB4 != null) {
                                                        b0VarC3 = f0VarB4.c();
                                                    } else {
                                                        b0VarC3 = null;
                                                    }
                                                    if (b0VarC3 == r11) {
                                                        unit = Unit.f87273a;
                                                        r10.f(r13);
                                                        f1Var3 = (f1) q0Var.getValue();
                                                        f0VarB3 = f1Var3.b();
                                                        if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                            return unit;
                                                        }
                                                    } else if (wVar instanceof v) {
                                                        r10.p.d(r11, ((v) wVar).f37168a);
                                                        r10.q.a(r11, ((v) wVar).f37168a);
                                                        kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                                        if (r10.o(r11)) {
                                                            f0VarB5 = ((f1) q0Var.getValue()).b();
                                                            if (f0VarB5 != null) {
                                                                str = f0VarB5.f36597h;
                                                            } else {
                                                                str = null;
                                                            }
                                                            if (str == null) {
                                                                str = "";
                                                            }
                                                            hVarL = r10.l(str, r11.c());
                                                            if (hVarL != null) {
                                                                tVar = r10.U;
                                                            } else {
                                                                tVar = r10.U;
                                                            }
                                                            androidx.compose.foundation.lazy.staggeredgrid.t tVar3 = tVar;
                                                            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                                                            SearchResultDelegate$makeSearchApiCall$mappedResponse$1 searchResultDelegate$makeSearchApiCall$mappedResponse$1 = new SearchResultDelegate$makeSearchApiCall$mappedResponse$1(r10, r11, (v) wVar, tVar3, null);
                                                            searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                            searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                            searchResultDelegate$makeSearchApiCall$4.f36483c = z2;
                                                            searchResultDelegate$makeSearchApiCall$4.f36484d = z3;
                                                            searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                            searchResultDelegate$makeSearchApiCall$4.f36488h = 2;
                                                            objA = kotlinx.coroutines.n.D(eVar2, searchResultDelegate$makeSearchApiCall$mappedResponse$1, searchResultDelegate$makeSearchApiCall$4);
                                                            if (objA != coroutineSingletons) {
                                                                z4 = z3;
                                                                z5 = z2;
                                                                r11 = r11;
                                                                r13 = r13;
                                                                c0Var = (c0) objA;
                                                                if (c0Var != null) {
                                                                    searchResultDelegate$makeSearchApiCall$3 = searchResultDelegate$makeSearchApiCall$4;
                                                                    searchResultDelegate$makeSearchApiCall$3.f36482a = r11;
                                                                    searchResultDelegate$makeSearchApiCall$3.b = r13;
                                                                    searchResultDelegate$makeSearchApiCall$3.f36483c = z5;
                                                                    searchResultDelegate$makeSearchApiCall$3.f36484d = z4;
                                                                    searchResultDelegate$makeSearchApiCall$3.f36485e = i3;
                                                                    searchResultDelegate$makeSearchApiCall$3.f36488h = 4;
                                                                } else {
                                                                    searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                                    searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                                    searchResultDelegate$makeSearchApiCall$4.f36483c = z5;
                                                                    searchResultDelegate$makeSearchApiCall$4.f36484d = z4;
                                                                    searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                                    searchResultDelegate$makeSearchApiCall$4.f36488h = 3;
                                                                    SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$5 = searchResultDelegate$makeSearchApiCall$4;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            unit = Unit.f87273a;
                                                            r10.f(r13);
                                                            f1Var3 = (f1) q0Var.getValue();
                                                            f0VarB3 = f1Var3.b();
                                                            if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                                return unit;
                                                            }
                                                        }
                                                    } else {
                                                        r5 = wVar;
                                                        searchResultDelegate$makeSearchApiCall$2 = searchResultDelegate$makeSearchApiCall$4;
                                                        if (!(r5 instanceof u)) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        tVar2 = ((u) r5).f37167a;
                                                        searchResultDelegate$makeSearchApiCall$2.f36482a = r11;
                                                        searchResultDelegate$makeSearchApiCall$2.b = r13;
                                                        searchResultDelegate$makeSearchApiCall$2.f36483c = z2;
                                                        searchResultDelegate$makeSearchApiCall$2.f36484d = z3;
                                                        searchResultDelegate$makeSearchApiCall$2.f36485e = i3;
                                                        searchResultDelegate$makeSearchApiCall$2.f36488h = 5;
                                                        mVar = this;
                                                        if (H(mVar, r11, null, tVar2, searchResultDelegate$makeSearchApiCall$2, 2) != coroutineSingletons) {
                                                            r7 = r11;
                                                            r8 = r13;
                                                            r9 = mVar;
                                                            r9.f(r8);
                                                            f1Var2 = (f1) q0Var.getValue();
                                                            f0VarB2 = f1Var2.b();
                                                            if (f0VarB2 != null) {
                                                                b0VarC4 = f0VarB2.c();
                                                            } else {
                                                                b0VarC4 = null;
                                                            }
                                                            if (b0VarC4 == r7) {
                                                                q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                            }
                                                        }
                                                        in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                        r5.f36482a = r11;
                                                        r5.b = r13;
                                                        r5.f36488h = 6;
                                                        if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                            r3 = r11;
                                                            r4 = r13;
                                                            r6 = r10;
                                                            r6.f(r4);
                                                            f1Var2 = (f1) q0Var.getValue();
                                                            f0VarB2 = f1Var2.b();
                                                            if (f0VarB2 != null) {
                                                                b0VarC2 = f0VarB2.c();
                                                            } else {
                                                                b0VarC2 = null;
                                                            }
                                                            if (b0VarC2 == r3) {
                                                                q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                            }
                                                        }
                                                    }
                                                }
                                                return coroutineSingletons;
                                            }
                                            unit = Unit.f87273a;
                                            r10.f(gVarB);
                                            f1Var3 = (f1) q0Var.getValue();
                                            f0VarB3 = f1Var3.b();
                                            if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                return unit;
                                            }
                                            q0Var.k(f1.a(f1Var3, null, null, false, null, null, f0.a(f0VarB3, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                            return unit;
                                        }
                                        try {
                                            if (r11.u == null && r11.c() == null) {
                                                i2 = 0;
                                            } else {
                                                i2 = 1;
                                            }
                                            in.swiggy.android.commonapp.search.compose.result.h0 h0Var2 = r10.f36923i;
                                            if (f0VarB6 != null) {
                                                i0Var = f0VarB6.f36601l;
                                            } else {
                                                i0Var = null;
                                            }
                                            if (f0VarB6 != null) {
                                                i0Var2 = f0VarB6.f36602m;
                                            } else {
                                                i0Var2 = null;
                                            }
                                            listV = kotlin.collections.x.v(new in.swiggy.android.compose.search.result.filters.i0[]{i0Var, i0Var2});
                                            if (listV.isEmpty()) {
                                                z = false;
                                            } else {
                                                it = listV.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        kVar = ((in.swiggy.android.compose.search.result.filters.h0) ((in.swiggy.android.compose.search.result.filters.i0) it.next()).f36747i.getValue()).f36726a.f70692e;
                                                        if (kVar == null && (list = kVar.b) != null && (!list.isEmpty())) {
                                                            z = true;
                                                        }
                                                    } else {
                                                        z = false;
                                                    }
                                                }
                                            }
                                            if (r11.C && i2 == 0 && !z6 && !z8) {
                                                z7 = true;
                                            }
                                            gVarB = h0Var2.b(z, z7);
                                            try {
                                                try {
                                                    try {
                                                        if (!o(b0Var)) {
                                                            if (gVarB instanceof in.swiggy.android.compose.search.result.loading.e) {
                                                                eVar = (in.swiggy.android.compose.search.result.loading.e) gVarB;
                                                            } else {
                                                                eVar = null;
                                                            }
                                                            if (eVar != null) {
                                                                eVar.f36914a.w.invoke();
                                                            }
                                                            if (gVarB instanceof in.swiggy.android.compose.search.result.loading.d) {
                                                                dVar = (in.swiggy.android.compose.search.result.loading.d) gVarB;
                                                            } else {
                                                                dVar = null;
                                                            }
                                                            if (dVar != null) {
                                                                dVar.f36913a.w.invoke();
                                                            }
                                                            unit = Unit.f87273a;
                                                            r10.f(gVarB);
                                                            f1Var3 = (f1) q0Var.getValue();
                                                            f0VarB3 = f1Var3.b();
                                                            if ((f0VarB3 != null ? f0VarB3.c() : null) == r11) {
                                                            }
                                                            return unit;
                                                        }
                                                        r10.a0.k(gVarB);
                                                        kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                                        if (!o(b0Var)) {
                                                            r10.N = r11;
                                                            ?? r15 = r10.f36917c;
                                                            searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                            searchResultDelegate$makeSearchApiCall$4.b = gVarB;
                                                            searchResultDelegate$makeSearchApiCall$4.f36483c = z6;
                                                            searchResultDelegate$makeSearchApiCall$4.f36484d = z8;
                                                            searchResultDelegate$makeSearchApiCall$4.f36485e = i2;
                                                            searchResultDelegate$makeSearchApiCall$4.f36488h = 1;
                                                            objA = r15.a(r11, searchResultDelegate$makeSearchApiCall$4);
                                                            if (objA != coroutineSingletons) {
                                                                z2 = z6;
                                                                z3 = z8;
                                                                i3 = i2;
                                                                r13 = gVarB;
                                                                r11 = r11;
                                                                try {
                                                                    try {
                                                                        wVar = (w) objA;
                                                                        kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                                                        f0VarB4 = ((f1) q0Var.getValue()).b();
                                                                        if (f0VarB4 != null) {
                                                                            b0VarC3 = f0VarB4.c();
                                                                        } else {
                                                                            b0VarC3 = null;
                                                                        }
                                                                        if (b0VarC3 == r11) {
                                                                            unit = Unit.f87273a;
                                                                            r10.f(r13);
                                                                            f1Var3 = (f1) q0Var.getValue();
                                                                            f0VarB3 = f1Var3.b();
                                                                            if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                                                return unit;
                                                                            }
                                                                        } else if (wVar instanceof v) {
                                                                            try {
                                                                                r10.p.d(r11, ((v) wVar).f37168a);
                                                                                r10.q.a(r11, ((v) wVar).f37168a);
                                                                                kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                                                                if (r10.o(r11)) {
                                                                                    unit = Unit.f87273a;
                                                                                    r10.f(r13);
                                                                                    f1Var3 = (f1) q0Var.getValue();
                                                                                    f0VarB3 = f1Var3.b();
                                                                                    if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                                                        return unit;
                                                                                    }
                                                                                } else {
                                                                                    f0VarB5 = ((f1) q0Var.getValue()).b();
                                                                                    if (f0VarB5 != null) {
                                                                                        str = f0VarB5.f36597h;
                                                                                    } else {
                                                                                        str = null;
                                                                                    }
                                                                                    if (str == null) {
                                                                                        str = "";
                                                                                    }
                                                                                    hVarL = r10.l(str, r11.c());
                                                                                    if (hVarL != null || (tVar = hVarL.f36871d) == null) {
                                                                                        tVar = r10.U;
                                                                                    }
                                                                                    androidx.compose.foundation.lazy.staggeredgrid.t tVar4 = tVar;
                                                                                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                                                                                    SearchResultDelegate$makeSearchApiCall$mappedResponse$1 searchResultDelegate$makeSearchApiCall$mappedResponse$2 = new SearchResultDelegate$makeSearchApiCall$mappedResponse$1(r10, r11, (v) wVar, tVar4, null);
                                                                                    searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                                                    searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                                                    searchResultDelegate$makeSearchApiCall$4.f36483c = z2;
                                                                                    searchResultDelegate$makeSearchApiCall$4.f36484d = z3;
                                                                                    searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                                                    searchResultDelegate$makeSearchApiCall$4.f36488h = 2;
                                                                                    objA = kotlinx.coroutines.n.D(eVar3, searchResultDelegate$makeSearchApiCall$mappedResponse$2, searchResultDelegate$makeSearchApiCall$4);
                                                                                    if (objA != coroutineSingletons) {
                                                                                        z4 = z3;
                                                                                        z5 = z2;
                                                                                        r11 = r11;
                                                                                        r13 = r13;
                                                                                        c0Var = (c0) objA;
                                                                                        if (c0Var != null) {
                                                                                            try {
                                                                                                searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                                                                searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                                                                searchResultDelegate$makeSearchApiCall$4.f36483c = z5;
                                                                                                searchResultDelegate$makeSearchApiCall$4.f36484d = z4;
                                                                                                searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                                                                searchResultDelegate$makeSearchApiCall$4.f36488h = 3;
                                                                                                SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$6 = searchResultDelegate$makeSearchApiCall$4;
                                                                                                try {
                                                                                                } catch (Exception e2) {
                                                                                                    e = e2;
                                                                                                    qVar = qVar;
                                                                                                    r5 = searchResultDelegate$makeSearchApiCall$6;
                                                                                                    r10 = this;
                                                                                                    in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                                                                    r5.f36482a = r11;
                                                                                                    r5.b = r13;
                                                                                                    r5.f36488h = 6;
                                                                                                    if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                                                                        r3 = r11;
                                                                                                        r4 = r13;
                                                                                                        r6 = r10;
                                                                                                        r6.f(r4);
                                                                                                        f1Var2 = (f1) q0Var.getValue();
                                                                                                        f0VarB2 = f1Var2.b();
                                                                                                        if (f0VarB2 != null) {
                                                                                                            b0VarC2 = f0VarB2.c();
                                                                                                        } else {
                                                                                                            b0VarC2 = null;
                                                                                                        }
                                                                                                        if (b0VarC2 == r3) {
                                                                                                            q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                                                                        }
                                                                                                        return Unit.f87273a;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Exception e3) {
                                                                                                e = e3;
                                                                                                r5 = searchResultDelegate$makeSearchApiCall$4;
                                                                                            }
                                                                                        } else {
                                                                                            searchResultDelegate$makeSearchApiCall$3 = searchResultDelegate$makeSearchApiCall$4;
                                                                                            try {
                                                                                                searchResultDelegate$makeSearchApiCall$3.f36482a = r11;
                                                                                                searchResultDelegate$makeSearchApiCall$3.b = r13;
                                                                                                searchResultDelegate$makeSearchApiCall$3.f36483c = z5;
                                                                                                searchResultDelegate$makeSearchApiCall$3.f36484d = z4;
                                                                                                searchResultDelegate$makeSearchApiCall$3.f36485e = i3;
                                                                                                searchResultDelegate$makeSearchApiCall$3.f36488h = 4;
                                                                                            } catch (Exception e4) {
                                                                                                e = e4;
                                                                                                r5 = searchResultDelegate$makeSearchApiCall$3;
                                                                                                r10 = this;
                                                                                                in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                                                                r5.f36482a = r11;
                                                                                                r5.b = r13;
                                                                                                r5.f36488h = 6;
                                                                                                if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                                                                    r3 = r11;
                                                                                                    r4 = r13;
                                                                                                    r6 = r10;
                                                                                                    r6.f(r4);
                                                                                                    f1Var2 = (f1) q0Var.getValue();
                                                                                                    f0VarB2 = f1Var2.b();
                                                                                                    if (f0VarB2 != null) {
                                                                                                        b0VarC2 = f0VarB2.c();
                                                                                                    } else {
                                                                                                        b0VarC2 = null;
                                                                                                    }
                                                                                                    if (b0VarC2 == r3) {
                                                                                                        q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                                                                    }
                                                                                                    return Unit.f87273a;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } catch (Exception e5) {
                                                                                e = e5;
                                                                                searchResultDelegate$makeSearchApiCall$2 = searchResultDelegate$makeSearchApiCall$4;
                                                                                r10 = this;
                                                                                r5 = searchResultDelegate$makeSearchApiCall$2;
                                                                            }
                                                                        } else {
                                                                            r5 = wVar;
                                                                            searchResultDelegate$makeSearchApiCall$2 = searchResultDelegate$makeSearchApiCall$4;
                                                                            try {
                                                                                try {
                                                                                    if (!(r5 instanceof u)) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    tVar2 = ((u) r5).f37167a;
                                                                                    searchResultDelegate$makeSearchApiCall$2.f36482a = r11;
                                                                                    searchResultDelegate$makeSearchApiCall$2.b = r13;
                                                                                    searchResultDelegate$makeSearchApiCall$2.f36483c = z2;
                                                                                    searchResultDelegate$makeSearchApiCall$2.f36484d = z3;
                                                                                    searchResultDelegate$makeSearchApiCall$2.f36485e = i3;
                                                                                    searchResultDelegate$makeSearchApiCall$2.f36488h = 5;
                                                                                    mVar = this;
                                                                                    if (H(mVar, r11, null, tVar2, searchResultDelegate$makeSearchApiCall$2, 2) != coroutineSingletons) {
                                                                                        r7 = r11;
                                                                                        r8 = r13;
                                                                                        r9 = mVar;
                                                                                        r9.f(r8);
                                                                                        f1Var2 = (f1) q0Var.getValue();
                                                                                        f0VarB2 = f1Var2.b();
                                                                                        if (f0VarB2 != null) {
                                                                                            b0VarC4 = f0VarB2.c();
                                                                                        } else {
                                                                                            b0VarC4 = null;
                                                                                        }
                                                                                        if (b0VarC4 == r7) {
                                                                                            q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                                                        }
                                                                                    }
                                                                                } catch (Exception e6) {
                                                                                    e = e6;
                                                                                    in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                                                    r5.f36482a = r11;
                                                                                    r5.b = r13;
                                                                                    r5.f36488h = 6;
                                                                                    if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                                                        r3 = r11;
                                                                                        r4 = r13;
                                                                                        r6 = r10;
                                                                                        r6.f(r4);
                                                                                        f1Var2 = (f1) q0Var.getValue();
                                                                                        f0VarB2 = f1Var2.b();
                                                                                        if (f0VarB2 != null) {
                                                                                            b0VarC2 = f0VarB2.c();
                                                                                        } else {
                                                                                            b0VarC2 = null;
                                                                                        }
                                                                                        if (b0VarC2 == r3) {
                                                                                            q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                                                        }
                                                                                        return Unit.f87273a;
                                                                                    }
                                                                                }
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                r10 = this;
                                                                                r5 = searchResultDelegate$makeSearchApiCall$2;
                                                                            }
                                                                            in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                                            r5.f36482a = r11;
                                                                            r5.b = r13;
                                                                            r5.f36488h = 6;
                                                                            if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                                                r3 = r11;
                                                                                r4 = r13;
                                                                                r6 = r10;
                                                                                r6.f(r4);
                                                                                f1Var2 = (f1) q0Var.getValue();
                                                                                f0VarB2 = f1Var2.b();
                                                                                if (f0VarB2 != null) {
                                                                                    b0VarC2 = f0VarB2.c();
                                                                                } else {
                                                                                    b0VarC2 = null;
                                                                                }
                                                                                if (b0VarC2 == r3) {
                                                                                    q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Exception e8) {
                                                                        e = e8;
                                                                        r11 = r11;
                                                                        r13 = r13;
                                                                        r5 = searchResultDelegate$makeSearchApiCall$4;
                                                                    }
                                                                } catch (CancellationException e9) {
                                                                    throw e9;
                                                                }
                                                            }
                                                            return coroutineSingletons;
                                                        }
                                                        unit = Unit.f87273a;
                                                        r10.f(gVarB);
                                                        f1Var3 = (f1) q0Var.getValue();
                                                        f0VarB3 = f1Var3.b();
                                                        if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                            return unit;
                                                        }
                                                        q0Var.k(f1.a(f1Var3, null, null, false, null, null, f0.a(f0VarB3, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                        return unit;
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        r13 = gVarB;
                                                        r11 = r11;
                                                        r5 = searchResultDelegate$makeSearchApiCall$4;
                                                        in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                                        r5.f36482a = r11;
                                                        r5.b = r13;
                                                        r5.f36488h = 6;
                                                        if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                            r3 = r11;
                                                            r4 = r13;
                                                            r6 = r10;
                                                            r6.f(r4);
                                                            f1Var2 = (f1) q0Var.getValue();
                                                            f0VarB2 = f1Var2.b();
                                                            if (f0VarB2 != null) {
                                                                b0VarC2 = f0VarB2.c();
                                                            } else {
                                                                b0VarC2 = null;
                                                            }
                                                            if (b0VarC2 == r3) {
                                                                q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                            }
                                                            return Unit.f87273a;
                                                        }
                                                        return coroutineSingletons;
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    r5 = searchResultDelegate$makeSearchApiCall$4;
                                                    r13 = gVarB;
                                                }
                                            } catch (CancellationException e12) {
                                                throw e12;
                                            } catch (Throwable th) {
                                                th = th;
                                                r12 = gVarB;
                                                r1 = r10;
                                                r2 = r11;
                                                r1.f(r12);
                                                f1Var = (f1) q0Var.getValue();
                                                f0VarB = f1Var.b();
                                                if (f0VarB != null) {
                                                    b0VarC = f0VarB.c();
                                                } else {
                                                    b0VarC = null;
                                                }
                                                if (b0VarC == r2) {
                                                    q0Var.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                }
                                                throw th;
                                            }
                                        } catch (CancellationException e13) {
                                            throw e13;
                                        } catch (Exception e14) {
                                            e = e14;
                                            r5 = searchResultDelegate$makeSearchApiCall$4;
                                            r13 = 0;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r12 = 0;
                                            r1 = r10;
                                            r2 = r11;
                                            r1.f(r12);
                                            f1Var = (f1) q0Var.getValue();
                                            f0VarB = f1Var.b();
                                            if (f0VarB != null) {
                                                b0VarC = f0VarB.c();
                                            } else {
                                                b0VarC = null;
                                            }
                                            if (b0VarC == r2) {
                                                q0Var.k(f1.a(f1Var, null, null, false, null, null, f0.a(f0VarB, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                            }
                                            throw th;
                                        }
                                    } catch (CancellationException e15) {
                                        throw e15;
                                    } catch (Exception e16) {
                                        e = e16;
                                        r5 = searchResultDelegate$makeSearchApiCall$4;
                                        r13 = 0;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r12 = 0;
                                        r1 = r10;
                                        r2 = r11;
                                    }
                                    return Unit.f87273a;
                                case 1:
                                    int i5 = searchResultDelegate$makeSearchApiCall$4.f36485e;
                                    boolean z9 = searchResultDelegate$makeSearchApiCall$4.f36484d;
                                    boolean z10 = searchResultDelegate$makeSearchApiCall$4.f36483c;
                                    in.swiggy.android.compose.search.result.loading.g gVar2 = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0 b0Var3 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    i3 = i5;
                                    z3 = z9;
                                    z2 = z10;
                                    r11 = b0Var3;
                                    r13 = gVar2;
                                    wVar = (w) objA;
                                    kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                    f0VarB4 = ((f1) q0Var.getValue()).b();
                                    if (f0VarB4 != null) {
                                        b0VarC3 = f0VarB4.c();
                                    } else {
                                        b0VarC3 = null;
                                    }
                                    if (b0VarC3 == r11) {
                                        if (wVar instanceof v) {
                                            r10.p.d(r11, ((v) wVar).f37168a);
                                            r10.q.a(r11, ((v) wVar).f37168a);
                                            kotlinx.coroutines.n.n(searchResultDelegate$makeSearchApiCall$4.getContext());
                                            if (r10.o(r11)) {
                                                unit = Unit.f87273a;
                                                r10.f(r13);
                                                f1Var3 = (f1) q0Var.getValue();
                                                f0VarB3 = f1Var3.b();
                                                if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                                    return unit;
                                                }
                                            } else {
                                                f0VarB5 = ((f1) q0Var.getValue()).b();
                                                if (f0VarB5 != null) {
                                                    str = f0VarB5.f36597h;
                                                } else {
                                                    str = null;
                                                }
                                                if (str == null) {
                                                    str = "";
                                                }
                                                hVarL = r10.l(str, r11.c());
                                                if (hVarL != null) {
                                                    tVar = r10.U;
                                                } else {
                                                    tVar = r10.U;
                                                }
                                                androidx.compose.foundation.lazy.staggeredgrid.t tVar5 = tVar;
                                                kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                                                SearchResultDelegate$makeSearchApiCall$mappedResponse$1 searchResultDelegate$makeSearchApiCall$mappedResponse$3 = new SearchResultDelegate$makeSearchApiCall$mappedResponse$1(r10, r11, (v) wVar, tVar5, null);
                                                searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                searchResultDelegate$makeSearchApiCall$4.f36483c = z2;
                                                searchResultDelegate$makeSearchApiCall$4.f36484d = z3;
                                                searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                searchResultDelegate$makeSearchApiCall$4.f36488h = 2;
                                                objA = kotlinx.coroutines.n.D(eVar4, searchResultDelegate$makeSearchApiCall$mappedResponse$3, searchResultDelegate$makeSearchApiCall$4);
                                                if (objA != coroutineSingletons) {
                                                    z4 = z3;
                                                    z5 = z2;
                                                    r11 = r11;
                                                    r13 = r13;
                                                    c0Var = (c0) objA;
                                                    if (c0Var != null) {
                                                        searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                                        searchResultDelegate$makeSearchApiCall$4.b = r13;
                                                        searchResultDelegate$makeSearchApiCall$4.f36483c = z5;
                                                        searchResultDelegate$makeSearchApiCall$4.f36484d = z4;
                                                        searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                                        searchResultDelegate$makeSearchApiCall$4.f36488h = 3;
                                                        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$7 = searchResultDelegate$makeSearchApiCall$4;
                                                        break;
                                                    } else {
                                                        searchResultDelegate$makeSearchApiCall$3 = searchResultDelegate$makeSearchApiCall$4;
                                                        searchResultDelegate$makeSearchApiCall$3.f36482a = r11;
                                                        searchResultDelegate$makeSearchApiCall$3.b = r13;
                                                        searchResultDelegate$makeSearchApiCall$3.f36483c = z5;
                                                        searchResultDelegate$makeSearchApiCall$3.f36484d = z4;
                                                        searchResultDelegate$makeSearchApiCall$3.f36485e = i3;
                                                        searchResultDelegate$makeSearchApiCall$3.f36488h = 4;
                                                        break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            }
                                        } else {
                                            r5 = wVar;
                                            searchResultDelegate$makeSearchApiCall$2 = searchResultDelegate$makeSearchApiCall$4;
                                            if (!(r5 instanceof u)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            tVar2 = ((u) r5).f37167a;
                                            searchResultDelegate$makeSearchApiCall$2.f36482a = r11;
                                            searchResultDelegate$makeSearchApiCall$2.b = r13;
                                            searchResultDelegate$makeSearchApiCall$2.f36483c = z2;
                                            searchResultDelegate$makeSearchApiCall$2.f36484d = z3;
                                            searchResultDelegate$makeSearchApiCall$2.f36485e = i3;
                                            searchResultDelegate$makeSearchApiCall$2.f36488h = 5;
                                            mVar = this;
                                            if (H(mVar, r11, null, tVar2, searchResultDelegate$makeSearchApiCall$2, 2) != coroutineSingletons) {
                                                r7 = r11;
                                                r8 = r13;
                                                r9 = mVar;
                                                r9.f(r8);
                                                f1Var2 = (f1) q0Var.getValue();
                                                f0VarB2 = f1Var2.b();
                                                if (f0VarB2 != null) {
                                                    b0VarC4 = f0VarB2.c();
                                                } else {
                                                    b0VarC4 = null;
                                                }
                                                if (b0VarC4 == r7) {
                                                    q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                }
                                                return Unit.f87273a;
                                            }
                                            in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e);
                                            r5.f36482a = r11;
                                            r5.b = r13;
                                            r5.f36488h = 6;
                                            if (H(r10, r11, null, qVar, r5, 2) != coroutineSingletons) {
                                                r3 = r11;
                                                r4 = r13;
                                                r6 = r10;
                                                r6.f(r4);
                                                f1Var2 = (f1) q0Var.getValue();
                                                f0VarB2 = f1Var2.b();
                                                if (f0VarB2 != null) {
                                                    b0VarC2 = f0VarB2.c();
                                                } else {
                                                    b0VarC2 = null;
                                                }
                                                if (b0VarC2 == r3) {
                                                    q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                                }
                                                return Unit.f87273a;
                                            }
                                        }
                                        return coroutineSingletons;
                                    }
                                    unit = Unit.f87273a;
                                    r10.f(r13);
                                    f1Var3 = (f1) q0Var.getValue();
                                    f0VarB3 = f1Var3.b();
                                    if ((f0VarB3 != null ? f0VarB3.c() : null) != r11) {
                                        return unit;
                                    }
                                    q0Var.k(f1.a(f1Var3, null, null, false, null, null, f0.a(f0VarB3, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                    return unit;
                                case 2:
                                    int i6 = searchResultDelegate$makeSearchApiCall$4.f36485e;
                                    z4 = searchResultDelegate$makeSearchApiCall$4.f36484d;
                                    z5 = searchResultDelegate$makeSearchApiCall$4.f36483c;
                                    in.swiggy.android.compose.search.result.loading.g gVar3 = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0 b0Var4 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    i3 = i6;
                                    r11 = b0Var4;
                                    r13 = gVar3;
                                    c0Var = (c0) objA;
                                    if (c0Var != null) {
                                        searchResultDelegate$makeSearchApiCall$4.f36482a = r11;
                                        searchResultDelegate$makeSearchApiCall$4.b = r13;
                                        searchResultDelegate$makeSearchApiCall$4.f36483c = z5;
                                        searchResultDelegate$makeSearchApiCall$4.f36484d = z4;
                                        searchResultDelegate$makeSearchApiCall$4.f36485e = i3;
                                        searchResultDelegate$makeSearchApiCall$4.f36488h = 3;
                                        SearchResultDelegate$makeSearchApiCall$1 searchResultDelegate$makeSearchApiCall$8 = searchResultDelegate$makeSearchApiCall$4;
                                        break;
                                    } else {
                                        searchResultDelegate$makeSearchApiCall$3 = searchResultDelegate$makeSearchApiCall$4;
                                        searchResultDelegate$makeSearchApiCall$3.f36482a = r11;
                                        searchResultDelegate$makeSearchApiCall$3.b = r13;
                                        searchResultDelegate$makeSearchApiCall$3.f36483c = z5;
                                        searchResultDelegate$makeSearchApiCall$3.f36484d = z4;
                                        searchResultDelegate$makeSearchApiCall$3.f36485e = i3;
                                        searchResultDelegate$makeSearchApiCall$3.f36488h = 4;
                                        break;
                                    }
                                    return Unit.f87273a;
                                case 3:
                                    gVar = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0Var2 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    ?? r16 = gVar;
                                    ?? r17 = b0Var2;
                                    r9 = this;
                                    r8 = r16;
                                    r7 = r17;
                                    r9.f(r8);
                                    f1Var2 = (f1) q0Var.getValue();
                                    f0VarB2 = f1Var2.b();
                                    if (f0VarB2 != null) {
                                        b0VarC4 = f0VarB2.c();
                                    } else {
                                        b0VarC4 = null;
                                    }
                                    if (b0VarC4 == r7) {
                                        q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                    }
                                    return Unit.f87273a;
                                case 4:
                                    gVar = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0Var2 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    ?? r18 = gVar;
                                    ?? r19 = b0Var2;
                                    r9 = this;
                                    r8 = r18;
                                    r7 = r19;
                                    r9.f(r8);
                                    f1Var2 = (f1) q0Var.getValue();
                                    f0VarB2 = f1Var2.b();
                                    if (f0VarB2 != null) {
                                        b0VarC4 = f0VarB2.c();
                                    } else {
                                        b0VarC4 = null;
                                    }
                                    if (b0VarC4 == r7) {
                                        q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                    }
                                    return Unit.f87273a;
                                case 5:
                                    in.swiggy.android.compose.search.result.loading.g gVar4 = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0 b0Var5 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    r9 = r10;
                                    r8 = gVar4;
                                    r7 = b0Var5;
                                    r9.f(r8);
                                    f1Var2 = (f1) q0Var.getValue();
                                    f0VarB2 = f1Var2.b();
                                    if (f0VarB2 != null) {
                                        b0VarC4 = f0VarB2.c();
                                    } else {
                                        b0VarC4 = null;
                                    }
                                    if (b0VarC4 == r7) {
                                        q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                    }
                                    return Unit.f87273a;
                                case 6:
                                    in.swiggy.android.compose.search.result.loading.g gVar5 = searchResultDelegate$makeSearchApiCall$4.b;
                                    b0 b0Var6 = searchResultDelegate$makeSearchApiCall$4.f36482a;
                                    kotlin.l.b(objA);
                                    r6 = r10;
                                    r4 = gVar5;
                                    r3 = b0Var6;
                                    r6.f(r4);
                                    f1Var2 = (f1) q0Var.getValue();
                                    f0VarB2 = f1Var2.b();
                                    if (f0VarB2 != null) {
                                        b0VarC2 = f0VarB2.c();
                                    } else {
                                        b0VarC2 = null;
                                    }
                                    if (b0VarC2 == r3) {
                                        q0Var.k(f1.a(f1Var2, null, null, false, null, null, f0.a(f0VarB2, null, null, null, false, null, null, 0, 0, false, null, null, 8159), null, null, null, 0L, null, null, false, 32703));
                                    }
                                    return Unit.f87273a;
                                default:
                                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r12 = r11;
                            r2 = r14;
                            r1 = r10;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r1 = r10;
                        r2 = r11;
                    }
                } catch (CancellationException e17) {
                    throw e17;
                } catch (Throwable th6) {
                    th = th6;
                    r1 = this;
                    r2 = r11;
                }
            } catch (CancellationException e18) {
                throw e18;
            } catch (Exception e19) {
                e = e19;
                r13 = r11;
                r11 = r14;
            }
        } catch (CancellationException e20) {
            throw e20;
        } catch (Exception e21) {
            e = e21;
            r11 = obj2;
            r13 = -2147483648;
        } catch (Throwable th7) {
            th = th7;
            r2 = obj;
            r12 = -2147483648;
            r1 = r10;
        }
    }

    public final void s(androidx.compose.foundation.lazy.staggeredgrid.t tVar, String str) throws Throwable {
        Object next;
        tVar.getClass();
        str.getClass();
        q0 q0Var = this.b;
        f1 f1Var = (f1) q0Var.getValue();
        f0 f0Var = f1Var.f36101g;
        if (f0Var == null) {
            return;
        }
        b0 b0Var = f0Var.f36592c;
        String str2 = f0Var.f36597h;
        if (Intrinsics.e(f1Var.b, c1.f36085a) && f0Var.f36596g == tVar && !tVar.f4233a) {
            if (f0Var.f36595f && StringsKt.T(str2)) {
                return;
            }
            Iterator it = ((ArrayList) tVar.b).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((h0) next).f36880a, str));
            h0 h0Var = (h0) next;
            if (h0Var == null) {
                return;
            }
            j0 j0Var = h0Var.f36885g;
            if (j0Var != null) {
                this.u.invoke(new in.swiggy.android.compose.search.contract.g(j0Var));
            }
            if (str.equals(str2) || q0Var.getValue() != f1Var) {
                return;
            }
            this.E = str2;
            g();
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = this.f36927m;
            aVar.getClass();
            if (!aVar.f31610c) {
                in.swiggy.android.searchresults.n nVar = aVar.f31609a;
                nVar.getClass();
                nVar.f64082m = str;
            }
            in.swiggy.android.compose.mrocart.a aVar2 = new in.swiggy.android.compose.mrocart.a();
            q0 q0Var2 = this.h0;
            q0Var2.getClass();
            q0Var2.l(null, aVar2);
            this.f36925k.reset();
            this.H = true;
            h hVarL = l(str, b0Var.D);
            if (hVarL != null) {
                if (R(f1Var, hVarL, str)) {
                    N(f0Var, hVarL, str, h0Var);
                    return;
                }
                return;
            }
            h hVar = this.T;
            b0 b0VarA = this.f36919e.a(f0Var.b, b0Var);
            if (b0VarA != null) {
                Map map = b0Var.D;
                Map mapC = (Map) this.L.get(str);
                if (mapC == null) {
                    mapC = p0.c();
                }
                b0 b0VarA2 = b0.a(b0VarA, str, null, false, null, null, null, null, null, null, null, null, p0.o(mapC), false, null, null, null, map, false, 1594359805);
                f0 f0Var2 = ((f1) q0Var.getValue()).f36101g;
                if ((f0Var2 != null ? f0Var2.f36592c : null) != b0Var) {
                    return;
                }
                q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0VarA2, EmptyList.f87280a, null, true, null, str, 0, 0, false, null, null, 67), null, null, null, 0L, null, null, false, 32703));
                this.J = true;
                d(this, false, false, false, false, 30);
                N(f0Var, hVar, str2, h0Var);
                X(b0VarA2);
            }
        }
    }

    public final void t(b0 b0Var) {
        b0Var.getClass();
        h hVar = this.T;
        if (hVar != null && hVar.f36869a == b0Var && q(hVar)) {
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = this.f36927m;
            if (aVar.f31610c) {
                return;
            }
            in.swiggy.android.searchresults.n nVar = aVar.f31609a;
            in.swiggy.android.analytics.interfaces.a aVar2 = nVar.f64072c;
            aVar2.d(aVar2.v(nVar.n, Intrinsics.e(nVar.f64082m, VoucherItemKt.DINEOUT) ? "DO-srp" : "explore", "click-back-to-top-crouton", "", androidx.compose.ui.unit.a.q("tab", nVar.f64082m)));
        }
    }

    public final void u(b0 b0Var, int i2) {
        b0Var.getClass();
        h hVar = this.T;
        if (hVar != null && hVar.f36869a == b0Var && q(hVar)) {
            hVar.f36878k = i2;
            in.swiggy.android.commonapp.search.compose.result.overlays.a aVar = this.f36927m;
            if (aVar.f31610c) {
                return;
            }
            aVar.f31609a.c(i2);
        }
    }

    public final void v(l1 l1Var) throws Throwable {
        h hVar;
        List list;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar;
        Object next;
        l1Var.getClass();
        h hVar2 = this.T;
        if (hVar2 != null) {
            Collection collectionValues = this.D.values();
            String str = null;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        hVar = null;
                        break;
                    } else if (((h) it.next()) == hVar2) {
                        hVar = hVar2;
                        break;
                    }
                }
            } else {
                hVar = null;
                break;
            }
            if (hVar == null) {
                return;
            }
            Iterator it2 = hVar.f36870c.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it2.next()).f69891d, l1Var.f69925a)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0 || l1Var.b.isEmpty()) {
                return;
            }
            String str2 = hVar.f36869a.b;
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null && (tVar = hVar.f36871d) != null) {
                Iterator it3 = ((ArrayList) tVar.b).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.e(((h0) next).f36880a, str2));
                h0 h0Var = (h0) next;
                if (h0Var != null) {
                    str = h0Var.b;
                }
            }
            try {
                list = this.f36920f.b(l1Var.b, hVar.f36869a, str, this.W, new androidx.navigation.p0(28, this, hVar), this.f36916a, new g(this, hVar, 0)).f37205a;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.i("SearchResultDelegate", "", e3);
                list = EmptyList.f87280a;
            }
            if (list.isEmpty()) {
                return;
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) hVar.f36870c.get(i2);
            ArrayList arrayListG0 = CollectionsKt.G0(hVar.f36870c);
            arrayListG0.remove(i2);
            arrayListG0.addAll(i2, list);
            hVar.f36870c = arrayListG0;
            F(hVar);
            L(kotlin.collections.z.c(h0Var2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x0374  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w(in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.g0 g0Var) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        in.swiggy.android.compose.search.result.filters.h0 h0VarA;
        Object next;
        String str;
        String str2;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVarA;
        String str3;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVarA;
        in.swiggy.android.compose.search.result.filters.b bVar;
        in.swiggy.android.analytics.gtm.c cVarS;
        Object objCopyWithModifiedValue;
        String string;
        in.swiggy.android.commonapp.search.compose.result.filters.c cVar;
        io.ktor.client.plugins.api.c cVar2;
        i0Var.getClass();
        kotlinx.coroutines.flow.e0 e0Var = i0Var.f36747i;
        g0Var.getClass();
        if (D(i0Var)) {
            boolean z5 = g0Var instanceof in.swiggy.android.compose.search.result.filters.c0;
            if (z5) {
                y(i0Var, (in.swiggy.android.compose.search.result.filters.c0) g0Var);
                return;
            }
            boolean z6 = g0Var instanceof in.swiggy.android.compose.search.result.filters.d0;
            if (z6) {
                if (Intrinsics.e(((in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue()).f36733i, ((in.swiggy.android.compose.search.result.filters.d0) g0Var).f36700a)) {
                    i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a((in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue(), null, null, null, null, null, null, null, false, 767));
                    return;
                }
                return;
            }
            androidx.camera.core.imagecapture.k kVar2 = i0Var.b;
            in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) e0Var.f87960a.getValue();
            boolean z7 = g0Var instanceof in.swiggy.android.compose.search.result.filters.b0;
            if (z7) {
                h0VarA = h0Var.b(((in.swiggy.android.compose.search.result.filters.b0) g0Var).f36680a);
                if (h0VarA == null) {
                    return;
                }
                z = z5;
                z2 = z6;
                z3 = z7;
                z4 = true;
                obj = null;
            } else if (g0Var instanceof in.swiggy.android.compose.search.result.filters.f0) {
                in.swiggy.android.compose.search.result.filters.f0 f0Var = (in.swiggy.android.compose.search.result.filters.f0) g0Var;
                String str4 = f0Var.b;
                String str5 = f0Var.f36710a;
                h0Var.getClass();
                in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = h0Var.f36726a;
                in.swiggy.android.widget.discovery.facets.compose.kit.k kVar3 = lVar.f70692e;
                str4.getClass();
                List list = kVar3 != null ? kVar3.b : null;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                List<in.swiggy.android.widget.discovery.facets.compose.kit.b> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = z5;
                    z2 = z6;
                    z3 = z7;
                    z4 = true;
                    obj = null;
                    h0VarA = null;
                } else {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            boolean z8 = true;
                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next();
                            z = z5;
                            if (bVar2.f70649j != DiscoveryFacetChipType.SortOption || !Intrinsics.e(bVar2.f70644e, str4)) {
                                if (bVar2.f70649j == DiscoveryFacetChipType.SortMenu) {
                                    List list3 = bVar2.n;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it2 = list3.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                continue;
                                            } else if (!Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.c) it2.next()).f70653a, str4)) {
                                                z8 = z8;
                                                z6 = z6;
                                            }
                                        }
                                    }
                                }
                                z7 = z7;
                                z6 = z6;
                                z5 = z;
                            }
                            Iterator it3 = list2.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it3.next();
                            } while (!Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) next).f70641a, str5));
                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next;
                            if (bVar3 == null) {
                                str = null;
                            } else {
                                if (bVar3.f70649j != DiscoveryFacetChipType.SortOption) {
                                    bVar3 = null;
                                }
                                if (bVar3 != null) {
                                    str = bVar3.y;
                                } else {
                                    str = null;
                                }
                            }
                            if (kVar3 != null) {
                                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 : list2) {
                                    if (Intrinsics.e(bVar4.f70641a, str5)) {
                                        str3 = str;
                                        if (bVar4.f70649j == DiscoveryFacetChipType.SortOption && Intrinsics.e(bVar4.f70644e, str4)) {
                                            bVarA = in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, null, null, !bVar4.f70645f, null, null, null, null, 67108831);
                                        }
                                        arrayList.add(bVarA);
                                        str = str3;
                                    } else {
                                        str3 = str;
                                    }
                                    bVarA = bVar4;
                                    arrayList.add(bVarA);
                                    str = str3;
                                }
                                str2 = str;
                                kVar = null;
                                kVarA = in.swiggy.android.widget.discovery.facets.compose.kit.k.a(kVar3, arrayList, null, 125);
                            } else {
                                str2 = str;
                                kVar = null;
                                kVarA = null;
                            }
                            obj = kVar;
                            boolean z9 = z8;
                            z2 = z6;
                            z4 = z9;
                            z3 = z7;
                            h0VarA = in.swiggy.android.compose.search.result.filters.h0.a(h0Var, in.swiggy.android.widget.discovery.facets.compose.kit.l.n(lVar, kVar, kVarA, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), null, null, str4, null, str2, null, false, 886);
                        } else {
                            z = z5;
                            z2 = z6;
                            z3 = z7;
                            z4 = true;
                            obj = null;
                            h0VarA = null;
                        }
                    }
                }
                if (h0VarA == null) {
                    return;
                }
            } else {
                z = z5;
                z2 = z6;
                z3 = z7;
                z4 = true;
                obj = null;
                if (!(g0Var instanceof in.swiggy.android.compose.search.result.filters.e0)) {
                    if (z || z2) {
                        return;
                    }
                    androidx.work.impl.model.p.j();
                    return;
                }
                h0VarA = null;
            }
            in.swiggy.android.compose.search.result.filters.b bVar5 = i0Var.f36750l;
            if (z3) {
                bVar = bVar5;
                if (!Intrinsics.e(((in.swiggy.android.compose.search.result.filters.b0) g0Var).f36680a, kVar2 != null ? "more_filter" : obj)) {
                    bVar = obj;
                }
            } else {
                bVar = obj;
            }
            if (bVar == 0) {
                in.swiggy.android.web.utility.c cVar3 = i0Var.f36740a;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) cVar3.f68647c;
                List list4 = (List) cVar3.f68649e;
                AnalyticsData analyticsData = (AnalyticsData) cVar3.f68648d;
                h0Var.getClass();
                if (!z && !z2) {
                    if (z3) {
                        Map map = h0Var.b;
                        String str6 = ((in.swiggy.android.compose.search.result.filters.b0) g0Var).f36680a;
                        in.swiggy.android.compose.search.result.filters.a0 a0Var = (in.swiggy.android.compose.search.result.filters.a0) map.get(str6);
                        if (a0Var != null && (cVar = (in.swiggy.android.commonapp.search.compose.result.filters.c) ((LinkedHashMap) cVar3.f68653i).get(str6)) != null) {
                            cVar.a(a0Var.f36670f);
                        }
                    } else if (!(g0Var instanceof in.swiggy.android.compose.search.result.filters.e0)) {
                        if (!(g0Var instanceof in.swiggy.android.compose.search.result.filters.f0)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        Iterator it4 = list4.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                i2 = -1;
                                break;
                            } else if (Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.n) it4.next()).e(), ((in.swiggy.android.compose.search.result.filters.f0) g0Var).b)) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) list4.get(i2);
                            LinkedHashMap linkedHashMap = (LinkedHashMap) cVar3.f68651g;
                            in.swiggy.android.compose.search.result.filters.f0 f0Var2 = (in.swiggy.android.compose.search.result.filters.f0) g0Var;
                            String str7 = f0Var2.f36710a;
                            if (Intrinsics.e(linkedHashMap.get(str7), f0Var2.b)) {
                                AnalyticsData analyticsDataB = nVar.b();
                                if (analyticsDataB != null) {
                                    cVar3.f(analyticsDataB, z4);
                                }
                            } else if (Intrinsics.e(str7, "sort")) {
                                AnalyticsData analyticsDataB2 = nVar.b();
                                AnalyticsData analyticsData2 = analyticsDataB2;
                                if (analyticsDataB2 != null) {
                                    cVarS = ((in.swiggy.android.analytics.interfaces.a) cVar3.f68647c).s(analyticsData2.getScreenName(), analyticsData2.getClickObjectName(), analyticsData2.getValue(), i2 + 1, analyticsData2.getContext(), (Map) cVar3.f68650f);
                                    if (cVar3.f68646a) {
                                        aVar.b(cVarS);
                                    }
                                    aVar.d(cVarS);
                                } else {
                                    if (analyticsData != null) {
                                        String str8 = (String) cVar3.f68654j;
                                        String strI = nVar.i();
                                        str8.getClass();
                                        strI.getClass();
                                        try {
                                            JsonObject jsonObject = new JsonObject();
                                            jsonObject.addProperty("facetName", str8);
                                            jsonObject.addProperty("facetValue", strI);
                                            string = jsonObject.toString();
                                            string.getClass();
                                        } catch (JSONException e2) {
                                            in.swiggy.android.commons.utils.w.g(e2.getMessage());
                                            string = "-";
                                        }
                                        objCopyWithModifiedValue = analyticsData.copyWithModifiedValue(string);
                                    } else {
                                        objCopyWithModifiedValue = obj;
                                    }
                                    if (objCopyWithModifiedValue != null) {
                                        analyticsData2 = objCopyWithModifiedValue;
                                        cVarS = ((in.swiggy.android.analytics.interfaces.a) cVar3.f68647c).s(analyticsData2.getScreenName(), analyticsData2.getClickObjectName(), analyticsData2.getValue(), i2 + 1, analyticsData2.getContext(), (Map) cVar3.f68650f);
                                        if (cVar3.f68646a) {
                                            aVar.b(cVarS);
                                        }
                                        aVar.d(cVarS);
                                    }
                                }
                            }
                        }
                    } else if (Intrinsics.e(((in.swiggy.android.compose.search.result.filters.e0) g0Var).f36702a, "sort") && analyticsData != null) {
                        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) cVar3.f68647c;
                        String screenName = analyticsData.getScreenName();
                        String clickObjectName = analyticsData.getClickObjectName();
                        String value = analyticsData.getValue();
                        Integer position = analyticsData.getPosition();
                        aVar2.d(aVar2.s(screenName, clickObjectName, value, position != null ? position.intValue() : 9999, analyticsData.getContext(), (Map) cVar3.f68650f));
                    }
                }
            } else if (kVar2 != null && (cVar2 = (io.ktor.client.plugins.api.c) kVar2.b) != null) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) cVar2.f85984d;
                String str9 = bVar.f36676a;
                Object dVar = linkedHashMap2.get(str9);
                if (dVar == null) {
                    dVar = new in.swiggy.android.commonapp.search.compose.result.filters.d(cVar2, bVar);
                    linkedHashMap2.put(str9, dVar);
                }
                ((in.swiggy.android.listingkit.interfaces.a) dVar).onClick();
            }
            if (h0VarA == null || !D(i0Var)) {
                return;
            }
            if (z3) {
                List listJ = j();
                if (!listJ.isEmpty()) {
                    Iterator it5 = listJ.iterator();
                    while (it5.hasNext()) {
                        if (((in.swiggy.android.compose.search.result.filters.i0) it5.next()) == i0Var) {
                            in.swiggy.android.commonapp.search.compose.result.filters.l lVar2 = this.f36925k;
                            if (!lVar2.a()) {
                                break;
                            }
                            lVar2.f31538c.f64476m.a();
                            break;
                        }
                    }
                }
            }
            i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a(h0VarA, null, null, null, g0Var instanceof in.swiggy.android.compose.search.result.filters.f0 ? h0Var.f36728d : h0VarA.f36728d, p0.c(), null, null, false, 951));
            if (D(i0Var)) {
                a(i0Var, h0VarA, z3);
            }
        }
    }

    public final void x(in.swiggy.android.compose.search.result.filters.i0 i0Var, String str) {
        io.ktor.client.plugins.api.c cVar;
        i0Var.getClass();
        str.getClass();
        if (D(i0Var)) {
            in.swiggy.android.compose.search.result.filters.b bVar = i0Var.f36750l;
            androidx.camera.core.imagecapture.k kVar = i0Var.b;
            if (!str.equals(kVar != null ? "more_filter" : null)) {
                bVar = null;
            }
            if (bVar == null) {
                in.swiggy.android.web.utility.c cVar2 = i0Var.f36740a;
                in.swiggy.android.commonapp.search.compose.result.filters.c cVar3 = (in.swiggy.android.commonapp.search.compose.result.filters.c) ((LinkedHashMap) cVar2.f68653i).get(str);
                if (cVar3 != null) {
                    cVar3.n();
                }
                AnalyticsData analyticsData = (AnalyticsData) ((LinkedHashMap) cVar2.f68652h).get(str);
                if (analyticsData != null) {
                    cVar2.f(analyticsData, false);
                    return;
                }
                return;
            }
            if (kVar == null || (cVar = (io.ktor.client.plugins.api.c) kVar.b) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) cVar.f85984d;
            String str2 = bVar.f36676a;
            Object dVar = linkedHashMap.get(str2);
            if (dVar == null) {
                dVar = new in.swiggy.android.commonapp.search.compose.result.filters.d(cVar, bVar);
                linkedHashMap.put(str2, dVar);
            }
            ((in.swiggy.android.listingkit.interfaces.a) dVar).n();
        }
    }

    public final void y(in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.c0 c0Var) {
        String str;
        Map map = i0Var.f36741c;
        String str2 = c0Var.f36693a;
        in.swiggy.android.compose.search.result.filters.a0 a0Var = c0Var.b;
        in.swiggy.android.compose.search.result.filters.u uVar = (in.swiggy.android.compose.search.result.filters.u) map.get(str2);
        if (uVar == null || (str = uVar.f36837a.f70642c) == null) {
            return;
        }
        in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) i0Var.f36747i.f87960a.getValue();
        LinkedHashMap linkedHashMapS = p0.s(h0Var.f36727c);
        in.swiggy.android.compose.search.result.filters.h0 h0VarA = in.swiggy.android.compose.search.result.filters.h0.a(h0Var, null, null, p0.o(linkedHashMapS), null, null, null, null, false, 1019);
        i0Var.d(h0VarA);
        if (D(i0Var)) {
            f0 f0Var = ((f1) this.b.getValue()).f36101g;
            boolean z = (f0Var != null ? f0Var.f36601l : null) == i0Var;
            if (a0Var == null || !z || this.R) {
                a(i0Var, in.swiggy.android.compose.search.result.filters.h0.a(h0VarA, null, null, null, null, null, null, null, false, 1007), false);
                return;
            }
            if (c0Var.f36694c) {
                if (this.P) {
                    this.R = true;
                    i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a(h0VarA, null, null, null, null, null, null, c0Var.f36693a, false, 767));
                } else {
                    this.Q = str;
                    a(i0Var, in.swiggy.android.compose.search.result.filters.h0.a(h0VarA, null, null, null, null, null, null, null, false, 975), false);
                }
            }
        }
    }

    public final void z(in.swiggy.android.compose.search.contract.n nVar) {
        nVar.getClass();
        f1 f1Var = (f1) this.b.getValue();
        f0 f0Var = f1Var.f36101g;
        if (f0Var == null || !Intrinsics.e(f1Var.b, c1.f36085a) || Intrinsics.e(f0Var.f36592c.f36560c, nVar)) {
            return;
        }
        J(this, f0Var, null, 4);
    }
}

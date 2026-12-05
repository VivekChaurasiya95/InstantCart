package in.swiggy.android.compose.search.result.filters;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f36681a;
    public final in.swiggy.android.commonapp.search.compose.result.filters.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f36682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f36683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f36684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.accounts.components.ui.header.m f36685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.f f36686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.r f36687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f36688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.f f36689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f36690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36692m;
    public u1 n;
    public u1 o;
    public u1 p;
    public final kotlinx.coroutines.flow.q0 q;
    public final kotlinx.coroutines.flow.e0 r;

    public c(kotlinx.coroutines.d0 d0Var, in.swiggy.android.commonapp.search.compose.result.filters.h hVar, List list, Function2 function2, io.ktor.client.plugins.api.c cVar, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.compose.search.result.f fVar, in.swiggy.android.commonapp.search.compose.result.r rVar, Function1 function1, in.swiggy.android.compose.search.result.f fVar2) {
        d0Var.getClass();
        list.getClass();
        this.f36681a = d0Var;
        this.b = hVar;
        this.f36682c = list;
        this.f36683d = function2;
        this.f36684e = cVar;
        this.f36685f = mVar;
        this.f36686g = fVar;
        this.f36687h = rVar;
        this.f36688i = function1;
        this.f36689j = fVar2;
        this.f36690k = list;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new d());
        this.q = q0VarA;
        this.r = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public final boolean a() {
        return !this.f36692m && ((Boolean) this.f36687h.invoke()).booleanValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        if (this.f36692m) {
            return;
        }
        this.f36692m = true;
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.o;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        u1 u1Var3 = this.p;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        AutoCloseable autoCloseable = this.b;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    kotlinx.io.a.w();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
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
                }
            }
        }
        this.f36690k = EmptyList.f87280a;
        d dVar = new d();
        kotlinx.coroutines.flow.q0 q0Var = this.q;
        q0Var.getClass();
        q0Var.l(null, dVar);
    }

    public final void d() {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f36691l = false;
        d dVarA = d.a((d) this.r.f87960a.getValue(), false, null, EmptyList.f87280a, false, false, null, 34);
        kotlinx.coroutines.flow.q0 q0Var = this.q;
        q0Var.getClass();
        q0Var.l(null, dVarA);
    }

    public final void e() {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.o;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        u1 u1Var3 = this.p;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.p = null;
        d();
    }

    public final void k(b bVar) {
        bVar.getClass();
        if (a()) {
            kotlinx.coroutines.flow.e0 e0Var = this.r;
            if (((d) e0Var.f87960a.getValue()).f36695a && ((d) e0Var.f87960a.getValue()).f36699f == null) {
                Iterator it = ((d) e0Var.f87960a.getValue()).f36696c.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((b) it.next()).f36676a.equals(bVar.f36676a)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    return;
                }
                d dVarA = d.a((d) e0Var.f87960a.getValue(), false, null, null, false, false, bVar, 31);
                kotlinx.coroutines.flow.q0 q0Var = this.q;
                q0Var.getClass();
                q0Var.l(null, dVarA);
                io.ktor.client.plugins.api.c cVar = this.f36684e;
                if (cVar != null) {
                    String str = bVar.f36677c.f36667c;
                    str.getClass();
                    ((in.swiggy.android.smart_filters.g) cVar.b).i(i2, str);
                }
            }
        }
    }

    public final void q(String str) {
        str.getClass();
        if (a()) {
            u1 u1Var = this.n;
            if (u1Var != null) {
                u1Var.e(null);
            }
            kotlinx.coroutines.flow.e0 e0Var = this.r;
            d dVarA = d.a((d) e0Var.f87960a.getValue(), false, str, null, false, false, null, 61);
            kotlinx.coroutines.flow.q0 q0Var = this.q;
            q0Var.getClass();
            q0Var.l(null, dVarA);
            io.ktor.client.plugins.api.c cVar = this.f36684e;
            if (cVar != null) {
                ((in.swiggy.android.smart_filters.g) cVar.b).f64447c = str;
            }
            this.f36686g.invoke(str);
            in.swiggy.android.commonapp.search.compose.result.filters.h hVar = this.b;
            if (hVar == null) {
                return;
            }
            if (str.length() <= 1 && this.f36691l) {
                r(this.f36690k);
                return;
            }
            if (str.length() != 0) {
                this.n = kotlinx.coroutines.n.w(this.f36681a, null, null, new SearchFilterSuggestions$onTextChanged$1(hVar, str, this, null), 3);
            } else {
                d dVarA2 = d.a((d) e0Var.f87960a.getValue(), false, null, null, false, false, null, 47);
                q0Var.getClass();
                q0Var.l(null, dVarA2);
            }
        }
    }

    public final void r(List list) {
        List listW0 = CollectionsKt.w0(list, 3);
        kotlinx.coroutines.flow.e0 e0Var = this.r;
        d dVarA = d.a((d) e0Var.f87960a.getValue(), false, null, listW0, !listW0.isEmpty() || ((d) e0Var.f87960a.getValue()).f36697d, listW0.isEmpty() && ((d) e0Var.f87960a.getValue()).b.length() > 0, null, 35);
        kotlinx.coroutines.flow.q0 q0Var = this.q;
        q0Var.getClass();
        q0Var.l(null, dVarA);
        boolean zIsEmpty = listW0.isEmpty();
        io.ktor.client.plugins.api.c cVar = this.f36684e;
        if (zIsEmpty) {
            if (((d) e0Var.f87960a.getValue()).b.length() <= 0 || cVar == null) {
                return;
            }
            ((in.swiggy.android.smart_filters.g) cVar.b).h();
            return;
        }
        if (cVar != null) {
            String str = ((d) e0Var.f87960a.getValue()).b;
            List list2 = listW0;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((b) it.next()).f36677c.f36667c);
            }
            str.getClass();
            ((in.swiggy.android.smart_filters.g) cVar.b).j(str, arrayList);
        }
    }
}

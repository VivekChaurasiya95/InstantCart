package in.swiggy.android.compose.search.presearch;

import in.swiggy.android.widget.compose.kit.h0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.i0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.presearch.SearchPreSearchDelegate$startLocalRemoval$1", f = "SearchPreSearchDelegate.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/g1;", "job", "", "<anonymous>", "(Lkotlinx/coroutines/g1;)V"}, k = 3, mv = {2, 2, 0})
final class SearchPreSearchDelegate$startLocalRemoval$1 extends SuspendLambda implements Function2<g1, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36442a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f36443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f36444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreSearchDelegate$startLocalRemoval$1(g gVar, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36443c = gVar;
        this.f36444d = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchPreSearchDelegate$startLocalRemoval$1 searchPreSearchDelegate$startLocalRemoval$1 = new SearchPreSearchDelegate$startLocalRemoval$1(this.f36443c, this.f36444d, dVar);
        searchPreSearchDelegate$startLocalRemoval$1.b = obj;
        return searchPreSearchDelegate$startLocalRemoval$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchPreSearchDelegate$startLocalRemoval$1) create((g1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        g gVar = this.f36443c;
        Function1 function1 = gVar.f36463e;
        g1 g1Var = (g1) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36442a;
        long j2 = this.f36444d;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.commonapp.search.compose.presearch.e eVar = gVar.b;
                this.b = g1Var;
                this.f36442a = 1;
                obj = eVar.a(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                EmptyList emptyList = EmptyList.f87280a;
                if (g.b(gVar, g1Var, j2)) {
                    gVar.f36469k = null;
                    h0 h0Var = gVar.t;
                    gVar.t = null;
                    if (h0Var != null) {
                        g.m(h0Var);
                    }
                    gVar.k();
                    function1.invoke(in.swiggy.android.compose.search.core.b.f36080a);
                    gVar.f36471m = true;
                    gVar.d();
                    g.a(gVar);
                } else {
                    emptyList.getClass();
                    i0.f87341a.getClass();
                }
                return Unit.f87273a;
            }
            h0 h0VarA = gVar.f36461c.a(new a(list));
            List listK = a0.k(h0VarA);
            if (g.b(gVar, g1Var, j2)) {
                gVar.f36469k = null;
                h0 h0Var2 = gVar.t;
                gVar.t = h0VarA;
                if (h0Var2 != null && h0Var2 != h0VarA) {
                    g.m(h0Var2);
                }
                gVar.k();
                function1.invoke(h0VarA == null ? in.swiggy.android.compose.search.core.e.f36089a : in.swiggy.android.compose.search.core.a.f36074a);
                gVar.f36471m = true;
                gVar.d();
                g.a(gVar);
            } else {
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    g.m((h0) it.next());
                }
            }
            return Unit.f87273a;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            EmptyList emptyList2 = EmptyList.f87280a;
            if (g.b(gVar, g1Var, j2)) {
                gVar.f36469k = null;
                h0 h0Var3 = gVar.t;
                gVar.t = null;
                if (h0Var3 != null) {
                    g.m(h0Var3);
                }
                gVar.k();
                function1.invoke(in.swiggy.android.compose.search.core.c.f36083a);
                gVar.f36471m = true;
                gVar.d();
                g.a(gVar);
            } else {
                emptyList2.getClass();
                i0.f87341a.getClass();
            }
        }
    }
}

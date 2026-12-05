package in.swiggy.android.searchresults;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$initSearch$4$2$1", f = "SearchResultVMProvider.kt", l = {1344}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$initSearch$4$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63908a;
    public final /* synthetic */ in.swiggy.android.searchkit.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f63909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$initSearch$4$2$1(in.swiggy.android.searchkit.h hVar, o0 o0Var, String str, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f63909c = o0Var;
        this.f63910d = str;
        this.f63911e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultVMProvider$initSearch$4$2$1(this.b, this.f63909c, this.f63910d, this.f63911e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$initSearch$4$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63908a;
        in.swiggy.android.searchkit.h hVar = this.b;
        o0 o0Var = this.f63909c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List list = hVar.f63584a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        o0Var.w.invoke(new h0(true));
                        break;
                    }
                } while (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.mxn.coloredChips.g));
            } else {
                o0Var.w.invoke(new h0(true));
                break;
            }
            this.f63908a = 1;
            if (kotlinx.coroutines.n.l(300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        o0Var.w.invoke(new y(0));
        o oVar = o0Var.s;
        hVar.getClass();
        oVar.c(this.f63910d, hVar);
        in.swiggy.android.searchresults.guidedsearch.d dVar = o0Var.K3;
        long j2 = this.f63911e;
        if (dVar.d(j2)) {
            if (dVar.d(j2)) {
                dVar.f64029a = null;
                dVar.b = null;
            }
            o0Var.w.invoke(b0.b);
        }
        o0Var.x4(null, hVar.f63588f, true);
        return Unit.f87273a;
    }
}

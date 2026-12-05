package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.searchresults.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$5", f = "SearchFragmentViewModel.kt", l = {1018}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFragmentViewModel$listenForNativeImCartChanges$5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50147a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$5$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$5$1", f = "SearchFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/models/discount/e;", "offerData", "", "<anonymous>", "(Lin/swiggy/android/imCart/models/discount/e;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.models.discount.e, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f50148a;
        public final /* synthetic */ v b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(v vVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f50148a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.models.discount.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) this.f50148a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            v vVar = this.b;
            if (vVar.Q != null) {
                e0 e0VarC5 = vVar.c5();
                Map map = eVar != null ? eVar.f52405a : null;
                r1 r1Var = e0VarC5.q2;
                o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
                if (o0VarY != null) {
                    dagger.a aVar = o0VarY.m2;
                    if (aVar == null) {
                        Intrinsics.l("stealDealUpdateHandler");
                        throw null;
                    }
                    in.swiggy.android.imCart.listeners.p pVar = (in.swiggy.android.imCart.listeners.p) aVar.get();
                    ArrayList arrayList = o0VarY.f63529j;
                    pVar.getClass();
                    in.swiggy.android.imCart.listeners.p.b(arrayList, map);
                }
                in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
                if (g0VarU != null) {
                    dagger.a aVar2 = g0VarU.c1;
                    if (aVar2 == null) {
                        Intrinsics.l("stealDealUpdateHandler");
                        throw null;
                    }
                    in.swiggy.android.imCart.listeners.p pVar2 = (in.swiggy.android.imCart.listeners.p) aVar2.get();
                    ArrayList arrayList2 = g0VarU.f63529j;
                    pVar2.getClass();
                    in.swiggy.android.imCart.listeners.p.b(arrayList2, map);
                }
                in.swiggy.android.searchlanding.y yVarX = in.swiggy.android.widget.list.label.di.a.x(r1Var);
                if (yVarX != null) {
                    dagger.a aVar3 = yVarX.M;
                    if (aVar3 == null) {
                        Intrinsics.l("stealDealUpdateHandler");
                        throw null;
                    }
                    in.swiggy.android.imCart.listeners.p pVar3 = (in.swiggy.android.imCart.listeners.p) aVar3.get();
                    List listE0 = CollectionsKt.E0(yVarX.f63529j);
                    pVar3.getClass();
                    in.swiggy.android.imCart.listeners.p.b(listE0, map);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewModel$listenForNativeImCartChanges$5(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFragmentViewModel$listenForNativeImCartChanges$5(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragmentViewModel$listenForNativeImCartChanges$5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50147a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v vVar = this.b;
            q0 q0VarE = ((in.swiggy.android.imCart.y) vVar.E.get()).e();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(vVar, null);
            this.f50147a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarE, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.discovery.usecases.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$4", f = "DiscoveryViewModel.kt", l = {2476}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$listenForCartUpdates$4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42092a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$4$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$4$1", f = "DiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/models/discount/e;", "stealDealOffer", "", "<anonymous>", "(Lin/swiggy/android/imCart/models/discount/e;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.models.discount.e, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42093a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f42093a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.models.discount.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) this.f42093a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.b;
            if (kVar.f3.isInitialized()) {
                o0 o0VarT4 = kVar.t4();
                Map map = eVar != null ? eVar.f52405a : null;
                dagger.a aVar = o0VarT4.Z1;
                if (aVar == null) {
                    Intrinsics.l("stealDealUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.p pVar = (in.swiggy.android.imCart.listeners.p) aVar.get();
                ObservableArrayList observableArrayList = o0VarT4.f42916l;
                pVar.getClass();
                in.swiggy.android.imCart.listeners.p.b(observableArrayList, map);
                in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) o0VarT4.s2.b;
                if (sVar != null) {
                    ObservableArrayList observableArrayList2 = sVar.y1;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : observableArrayList2) {
                        if (obj2 instanceof in.swiggy.android.imCart.listeners.o) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.android.imCart.listeners.o) it.next()).h0(map);
                    }
                }
                o0VarT4.w4().R = map;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$listenForCartUpdates$4(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryViewModel$listenForCartUpdates$4(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$listenForCartUpdates$4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42092a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            q0 q0VarE = ((in.swiggy.android.imCart.y) kVar.f42243e.get()).e();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(kVar, null);
            this.f42092a = 1;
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

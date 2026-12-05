package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.discovery.usecases.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$5", f = "DiscoveryViewModel.kt", l = {2485}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$listenForCartUpdates$5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42094a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$5$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$5$1", f = "DiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "selectedSpinIds", "", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Set<? extends String>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42095a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f42095a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Set) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set = (Set) this.f42095a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.b;
            if (kVar.f3.isInitialized()) {
                o0 o0VarT4 = kVar.t4();
                o0VarT4.getClass();
                set.getClass();
                dagger.a aVar = o0VarT4.Z1;
                if (aVar == null) {
                    Intrinsics.l("stealDealUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.p pVar = (in.swiggy.android.imCart.listeners.p) aVar.get();
                ObservableArrayList observableArrayList = o0VarT4.f42916l;
                pVar.getClass();
                in.swiggy.android.imCart.listeners.p.a(observableArrayList, set);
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
                        ((in.swiggy.android.imCart.listeners.o) it.next()).U(set);
                    }
                }
                o0VarT4.w4().getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : observableArrayList) {
                    if (obj3 instanceof in.swiggy.android.imCart.listeners.o) {
                        arrayList2.add(obj3);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((in.swiggy.android.imCart.listeners.o) it2.next()).U(set);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$listenForCartUpdates$5(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryViewModel$listenForCartUpdates$5(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$listenForCartUpdates$5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42094a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            q0 q0VarC = ((in.swiggy.android.imCart.y) kVar.f42243e.get()).c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(kVar, null);
            this.f42094a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarC, anonymousClass1, this) == coroutineSingletons) {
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

package in.swiggy.android.partialcart;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.repositories.cart.services.MroUpdateCartInput;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1", f = "AipRestaurantClosingPillCoordinator.kt", l = {46}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AipRestaurantClosingPillCoordinator$observe$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61636a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f61637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f61639e;

    /* JADX INFO: renamed from: in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1", f = "AipRestaurantClosingPillCoordinator.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f61640a;
        public final /* synthetic */ o b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f61641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f61642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f61643e;

        /* JADX INFO: renamed from: in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1$1", f = "AipRestaurantClosingPillCoordinator.kt", l = {50}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C01011 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f61644a;
            public final /* synthetic */ o b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f61645c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Ref$ObjectRef f61646d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Function1 f61647e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01011(o oVar, String str, kotlin.coroutines.d dVar, Function1 function1, Ref$ObjectRef ref$ObjectRef) {
                super(2, dVar);
                this.b = oVar;
                this.f61645c = str;
                this.f61646d = ref$ObjectRef;
                this.f61647e = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                Ref$ObjectRef ref$ObjectRef = this.f61646d;
                return new C01011(this.b, this.f61645c, dVar, this.f61647e, ref$ObjectRef);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01011) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f61644a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    o oVar = this.b;
                    p0 p0VarI = ((in.swiggy.android.menupage.utils.cart.k) oVar.f61696a).i(this.f61645c);
                    com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(this.f61646d, oVar, this.f61647e);
                    this.f61644a = 1;
                    if (p0VarI.collect(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                androidx.work.impl.model.p.e();
                return null;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.partialcart.AipRestaurantClosingPillCoordinator$observe$1$1$2", f = "AipRestaurantClosingPillCoordinator.kt", l = {75}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f61648a;
            public /* synthetic */ Object b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Ref$ObjectRef f61649c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ o f61650d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Function1 f61651e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Ref$ObjectRef f61652f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Ref$ObjectRef ref$ObjectRef, o oVar, Function1 function1, Ref$ObjectRef ref$ObjectRef2, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.f61649c = ref$ObjectRef;
                this.f61650d = oVar;
                this.f61651e = function1;
                this.f61652f = ref$ObjectRef2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f61649c, this.f61650d, this.f61651e, this.f61652f, dVar);
                anonymousClass2.b = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0062  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                p pVar;
                d0 d0Var = (d0) this.b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f61648a;
                if (i2 != 0 && i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                while (kotlinx.coroutines.n.u(d0Var)) {
                    Ref$ObjectRef ref$ObjectRef = this.f61649c;
                    n nVar = (n) ref$ObjectRef.f87429a;
                    if (nVar != null) {
                        long jCurrentTimeMillis = nVar.b - System.currentTimeMillis();
                        if (jCurrentTimeMillis <= 0) {
                            pVar = null;
                        } else {
                            long j2 = (jCurrentTimeMillis + 999) / 1000;
                            pVar = new p(nVar.f61695a, (j2 / 60) + "m " + (j2 % 60) + "s");
                        }
                    } else {
                        pVar = null;
                    }
                    Function1 function1 = this.f61651e;
                    if (nVar == null) {
                        function1.invoke(null);
                    } else {
                        long j3 = nVar.b;
                        if (pVar != null) {
                            function1.invoke(pVar);
                        } else {
                            function1.invoke(null);
                            Ref$ObjectRef ref$ObjectRef2 = this.f61652f;
                            Long l2 = (Long) ref$ObjectRef2.f87429a;
                            if (l2 == null || l2.longValue() != j3) {
                                ref$ObjectRef2.f87429a = new Long(j3);
                                ref$ObjectRef.f87429a = null;
                                o oVar = this.f61650d;
                                IMroCartService iMroCartService = oVar.f61697c;
                                String scopeValue = MroCartScope.AIP.getScopeValue();
                                List<MroCartEntry> activeCartEntriesForScope = oVar.b.getActiveCartEntriesForScope(scopeValue);
                                Iterator<T> it = activeCartEntriesForScope.iterator();
                                int iA0 = 0;
                                while (it.hasNext()) {
                                    iA0 += ((MroCartEntry) it.next()).getCart().a0();
                                }
                                if (!activeCartEntriesForScope.isEmpty() && iA0 > 0) {
                                    ((in.swiggy.android.menupage.utils.cart.k) oVar.f61696a).n(new MroUpdateCartInput(scopeValue, activeCartEntriesForScope, false, iMroCartService.getCartSource(scopeValue), iMroCartService.getParentCartMetadata(scopeValue)));
                                }
                            }
                        }
                    }
                    this.b = d0Var;
                    this.f61648a = 1;
                    if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(o oVar, String str, kotlin.coroutines.d dVar, Function1 function1, Ref$ObjectRef ref$ObjectRef) {
            super(2, dVar);
            this.b = oVar;
            this.f61641c = str;
            this.f61642d = function1;
            this.f61643e = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f61641c, dVar, this.f61642d, this.f61643e);
            anonymousClass1.f61640a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f61640a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            o oVar = this.b;
            String str = this.f61641c;
            Function1 function1 = this.f61642d;
            kotlinx.coroutines.n.w(d0Var, null, null, new C01011(oVar, str, null, function1, ref$ObjectRefZ), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(ref$ObjectRefZ, oVar, function1, this.f61643e, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AipRestaurantClosingPillCoordinator$observe$1(LifecycleOwner lifecycleOwner, o oVar, String str, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f61637c = oVar;
        this.f61638d = str;
        this.f61639e = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AipRestaurantClosingPillCoordinator$observe$1(this.b, this.f61637c, this.f61638d, this.f61639e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AipRestaurantClosingPillCoordinator$observe$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61636a;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f61637c, this.f61638d, null, this.f61639e, ref$ObjectRefZ);
            this.f61636a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.b, state, anonymousClass1, this) == coroutineSingletons) {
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

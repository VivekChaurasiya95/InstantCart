package in.swiggy.android.searchresults;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1", f = "SearchResultVMProvider.kt", l = {1573}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$subscribeForLocationChange$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63923a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1", f = "SearchResultVMProvider.kt", l = {1574}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63924a;
        public final /* synthetic */ o0 b;

        /* JADX INFO: renamed from: in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1$1", f = "SearchResultVMProvider.kt", l = {1576}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/koordinates/compass/core/dataModels/j;", "it", "", "<anonymous>", "(Lin/swiggy/koordinates/compass/core/dataModels/j;)V"}, k = 3, mv = {2, 2, 0})
        final class C01021 extends SuspendLambda implements Function2<in.swiggy.koordinates.compass.core.dataModels.j, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63925a;
            public /* synthetic */ Object b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ o0 f63926c;

            /* JADX INFO: renamed from: in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1$1$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$subscribeForLocationChange$1$1$1$1", f = "SearchResultVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
            final class C01031 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ o0 f63927a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01031(o0 o0Var, kotlin.coroutines.d dVar) {
                    super(2, dVar);
                    this.f63927a = o0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                    return new C01031(this.f63927a, dVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01031) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    kotlin.l.b(obj);
                    this.f63927a.t5();
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01021(o0 o0Var, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.f63926c = o0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C01021 c01021 = new C01021(this.f63926c, dVar);
                c01021.b = obj;
                return c01021;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01021) create((in.swiggy.koordinates.compass.core.dataModels.j) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) this.b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f63925a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    in.swiggy.koordinates.core.e eVar = jVar.f84864a;
                    eVar.getClass();
                    if (eVar.f85061a != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || eVar.b != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                        C01031 c01031 = new C01031(this.f63926c, null);
                        this.b = null;
                        this.f63925a = 1;
                        if (kotlinx.coroutines.n.D(dVar, c01031, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(o0 o0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = o0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f63924a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                o0 o0Var = this.b;
                q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) o0Var.L4()).f85010f;
                C01021 c01021 = new C01021(o0Var, null);
                this.f63924a = 1;
                if (kotlinx.coroutines.flow.i.h(q0Var, c01021, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$subscribeForLocationChange$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultVMProvider$subscribeForLocationChange$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$subscribeForLocationChange$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63923a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
            this.f63923a = 1;
            if (kotlinx.coroutines.n.D(eVar, anonymousClass1, this) == coroutineSingletons) {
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

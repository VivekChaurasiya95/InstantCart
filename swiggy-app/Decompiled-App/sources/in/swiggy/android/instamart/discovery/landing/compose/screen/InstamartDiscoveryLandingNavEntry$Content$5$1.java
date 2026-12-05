package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.swiggy.android.dagger.j9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {120}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingNavEntry$Content$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53552a;
    public final /* synthetic */ FragmentManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f53553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f53554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j9 f53555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f53556f;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f53557a;
        public final /* synthetic */ com.google.android.gms.dynamic.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g2 f53558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FragmentManager f53559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ e1 f53560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ j9 f53561f;

        /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00851 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f53562a;
            public final /* synthetic */ com.google.android.gms.dynamic.d b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g2 f53563c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ FragmentManager f53564d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00851(com.google.android.gms.dynamic.d dVar, g2 g2Var, FragmentManager fragmentManager, kotlin.coroutines.d dVar2) {
                super(2, dVar2);
                this.b = dVar;
                this.f53563c = g2Var;
                this.f53564d = fragmentManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00851(this.b, this.f53563c, this.f53564d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00851) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f53562a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) this.f53563c.M.getF87262a();
                    this.f53562a = 1;
                    if (this.b.w(gVar, this.f53564d, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$2", f = "InstamartDiscoveryLandingNavEntry.kt", l = {128}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f53565a;
            public final /* synthetic */ com.google.android.gms.dynamic.d b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g2 f53566c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ FragmentManager f53567d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(com.google.android.gms.dynamic.d dVar, g2 g2Var, FragmentManager fragmentManager, kotlin.coroutines.d dVar2) {
                super(2, dVar2);
                this.b = dVar;
                this.f53566c = g2Var;
                this.f53567d = fragmentManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, this.f53566c, this.f53567d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f53565a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) this.f53566c.N.getF87262a();
                    this.f53565a = 1;
                    if (this.b.y(gVar, this.f53567d, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$3, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$3", f = "InstamartDiscoveryLandingNavEntry.kt", l = {134}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f53568a;
            public final /* synthetic */ com.google.android.gms.dynamic.d b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g2 f53569c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ FragmentManager f53570d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(com.google.android.gms.dynamic.d dVar, g2 g2Var, FragmentManager fragmentManager, kotlin.coroutines.d dVar2) {
                super(2, dVar2);
                this.b = dVar;
                this.f53569c = g2Var;
                this.f53570d = fragmentManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass3(this.b, this.f53569c, this.f53570d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f53568a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) this.f53569c.O.getF87262a();
                    this.f53568a = 1;
                    if (this.b.x(gVar, this.f53570d, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$4, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$5$1$1$4", f = "InstamartDiscoveryLandingNavEntry.kt", l = {140}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f53571a;
            public final /* synthetic */ e1 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ FragmentManager f53572c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ g2 f53573d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ j9 f53574e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(e1 e1Var, FragmentManager fragmentManager, g2 g2Var, j9 j9Var, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = e1Var;
                this.f53572c = fragmentManager;
                this.f53573d = g2Var;
                this.f53574e = j9Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass4(this.b, this.f53572c, this.f53573d, this.f53574e, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f53571a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.flow.q0 q0Var = this.b.b.f39111e;
                    c1 c1Var = new c1(this.f53572c, this.f53573d, this.f53574e);
                    this.f53571a = 1;
                    if (q0Var.collect(c1Var, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(com.google.android.gms.dynamic.d dVar, g2 g2Var, FragmentManager fragmentManager, e1 e1Var, j9 j9Var, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.b = dVar;
            this.f53558c = g2Var;
            this.f53559d = fragmentManager;
            this.f53560e = e1Var;
            this.f53561f = j9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f53558c, this.f53559d, this.f53560e, this.f53561f, dVar);
            anonymousClass1.f53557a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f53557a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            com.google.android.gms.dynamic.d dVar = this.b;
            g2 g2Var = this.f53558c;
            FragmentManager fragmentManager = this.f53559d;
            kotlinx.coroutines.n.w(d0Var, null, null, new C00851(dVar, g2Var, fragmentManager, null), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(dVar, g2Var, fragmentManager, null), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass3(dVar, g2Var, fragmentManager, null), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass4(this.f53560e, this.f53559d, g2Var, this.f53561f, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingNavEntry$Content$5$1(FragmentManager fragmentManager, e1 e1Var, g2 g2Var, j9 j9Var, LifecycleOwner lifecycleOwner, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fragmentManager;
        this.f53553c = e1Var;
        this.f53554d = g2Var;
        this.f53555e = j9Var;
        this.f53556f = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingNavEntry$Content$5$1(this.b, this.f53553c, this.f53554d, this.f53555e, this.f53556f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingNavEntry$Content$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53552a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            FragmentManager fragmentManager = this.b;
            if (fragmentManager == null) {
                return Unit.f87273a;
            }
            e1 e1Var = this.f53553c;
            in.swiggy.android.couponlessoffers.usecases.a aVar = e1Var.b;
            g2 g2Var = this.f53554d;
            aVar.a(ViewModelKt.getViewModelScope(g2Var));
            com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d((byte) 0, 26);
            Lifecycle lifecycle = this.f53556f.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, g2Var, fragmentManager, e1Var, this.f53555e, null);
            this.f53552a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutineSingletons) {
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

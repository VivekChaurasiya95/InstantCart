package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.imCart.crouton.p002enum.Transition;
import in.swiggy.android.imCart.y;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1", f = "ImReelsFragment.kt", l = {421}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImReelsFragment$observeCartAndGridUpdates$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55141a;
    public final /* synthetic */ ImReelsFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1", f = "ImReelsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f55142a;
        public final /* synthetic */ ImReelsFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$1", f = "ImReelsFragment.kt", l = {423}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00871 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55143a;
            public final /* synthetic */ ImReelsFragment b;

            /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$1$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$1$1", f = "ImReelsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "op", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
            final class C00881 extends SuspendLambda implements Function2<in.swiggy.android.imCart.operations.i, kotlin.coroutines.d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f55144a;
                public final /* synthetic */ ImReelsFragment b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00881(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                    super(2, dVar);
                    this.b = imReelsFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                    C00881 c00881 = new C00881(this.b, dVar);
                    c00881.f55144a = obj;
                    return c00881;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00881) create((in.swiggy.android.imCart.operations.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) this.f55144a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    l.b(obj);
                    f fVar = ImReelsFragment.b2;
                    ImReelsFragment imReelsFragment = this.b;
                    in.swiggy.android.instamartcommons.imReels.adapter.c cVarC1 = imReelsFragment.C1();
                    cVarC1.getClass();
                    iVar.getClass();
                    Iterator it = cVarC1.f55130j.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        u uVar = (u) ((Pair) it.next()).b;
                        u uVar2 = uVar != null ? uVar : null;
                        if (uVar2 != null) {
                            uVar2.n1(iVar);
                        }
                    }
                    in.swiggy.android.imCart.operations.f fVar2 = iVar instanceof in.swiggy.android.imCart.operations.f ? (in.swiggy.android.imCart.operations.f) iVar : null;
                    boolean z = (fVar2 != null && fVar2.f52427h) || (iVar instanceof in.swiggy.android.imCart.operations.e);
                    if (z) {
                        if (((k) imReelsFragment.u1()).t.b) {
                            ((k) imReelsFragment.u1()).t.f(false);
                        }
                        ((in.swiggy.android.imCart.crouton.f) ((k) imReelsFragment.u1()).x.getF87262a()).n.f(Transition.UP.ordinal());
                        ((in.swiggy.android.imCart.crouton.f) ((k) imReelsFragment.u1()).x.getF87262a()).n.b();
                    }
                    k kVar = (k) imReelsFragment.u1();
                    kVar.getClass();
                    k.a4(kVar, z, 1);
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00871(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = imReelsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00871(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00871) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f55143a;
                if (i2 == 0) {
                    l.b(obj);
                    ImReelsFragment imReelsFragment = this.b;
                    j0 j0VarX = ((y) ((k) imReelsFragment.u1()).X3().get()).x();
                    C00881 c00881 = new C00881(imReelsFragment, null);
                    this.f55143a = 1;
                    if (kotlinx.coroutines.flow.i.h(j0VarX, c00881, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$2", f = "ImReelsFragment.kt", l = {437}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55145a;
            public final /* synthetic */ ImReelsFragment b;

            /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$2$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$2$1", f = "ImReelsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/dls/im/componentkit/croutons/cart/a;", "offer", "", "<anonymous>", "(Lin/swiggy/dls/im/componentkit/croutons/cart/a;)V"}, k = 3, mv = {2, 2, 0})
            final class C00891 extends SuspendLambda implements Function2<in.swiggy.dls.im.componentkit.croutons.cart.a, kotlin.coroutines.d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f55146a;
                public final /* synthetic */ ImReelsFragment b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00891(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                    super(2, dVar);
                    this.b = imReelsFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                    C00891 c00891 = new C00891(this.b, dVar);
                    c00891.f55146a = obj;
                    return c00891;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00891) create((in.swiggy.dls.im.componentkit.croutons.cart.a) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    e0 e0Var;
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar = (in.swiggy.dls.im.componentkit.croutons.cart.a) this.f55146a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    l.b(obj);
                    k kVar = (k) this.b.u1();
                    kVar.getClass();
                    List list = (aVar == null || (e0Var = aVar.b) == null) ? null : e0Var.f83513c;
                    if (list != null && !list.isEmpty()) {
                        k.a4(kVar, false, 2);
                    }
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = imReelsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f55145a;
                if (i2 == 0) {
                    l.b(obj);
                    ImReelsFragment imReelsFragment = this.b;
                    q0 q0VarD = ((y) ((k) imReelsFragment.u1()).X3().get()).D();
                    C00891 c00891 = new C00891(imReelsFragment, null);
                    this.f55145a = 1;
                    if (kotlinx.coroutines.flow.i.h(q0VarD, c00891, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$3, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$3", f = "ImReelsFragment.kt", l = {442}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f55147a;
            public final /* synthetic */ ImReelsFragment b;

            /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$3$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$observeCartAndGridUpdates$1$1$3$1", f = "ImReelsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "unlocked", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            final class C00901 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ boolean f55148a;
                public final /* synthetic */ ImReelsFragment b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00901(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                    super(2, dVar);
                    this.b = imReelsFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                    C00901 c00901 = new C00901(this.b, dVar);
                    c00901.f55148a = ((Boolean) obj).booleanValue();
                    return c00901;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C00901) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.f55148a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    l.b(obj);
                    f fVar = ImReelsFragment.b2;
                    Iterator it = this.b.C1().f55130j.values().iterator();
                    while (it.hasNext()) {
                        u uVar = (u) ((Pair) it.next()).b;
                        if (uVar == null) {
                            uVar = null;
                        }
                        if (uVar != null) {
                            uVar.f(z);
                        }
                    }
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = imReelsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass3(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f55147a;
                if (i2 == 0) {
                    l.b(obj);
                    ImReelsFragment imReelsFragment = this.b;
                    q0 q0VarH = ((y) ((k) imReelsFragment.u1()).X3().get()).h();
                    C00901 c00901 = new C00901(imReelsFragment, null);
                    this.f55147a = 1;
                    if (kotlinx.coroutines.flow.i.h(q0VarH, c00901, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = imReelsFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f55142a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f55142a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            ImReelsFragment imReelsFragment = this.b;
            n.w(d0Var, null, null, new C00871(imReelsFragment, null), 3);
            n.w(d0Var, null, null, new AnonymousClass2(imReelsFragment, null), 3);
            n.w(d0Var, null, null, new AnonymousClass3(imReelsFragment, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsFragment$observeCartAndGridUpdates$1(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = imReelsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImReelsFragment$observeCartAndGridUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImReelsFragment$observeCartAndGridUpdates$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55141a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            ImReelsFragment imReelsFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(imReelsFragment, null);
            this.f55141a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(imReelsFragment, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

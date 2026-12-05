package androidx.lifecycle;

import in.swiggy.android.tejas.oldapi.models.order.t;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "Lkotlinx/coroutines/d0;", "Lkotlin/coroutines/d;", "", "", t.TYPE_BLOCK, "repeatOnLifecycle", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RepeatOnLifecycleKt {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
    @kotlin.coroutines.jvm.internal.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {83}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
        final /* synthetic */ Function2<d0, kotlin.coroutines.d<? super Unit>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
        @kotlin.coroutines.jvm.internal.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {161}, m = "invokeSuspend", v = 1)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
            final /* synthetic */ d0 $$this$coroutineScope;
            final /* synthetic */ Function2<d0, kotlin.coroutines.d<? super Unit>, Object> $block;
            final /* synthetic */ Lifecycle.State $state;
            final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, d0 d0Var, Function2<? super d0, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super AnonymousClass1> dVar) {
                super(2, dVar);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = d0Var;
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d<Unit> create(Object obj, kotlin.coroutines.d<?> dVar) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(d0 d0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0094  */
            /* JADX WARN: Code duplicated, block: B:26:0x009d  */
            /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:42:? A[SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref$ObjectRef ref$ObjectRef;
                Throwable th;
                Ref$ObjectRef ref$ObjectRef2;
                g1 g1Var;
                LifecycleEventObserver lifecycleEventObserver;
                g1 g1Var2;
                LifecycleEventObserver lifecycleEventObserver2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$ObjectRef = (Ref$ObjectRef) this.L$1;
                    ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                    try {
                        l.b(obj);
                        g1Var2 = (g1) ref$ObjectRef2.f87429a;
                        if (g1Var2 != null) {
                            g1Var2.e(null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.f87429a;
                        if (lifecycleEventObserver2 != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                        }
                        return Unit.f87273a;
                    } catch (Throwable th2) {
                        th = th2;
                        g1Var = (g1) ref$ObjectRef2.f87429a;
                        if (g1Var != null) {
                            g1Var.e(null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.f87429a;
                        if (lifecycleEventObserver != null) {
                            throw th;
                        }
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                        throw th;
                    }
                }
                l.b(obj);
                if (this.$this_repeatOnLifecycle.getState() == Lifecycle.State.DESTROYED) {
                    return Unit.f87273a;
                }
                final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                ref$ObjectRef = new Ref$ObjectRef();
                try {
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    final d0 d0Var = this.$$this$coroutineScope;
                    final Function2<d0, kotlin.coroutines.d<? super Unit>, Object> function2 = this.$block;
                    this.L$0 = ref$ObjectRef3;
                    this.L$1 = ref$ObjectRef;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = d0Var;
                    this.L$5 = function2;
                    this.label = 1;
                    final m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
                    mVar.t();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                    final Lifecycle.Event eventUpTo = companion.upTo(state);
                    final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                    final kotlinx.coroutines.sync.c cVarA = kotlinx.coroutines.sync.d.a();
                    LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
                        @kotlin.coroutines.jvm.internal.c(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {166, 110}, m = "invokeSuspend", v = 1)
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
                            final /* synthetic */ Function2<d0, kotlin.coroutines.d<? super Unit>, Object> $block;
                            final /* synthetic */ kotlinx.coroutines.sync.a $mutex;
                            Object L$0;
                            Object L$1;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(kotlinx.coroutines.sync.a aVar, Function2<? super d0, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super AnonymousClass1> dVar) {
                                super(2, dVar);
                                this.$mutex = aVar;
                                this.$block = function2;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d<Unit> create(Object obj, kotlin.coroutines.d<?> dVar) {
                                return new AnonymousClass1(this.$mutex, this.$block, dVar);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(d0 d0Var, kotlin.coroutines.d<? super Unit> dVar) {
                                return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                kotlinx.coroutines.sync.a aVar;
                                Function2<d0, kotlin.coroutines.d<? super Unit>, Object> function2;
                                Throwable th;
                                kotlinx.coroutines.sync.a aVar2;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i2 = this.label;
                                try {
                                    if (i2 == 0) {
                                        l.b(obj);
                                        aVar = this.$mutex;
                                        function2 = this.$block;
                                        this.L$0 = aVar;
                                        this.L$1 = function2;
                                        this.label = 1;
                                        if (aVar.a(this) != coroutineSingletons) {
                                        }
                                        return coroutineSingletons;
                                    }
                                    if (i2 != 1) {
                                        if (i2 != 2) {
                                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        aVar2 = (kotlinx.coroutines.sync.a) this.L$0;
                                        try {
                                            l.b(obj);
                                            aVar2.e(null);
                                            return Unit.f87273a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            aVar2.e(null);
                                            throw th;
                                        }
                                    }
                                    function2 = (Function2) this.L$1;
                                    kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) this.L$0;
                                    l.b(obj);
                                    aVar = aVar3;
                                    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(function2, null);
                                    this.L$0 = aVar;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (n.k(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) != coroutineSingletons) {
                                        aVar2 = aVar;
                                        aVar2.e(null);
                                        return Unit.f87273a;
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th3) {
                                    kotlinx.coroutines.sync.a aVar4 = aVar;
                                    th = th3;
                                    aVar2 = aVar4;
                                    aVar2.e(null);
                                    throw th;
                                }
                            }
                        }

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            lifecycleOwner.getClass();
                            event.getClass();
                            if (event == eventUpTo) {
                                ref$ObjectRef3.f87429a = n.w(d0Var, null, null, new AnonymousClass1(cVarA, function2, null), 3);
                                return;
                            }
                            if (event == eventDownFrom) {
                                g1 g1Var3 = (g1) ref$ObjectRef3.f87429a;
                                if (g1Var3 != null) {
                                    g1Var3.e(null);
                                }
                                ref$ObjectRef3.f87429a = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                kotlinx.coroutines.l lVar = mVar;
                                k kVar = Result.b;
                                lVar.resumeWith(Unit.f87273a);
                            }
                        }
                    };
                    ref$ObjectRef.f87429a = lifecycleEventObserver3;
                    lifecycle.addObserver(lifecycleEventObserver3);
                    if (mVar.s() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef2 = ref$ObjectRef3;
                    g1Var2 = (g1) ref$ObjectRef2.f87429a;
                    if (g1Var2 != null) {
                        g1Var2.e(null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.f87429a;
                    if (lifecycleEventObserver2 != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                    }
                    return Unit.f87273a;
                } catch (Throwable th3) {
                    th = th3;
                    ref$ObjectRef2 = ref$ObjectRef3;
                    g1Var = (g1) ref$ObjectRef2.f87429a;
                    if (g1Var != null) {
                        g1Var.e(null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.f87429a;
                    if (lifecycleEventObserver != null) {
                        throw th;
                    }
                    this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Lifecycle lifecycle, Lifecycle.State state, Function2<? super d0, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, kotlin.coroutines.d<? super AnonymousClass3> dVar) {
            super(2, dVar);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d<Unit> create(Object obj, kotlin.coroutines.d<?> dVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_repeatOnLifecycle, this.$state, this.$block, dVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(d0 d0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((AnonymousClass3) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            if (i2 == 0) {
                l.b(obj);
                d0 d0Var = (d0) this.L$0;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a.f87714d;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, d0Var, this.$block, null);
                this.label = 1;
                if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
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

    public static final Object repeatOnLifecycle(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull Function2<? super d0, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        if (state == Lifecycle.State.INITIALIZED) {
            com.google.gson.internal.c.t("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
            return null;
        }
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return Unit.f87273a;
        }
        Object objK = n.k(new AnonymousClass3(lifecycle, state, function2, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    public static final Object repeatOnLifecycle(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.State state, @NotNull Function2<? super d0, ? super kotlin.coroutines.d<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, function2, dVar);
        return objRepeatOnLifecycle == CoroutineSingletons.COROUTINE_SUSPENDED ? objRepeatOnLifecycle : Unit.f87273a;
    }
}

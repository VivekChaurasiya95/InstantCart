package in.swiggy.android.widget.clustercard.itemwidget;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1", f = "ItemWidgetReXStoreViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemWidgetReXStoreViewModel$initReactiveFlows$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f69326a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$1", f = "ItemWidgetReXStoreViewModel.kt", l = {924}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69327a;
        public final /* synthetic */ r b;

        /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$1$1", f = "ItemWidgetReXStoreViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
        final class C01381 extends SuspendLambda implements Function2<in.swiggy.android.imCart.operations.i, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f69328a;
            public final /* synthetic */ r b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01381(r rVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C01381 c01381 = new C01381(this.b, dVar);
                c01381.f69328a = obj;
                return c01381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01381) create((in.swiggy.android.imCart.operations.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) this.f69328a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                this.b.n1(iVar);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(r rVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = rVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f69327a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                r rVar = this.b;
                j0 j0VarX = rVar.t.x();
                C01381 c01381 = new C01381(rVar, null);
                j0VarX.getClass();
                this.f69327a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarX, c01381, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            defpackage.e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$2", f = "ItemWidgetReXStoreViewModel.kt", l = {924}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69329a;
        public final /* synthetic */ r b;

        /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$2$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$2$1", f = "ItemWidgetReXStoreViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/models/discount/e;", "offer", "", "<anonymous>", "(Lin/swiggy/android/imCart/models/discount/e;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.models.discount.e, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f69330a;
            public final /* synthetic */ r b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(r rVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
                anonymousClass1.f69330a = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((in.swiggy.android.imCart.models.discount.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.android.imCart.models.discount.e eVar = (in.swiggy.android.imCart.models.discount.e) this.f69330a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                this.b.m1(eVar != null ? eVar.f52405a : null);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(r rVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = rVar;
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
            int i2 = this.f69329a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                r rVar = this.b;
                q0 q0VarE = rVar.t.e();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(rVar, null);
                q0VarE.getClass();
                this.f69329a = 1;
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
            defpackage.e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$3", f = "ItemWidgetReXStoreViewModel.kt", l = {924}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69331a;
        public final /* synthetic */ r b;

        /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$3$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$initReactiveFlows$1$3$1", f = "ItemWidgetReXStoreViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "ids", "", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class AnonymousClass1 extends SuspendLambda implements Function2<Set<? extends String>, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f69332a;
            public final /* synthetic */ r b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(r rVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
                anonymousClass1.f69332a = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((Set) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set set = (Set) this.f69332a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                this.b.l1(set);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(r rVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = rVar;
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
            int i2 = this.f69331a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                r rVar = this.b;
                q0 q0VarC = rVar.t.c();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(rVar, null);
                q0VarC.getClass();
                this.f69331a = 1;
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
            defpackage.e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemWidgetReXStoreViewModel$initReactiveFlows$1(r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ItemWidgetReXStoreViewModel$initReactiveFlows$1 itemWidgetReXStoreViewModel$initReactiveFlows$1 = new ItemWidgetReXStoreViewModel$initReactiveFlows$1(this.b, dVar);
        itemWidgetReXStoreViewModel$initReactiveFlows$1.f69326a = obj;
        return itemWidgetReXStoreViewModel$initReactiveFlows$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemWidgetReXStoreViewModel$initReactiveFlows$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f69326a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        r rVar = this.b;
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(rVar, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(rVar, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass3(rVar, null), 3);
        return Unit.f87273a;
    }
}

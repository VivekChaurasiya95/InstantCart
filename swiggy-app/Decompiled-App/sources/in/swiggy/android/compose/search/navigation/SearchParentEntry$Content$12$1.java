package in.swiggy.android.compose.search.navigation;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.o2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$12$1", f = "SearchParentEntry.kt", l = {260}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchParentEntry$Content$12$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36190a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.state.l f36191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f36192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchRoute f36193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f36194f;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$12$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$12$1$1", f = "SearchParentEntry.kt", l = {261}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36195a;
        public final /* synthetic */ in.swiggy.android.compose.search.state.l b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c0 f36196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SearchRoute f36197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ o2 f36198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.compose.search.state.l lVar, c0 c0Var, SearchRoute searchRoute, o2 o2Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = lVar;
            this.f36196c = c0Var;
            this.f36197d = searchRoute;
            this.f36198e = o2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f36196c, this.f36197d, this.f36198e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f36195a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.flow.e0 e0Var = this.b.c0;
                androidx.compose.animation.n nVar = new androidx.compose.animation.n(3, this.f36196c, this.f36197d, this.f36198e);
                this.f36195a = 1;
                if (e0Var.f87960a.collect(nVar, this) == coroutineSingletons) {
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
    public SearchParentEntry$Content$12$1(LifecycleOwner lifecycleOwner, in.swiggy.android.compose.search.state.l lVar, c0 c0Var, SearchRoute searchRoute, o2 o2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f36191c = lVar;
        this.f36192d = c0Var;
        this.f36193e = searchRoute;
        this.f36194f = o2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchParentEntry$Content$12$1(this.b, this.f36191c, this.f36192d, this.f36193e, this.f36194f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchParentEntry$Content$12$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36190a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36191c, this.f36192d, this.f36193e, this.f36194f, null);
            this.f36190a = 1;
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

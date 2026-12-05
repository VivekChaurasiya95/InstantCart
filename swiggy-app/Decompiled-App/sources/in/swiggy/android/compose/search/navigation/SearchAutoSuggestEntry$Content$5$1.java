package in.swiggy.android.compose.search.navigation;

import androidx.compose.foundation.l0;
import androidx.compose.runtime.h1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchAutoSuggestEntry$Content$5$1", f = "SearchAutoSuggestEntry.kt", l = {77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchAutoSuggestEntry$Content$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36178a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.suggestion.k f36179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f36180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f36181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f36182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f36183g;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.navigation.SearchAutoSuggestEntry$Content$5$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchAutoSuggestEntry$Content$5$1$1", f = "SearchAutoSuggestEntry.kt", l = {78}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36184a;
        public final /* synthetic */ in.swiggy.android.compose.search.suggestion.k b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.compose.navigation.e f36185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e f36186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ h1 f36187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ h1 f36188f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.compose.search.suggestion.k kVar, in.swiggy.android.compose.navigation.e eVar, e eVar2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
            this.f36185c = eVar;
            this.f36186d = eVar2;
            this.f36187e = h1Var;
            this.f36188f = h1Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f36185c, this.f36186d, this.f36187e, this.f36188f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f36184a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.flow.d0 d0Var = this.b.t;
                l0 l0Var = new l0(this.f36185c, this.f36186d, this.f36187e, this.f36188f, 1);
                this.f36184a = 1;
                if (d0Var.f87958a.collect(l0Var, this) == coroutineSingletons) {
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
    public SearchAutoSuggestEntry$Content$5$1(LifecycleOwner lifecycleOwner, in.swiggy.android.compose.search.suggestion.k kVar, in.swiggy.android.compose.navigation.e eVar, e eVar2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f36179c = kVar;
        this.f36180d = eVar;
        this.f36181e = eVar2;
        this.f36182f = h1Var;
        this.f36183g = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchAutoSuggestEntry$Content$5$1(this.b, this.f36179c, this.f36180d, this.f36181e, this.f36182f, this.f36183g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchAutoSuggestEntry$Content$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36178a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36179c, this.f36180d, this.f36181e, this.f36182f, this.f36183g, null);
            this.f36178a = 1;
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

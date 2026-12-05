package in.swiggy.android.compose.search.navigation;

import android.view.View;
import androidx.compose.ui.platform.f2;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$19$1", f = "SearchParentEntry.kt", l = {333}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchParentEntry$Content$19$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36201a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.state.l f36202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f36203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f36204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.j f36205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2 f36206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SearchRoute f36207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a0 f36208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c0 f36209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f36210k;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$19$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$19$1$1", f = "SearchParentEntry.kt", l = {334}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36211a;
        public final /* synthetic */ in.swiggy.android.compose.search.state.l b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.focus.r f36212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f2 f36213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.focus.j f36214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ o2 f36215f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ SearchRoute f36216g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ a0 f36217h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ c0 f36218i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ View f36219j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.compose.search.state.l lVar, androidx.compose.ui.focus.r rVar, f2 f2Var, androidx.compose.ui.focus.j jVar, o2 o2Var, SearchRoute searchRoute, a0 a0Var, c0 c0Var, View view, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = lVar;
            this.f36212c = rVar;
            this.f36213d = f2Var;
            this.f36214e = jVar;
            this.f36215f = o2Var;
            this.f36216g = searchRoute;
            this.f36217h = a0Var;
            this.f36218i = c0Var;
            this.f36219j = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f36212c, this.f36213d, this.f36214e, this.f36215f, this.f36216g, this.f36217h, this.f36218i, this.f36219j, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f36211a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.compose.search.state.l lVar = this.b;
                kotlinx.coroutines.flow.b bVar = lVar.y1;
                w wVar = new w(this.f36212c, this.f36213d, this.f36214e, this.f36215f, this.f36216g, this.f36217h, lVar, this.f36218i, this.f36219j);
                this.f36211a = 1;
                if (bVar.collect(wVar, this) == coroutineSingletons) {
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
    public SearchParentEntry$Content$19$1(LifecycleOwner lifecycleOwner, in.swiggy.android.compose.search.state.l lVar, androidx.compose.ui.focus.r rVar, f2 f2Var, androidx.compose.ui.focus.j jVar, o2 o2Var, SearchRoute searchRoute, a0 a0Var, c0 c0Var, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f36202c = lVar;
        this.f36203d = rVar;
        this.f36204e = f2Var;
        this.f36205f = jVar;
        this.f36206g = o2Var;
        this.f36207h = searchRoute;
        this.f36208i = a0Var;
        this.f36209j = c0Var;
        this.f36210k = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchParentEntry$Content$19$1(this.b, this.f36202c, this.f36203d, this.f36204e, this.f36205f, this.f36206g, this.f36207h, this.f36208i, this.f36209j, this.f36210k, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchParentEntry$Content$19$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36201a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36202c, this.f36203d, this.f36204e, this.f36205f, this.f36206g, this.f36207h, this.f36208i, this.f36209j, this.f36210k, null);
            this.f36201a = 1;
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

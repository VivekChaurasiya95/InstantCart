package in.swiggy.android.compose.search.navigation;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$21$1", f = "SearchParentEntry.kt", l = {399}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchParentEntry$Content$21$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36229a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.state.l f36230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f36231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f36232e;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$21$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.navigation.SearchParentEntry$Content$21$1$1", f = "SearchParentEntry.kt", l = {402}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36233a;
        public final /* synthetic */ in.swiggy.android.compose.search.state.l b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a0 f36234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c0 f36235d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.compose.search.state.l lVar, a0 a0Var, c0 c0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = lVar;
            this.f36234c = a0Var;
            this.f36235d = c0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f36234c, this.f36235d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [in.swiggy.android.compose.search.navigation.x] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f36233a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                final a0 a0Var = this.f36234c;
                t tVar = new t(a0Var, 3);
                final c0 c0Var = this.f36235d;
                final in.swiggy.android.compose.search.state.l lVar = this.b;
                ?? r1 = new Function0() { // from class: in.swiggy.android.compose.search.navigation.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LocationChangeFragment locationChangeFragment;
                        Lifecycle lifecycle;
                        Lifecycle.State state;
                        in.swiggy.android.commonapp.search.compose.result.actions.c cVar = c0Var.f36352m;
                        a0 a0Var2 = a0Var;
                        t tVar2 = new t(a0Var2, 4);
                        in.swiggy.android.compose.search.state.l lVar2 = lVar;
                        in.swiggy.android.commonapp.search.compose.result.r rVar = new in.swiggy.android.commonapp.search.compose.result.r(10, lVar2, a0Var2);
                        SearchParentEntry$Content$21$1$1$2$3 searchParentEntry$Content$21$1$1$2$3 = new SearchParentEntry$Content$21$1$1$2$3(0, lVar2, in.swiggy.android.compose.search.state.l.class, "goBackToPreviousPage", "goBackToPreviousPage()V", 0);
                        if (cVar.a(tVar2)) {
                            in.swiggy.android.analytics.interfaces.a aVar = cVar.f31454d;
                            aVar.a(aVar.f(9999, "explore", "impression-clear-IM-cart", "-", cVar.b.getInstamartCartStoreId()));
                            FragmentManager supportFragmentManager = cVar.f31452a.getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            if (cVar.a(tVar2) && !supportFragmentManager.isDestroyed() && !supportFragmentManager.isStateSaved() && supportFragmentManager.findFragmentByTag("LocationChangeFragment") == null && ((locationChangeFragment = cVar.f31459i) == null || (lifecycle = locationChangeFragment.getLifecycle()) == null || (state = lifecycle.getState()) == null || state == Lifecycle.State.DESTROYED)) {
                                LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(cVar.f31453c, cVar.f31454d, ((in.swiggy.android.dependencyconfig.d) cVar.f31455e).a(), null, "search_result", ((in.swiggy.android.discovery.datamanager.c) cVar.f31456f).u(), false, 8);
                                locationChangeFragmentS.setStyle(0, in.swiggy.android.track.o.FullScreenDialogStyle);
                                locationChangeFragmentS.W = new androidx.compose.animation.core.j0(cVar, tVar2, locationChangeFragmentS, rVar, 9);
                                locationChangeFragmentS.V = new androidx.compose.animation.core.j0(cVar, tVar2, locationChangeFragmentS, searchParentEntry$Content$21$1$1$2$3, 10);
                                cVar.f31459i = locationChangeFragmentS;
                                in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, supportFragmentManager, "LocationChangeFragment", false);
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                in.swiggy.android.commonapp.search.compose.result.r rVar = new in.swiggy.android.commonapp.search.compose.result.r(9, c0Var, a0Var);
                this.f36233a = 1;
                if (lVar.V3(tVar, r1, rVar, this) == coroutineSingletons) {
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
    public SearchParentEntry$Content$21$1(LifecycleOwner lifecycleOwner, in.swiggy.android.compose.search.state.l lVar, a0 a0Var, c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f36230c = lVar;
        this.f36231d = a0Var;
        this.f36232e = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchParentEntry$Content$21$1(this.b, this.f36230c, this.f36231d, this.f36232e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchParentEntry$Content$21$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36229a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36230c, this.f36231d, this.f36232e, null);
            this.f36229a = 1;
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

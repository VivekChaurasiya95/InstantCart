package in.swiggy.android.mvvm.home.viewmodel;

import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1", f = "HomeActivityViewModel.kt", l = {1812}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57772a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/overlays/l;", "it", "", "<anonymous>", "(Lin/swiggy/android/overlays/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.overlays.l, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57773a;
        public final /* synthetic */ w b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w wVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f57773a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.overlays.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            w wVar = this.b;
            ObservableInt observableInt = wVar.O3;
            in.swiggy.android.overlays.l lVar = (in.swiggy.android.overlays.l) this.f57773a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (lVar instanceof in.swiggy.android.overlays.k) {
                observableInt.f(8);
                if (wVar.M5()) {
                    wVar.q4().b.f(false);
                }
            } else {
                if (!(lVar instanceof in.swiggy.android.overlays.j)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (!wVar.T3.b || wVar.J5()) {
                    observableInt.f(8);
                } else {
                    observableInt.f(0);
                }
                if (wVar.M5()) {
                    if (wVar.J5()) {
                        wVar.q4().b.f(false);
                    } else {
                        wVar.q4().b.f(true);
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57772a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            w wVar = this.b;
            q0 q0Var = wVar.u5().f61478j;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(wVar, null);
            this.f57772a = 1;
            if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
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

package in.swiggy.android.activities;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.instamart_base.store.StoreType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$listenCartFailures$1", f = "QuickOverlayActivity.kt", l = {322}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayActivity$listenCartFailures$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29798a;
    public final /* synthetic */ QuickOverlayActivity b;

    /* JADX INFO: renamed from: in.swiggy.android.activities.QuickOverlayActivity$listenCartFailures$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$listenCartFailures$1$1", f = "QuickOverlayActivity.kt", l = {561}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29799a;
        public final /* synthetic */ QuickOverlayActivity b;

        /* JADX INFO: renamed from: in.swiggy.android.activities.QuickOverlayActivity$listenCartFailures$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$listenCartFailures$1$1$1", f = "QuickOverlayActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
        final class C00571 extends SuspendLambda implements Function2<in.swiggy.android.imCart.n, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f29800a;
            public final /* synthetic */ QuickOverlayActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00571(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = quickOverlayActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00571 c00571 = new C00571(this.b, dVar);
                c00571.f29800a = obj;
                return c00571;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00571) create((in.swiggy.android.imCart.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.android.imCart.n nVar = (in.swiggy.android.imCart.n) this.f29800a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                boolean zE = Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a);
                QuickOverlayActivity quickOverlayActivity = this.b;
                if (zE) {
                    int i2 = QuickOverlayActivity.L;
                    ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).H5();
                } else {
                    if (Intrinsics.e(nVar, in.swiggy.android.imCart.j.f52371a)) {
                        int i3 = QuickOverlayActivity.L;
                        in.swiggy.android.activityservices.impl.quickOverlayAnimation.g gVarW0 = quickOverlayActivity.W0();
                        in.swiggy.android.fragments.quickoverlay.v vVar = gVarW0.b;
                        in.swiggy.android.analytics.interfaces.a aVarK = vVar.k();
                        aVarK.a(aVarK.f(9999, vVar.j(), "impression-clear-IM-cart", "-", vVar.s5().f(StoreType.PRIMARY)));
                        QuickOverlayActivity quickOverlayActivity2 = gVarW0.f29903a;
                        FragmentManager supportFragmentManager = quickOverlayActivity2.getSupportFragmentManager();
                        if (supportFragmentManager != null && supportFragmentManager.findFragmentByTag("LocationChangeFragment") == null) {
                            dagger.a aVar = quickOverlayActivity2.z;
                            if (aVar == null) {
                                Intrinsics.l("newRelic");
                                throw null;
                            }
                            Object obj2 = aVar.get();
                            obj2.getClass();
                            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj2;
                            in.swiggy.android.analytics.interfaces.a aVarK2 = vVar.k();
                            AppType appType = AppType.Swiggy;
                            String str = gVarW0.f29905d;
                            dagger.a aVar2 = quickOverlayActivity2.A;
                            if (aVar2 == null) {
                                Intrinsics.l("pageSkeletonDataManager");
                                throw null;
                            }
                            LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar, aVarK2, appType, null, str, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar2.get())).u(), true, 136);
                            locationChangeFragmentS.setStyle(0, in.swiggy.android.track.o.FullScreenDialogStyle);
                            locationChangeFragmentS.W = new in.swiggy.android.activityservices.impl.quickOverlayAnimation.c(gVarW0, 2);
                            locationChangeFragmentS.V = new in.swiggy.android.activityservices.impl.quickOverlayAnimation.d(locationChangeFragmentS, 0);
                            in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, supportFragmentManager, "LocationChangeFragment", false);
                        }
                    } else if (Intrinsics.e(nVar, in.swiggy.android.imCart.k.f52372a)) {
                        int i4 = QuickOverlayActivity.L;
                        FragmentManager supportFragmentManager2 = quickOverlayActivity.W0().f29903a.getSupportFragmentManager();
                        Fragment fragmentFindFragmentByTag = supportFragmentManager2 != null ? supportFragmentManager2.findFragmentByTag("LocationChangeFragment") : null;
                        if (fragmentFindFragmentByTag != null) {
                            LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                            if (locationChangeFragment != null) {
                                locationChangeFragment.dismissAllowingStateLoss();
                            }
                        }
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = quickOverlayActivity;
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
            int i2 = this.f29799a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                int i3 = QuickOverlayActivity.L;
                QuickOverlayActivity quickOverlayActivity = this.b;
                kotlinx.coroutines.flow.j0 j0VarQ = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).F4().q();
                C00571 c00571 = new C00571(quickOverlayActivity, null);
                j0VarQ.getClass();
                this.f29799a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarQ, c00571, this) == coroutineSingletons) {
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
    public QuickOverlayActivity$listenCartFailures$1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = quickOverlayActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayActivity$listenCartFailures$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayActivity$listenCartFailures$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29798a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            QuickOverlayActivity quickOverlayActivity = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(quickOverlayActivity, null);
            this.f29798a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(quickOverlayActivity, state, anonymousClass1, this) == coroutineSingletons) {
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

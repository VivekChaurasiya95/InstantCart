package in.swiggy.android.discovery.fragment;

import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$setupClearCart$1$1", f = "DiscoveryWrapperFragment.kt", l = {477}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryWrapperFragment$setupClearCart$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41900a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DiscoveryWrapperFragment f41901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f41902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryWrapperFragment$setupClearCart$1$1(long j2, DiscoveryWrapperFragment discoveryWrapperFragment, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f41901c = discoveryWrapperFragment;
        this.f41902d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryWrapperFragment$setupClearCart$1$1(this.b, this.f41901c, this.f41902d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryWrapperFragment$setupClearCart$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41900a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f41900a = 1;
            if (kotlinx.coroutines.n.l(this.b, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        int i3 = DiscoveryWrapperFragment.g2;
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f41901c;
        if (discoveryWrapperFragment.getView() != null && discoveryWrapperFragment.isAdded() && !discoveryWrapperFragment.isRemoving()) {
            Fragment fragmentFindFragmentByTag = discoveryWrapperFragment.getChildFragmentManager().findFragmentByTag("LocationChangeFragment");
            boolean z = this.f41902d;
            if (fragmentFindFragmentByTag == null && z) {
                dagger.a aVar = discoveryWrapperFragment.b2;
                if (aVar == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj2;
                in.swiggy.android.analytics.interfaces.a aVar2 = discoveryWrapperFragment.p1;
                if (aVar2 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) discoveryWrapperFragment.v1()).a();
                Fragment fragmentC = discoveryWrapperFragment.H1().c();
                DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
                in.swiggy.android.discovery.usecases.q qVar = (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null) ? null : kVar.f42242d;
                Map mapG = qVar != null ? p0.g(new Pair("discovery_type", qVar.k().name()), new Pair("collection_type", qVar.g().name()), new Pair("food-page", qVar.s()), new Pair("layout_type", qVar.o().name())) : null;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = discoveryWrapperFragment.c2;
                if (bVar2 == null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar, aVar2, appTypeA, mapG, null, ((in.swiggy.android.discovery.datamanager.c) bVar2).u(), ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).g4() || com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) discoveryWrapperFragment.v1()).a()), 144);
                locationChangeFragmentS.W = new p(discoveryWrapperFragment, 1);
                locationChangeFragmentS.V = new in.swiggy.android.dash.tracking.cards.viewmodels.l(10, discoveryWrapperFragment, locationChangeFragmentS);
                in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, discoveryWrapperFragment.getChildFragmentManager(), "LocationChangeFragment", false);
            } else if (fragmentFindFragmentByTag != null && !z) {
                LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                if (locationChangeFragment != null) {
                    locationChangeFragment.dismissAllowingStateLoss();
                }
            }
        }
        return Unit.f87273a;
    }
}

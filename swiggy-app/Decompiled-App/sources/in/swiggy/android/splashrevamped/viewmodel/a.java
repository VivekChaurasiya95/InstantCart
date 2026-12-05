package in.swiggy.android.splashrevamped.viewmodel;

import android.os.SystemClock;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.bumptech.glide.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.payment.utility.placeorder.e;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.splashcommon.viewmodels.location.base.b;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends b {
    public final Lazy A0;
    public final MutableLiveData C0;
    public final dagger.a E;
    public final dagger.a F;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b G;
    public final in.swiggy.android.differentialapps.b H;
    public final dagger.a I;
    public final in.swiggy.android.splashrevamped.b J;
    public final dagger.a K;
    public in.swiggy.android.splashcommon.b L;
    public dagger.a M;
    public long N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final t R;
    public final t S;
    public long T;
    public long U;
    public final Lazy V;
    public long W;
    public final int X;
    public c Y;
    public j Z;
    public int[] c0;
    public InitialSplashPage p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(dagger.a aVar, IFeatureFlags iFeatureFlags, dagger.a aVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.differentialapps.b bVar2, dagger.a aVar3, in.swiggy.android.splashrevamped.b bVar3, in.swiggy.android.splashcommon.models.a aVar4, dagger.a aVar5) {
        super(aVar, iFeatureFlags);
        aVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar3.getClass();
        bVar3.getClass();
        aVar5.getClass();
        this.E = aVar;
        this.F = aVar2;
        this.G = bVar;
        this.H = bVar2;
        this.I = aVar3;
        this.J = bVar3;
        this.K = aVar5;
        this.N = System.currentTimeMillis();
        this.R = new t();
        this.S = new t();
        this.V = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 8));
        this.X = aVar4.f64517a;
        this.c0 = new int[2];
        this.p0 = InitialSplashPage.Home;
        this.A0 = LazyKt.lazy(new e(11, iFeatureFlags, this));
        this.C0 = new MutableLiveData(Integer.valueOf(in.swiggy.android.splash_revamped.c.start));
    }

    public static final Object Y3(a aVar, SuspendLambda suspendLambda) {
        int i2 = in.swiggy.android.splashcommon.models.e.a(((in.swiggy.android.differentialapps.c) aVar.H).b()).f64529f;
        if (i2 <= 0 || !aVar.O) {
            return Unit.f87273a;
        }
        long j2 = (((long) i2) * 1000) + aVar.N;
        if (j2 <= System.currentTimeMillis()) {
            return Unit.f87273a;
        }
        long jCurrentTimeMillis = j2 - System.currentTimeMillis();
        aVar.T = jCurrentTimeMillis;
        Object objL = n.l(jCurrentTimeMillis, suspendLambda);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    public static final void Z3(a aVar, boolean z) {
        aVar.J.b(SplashInstrumentationEvent.TransitionFromStartToMiddle, p0.g(new Pair("was_page_skeleton_completed", Boolean.valueOf(z)), new Pair("reverse_geocoding_time", Long.valueOf(aVar.W)), new Pair("showing_custom_asset", Boolean.valueOf(aVar.O)), new Pair("extra_wait_time_because_of_asset", Long.valueOf(aVar.T + aVar.U)), new Pair("reverse_geocoding_optimisation", Boolean.valueOf(((in.swiggy.android.swiggylocation.reverseGeocode.a) aVar.E.get()).g())), new Pair("is_location_source_gps", String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.F.get())).f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.n))));
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final boolean U3() {
        return false;
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void W3() {
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void X3() {
        ObservableField observableField = this.f64597h;
        CharSequence charSequence = (CharSequence) observableField.b;
        if (charSequence == null || charSequence.length() == 0) {
            observableField.f(T3().getString(in.swiggy.android.splash_revamped.e.listing_toolbar_default_title));
        }
        if ((d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) c4().get())).a()) && g4().b()) || g4().a()) {
            observableField.f("");
            this.f64598i.f("");
        }
        this.W = System.currentTimeMillis() - this.N;
        SplashInstrumentationEvent splashInstrumentationEvent = SplashInstrumentationEvent.ReverseGeocodingTime;
        in.swiggy.android.splashrevamped.b bVar = this.J;
        bVar.b(splashInstrumentationEvent, p0.c());
        if (!i4()) {
            bVar.e(SplashInstrumentationEvent.TransitionFromStartToMiddle);
        }
        n.w(ViewModelKt.getViewModelScope(this), f.b().R0(), null, new LocationSplashRevampedControllerViewModel$onPostHandleResults$1(this, null), 2);
    }

    public final void a4() {
        n.w(ViewModelKt.getViewModelScope(this), f.b().w2(), null, new LocationSplashRevampedControllerViewModel$dismissSplash$1(this, null), 2);
    }

    public final MutableLiveData b4() {
        return this.C0;
    }

    public final dagger.a c4() {
        dagger.a aVar = this.M;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final c d4() {
        c cVar = this.Y;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.splashcommon.interfaces.a e4() {
        return (in.swiggy.android.splashcommon.interfaces.a) this.V.getF87262a();
    }

    public final int f4() {
        return this.X;
    }

    public final in.swiggy.android.splashcommon.b g4() {
        in.swiggy.android.splashcommon.b bVar = this.L;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("splashRevampUseCase");
        throw null;
    }

    public final in.swiggy.android.splashrevamped.b h4() {
        return this.J;
    }

    public final boolean i4() {
        return ((Boolean) this.A0.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        SplashInstrumentationEvent splashInstrumentationEvent = SplashInstrumentationEvent.ReverseGeocodingTime;
        in.swiggy.android.splashrevamped.b bVar = this.J;
        bVar.e(splashInstrumentationEvent);
        super.init();
        this.N = System.currentTimeMillis();
        g4().f64512d = true;
        if (i4()) {
            ObservableField observableField = this.f64597h;
            String str = (String) observableField.b;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                observableField.f(T3().getString(in.swiggy.android.splash_revamped.e.listing_toolbar_default_title));
            }
            if (i4()) {
                bVar.e(SplashInstrumentationEvent.TransitionFromStartToMiddle);
            }
            this.C0.setValue(Integer.valueOf(in.swiggy.android.splash_revamped.c.middle));
        }
    }

    public final void j4(int[] iArr, InitialSplashPage initialSplashPage) {
        String str;
        iArr.getClass();
        initialSplashPage.getClass();
        SplashInstrumentationEvent splashInstrumentationEvent = SplashInstrumentationEvent.InflatingPreviousFragment;
        switch (in.swiggy.android.splashrevamped.a.f64611a[initialSplashPage.ordinal()]) {
            case 1:
                str = "home";
                break;
            case 2:
                str = "food";
                break;
            case 3:
                str = "discovery";
                break;
            case 4:
                str = "new_scenes";
                break;
            case 5:
                str = "instamart";
                break;
            case 6:
                str = "snacc";
                break;
            case 7:
                str = "scenes";
                break;
            case 8:
                str = "dineout";
                break;
            case 9:
                str = "gifting";
                break;
            default:
                p.j();
                return;
        }
        Map mapB = o0.b(new Pair("behind_page_name", str));
        in.swiggy.android.splashrevamped.b bVar = this.J;
        bVar.b(splashInstrumentationEvent, mapB);
        in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
        h.f62122d = bVar.d(splashInstrumentationEvent);
        this.c0 = iArr;
        this.p0 = initialSplashPage;
        bVar.e(SplashInstrumentationEvent.MiddleToEndState);
        n.w(ViewModelKt.getViewModelScope(this), f.b().R0(), null, new LocationSplashRevampedControllerViewModel$onBehindFragmentLoaded$1(this, null), 2);
    }

    public final void k4() {
        S3().a(S3().s("splash", "splash_time", "-", 9999, "-", p0.i(new Pair("duration_of_event", String.valueOf(this.J.d(SplashInstrumentationEvent.OverallTime))), new Pair("reverse_geocoding_optimisation", String.valueOf(((in.swiggy.android.swiggylocation.reverseGeocode.a) this.E.get()).g())), new Pair("is_location_source_gps", String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.F.get())).f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.n)))));
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.f62124f = Long.valueOf(SystemClock.uptimeMillis());
    }

    public final void l4() {
        if (((in.swiggy.android.discovery.datamanager.c) this.G).q()) {
            n.w(ViewModelKt.getViewModelScope(this), f.b().R0(), null, new LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1(this, null), 2);
        } else {
            n.w(ViewModelKt.getViewModelScope(this), f.b().R0(), null, new LocationSplashRevampedControllerViewModel$initialTransitionCompleted$2(this, null), 2);
        }
    }

    public final void m4() {
        boolean z = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.F.get())).f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.n;
        SplashInstrumentationEvent splashInstrumentationEvent = SplashInstrumentationEvent.MiddleToShimmerState;
        in.swiggy.android.splashrevamped.b bVar = this.J;
        bVar.b(splashInstrumentationEvent, p0.c());
        bVar.b(SplashInstrumentationEvent.OverallTime, p0.g(new Pair("last_state", "last_state_shimmering"), new Pair("reverse_geocoding_optimisation", String.valueOf(((in.swiggy.android.swiggylocation.reverseGeocode.a) this.E.get()).g())), new Pair("is_location_source_gps", String.valueOf(z))));
        k4();
        bVar.e(SplashInstrumentationEvent.ShimmeringState);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1(this, null), 3);
    }

    public final void n4() {
        in.swiggy.android.splashcommon.models.d dVarA = in.swiggy.android.splashcommon.models.e.a(((in.swiggy.android.differentialapps.c) this.H).b());
        S3().a(S3().v(9999, "location-splash", "impression-splash", "-", p0.g(new Pair("asset_type", dVarA.b), new Pair("asset_url", dVarA.f64525a))));
    }
}

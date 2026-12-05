package in.swiggy.android.splashrevamped.fragment;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.n;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.discovery.viewmodels.i;
import in.swiggy.android.splashcommon.models.e;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.splashrevamped.helper.g;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/splashrevamped/fragment/SplashLocationFragmentRevamped;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/splashrevamped/viewmodel/a;", "Lin/swiggy/android/splash_revamped/databinding/d;", "Lin/swiggy/android/splashrevamped/interfaces/a;", "<init>", "()V", "in/swiggy/android/orderdetails/utils/b", "splash-revamped"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SplashLocationFragmentRevamped extends BaseFragment implements in.swiggy.android.splashrevamped.interfaces.a {
    public static final /* synthetic */ int C1 = 0;
    public in.swiggy.android.navigation.a A0;
    public dagger.b A1;
    public SharedPreferences C0;
    public final Lazy c0;
    public dagger.a c1;
    public dagger.a e1;
    public in.swiggy.android.splash_revamped.databinding.a g1;
    public in.swiggy.android.splashcommon.b p0;
    public final Lazy p1;
    public final Lazy x1;
    public dagger.b y1;

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped$onViewCreated$2", f = "SplashLocationFragmentRevamped.kt", l = {135}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64618a;

        public AnonymousClass2(d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return SplashLocationFragmentRevamped.this.new AnonymousClass2(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x0254  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.splashcommon.models.d dVarA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f64618a;
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.splashrevamped.helper.c cVar = (in.swiggy.android.splashrevamped.helper.c) SplashLocationFragmentRevamped.this.x1.getF87262a();
                this.f64618a = 1;
                SplashLocationFragmentRevamped splashLocationFragmentRevamped = cVar.f64633a;
                in.swiggy.android.splashcommon.models.d dVarA2 = e.a(((in.swiggy.android.differentialapps.c) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).H).b());
                long j2 = kotlin.time.l.f87583a.a().f87571a;
                boolean z = dVarA2.f64528e;
                List list = dVarA2.f64530g;
                if (z) {
                    long j3 = dVarA2.f64527d;
                    if (j2 > dVarA2.f64526c || j3 > j2) {
                        cVar.b();
                    } else {
                        int i3 = 0;
                        if (list.isEmpty()) {
                            dVarA = cVar.a(dVarA2);
                        } else {
                            String strName = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).c4().get())).a().name();
                            SharedPreferences sharedPreferences = splashLocationFragmentRevamped.C0;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            strName.getClass();
                            if (!list.isEmpty()) {
                                List list2 = list;
                                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        String strConcat = "dynamic_splash_next_index_".concat(strName);
                                        String strConcat2 = "dynamic_splash_fingerprint_".concat(strName);
                                        String strB0 = CollectionsKt.b0(list2, "||", null, null, new in.swiggy.android.referral.c(23), 30);
                                        int i4 = Intrinsics.e(sharedPreferences.getString(strConcat2, null), strB0) ? sharedPreferences.getInt(strConcat, 0) : 0;
                                        Integer numValueOf = Integer.valueOf(i4);
                                        if (i4 < 0 || i4 >= arrayList.size()) {
                                            numValueOf = null;
                                        }
                                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                        dVarA = (in.swiggy.android.splashcommon.models.d) arrayList.get(iIntValue);
                                        sharedPreferences.edit().putString(strConcat2, strB0).putInt(strConcat, iIntValue + 1).apply();
                                        break;
                                    }
                                    in.swiggy.android.splashcommon.models.d dVar = (in.swiggy.android.splashcommon.models.d) it.next();
                                    dVar.getClass();
                                    in.swiggy.android.splashcommon.models.d dVarA3 = cVar.a(dVar);
                                    if (dVarA3 == null) {
                                        dVarA = null;
                                        break;
                                    }
                                    arrayList.add(dVarA3);
                                }
                            } else {
                                dVarA = null;
                                break;
                            }
                        }
                        if (dVarA == null) {
                            cVar.b();
                        } else {
                            String str = dVarA.b;
                            String str2 = dVarA.f64525a;
                            if (Intrinsics.e(str, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
                                ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).Q = com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).c4().get())).a());
                                j jVar = ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).Z;
                                if (jVar == null) {
                                    Intrinsics.l("dlsImageUrlBuilder");
                                    throw null;
                                }
                                ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.b(splashLocationFragmentRevamped.getF30397e()).g(splashLocationFragmentRevamped).t(j.b(jVar, false, Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).d4()).b.d()), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).d4()).b.c()), false, false, 496).b(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).d4()).b.c(), ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).d4()).b.d(), str2)).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).o()).R(new in.swiggy.android.splashrevamped.helper.b(i3, cVar, splashLocationFragmentRevamped)).P(((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).B);
                            } else if (Intrinsics.e(str, "lottie")) {
                                ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).Q = com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).c4().get())).a());
                                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).d4()).s(), str2)) {
                                    com.airbnb.lottie.d0 d0VarK = n.k(splashLocationFragmentRevamped.getF30397e(), str2);
                                    d0VarK.b(new in.swiggy.android.splashrevamped.helper.a(splashLocationFragmentRevamped));
                                    d0VarK.a(new in.swiggy.android.splashrevamped.helper.a(splashLocationFragmentRevamped, cVar));
                                } else {
                                    cVar.b();
                                }
                            } else {
                                cVar.b();
                            }
                        }
                    }
                } else {
                    cVar.b();
                }
                if (Unit.f87273a == coroutineSingletons) {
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

    public SplashLocationFragmentRevamped() {
        super(in.swiggy.android.splash_revamped.d.fragment_splash_location_new, q.a(in.swiggy.android.splashrevamped.viewmodel.a.class));
        this.c0 = LazyKt.lazy(new b(this, 0));
        this.p1 = LazyKt.lazy(new b(this, 1));
        this.x1 = LazyKt.lazy(new b(this, 2));
    }

    public final in.swiggy.android.splashcommon.b A1() {
        in.swiggy.android.splashcommon.b bVar = this.p0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("splashRevampUseCase");
        throw null;
    }

    public final void B1(boolean z) {
        int i2 = z ? 0 : 8;
        Iterator it = a0.j(Integer.valueOf(in.swiggy.android.splash_revamped.c.start), Integer.valueOf(in.swiggy.android.splash_revamped.c.middle), Integer.valueOf(in.swiggy.android.splash_revamped.c.end), Integer.valueOf(in.swiggy.android.splash_revamped.c.shimmer)).iterator();
        while (it.hasNext()) {
            androidx.constraintlayout.widget.q qVarW = ((in.swiggy.android.splash_revamped.databinding.d) t1()).A.w(((Number) it.next()).intValue());
            if (qVarW != null) {
                qVarW.x(((in.swiggy.android.splash_revamped.databinding.d) t1()).D.getId(), i2);
            }
        }
        ((in.swiggy.android.splash_revamped.databinding.d) t1()).D.setVisibility(i2);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "SplashLocationFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((g) this.p1.getF87262a()).d();
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.android.splashrevamped.viewmodel.a) u1()).h4().b(SplashInstrumentationEvent.Inflation, p0.c());
        ((in.swiggy.android.splash_revamped.databinding.d) t1()).z.setBackgroundColor(requireContext().getColor(((in.swiggy.android.splashrevamped.viewmodel.a) u1()).f4()));
        int i2 = 0;
        if (A1().a()) {
            B1(false);
        }
        int i3 = 1;
        ((in.swiggy.android.splash_revamped.databinding.d) t1()).D.setIMSplashChangesEnabled((com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) v1()).a()) && A1().b()) || A1().a());
        View view2 = ((in.swiggy.android.splash_revamped.databinding.d) t1()).H;
        view2.getClass();
        in.swiggy.android.instamart_widgets.di.b.X(view2, ((in.swiggy.android.splashrevamped.viewmodel.a) u1()).T3().p());
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(null), 3);
        dagger.b bVar = this.A1;
        if (bVar == null) {
            Intrinsics.l("genericLocationSplashServiceInjector");
            throw null;
        }
        Lazy lazy = this.c0;
        bVar.injectMembers((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        in.swiggy.android.splashcommon.navigator.a aVar = new in.swiggy.android.splashcommon.navigator.a((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        aVar.a(viewLifecycleOwner, ((in.swiggy.android.splashrevamped.viewmodel.a) u1()).R3());
        dagger.b bVar2 = this.y1;
        if (bVar2 == null) {
            Intrinsics.l("splashLocationNavigatorInjector");
            throw null;
        }
        bVar2.injectMembers(aVar);
        ((in.swiggy.android.splashrevamped.viewmodel.a) u1()).b4().observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(10, new a(this, i2)));
        ((i) ((in.swiggy.android.splashrevamped.viewmodel.a) u1()).e4()).f().observe(getViewLifecycleOwner(), new m(new a(this, i3)));
    }
}

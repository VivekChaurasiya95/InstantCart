package in.swiggy.android.fragmentservices.impl;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.searchpagecommons.o;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.view.SearchRecyclerView;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.work.impl.model.j implements in.swiggy.android.searchpagecommons.interfaces.a {
    public final in.swiggy.android.permission.b A;
    public j B;
    public ObservableBoolean C;
    public Function0 D;
    public ViewStub E;
    public View F;
    public LottieAnimationView G;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f51574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z2 f51575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f51576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f51577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f51578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.a f51579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commonapp.worker.a f51580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.b f51581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f51582m;
    public dagger.b n;
    public in.swiggy.android.deeplink.c o;
    public in.swiggy.android.feature.search.modular.provider.a p;
    public IFeatureFlags q;
    public Optional r;
    public final Lazy s;
    public in.swiggy.dls.componentkit.snackbar.helpers.e t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(in.swiggy.android.base.services.uicomponent.a aVar) {
        super(aVar);
        aVar.getClass();
        this.f51574e = aVar;
        this.f51575f = null;
        this.s = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 2));
        this.v = true;
        AppCompatActivity appCompatActivityA0 = aVar.a0();
        appCompatActivityA0.getClass();
        this.A = new in.swiggy.android.permission.b(appCompatActivityA0, z.c("android.permission.RECORD_AUDIO"));
        this.D = new in.swiggy.android.food.pmm.g(17);
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void B1() {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.t;
        if (eVar != null) {
            eVar.b();
        }
        this.t = null;
    }

    public final void G(in.swiggy.android.mvvm.base.a aVar, int i2) {
        v vVar;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.f12629a;
        if (mVar instanceof SearchFragment) {
            SearchFragment searchFragment = mVar instanceof SearchFragment ? (SearchFragment) mVar : null;
            if (searchFragment == null || (vVar = (v) searchFragment.u1()) == null) {
                return;
            }
            vVar.T2.f(new Pair(aVar, Integer.valueOf(i2)));
        }
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void G2(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        in.swiggy.android.commonapp.navigator.j jVarJ = J();
        if (jVarJ != null) {
            Object obj = (in.swiggy.android.mvvm.services.m) this.f12629a;
            obj.getClass();
            AppCompatActivity appCompatActivity = obj instanceof AppCompatActivity ? (AppCompatActivity) obj : null;
            if (appCompatActivity != null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                FtuePopupDialog.f2.getClass();
                String str2 = FtuePopupDialog.h2;
                if (supportFragmentManager.findFragmentByTag(str2) == null) {
                    FtuePopupDialog ftuePopupDialogT = in.swiggy.android.commonapp.navigator.a.t(str, i2, list);
                    dagger.b bVar = jVarJ.f31366e;
                    if (bVar == null) {
                        Intrinsics.l("restoWarningPopupMembersInjector");
                        throw null;
                    }
                    bVar.injectMembers(ftuePopupDialogT);
                    in.swiggy.android.dodineoutwidgets.di.a.M(ftuePopupDialogT, supportFragmentManager, str2, true);
                }
            }
        }
    }

    public final boolean H(boolean z) {
        ViewStub viewStub;
        SearchRecyclerView searchRecyclerView;
        if (this.G != null && this.F != null) {
            return true;
        }
        z2 z2Var = this.f51575f;
        View rootView = (z2Var == null || (searchRecyclerView = (SearchRecyclerView) z2Var.f40674a) == null) ? null : searchRecyclerView.getRootView();
        z2 z2Var2 = this.f51575f;
        if (z2Var2 == null || (viewStub = (ViewStub) z2Var2.f40685m) == null) {
            viewStub = this.E;
        }
        this.E = viewStub;
        if (!z) {
            this.F = rootView != null ? rootView.findViewById(in.swiggy.android.commonapp.h.controller_root_lottie_container) : null;
        } else if (this.F == null) {
            if (viewStub != null) {
                try {
                    this.F = viewStub.inflate();
                } catch (IllegalStateException unused) {
                    this.F = rootView != null ? rootView.findViewById(in.swiggy.android.commonapp.h.controller_root_lottie_container) : null;
                }
            }
            if (this.F == null) {
                this.F = rootView != null ? rootView.findViewById(in.swiggy.android.commonapp.h.controller_root_lottie_container) : null;
            }
        }
        if (this.G == null) {
            View view = this.F;
            this.G = view != null ? (LottieAnimationView) view.findViewById(in.swiggy.android.commonapp.h.controller_root_lottie) : null;
        }
        return (this.G == null || this.F == null) ? false : true;
    }

    public final in.swiggy.android.mvvm.services.k I() {
        in.swiggy.android.mvvm.services.k kVar = this.f51578i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.android.commonapp.navigator.j J() {
        return (in.swiggy.android.commonapp.navigator.j) this.s.getF87262a();
    }

    public final SearchEntryPoint K() {
        v vVar;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.f12629a;
        SearchFragment searchFragment = mVar instanceof SearchFragment ? (SearchFragment) mVar : null;
        if (searchFragment == null || (vVar = (v) searchFragment.u1()) == null) {
            return null;
        }
        return vVar.E4();
    }

    public final void M() {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        View view2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator interpolator;
        if (this.y || !this.z) {
            return;
        }
        z2 z2Var = this.f51575f;
        View view3 = z2Var != null ? (View) z2Var.f40677e : null;
        int height = view3 != null ? view3.getHeight() : 0;
        this.y = true;
        z2 z2Var2 = this.f51575f;
        if (z2Var2 != null && (view2 = (View) z2Var2.f40677e) != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate2.translationY(-height)) != null && (duration2 = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration2.withEndAction(new g(this, 0))) != null && (interpolator = viewPropertyAnimatorWithEndAction.setInterpolator(new AccelerateInterpolator())) != null) {
            interpolator.start();
        }
        z2 z2Var3 = this.f51575f;
        if (z2Var3 == null || (view = (View) z2Var3.f40676d) == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(300L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.start();
    }

    public final void N(String str, ArrayList arrayList) {
        z2 z2Var;
        SearchQueryHintLayout searchQueryHintLayout;
        DLSLottieAnimationView dLSLottieAnimationView;
        if (arrayList.isEmpty()) {
            return;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f51577h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).L() || (z2Var = this.f51575f) == null || (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) == null) {
            return;
        }
        boolean z = false;
        if (z2Var != null && (dLSLottieAnimationView = (DLSLottieAnimationView) z2Var.f40683k) != null && dLSLottieAnimationView.getVisibility() == 8) {
            z = true;
        }
        searchQueryHintLayout.n(str, arrayList, !z);
    }

    public final void O(String str, ArrayList arrayList) {
        LifecycleCoroutineScope lifecycleScope;
        if (arrayList.isEmpty()) {
            return;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f51577h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).L()) {
            return;
        }
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.f12629a;
        SearchFragment searchFragment = mVar instanceof SearchFragment ? (SearchFragment) mVar : null;
        if (searchFragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(searchFragment)) == null) {
            return;
        }
        n.w(lifecycleScope, null, null, new SearchControllerComponentService$startSearchBarHintAnimationWithDelay$1(this, arrayList, str, null), 3);
    }

    public final void P(boolean z, in.swiggy.android.searchkit.d dVar) {
        View view;
        FrameLayout frameLayout;
        dVar.getClass();
        if (dVar.equals(in.swiggy.android.searchkit.b.f63579a)) {
            z2 z2Var = this.f51575f;
            view = z2Var != null ? (View) z2Var.f40681i : null;
        } else {
            if (dVar.equals(in.swiggy.android.searchkit.c.f63580a)) {
                z2 z2Var2 = this.f51575f;
                if (z2Var2 != null) {
                    view = (View) z2Var2.f40682j;
                }
            } else if (!dVar.equals(in.swiggy.android.searchkit.a.f63578a)) {
                p.j();
                return;
            }
        }
        if (view != null) {
            Resources resources = view.getResources();
            int dimensionPixelSize = resources != null ? resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_94dp) : 0;
            if (z) {
                view.setVisibility(0);
                view.setTranslationY(dimensionPixelSize);
                com.swiggy.gandalf.widgets.v2.h.g(view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 10)).setDuration(300L);
            } else {
                com.swiggy.gandalf.widgets.v2.h.g(view.animate().translationY(dimensionPixelSize)).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 9)).setDuration(300L);
            }
            z2 z2Var3 = this.f51575f;
            if (z2Var3 == null || (frameLayout = (FrameLayout) z2Var3.n) == null) {
                return;
            }
            int iN = I().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i2 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : iN;
            if (!z) {
                dimensionPixelSize = iN;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, dimensionPixelSize);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(frameLayout, 10));
            valueAnimatorOfInt.start();
        }
    }

    public final void R(boolean z) {
        boolean zE;
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.f12629a;
        SearchFragment searchFragment = mVar instanceof SearchFragment ? (SearchFragment) mVar : null;
        if (searchFragment == null || searchFragment.getView() == null) {
            return;
        }
        v vVar = (v) searchFragment.u1();
        in.swiggy.android.searchlanding.pmm.b bVarU4 = vVar.U4();
        if (z) {
            in.swiggy.android.feature.search.n nVar = bVarU4.q;
            zE = Intrinsics.e(nVar != null ? (Boolean) nVar.invoke() : null, Boolean.TRUE);
        } else {
            zE = true;
        }
        boolean z2 = false;
        if (zE && bVarU4.o) {
            if (z ? Intrinsics.e(vVar.f5().f50488a, in.swiggy.android.searchkit.j.f63590c) : true) {
                z2 = true;
            }
        }
        if (z2) {
            ((in.swiggy.android.searchlanding.helper.d) searchFragment.s2.getF87262a()).a(z);
            o oVarD5 = ((v) searchFragment.u1()).d5();
            oVarD5.E0 = z;
            oVarD5.B();
            v vVar2 = (v) searchFragment.u1();
            if (z) {
                io.ktor.client.plugins.api.c cVar = vVar2.J2;
                String str = vVar2.U4().r;
                ObservableField observableField = (ObservableField) cVar.b;
                if (str == null) {
                    str = "#F0F0F5";
                }
                observableField.f(str);
                cVar.Z();
            } else if (vVar2.o5()) {
                vVar2.p4();
            } else {
                io.ktor.client.plugins.api.c cVar2 = vVar2.J2;
                ObservableField observableField2 = (ObservableField) cVar2.b;
                if (!Intrinsics.e(observableField2.b, "#000000")) {
                    observableField2.f("#ffffffff");
                    ((ObservableBoolean) cVar2.f85984d).f(true);
                    cVar2.Z();
                }
            }
            ((v) searchFragment.u1()).c5().M().N.f(200L);
        }
    }

    public final void S(boolean z) {
        z2 z2Var = this.f51575f;
        if (z2Var != null) {
            Lazy lazy = (Lazy) z2Var.o;
            if (z) {
                List list = (List) lazy.getF87262a();
                ArrayList<View> arrayList = new ArrayList();
                for (Object obj : list) {
                    View view = (View) obj;
                    if (view == null || view.getVisibility() != 0) {
                        arrayList.add(obj);
                    }
                }
                for (View view2 : arrayList) {
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                return;
            }
            List list2 = (List) lazy.getF87262a();
            ArrayList<View> arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                View view3 = (View) obj2;
                if (view3 != null && view3.getVisibility() == 0) {
                    arrayList2.add(obj2);
                }
            }
            for (View view4 : arrayList2) {
                if (view4 != null) {
                    view4.setVisibility(8);
                }
            }
        }
    }

    @Override // in.swiggy.android.searchkit.f
    public final List d() {
        String name;
        Object objB;
        try {
            InputStream inputStreamOpen = ((in.swiggy.android.mvvm.services.m) this.f12629a).getActivity().getResources().getAssets().open("emoji_db.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                bufferedReader.close();
                r rVar = t.f32023a;
                if (StringsKt.T(strS)) {
                    objB = null;
                } else {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(strS, new kotlinx.serialization.internal.e(in.swiggy.android.searchkit.exploretab.c.Companion.serializer(), 0));
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                        objB = null;
                    }
                }
                return (List) objB;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    com.facebook.appevents.c.j(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            if (l.class.isAnonymousClass()) {
                name = l.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = l.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return null;
        }
    }

    @Override // in.swiggy.android.searchcommons.interfaces.a
    public final boolean l() {
        return this.v;
    }

    @Override // in.swiggy.android.searchcommons.interfaces.a
    public final void n(String str, BusinessLine businessLine, Function0 function0) {
        str.getClass();
        businessLine.getClass();
        in.swiggy.android.commonapp.navigator.j jVarJ = J();
        if (jVarJ != null) {
            in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.f12629a;
            mVar.getClass();
            if (this.p == null) {
                Intrinsics.l("modularSearchDataProvider");
                throw null;
            }
            SearchControllerComponentService$openVoiceSearchHalfCard$1 searchControllerComponentService$openVoiceSearchHalfCard$1 = new SearchControllerComponentService$openVoiceSearchHalfCard$1(2, this, l.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0);
            in.swiggy.android.permission.b bVar = this.A;
            bVar.getClass();
            Activity activity = mVar.getActivity();
            activity.getClass();
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            in.swiggy.android.mvvm.services.k kVar = jVarJ.f31363a;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar = jVarJ.b;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            SharedPreferences sharedPreferences = jVarJ.f31365d;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            in.swiggy.android.commons.utils.a aVar2 = jVarJ.f31364c;
            if (aVar2 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            b2 b2Var = new b2(appCompatActivity, kVar, aVar, str, sharedPreferences, ((in.swiggy.android.dependencyconfig.d) aVar2).a(), (Function2) searchControllerComponentService$openVoiceSearchHalfCard$1, businessLine, function0, false, (j9) null, 3584);
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) b2Var.f20061c).getClass();
            Activity activity2 = mVar.getActivity();
            activity2.getClass();
            com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(activity2, bVar);
            if (fVar.z()) {
                b2Var.d();
                return;
            }
            SharedPreferences sharedPreferences2 = jVarJ.f31365d;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            if (Boolean.valueOf(sharedPreferences2.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                b2Var.b(fVar);
            } else {
                b2Var.c(fVar);
            }
        }
    }

    @Override // in.swiggy.android.searchcommons.interfaces.a
    public final void q(in.swiggy.dls.componentkit.searchbar.hint.b bVar) {
        SearchQueryHintLayout searchQueryHintLayout;
        bVar.getClass();
        z2 z2Var = this.f51575f;
        if (z2Var == null || (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) == null) {
            return;
        }
        searchQueryHintLayout.setDataModel(bVar);
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void t3(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        View rootView;
        z2 z2Var = this.f51575f;
        if (z2Var == null || (rootView = ((ViewGroup) z2Var.b).getRootView()) == null) {
            return;
        }
        in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(rootView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
        this.t = eVarE;
        eVarE.c();
    }
}

package in.swiggy.android.dinersone.ui.scenes;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.i0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.interfaces.g;
import in.swiggy.android.clusterwidget.masthead.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dash.timeline.list.viewModel.f;
import in.swiggy.android.databinding.e0;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.lottieloader.k;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.interfaces.v;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.services.i;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.DineoutScenesToolbar;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.searchbar.DineoutScenesSearchBarItem;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/dinersone/ui/scenes/DineoutScenesFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dinersone/viewmodel/scenes/i;", "Lin/swiggy/android/databinding/e0;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/g;", "Lin/swiggy/android/discovery/interfaces/b;", "Lin/swiggy/android/mndutils/interfaces/v;", "Lin/swiggy/android/bottombar/interfaces/d;", "<init>", "()V", "in/swiggy/android/discovery/viewmodels/l", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutScenesFragment extends BaseFragment implements e, g, in.swiggy.android.discovery.interfaces.b, v, in.swiggy.android.bottombar.interfaces.d {
    public static final /* synthetic */ int C1 = 0;
    public Bundle A0;
    public final androidx.activity.compose.internal.b A1;
    public x4 C0;
    public i c0;
    public dagger.a c1;
    public k e1;
    public d0 g1;
    public t p0;
    public IFeatureFlags p1;
    public dagger.a x1;
    public final Lazy y1;

    public DineoutScenesFragment() {
        super(in.swiggy.android.t.fragment_dineout_scenes, q.a(in.swiggy.android.dinersone.viewmodel.scenes.i.class));
        this.y1 = LazyKt.lazy(new f(24));
        this.A1 = new androidx.activity.compose.internal.b(this, 5);
    }

    public final boolean A1(IFeatureFlags iFeatureFlags, String str) {
        long jLongValue;
        Object failure;
        Long l2;
        if (str.length() == 0 || str.equals("0") || !j.O(iFeatureFlags.getValue("and_do_scenes_onboarding_enabled"), false)) {
            return false;
        }
        try {
            dagger.a aVar = this.c1;
            Object obj = null;
            if (aVar == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            String string = ((SharedPreferences) aVar.get()).getString("LAST_SAVED_USER_ID", "");
            try {
                kotlin.k kVar = Result.b;
                failure = string != null ? in.swiggy.android.tejas.commons.utils.a.a().a(string, HashMap.class) : null;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (!(failure instanceof Result.Failure)) {
                obj = failure;
            }
            HashMap map = (HashMap) obj;
            if (map != null && (l2 = (Long) map.getOrDefault(str, 0L)) != null) {
                jLongValue = l2.longValue();
            }
            return jLongValue != 0 || System.currentTimeMillis() - jLongValue > 1296000000;
        } catch (Exception e2) {
            w.l("DineoutScenesFragment", e2);
        }
        jLongValue = 0;
        if (jLongValue != 0) {
            return true;
        }
    }

    public final void B1() {
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).r4()).t();
        IFeatureFlags iFeatureFlags = this.p1;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        strT.getClass();
        if (!A1(iFeatureFlags, strT) || !((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).r4()).T() || Intrinsics.e(((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).j4(), Boolean.TRUE)) {
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).G4();
            if (((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).V3() || !((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).f4().isEmpty()) {
                return;
            }
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).A4();
            return;
        }
        getChildFragmentManager().setFragmentResultListener("ScenesOnboardingDialogFragmentResult", getViewLifecycleOwner(), new n(this, 4));
        in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
        String strJ = ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).j();
        BusinessLine businessLineC = ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).a4().c();
        dVar.getClass();
        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.d.A(businessLineC, strJ), getChildFragmentManager(), "ScenesOnboardingDialogFragment", false);
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        if (z) {
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).B4();
        }
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).i4().a(str);
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return BusinessLine.Invalid;
    }

    @Override // in.swiggy.android.mndutils.interfaces.v
    public final void n0(String str) {
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).B4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        i0 onBackPressedDispatcher;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(this.A1, this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.A0 = getArguments();
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).r4()).T();
        boolean zV4 = ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).v4();
        boolean zBooleanValue = ((Boolean) this.y1.getF87262a()).booleanValue();
        if (zT && zV4 && !zBooleanValue) {
            Object obj = aVar.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).e(getActivity(), ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).j());
        }
        dagger.a aVar2 = this.c1;
        if (aVar2 == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (((SharedPreferences) aVar2.get()).getBoolean("home_screen_refresh_flag", false)) {
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).A4();
            dagger.a aVar3 = this.c1;
            if (aVar3 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Object obj2 = aVar3.get();
            obj2.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
            editorEdit.putBoolean("home_screen_refresh_flag", false);
            editorEdit.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [in.swiggy.android.dinersone.ui.scenes.c] */
    /* JADX WARN: Type inference failed for: r0v33, types: [in.swiggy.android.dinersone.ui.scenes.b] */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).R3();
        super.onViewCreated(view, bundle);
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).r4()).T();
        boolean zV4 = ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).v4();
        boolean zBooleanValue = ((Boolean) this.y1.getF87262a()).booleanValue();
        if (zT && zV4 && !zBooleanValue) {
            Object obj = aVar.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).c();
        }
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).H4();
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).U3(this.A0);
        ((e0) t1()).Z(((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).Z3());
        boolean z = false;
        z = false;
        ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).Z3().R3().observe(getViewLifecycleOwner(), new l(7, new a(this, z ? 1 : 0)));
        d0 d0Var = this.g1;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zW = s.w(d0.f(d0Var, ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).j(), BusinessLine.Events, null, 4));
        FragmentActivity activity = getActivity();
        g0 g0Var = activity instanceof g0 ? (g0) activity : null;
        if (g0Var != null) {
            g0Var.a(zW ? -16777216 : -1, zW);
        }
        x4 x4Var = this.C0;
        if (x4Var == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVarX3 = ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).X3();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w4 w4Var = new w4(x4Var, aVarX3, viewLifecycleOwner);
        w4Var.b(((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).g4());
        w4Var.d(((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).W3().f());
        w4Var.e(((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).b4());
        DineoutScenesToolbar dineoutScenesToolbar = ((e0) t1()).N;
        dineoutScenesToolbar.getClass();
        DineoutScenesSearchBarItem dineoutScenesSearchBarItem = ((e0) t1()).G;
        dineoutScenesSearchBarItem.getClass();
        i iVar = new i(dineoutScenesToolbar, dineoutScenesSearchBarItem);
        this.c0 = iVar;
        final int i2 = 1;
        iVar.c(new Function0(this) { // from class: in.swiggy.android.dinersone.ui.scenes.c
            public final /* synthetic */ DineoutScenesFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                DineoutScenesFragment dineoutScenesFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = DineoutScenesFragment.C1;
                        return new d(dineoutScenesFragment, 0);
                    default:
                        int i5 = DineoutScenesFragment.C1;
                        FragmentActivity activity2 = dineoutScenesFragment.getActivity();
                        if (activity2 != null) {
                            activity2.finish();
                        }
                        return Unit.f87273a;
                }
            }
        });
        final int i3 = 2;
        iVar.d(new View.OnClickListener(this) { // from class: in.swiggy.android.dinersone.ui.scenes.b
            public final /* synthetic */ DineoutScenesFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                DineoutScenesFragment dineoutScenesFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-filter-tag");
                        if (viewFindViewWithTag != null) {
                            viewFindViewWithTag.performClick();
                        }
                        break;
                    case 1:
                        int i6 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag2 = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-search-tag");
                        if (viewFindViewWithTag2 != null) {
                            viewFindViewWithTag2.performClick();
                        }
                        break;
                    default:
                        int i7 = DineoutScenesFragment.C1;
                        ((in.swiggy.android.discovery.viewmodels.n) ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).l3.getF87262a()).S3();
                        break;
                }
            }
        });
        ((e0) t1()).N.post(new in.swiggy.android.commonsui.swipeslider.e(iVar, 5));
        in.swiggy.android.dinersone.viewmodel.scenes.i iVar2 = (in.swiggy.android.dinersone.viewmodel.scenes.i) u1();
        x4 x4Var2 = this.C0;
        if (x4Var2 == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        iVar2.D4(x4Var2.b());
        View view2 = ((e0) t1()).B;
        final int i4 = z ? 1 : 0;
        view2.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dinersone.ui.scenes.b
            public final /* synthetic */ DineoutScenesFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5 = i4;
                DineoutScenesFragment dineoutScenesFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-filter-tag");
                        if (viewFindViewWithTag != null) {
                            viewFindViewWithTag.performClick();
                        }
                        break;
                    case 1:
                        int i7 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag2 = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-search-tag");
                        if (viewFindViewWithTag2 != null) {
                            viewFindViewWithTag2.performClick();
                        }
                        break;
                    default:
                        int i8 = DineoutScenesFragment.C1;
                        ((in.swiggy.android.discovery.viewmodels.n) ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).l3.getF87262a()).S3();
                        break;
                }
            }
        });
        int[] iArr = {-1, -1};
        if (((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).p4().f64514f) {
            FragmentActivity activity2 = getActivity();
            HomeActivity homeActivity = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
            if (homeActivity != null) {
                homeActivity.G1(iArr, InitialSplashPage.NewScenes);
            }
        }
        ((e0) t1()).I.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dinersone.ui.scenes.b
            public final /* synthetic */ DineoutScenesFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5 = i2;
                DineoutScenesFragment dineoutScenesFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-filter-tag");
                        if (viewFindViewWithTag != null) {
                            viewFindViewWithTag.performClick();
                        }
                        break;
                    case 1:
                        int i7 = DineoutScenesFragment.C1;
                        View viewFindViewWithTag2 = ((e0) dineoutScenesFragment.t1()).J.findViewWithTag("dineout-scenes-search-tag");
                        if (viewFindViewWithTag2 != null) {
                            viewFindViewWithTag2.performClick();
                        }
                        break;
                    default:
                        int i8 = DineoutScenesFragment.C1;
                        ((in.swiggy.android.discovery.viewmodels.n) ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).l3.getF87262a()).S3();
                        break;
                }
            }
        });
        ((e0) t1()).L.setReduceFling(true);
        if (((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).o4()) {
            ScreenName screenName = ScreenName.SCENES_THEME_LANDING;
            k kVar = this.e1;
            if (kVar == null) {
                Intrinsics.l("lottieLoaderFactory");
                throw null;
            }
            final int i5 = z ? 1 : 0;
            in.swiggy.android.mvvm.base.a aVarA = kVar.a(screenName, 0, new Function0(this) { // from class: in.swiggy.android.dinersone.ui.scenes.c
                public final /* synthetic */ DineoutScenesFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    DineoutScenesFragment dineoutScenesFragment = this.b;
                    switch (i6) {
                        case 0:
                            int i7 = DineoutScenesFragment.C1;
                            return new d(dineoutScenesFragment, 0);
                        default:
                            int i8 = DineoutScenesFragment.C1;
                            FragmentActivity activity3 = dineoutScenesFragment.getActivity();
                            if (activity3 != null) {
                                activity3.finish();
                            }
                            return Unit.f87273a;
                    }
                }
            });
            in.swiggy.android.dinersone.viewmodel.scenes.i iVar3 = (in.swiggy.android.dinersone.viewmodel.scenes.i) u1();
            IFeatureFlags iFeatureFlags = this.p1;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).r4()).t();
            strT.getClass();
            iVar3.z4(A1(iFeatureFlags, strT));
            if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVarA;
                lVar.init();
                FragmentActivity activity3 = getActivity();
                in.swiggy.android.commoninterfaces.g gVar = activity3 instanceof in.swiggy.android.commoninterfaces.g ? (in.swiggy.android.commoninterfaces.g) activity3 : null;
                if (gVar != null) {
                    ((HomeActivity) gVar).v1().s.f(false);
                }
                lVar.R3().z(new m(i3, lVar, this));
                e0 e0Var = (e0) t1();
                e0Var.a0(lVar);
                e0Var.A.j();
            } else {
                ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).m4().f(true);
                FrameLayout frameLayout = ((e0) t1()).x;
                frameLayout.getClass();
                androidx.work.impl.utils.a.f(frameLayout, false);
                B1();
            }
        } else {
            FrameLayout frameLayout2 = ((e0) t1()).x;
            frameLayout2.getClass();
            androidx.work.impl.utils.a.f(frameLayout2, false);
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) u1()).m4().f(true);
            B1();
        }
        in.swiggy.android.dinersone.viewmodel.scenes.i iVar4 = (in.swiggy.android.dinersone.viewmodel.scenes.i) u1();
        t tVar = this.p0;
        if (tVar != null && ((o) tVar).D(BusinessLine.Dineout) == L1BottomBarState.Activated) {
            z = true;
        }
        iVar4.E4(z);
    }

    @Override // in.swiggy.android.apputils.interfaces.g
    public final void z() {
        AddressSelectorItem addressBarView = ((e0) t1()).N.getAddressBarView();
        if (addressBarView != null) {
            addressBarView.setAlpha(1.0f);
        }
    }
}

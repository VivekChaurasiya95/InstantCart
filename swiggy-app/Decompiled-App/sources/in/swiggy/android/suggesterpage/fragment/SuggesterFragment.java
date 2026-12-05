package in.swiggy.android.suggesterpage.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.f2;
import androidx.camera.core.imagecapture.k;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.arch.f;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.food.pmm.g;
import in.swiggy.android.partialcart.o;
import in.swiggy.android.partialcart.y;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/suggesterpage/fragment/SuggesterFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/suggesterpage/viewmodel/d;", "Lin/swiggy/android/suggesterpage/databinding/b;", "Lin/swiggy/android/base/services/uicomponent/a;", "Lin/swiggy/android/foodcart/c;", "Lin/swiggy/android/commonsui/ui/arch/f;", "Lin/swiggy/android/foodcart/partialcart/f;", "Lin/swiggy/android/dishkit/interfaces/a;", "<init>", "()V", "in/swiggy/android/discovery/b", "suggesterpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuggesterFragment extends BaseFragment implements in.swiggy.android.base.services.uicomponent.a, in.swiggy.android.foodcart.c, f, in.swiggy.android.foodcart.partialcart.f, in.swiggy.android.dishkit.interfaces.a {
    public static final /* synthetic */ int c2 = 0;
    public in.swiggy.android.repositories.cart.interfaces.f A0;
    public i A1;
    public IFoodCartMetadataService C0;
    public j C1;
    public y T1;
    public k U1;
    public in.swiggy.android.foodcart.partialcart.a V1;
    public final h1 W1;
    public f2 X1;
    public in.swiggy.android.notificationkit.utils.j Y1;
    public final a Z1;
    public int a2;
    public final int b2;
    public in.swiggy.android.navigation.a c0;
    public ICartPageLifecycleObserver c1;
    public in.swiggy.android.commoninterfaces.d e1;
    public in.swiggy.android.repositories.interfaces.b g1;
    public in.swiggy.android.repositories.cart.interfaces.c p0;
    public dagger.a p1;
    public in.swiggy.android.dish.impl.a x1;
    public o y1;

    public SuggesterFragment() {
        super(in.swiggy.android.suggesterpage.c.fragment_suggester, q.a(in.swiggy.android.suggesterpage.viewmodel.d.class));
        this.W1 = t.p(null);
        this.Z1 = new a(this, 1);
        this.b2 = in.swiggy.android.commonsui.ui.f.white100;
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m
    public final void C(Intent intent, int i2) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivityForResult(intent, i2);
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        dagger.a aVar = this.p1;
        if (aVar == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, (in.swiggy.android.commonsFeature.interfaces.a) obj, false, map, requestContextMetadata, function0, null, null, listingMenuItem.getAddButtonConfiguration(), analyticsData2, z, null, null, 232848), getChildFragmentManager(), "MenuItemDetailsBottomSheetV4Fragment", false);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.Z1;
    }

    @Override // in.swiggy.android.foodcart.c
    public final void M() {
        y yVar = this.T1;
        if (yVar != null) {
            yVar.b();
            return;
        }
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
        if (dVar.A.isInitialized()) {
            dVar.U3().f61693g.c();
        }
        in.swiggy.android.suggesterpage.viewmodel.d dVar2 = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
        if (dVar2.A.isInitialized()) {
            dVar2.U3().h();
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void T0(boolean z) {
        y yVar = this.T1;
        if (yVar != null) {
            yVar.j(z);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        y yVar = this.T1;
        if (yVar != null) {
            yVar.l(i2, changeWebViewHeightType, function0);
        } else {
            function0.invoke();
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            return (AppCompatActivity) activity;
        }
        return null;
    }

    @Override // in.swiggy.android.foodcart.c
    public final void c1(String str) {
        str.getClass();
        if (str.equalsIgnoreCase("QUICK_CHECKOUT") || x.p(str, "QUICK_CHECKOUT", false)) {
            M();
            in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
            if (dVar.A.isInitialized()) {
                dVar.U3().h();
            }
            FragmentActivity activity = dVar.f64693d.f64682a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void d(String str) {
        str.getClass();
        y yVar = this.T1;
        if (yVar != null) {
            yVar.k(str);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return getActivity();
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final FragmentManager getSupportFragmentManager() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getSupportFragmentManager();
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        return null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "SuggesterFragment";
    }

    @Override // in.swiggy.android.foodcart.c
    public final void l0() {
        y yVar = this.T1;
        if (yVar != null) {
            yVar.i();
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void l1() {
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        y yVar = this.T1;
        return yVar != null && yVar.c();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!(context instanceof FragmentActivity)) {
                activity = null;
            }
            if (activity != null) {
                this.a2 = in.swiggy.android.widget.grid.rxcards.view.di.b.A(activity.getColor(this.b2), activity);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.suggesterpage.viewmodel.d) u1()).f64695f).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        f2 f2Var = this.X1;
        if (f2Var != null) {
            f2Var.m0();
        }
        this.X1 = null;
        in.swiggy.android.notificationkit.utils.j jVar = this.Y1;
        if (jVar != null) {
            jVar.l();
        }
        this.Y1 = null;
        in.swiggy.android.foodcart.partialcart.a aVar = this.V1;
        if (aVar != null) {
            aVar.d();
        }
        this.V1 = null;
        k kVar = this.U1;
        if (kVar != null) {
            kVar.p();
        }
        this.U1 = null;
        y yVar = this.T1;
        if (yVar != null) {
            yVar.a(false);
        }
        this.T1 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.A(this.a2, activity);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
        dVar.y = false;
        if (dVar.X3()) {
            in.swiggy.android.widget.griddishfirst.view.di.a.f73099a = false;
        }
        super.onPause();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
        dVar.y = true;
        if (dVar.X3()) {
            in.swiggy.android.widget.griddishfirst.view.di.a.f73099a = true;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.dish.impl.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("dishClickNavigationService");
            throw null;
        }
        aVar.b.observe(getViewLifecycleOwner(), new m(new a(this, 2)));
        if (((in.swiggy.android.suggesterpage.viewmodel.d) u1()).X3()) {
            in.swiggy.android.partialcart.m mVarU3 = ((in.swiggy.android.suggesterpage.viewmodel.d) u1()).U3();
            final int i2 = 0;
            y yVar = new y(new a(this, i2), new SuggesterFragment$bindPartialWebCart$2(0, u1(), in.swiggy.android.suggesterpage.viewmodel.d.class, "currentAipQuickCheckoutBridgeUpdate", "currentAipQuickCheckoutBridgeUpdate()Lin/swiggy/android/partialcart/QuickCheckoutBridgeUpdate;", 0), new Function0(this) { // from class: in.swiggy.android.suggesterpage.fragment.b
                public final /* synthetic */ SuggesterFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    SuggesterFragment suggesterFragment = this.b;
                    switch (i3) {
                        case 0:
                            int i4 = SuggesterFragment.c2;
                            in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            if (dVar.A.isInitialized()) {
                                dVar.U3().f61693g.c();
                            }
                            in.swiggy.android.suggesterpage.viewmodel.d dVar2 = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            if (dVar2.A.isInitialized()) {
                                dVar2.U3().h();
                            }
                            return Unit.f87273a;
                        default:
                            int i5 = SuggesterFragment.c2;
                            return Integer.valueOf(suggesterFragment.getResources().getDisplayMetrics().widthPixels);
                    }
                }
            });
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            yVar.g(viewLifecycleOwner, mVarU3.b, mVarU3.f61690d, mVarU3.f61692f);
            this.T1 = yVar;
            RecyclerView recyclerView = ((in.swiggy.android.suggesterpage.databinding.b) t1()).B;
            recyclerView.getClass();
            View view2 = ((in.swiggy.android.suggesterpage.databinding.b) t1()).x;
            view2.getClass();
            k kVar = new k(recyclerView, view2);
            kVar.h();
            this.U1 = kVar;
            in.swiggy.android.partialcart.m mVarU4 = ((in.swiggy.android.suggesterpage.viewmodel.d) u1()).U3();
            DLSLottieAnimationView dLSLottieAnimationView = ((in.swiggy.android.suggesterpage.databinding.b) t1()).A;
            dLSLottieAnimationView.getClass();
            ImageView imageView = ((in.swiggy.android.suggesterpage.databinding.b) t1()).z;
            imageView.getClass();
            in.swiggy.android.partialcart.q qVar = mVarU4.f61693g;
            ObservableBoolean observableBoolean = qVar.f61703f;
            ObservableField observableField = qVar.f61704g;
            ObservableBoolean observableBoolean2 = qVar.f61705h;
            ObservableField observableField2 = qVar.f61706i;
            i iVar = this.A1;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            j jVar = this.C1;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            final int i3 = 1;
            int i4 = 3;
            in.swiggy.android.foodcart.partialcart.a aVar2 = new in.swiggy.android.foodcart.partialcart.a(dLSLottieAnimationView, imageView, observableBoolean, observableField, observableBoolean2, observableField2, iVar, jVar, new Function0(this) { // from class: in.swiggy.android.suggesterpage.fragment.b
                public final /* synthetic */ SuggesterFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    SuggesterFragment suggesterFragment = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = SuggesterFragment.c2;
                            in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            if (dVar.A.isInitialized()) {
                                dVar.U3().f61693g.c();
                            }
                            in.swiggy.android.suggesterpage.viewmodel.d dVar2 = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            if (dVar2.A.isInitialized()) {
                                dVar2.U3().h();
                            }
                            return Unit.f87273a;
                        default:
                            int i7 = SuggesterFragment.c2;
                            return Integer.valueOf(suggesterFragment.getResources().getDisplayMetrics().widthPixels);
                    }
                }
            }, new SuggesterFragment$bindSavingsReinforcement$2(0, u1(), in.swiggy.android.suggesterpage.viewmodel.d.class, "hidePartialCartFirstItemLottie", "hidePartialCartFirstItemLottie()V", 0), new g(3));
            aVar2.a();
            this.V1 = aVar2;
            ComposeView composeView = ((in.swiggy.android.suggesterpage.databinding.b) t1()).w;
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.suggesterpage.fragment.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i5 = SuggesterFragment.c2;
                    i0 i0Var = (i0) mVar;
                    if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        in.swiggy.android.composer.feature.restaurantclosing.b bVar = (in.swiggy.android.composer.feature.restaurantclosing.b) ((w2) this.f64679a.W1).getValue();
                        if (bVar == null) {
                            i0Var.j0(-1331577806);
                        } else {
                            i0Var.j0(-1331577805);
                            in.swiggy.android.composer.feature.restaurantclosing.a.a(bVar, null, i0Var, 0, 2);
                        }
                        i0Var.s(false);
                    } else {
                        i0Var.c0();
                    }
                    return Unit.f87273a;
                }
            }, true, 1159514294));
            final View view3 = ((in.swiggy.android.suggesterpage.databinding.b) t1()).x;
            view3.getClass();
            o oVar = this.y1;
            if (oVar == null) {
                Intrinsics.l("aipRestaurantClosingPillCoordinator");
                throw null;
            }
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            String scopeValue = MroCartScope.AIP.getScopeValue();
            ConstraintLayout constraintLayout = ((in.swiggy.android.suggesterpage.databinding.b) t1()).F;
            constraintLayout.getClass();
            ComposeView composeView2 = ((in.swiggy.android.suggesterpage.databinding.b) t1()).w;
            composeView2.getClass();
            f2 f2Var = new f2(oVar, viewLifecycleOwner2, scopeValue, constraintLayout, composeView2, new Function0(this) { // from class: in.swiggy.android.suggesterpage.fragment.d
                public final /* synthetic */ SuggesterFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    View view4 = view3;
                    SuggesterFragment suggesterFragment = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = SuggesterFragment.c2;
                            return suggesterFragment.getView() == null ? EmptyList.f87280a : a0.k(view4);
                        default:
                            int i7 = SuggesterFragment.c2;
                            in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            boolean z = false;
                            if (!dVar.A.isInitialized() ? false : dVar.U3().f61694h.p) {
                                if (view4.getVisibility() == 0) {
                                    y yVar2 = suggesterFragment.T1;
                                    if (!(yVar2 != null && yVar2.e())) {
                                        z = true;
                                    }
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            }, new in.swiggy.android.searchresults.aisearchloader.b(6), new a(this, i4), new Function0(this) { // from class: in.swiggy.android.suggesterpage.fragment.d
                public final /* synthetic */ SuggesterFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    View view4 = view3;
                    SuggesterFragment suggesterFragment = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = SuggesterFragment.c2;
                            return suggesterFragment.getView() == null ? EmptyList.f87280a : a0.k(view4);
                        default:
                            int i7 = SuggesterFragment.c2;
                            in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) suggesterFragment.u1();
                            boolean z = false;
                            if (!dVar.A.isInitialized() ? false : dVar.U3().f61694h.p) {
                                if (view4.getVisibility() == 0) {
                                    y yVar2 = suggesterFragment.T1;
                                    if (!(yVar2 != null && yVar2.e())) {
                                        z = true;
                                    }
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            });
            f2Var.u();
            this.X1 = f2Var;
            dagger.a aVar3 = this.p1;
            if (aVar3 == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            Object obj = aVar3.get();
            in.swiggy.android.notificationkit.utils.j jVar2 = new in.swiggy.android.notificationkit.utils.j(1, obj instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj : null, new SuggesterFragment$setupAipOverlays$1(1, u1(), in.swiggy.android.suggesterpage.viewmodel.d.class, "onAipRestaurantLimitExceeded", "onAipRestaurantLimitExceeded(I)V", 0), new SuggesterFragment$setupAipOverlays$2(1, u1(), in.swiggy.android.suggesterpage.viewmodel.d.class, "onAipItemLimitExceeded", "onAipItemLimitExceeded(Ljava/lang/String;)V", 0));
            jVar2.g();
            this.Y1 = jVar2;
        }
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m
    public final void q0(Intent intent) {
    }

    @Override // in.swiggy.android.foodcart.c
    public final void w0() {
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) u1();
        if (dVar.A.isInitialized() && dVar.q != null) {
            dVar.U3().i();
        }
    }

    @Override // in.swiggy.android.foodcart.partialcart.f
    public final void y0(int i2, int i3, Intent intent) {
        y yVar = this.T1;
        if (yVar != null) {
            yVar.h(i2, i3, intent);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
    }
}

package in.swiggy.android.menupage.service;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.j;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.measurement.internal.x;
import in.swiggy.address.ui.editaddressV2.f;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.impl.c;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.databinding.t0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.menuprogressbar.u;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.dls.componentkit.overflow.datamodels.OverflowSize;
import in.swiggy.dls.componentkit.snackbar.helpers.e;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import in.swiggy.grouporder.states.InteractionType;
import java.util.ArrayList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f56536a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f56537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f56538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f56539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f56540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ICartService f56542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f56544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlowContext f56545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppType f56546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ICartServiceProvider f56547m;
    public final d n;
    public e o;
    public com.google.android.material.datepicker.c p;
    public final q0 q;
    public final in.swiggy.android.permission.e r;

    public b(Fragment fragment, in.swiggy.android.base.services.uicomponent.a aVar, p pVar, in.swiggy.android.cartkit.interfaces.a aVar2, c cVar, SharedPreferences sharedPreferences, k kVar, in.swiggy.android.analytics.interfaces.a aVar3, ICartService iCartService, in.swiggy.android.commons.utils.contextservice.c cVar2, IFeatureFlags iFeatureFlags, FlowContext flowContext, AppType appType, ICartServiceProvider iCartServiceProvider, d dVar, x xVar, in.swiggy.android.menupage.d dVar2, dagger.a aVar4, in.swiggy.koordinates.compass.core.b bVar, dagger.a aVar5) {
        fragment.getClass();
        aVar.getClass();
        iCartService.getClass();
        appType.getClass();
        this.f56536a = aVar;
        this.b = pVar;
        this.f56537c = aVar2;
        this.f56538d = cVar;
        this.f56539e = sharedPreferences;
        this.f56540f = kVar;
        this.f56541g = aVar3;
        this.f56542h = iCartService;
        this.f56543i = cVar2;
        this.f56544j = iFeatureFlags;
        this.f56545k = flowContext;
        this.f56546l = appType;
        this.f56547m = iCartServiceProvider;
        this.n = dVar;
        this.q = i.a(0);
        this.r = new in.swiggy.android.permission.e(fragment, z.c("android.permission.RECORD_AUDIO"));
    }

    public final boolean a() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        t0 t0Var;
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 != null && (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag instanceof MenuFragmentV4) && (t0Var = ((MenuFragmentV4) fragmentFindFragmentByTag).m2) != null && t0Var.H.getVisibility() == 0) {
            CharSequence text = t0Var.E.getText();
            text.getClass();
            if (text.length() > 0) {
                return true;
            }
            CharSequence text2 = t0Var.F.getText();
            text2.getClass();
            if (text2.length() > 0) {
                return true;
            }
            CharSequence text3 = t0Var.L.getText();
            text3.getClass();
            if (text3.length() > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        Activity activity = this.f56536a.getActivity();
        if (activity != null) {
            return activity.hasWindowFocus();
        }
        return false;
    }

    public final void c(String str, String str2, ArrayList arrayList) {
        FragmentManager supportFragmentManager;
        arrayList.getClass();
        in.swiggy.android.base.services.uicomponent.a aVar = this.f56536a;
        AppCompatActivity appCompatActivityA0 = aVar.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null || supportFragmentManager.findFragmentByTag("MenuBadgeInfoBottomSheetFragment") != null) {
            return;
        }
        Activity activity = aVar.getActivity();
        if (j.C(activity != null ? Boolean.valueOf(activity.isFinishing()) : null) && j.C(Boolean.valueOf(supportFragmentManager.isDestroyed()))) {
            MenuBadgeInfoBottomSheetFragment.d2.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.k(str, str2, arrayList), supportFragmentManager, "MenuBadgeInfoBottomSheetFragment", false);
        }
    }

    public final void d(String str, Function0 function0) {
        FragmentManager supportFragmentManager;
        str.getClass();
        function0.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.y1(str);
            groupOrderInteractionFragment.x1(InteractionType.NUDGE_TO_MOVE_TO_GROUP_CART);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new f(7, function0));
    }

    public final void e(String str, Function0 function0) {
        FragmentManager supportFragmentManager;
        str.getClass();
        function0.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.y1(str);
            groupOrderInteractionFragment.x1(InteractionType.CREATE);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new f(6, function0));
    }

    public final void f(String str, Function0 function0) {
        FragmentManager supportFragmentManager;
        str.getClass();
        function0.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.DELETE);
            groupOrderInteractionFragment.v1(str);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new f(9, function0));
    }

    public final void g() {
        FragmentManager supportFragmentManager;
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.INVITE_MORE);
        }
        if (groupOrderInteractionFragment.isAdded()) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
    }

    public final void h(String str, String str2, String str3, Function0 function0) {
        FragmentManager supportFragmentManager;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.v1(str);
            groupOrderInteractionFragment.w1(str2);
            groupOrderInteractionFragment.y1(str3);
            groupOrderInteractionFragment.x1(InteractionType.JOIN);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new f(5, function0));
    }

    public final void i(String str, Function0 function0) {
        FragmentManager supportFragmentManager;
        str.getClass();
        function0.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.LEAVE);
            groupOrderInteractionFragment.v1(str);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new f(8, function0));
    }

    public final void j(Restaurant restaurant) {
        FragmentManager supportFragmentManager;
        restaurant.getClass();
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = restaurant.pocketHeroMenuPopup;
        if (pocketHeroMenuHeaderPopUp != null) {
            PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment = new PocketHeroOfferPopUpFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pocketHeroMenuHeaderPopUp", pocketHeroMenuHeaderPopUp);
            String str = restaurant.mId;
            if (str == null) {
                str = "";
            }
            bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
            if (Intrinsics.e(restaurant.pocketHeroMenuPopup.getAutoShow(), Boolean.TRUE)) {
                bundle.putString("auto_show", "true");
            } else {
                bundle.putString("auto_show", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            }
            pocketHeroOfferPopUpFragment.setArguments(bundle);
            AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
            if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
                return;
            }
            in.swiggy.android.dodineoutwidgets.di.a.M(pocketHeroOfferPopUpFragment, supportFragmentManager, "PocketHeroOfferPopUpFragment", false);
        }
    }

    public final void k(String str, k kVar, in.swiggy.android.analytics.interfaces.a aVar, Function2 function2) {
        str.getClass();
        kVar.getClass();
        aVar.getClass();
        function2.getClass();
        Activity activity = this.f56536a.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            SharedPreferences sharedPreferences = this.f56539e;
            b2 b2Var = new b2(appCompatActivity, kVar, aVar, str, sharedPreferences, this.f56546l, function2, (BusinessLine) null, (Function0) null, false, (j9) null, 3968);
            com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(appCompatActivity, this.r);
            if (fVar.z()) {
                b2Var.d();
            } else if (Boolean.valueOf(sharedPreferences.getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                b2Var.b(fVar);
            } else {
                b2Var.c(fVar);
            }
        }
    }

    public final void l() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null || (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) == null || !(fragmentFindFragmentByTag instanceof MenuFragmentV4)) {
            return;
        }
        u.i((MenuFragmentV4) fragmentFindFragmentByTag);
    }

    public final void m(String str, String str2, boolean z) {
        FragmentManager supportFragmentManager;
        str.getClass();
        str2.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.ERROR);
            groupOrderInteractionFragment.w1(str);
            kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
            groupOrderInteractionFragment.T.C(groupOrderInteractionFragment, kVarArr[5], str2);
            groupOrderInteractionFragment.U.C(groupOrderInteractionFragment, kVarArr[6], Boolean.valueOf(z));
        }
        if (groupOrderInteractionFragment.isAdded()) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
    }

    public final void n(boolean z, Function0 function0, Function0 function1, boolean z2, boolean z3) {
        com.google.android.material.datepicker.c cVar;
        FragmentManager supportFragmentManager;
        function0.getClass();
        function1.getClass();
        String str = z ? "Unfavourite" : "Favourite";
        in.swiggy.android.base.services.uicomponent.a aVar = this.f56536a;
        Resources resources = aVar.getActivity().getResources();
        int i2 = z ? in.swiggy.android.menu.d.ic_heart_selected : in.swiggy.android.menu.d.ic_heart_unselected_new;
        Resources.Theme theme = aVar.getActivity().getTheme();
        ThreadLocal threadLocal = m.f9736a;
        in.swiggy.dls.componentkit.overflow.datamodels.a aVar2 = new in.swiggy.dls.componentkit.overflow.datamodels.a(str, resources.getDrawable(i2, theme), new in.swiggy.android.dls.a("", z ? "Favourite" : "Unfavourite"));
        in.swiggy.dls.componentkit.overflow.datamodels.a aVar3 = new in.swiggy.dls.componentkit.overflow.datamodels.a("Share", aVar.getActivity().getResources().getDrawable(in.swiggy.android.menu.d.ic_share, aVar.getActivity().getTheme()), new in.swiggy.android.dls.a("", "Share"));
        ArrayList arrayList = new ArrayList();
        if (z2) {
            arrayList.add(aVar2);
        }
        if (z3) {
            arrayList.add(aVar3);
        }
        in.swiggy.dls.componentkit.overflow.datamodels.e eVar = new in.swiggy.dls.componentkit.overflow.datamodels.e(arrayList, OverflowSize.SMALL, null, new androidx.activity.compose.c(aVar2, function0, aVar3, function1, this, 9), null, null, null, 232);
        Activity activity = aVar.getActivity();
        activity.getClass();
        this.p = in.swiggy.android.accounts.utils.b.d(eVar, activity);
        AppCompatActivity appCompatActivityA0 = aVar.a0();
        Fragment fragmentFindFragmentByTag = (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("MenuFragmentViewModel");
        MenuFragmentV4 menuFragmentV4 = fragmentFindFragmentByTag instanceof MenuFragmentV4 ? (MenuFragmentV4) fragmentFindFragmentByTag : null;
        if (menuFragmentV4 == null || (cVar = this.p) == null) {
            return;
        }
        View view = ((h0) menuFragmentV4.t1()).Q;
        view.getClass();
        cVar.c(((in.swiggy.android.commons.utils.contextservice.b) this.f56543i).b.d(), this.f56540f.m(g.dimen_40dp), view, false);
    }

    public final void o(String str, Function0 function0, Function0 function1) {
        FragmentManager supportFragmentManager;
        str.getClass();
        function0.getClass();
        function1.getClass();
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null) {
            return;
        }
        int i2 = in.swiggy.android.menupage.k.mro_replace_cart_title;
        k kVar = this.f56540f;
        CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(kVar.getString(i2), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_body), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_positive), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_negative), null, 960);
        customDialogV4N.Q = new in.swiggy.android.composer.feature.settings.ui.e(2, function1);
        customDialogV4N.show(supportFragmentManager, "mro_cart_replace_dialog");
    }

    public final void p(String str, float f2, Integer num, Integer num2, long j2, boolean z) {
        str.getClass();
        View decorView = this.f56536a.a0().getWindow().getDecorView();
        e eVar = this.o;
        if (eVar != null) {
            eVar.b();
        }
        decorView.getClass();
        k kVar = this.f56540f;
        e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(decorView, new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, num != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(num.intValue()), null) : null, num2 != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(num2.intValue()), null) : null, j2, z, new in.swiggy.android.dls.a(str, "close"), 64), null, f2, false, 4);
        this.o = eVarE;
        eVarE.c();
    }

    public final void q(NudgeOfferDetails nudgeOfferDetails, String str) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        AppCompatActivity appCompatActivityA0 = this.f56536a.a0();
        if (appCompatActivityA0 == null || (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) == null || (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) == null || !(fragmentFindFragmentByTag instanceof MenuFragmentV4)) {
            return;
        }
        u.f56471a.e((MenuFragmentV4) fragmentFindFragmentByTag, str, this.f56541g, this.f56539e, this.f56540f, nudgeOfferDetails, 0L);
    }
}

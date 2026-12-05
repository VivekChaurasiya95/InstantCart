package in.swiggy.android.discovery.services;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.v0;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.l f42372a;
    public final in.swiggy.android.deeplink.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f42373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f42375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f42376f;

    public a(in.swiggy.android.commoninterfaces.l lVar, Fragment fragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, String str, in.swiggy.android.repositories.interfaces.a aVar) {
        lVar.getClass();
        fragment.getClass();
        sharedPreferences.getClass();
        str.getClass();
        aVar.getClass();
        this.f42372a = lVar;
        this.b = cVar;
        this.f42373c = sharedPreferences;
        this.f42374d = str;
        this.f42375e = aVar;
        this.f42376f = new WeakReference(fragment);
    }

    public static void b(a aVar, String str, MenuComboItem menuComboItem) {
        FragmentManager parentFragmentManager;
        FragmentActivity activity;
        aVar.getClass();
        str.getClass();
        menuComboItem.getClass();
        WeakReference weakReference = aVar.f42376f;
        Fragment fragment = (Fragment) weakReference.get();
        if (fragment == null || (parentFragmentManager = fragment.getParentFragmentManager()) == null || parentFragmentManager.isDestroyed()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = parentFragmentManager.findFragmentByTag("MenuComboPdpFragment");
        if ((fragmentFindFragmentByTag instanceof MenuComboPdpFragment ? (MenuComboPdpFragment) fragmentFindFragmentByTag : null) == null) {
            Fragment fragment2 = (Fragment) weakReference.get();
            if (com.facebook.appevents.j.C((fragment2 == null || (activity = fragment2.getActivity()) == null) ? null : Boolean.valueOf(activity.isFinishing())) && com.facebook.appevents.j.C(Boolean.valueOf(parentFragmentManager.isDestroyed()))) {
                in.swiggy.android.commonapp.navigator.e.n(MenuComboPdpFragment.a2, menuComboItem, null, 4).show(parentFragmentManager, "MenuComboPdpFragment");
            }
        }
    }

    public final void a(String str) {
        FragmentActivity activity;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (activity = fragment.getActivity()) == null || str == null) {
            return;
        }
        int i2 = CollectionActivity.M;
        v0.g((AppCompatActivity) activity, str, "carousel", null);
    }

    public final void c(String str, ArrayList arrayList, HashMap map) {
        Fragment fragment;
        FragmentActivity activity;
        if (str == null) {
            return;
        }
        if ((!StringsKt.K(str, "http", false) && !StringsKt.K(str, "swiggy://", false) && !StringsKt.K(str, "swiggydiners://", false) && !StringsKt.K(str, "swiggyirctc://", false) && !StringsKt.K(str, "toing://", false)) || (fragment = (Fragment) this.f42376f.get()) == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) HomeActivity.class);
        intent.setAction("android.intent.action.VIEW");
        if (map != null) {
            Object obj = map.get("BOTD_TRANSITION");
            intent.putExtra(DashWebLinkProcessor.BOTD_KEY, obj instanceof Bundle ? (Bundle) obj : null);
            map.remove("BOTD_TRANSITION");
            if (map.containsKey("EDP_SHARED_VIEWS_IMAGE_URL")) {
                Object obj2 = map.get("EDP_SHARED_VIEWS");
                List list = obj2 instanceof List ? (List) obj2 : null;
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    List<in.swiggy.android.mndutils.model.j> list3 = list;
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, 10));
                    for (in.swiggy.android.mndutils.model.j jVar : list3) {
                        View view = jVar.b;
                        String str2 = jVar.f57218a;
                        WeakHashMap weakHashMap = x0.f10008a;
                        o0.n(view, str2);
                        arrayList2.add(new androidx.core.util.b(jVar.b, str2));
                    }
                    androidx.core.util.b[] bVarArr = (androidx.core.util.b[]) arrayList2.toArray(new androidx.core.util.b[0]);
                    androidx.core.util.b[] bVarArr2 = (androidx.core.util.b[]) Arrays.copyOf(bVarArr, bVarArr.length);
                    Pair[] pairArr = new Pair[bVarArr2.length];
                    for (int i2 = 0; i2 < bVarArr2.length; i2++) {
                        androidx.core.util.b bVar = bVarArr2[i2];
                        pairArr[i2] = Pair.create((View) bVar.f9858a, (String) bVar.b);
                    }
                    intent.putExtra("EDP_TRANSITION_BUNDLE", ActivityOptions.makeSceneTransitionAnimation(activity, pairArr).toBundle());
                    if (map.containsKey("EDP_SHARED_VIEWS_IMAGE_URL")) {
                        intent.putExtra("EDP_SHARED_VIEWS_IMAGE_URL", String.valueOf(map.get("EDP_SHARED_VIEWS_IMAGE_URL")));
                    }
                    Object obj3 = map.get("EXTRA_EDP_TRANSITION_ENTER_SCALE_PERCENT");
                    Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
                    if (num != null) {
                        intent.putExtra("EXTRA_EDP_TRANSITION_ENTER_SCALE_PERCENT", num.intValue());
                    }
                    Object obj4 = map.get("EXTRA_EDP_TRANSITION_RETURN_SCALE_PERCENT");
                    Integer num2 = obj4 instanceof Integer ? (Integer) obj4 : null;
                    if (num2 != null) {
                        intent.putExtra("EXTRA_EDP_TRANSITION_RETURN_SCALE_PERCENT", num2.intValue());
                    }
                }
            }
        }
        if (str != null && str.length() != 0) {
            intent.putExtra("orignal_deeplink", str);
        }
        Uri uri = Uri.parse(str);
        intent.setData(uri != null ? in.swiggy.android.tejas.utils.e.b(uri, map) : null);
        intent.putExtra("screen_name", this.f42374d);
        if (arrayList != null) {
            intent.putExtra("parentData", arrayList);
        }
        intent.addFlags(603979776);
        in.swiggy.android.deeplink.c cVar = this.b;
        if (cVar != null) {
            cVar.a(intent, (AppCompatActivity) activity, true);
        }
    }

    public final void d() {
        String string = Uri.parse("swiggy://favourites").buildUpon().appendQueryParameter("source_page", "cta").build().toString();
        string.getClass();
        c(string, null, null);
    }

    public final void e(String str, boolean z) {
        Fragment fragment;
        str.getClass();
        if (((in.swiggy.android.repositories.saveablecontexts.f) this.f42375e).T() || (fragment = (Fragment) this.f42376f.get()) == null) {
            return;
        }
        int i2 = LoginActivity.I;
        in.swiggy.android.mxn_common.helpers.b.d(fragment.requireActivity(), str, z);
    }

    public final void g(String str) {
        FragmentActivity activity;
        FragmentActivity activity2;
        WeakReference weakReference = this.f42376f;
        try {
            Fragment fragment = (Fragment) weakReference.get();
            if (fragment == null || (activity2 = fragment.getActivity()) == null) {
                return;
            }
            activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e2) {
            Fragment fragment2 = (Fragment) weakReference.get();
            in.swiggy.android.commons.utils.w.l((fragment2 == null || (activity = fragment2.getActivity()) == null) ? null : activity.getLocalClassName(), e2);
        }
    }

    public final void h(String str, String str2, String str3, HashMap map) {
        FragmentActivity activity;
        in.swiggy.android.commonapp.navigator.b bVar;
        str2.getClass();
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null || (bVar = (in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()) == null) {
            return;
        }
        Optional optional = bVar.f31345c;
        if (optional == null) {
            Intrinsics.l("menuNavigator");
            throw null;
        }
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 != null) {
            ((in.swiggy.android.menupage.navigator.b) optional2.get()).a(activity, str, str2, str3, map);
        }
    }

    public final void i() {
        Context context;
        in.swiggy.android.commonapp.navigator.b bVar;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (context = fragment.getF30397e()) == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null || (bVar = (in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()) == null) {
            return;
        }
        Optional optionalB = bVar.b();
        Optional optional = optionalB.isPresent() ? optionalB : null;
        if (optional == null) {
            return;
        }
        ((in.swiggy.android.commonapp.navigator.i) optional.get()).a(context);
    }

    public final void j() {
        FragmentActivity activity;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        int i2 = WebviewActivity.L;
        _COROUTINE.a.t(activity, CallerContext.SUPER_LANDING, ((in.swiggy.android.feature.web.a) this.f42372a).f50659f);
    }

    public final void k(HashMap map) {
        Context context;
        in.swiggy.android.commonapp.navigator.b bVar;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (context = fragment.getF30397e()) == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null || (bVar = (in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()) == null) {
            return;
        }
        Optional optional = bVar.f31347e;
        if (optional == null) {
            Intrinsics.l("viewCartNavigator");
            throw null;
        }
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 == null) {
            return;
        }
        ((in.swiggy.android.commonapp.navigator.n) optional2.get()).getClass();
        ObservableField observableField = ViewCartLynxActivity.x1;
        in.swiggy.android.foodcart.h.b(context, map);
    }

    public final void l(String str) {
        FragmentActivity activity;
        FragmentActivity activity2;
        WeakReference weakReference = this.f42376f;
        if (str != null) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse("tel:".concat(str)));
                Fragment fragment = (Fragment) weakReference.get();
                if (fragment == null || (activity2 = fragment.getActivity()) == null) {
                    return;
                }
                activity2.startActivity(intent);
            } catch (Exception e2) {
                Fragment fragment2 = (Fragment) weakReference.get();
                in.swiggy.android.commons.utils.w.l((fragment2 == null || (activity = fragment2.getActivity()) == null) ? null : activity.getLocalClassName(), e2);
            }
        }
    }

    public final void m() {
        FragmentActivity activity;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    public final void n(HashMap map) {
        Fragment fragment = (Fragment) this.f42376f.get();
        b0.T(map, fragment != null ? fragment.getActivity() : null, this.f42373c);
    }

    public final void o(HashMap map) {
        AppType appType;
        Object obj = map != null ? map.get("clear_cart_callback") : null;
        obj.getClass();
        in.swiggy.android.feature.cart.callbacks.a aVar = (in.swiggy.android.feature.cart.callbacks.a) obj;
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment != null) {
            Context context = fragment.getF30397e();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if ((applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
                appType = AppType.Swiggy;
            }
            in.swiggy.android.dish.dishviewmodels.s.d0(fragment.requireActivity(), aVar, appType);
        }
    }

    public final void p(Restaurant restaurant, MenuItem menuItem, String str, in.swiggy.android.commonsFeature.interfaces.a aVar, boolean z, Function0 function0) {
        FragmentManager childFragmentManager;
        restaurant.getClass();
        menuItem.getClass();
        str.getClass();
        aVar.getClass();
        function0.getClass();
        Fragment fragment = (Fragment) this.f42376f.get();
        if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null || childFragmentManager.isDestroyed()) {
            return;
        }
        int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, in.swiggy.android.feature.home.bookinghud.f.p(menuItem, restaurant, str), aVar, z, null, null, function0, null, null, null, null, false, null, null, 261344), childFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
    }
}

package in.swiggy.android.imshoppinglist.shoppingListV2.search.service;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.provider.j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.imshoppinglist.f;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListVariantSelectionFragment;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f53320a;
    public dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f53321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f53322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f53324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f53325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f53327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f53329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f53330l;

    public e(javax.inject.a aVar) {
        aVar.getClass();
        this.f53320a = aVar;
        List listC = z.c("android.permission.RECORD_AUDIO");
        this.f53329k = listC;
        this.f53330l = new c(this, listC);
    }

    public static String j(Variation variation) {
        Object next;
        String id;
        Iterator<T> it = variation.getMediaItems().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MediaItem) next).getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a);
        MediaItem mediaItem = (MediaItem) next;
        if (mediaItem != null && (id = mediaItem.getId()) != null) {
            return id;
        }
        String str = (String) CollectionsKt.firstOrNull(variation.getImages());
        return str == null ? "" : str;
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void a(IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map) {
        Object failure;
        iMProductWithAnalytics.getClass();
        str.getClass();
        try {
            k kVar = Result.b;
            FragmentManager supportFragmentManager = i().getSupportFragmentManager();
            dagger.a aVar = this.f53327i;
            if (aVar == null) {
                Intrinsics.l("instamartOverlayScreenNav");
                throw null;
            }
            ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) aVar.get()).getClass();
            if (supportFragmentManager.findFragmentByTag("MiniOverlayFragment") != null) {
                return;
            }
            m();
            dagger.a aVar2 = this.f53327i;
            if (aVar2 == null) {
                Intrinsics.l("instamartOverlayScreenNav");
                throw null;
            }
            in.swiggy.android.imOverlay.dagger.screenNavigation.a aVar3 = (in.swiggy.android.imOverlay.dagger.screenNavigation.a) aVar2.get();
            FragmentManager supportFragmentManager2 = i().getSupportFragmentManager();
            supportFragmentManager2.getClass();
            aVar3.getClass();
            in.swiggy.android.imOverlay.dagger.screenNavigation.a.a(iMProductWithAnalytics, str, arrayList, map, supportFragmentManager2);
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("ShoppingListSearchService", thA);
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void b(IMProductWithAnalytics iMProductWithAnalytics) {
        Object failure;
        iMProductWithAnalytics.getClass();
        try {
            k kVar = Result.b;
            m();
            if (i().getSupportFragmentManager().findFragmentByTag("ShoppingListVariantSelectionFragment") != null) {
                return;
            }
            int i2 = ShoppingListVariantSelectionFragment.Z1;
            Bundle bundle = new Bundle();
            bundle.putParcelable("IM_PRODUCT", iMProductWithAnalytics);
            ShoppingListVariantSelectionFragment shoppingListVariantSelectionFragment = new ShoppingListVariantSelectionFragment();
            shoppingListVariantSelectionFragment.setArguments(bundle);
            MvvmBottomSheetDialogFragment.I1(shoppingListVariantSelectionFragment);
            in.swiggy.android.dodineoutwidgets.di.a.M(shoppingListVariantSelectionFragment, i().getSupportFragmentManager(), "ShoppingListVariantSelectionFragment", false);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("ShoppingListSearchService", thA);
        }
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void c(String str) {
        Object failure;
        str.getClass();
        try {
            k kVar = Result.b;
            dagger.a aVar = this.f53326h;
            if (aVar == null) {
                Intrinsics.l("toastHandler");
                throw null;
            }
            in.swiggy.android.imshoppinglist.shoppingListV2.toast.a aVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.toast.a) aVar.get();
            Drawable drawableF = ((in.swiggy.android.mvvm.services.k) k().get()).f(h.ic_close_icon_explicit_signal);
            aVar2.getClass();
            drawableF.getClass();
            new Handler(aVar2.f53331a.getMainLooper()).post(new j(18, aVar2, drawableF, str));
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("ShoppingListSearchService", thA);
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    public final void e() {
        i().getOnBackPressedDispatcher().b(new androidx.activity.compose.internal.b(this, 13), i());
    }

    public final void f(g0 g0Var) {
        g0Var.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(i()), null, null, new ShoppingListSearchService$collectEvents$1(g0Var, this, null), 3);
    }

    public final void g() {
        Fragment fragmentFindFragmentByTag = i().getSupportFragmentManager().findFragmentByTag("ShoppingListGenericPopup");
        ShoppingListGenericPopup shoppingListGenericPopup = fragmentFindFragmentByTag instanceof ShoppingListGenericPopup ? (ShoppingListGenericPopup) fragmentFindFragmentByTag : null;
        if (shoppingListGenericPopup != null) {
            shoppingListGenericPopup.dismissAllowingStateLoss();
        }
    }

    public final void h() {
        Object failure;
        dagger.a aVar = this.f53324f;
        if (aVar == null) {
            Intrinsics.l("searchItemsState");
            throw null;
        }
        Iterator it = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar.get()).b().iterator();
        int iV0 = 0;
        while (it.hasNext()) {
            iV0 += CollectionsKt.v0(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.values());
        }
        if (iV0 == 0) {
            i().finish();
            return;
        }
        try {
            k kVar = Result.b;
            if (i().getSupportFragmentManager().findFragmentByTag("ShoppingListGenericPopup") != null) {
                return;
            }
            m();
            int i2 = ShoppingListGenericPopup.p0;
            ShoppingListGenericPopup shoppingListGenericPopupD = o.D(((in.swiggy.android.mvvm.services.k) k().get()).getString(f.shopping_list_exit_popup_header), ((in.swiggy.android.mvvm.services.k) k().get()).getString(f.shopping_list_exit_popup_description), ((in.swiggy.android.mvvm.services.k) k().get()).getString(f.shopping_list_exit_popup_description_primary_action), ((in.swiggy.android.mvvm.services.k) k().get()).getString(f.shopping_list_exit_popup_description_secondary_action));
            dagger.a aVar2 = this.f53321c;
            if (aVar2 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).s("store-menu-search-list-instamart", "impression-discard-popup", "-", 0, "-", p0.c());
            dagger.a aVar3 = this.f53321c;
            if (aVar3 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).a(cVarS);
            in.swiggy.android.dodineoutwidgets.di.a.M(shoppingListGenericPopupD, i().getSupportFragmentManager(), "ShoppingListGenericPopup", false);
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("ShoppingListSearchService", thA);
                i().finish();
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    public final AppCompatActivity i() {
        Object obj = this.f53320a.get();
        obj.getClass();
        return (AppCompatActivity) obj;
    }

    public final dagger.a k() {
        dagger.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final ShoppingListSearchFragmentName l() {
        String str;
        try {
            String str2 = "";
            FragmentManager supportFragmentManager = i().getSupportFragmentManager();
            int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
            if (backStackEntryCount != 0 && (str = ((androidx.fragment.app.a) supportFragmentManager.getBackStackEntryAt(backStackEntryCount - 1)).f10777i) != null) {
                str2 = str;
            }
            return ShoppingListSearchFragmentName.valueOf(str2);
        } catch (IllegalArgumentException unused) {
            return ShoppingListSearchFragmentName.NONE;
        }
    }

    public final void m() {
        AppCompatActivity appCompatActivityI;
        IBinder windowToken;
        View rootView = i().getWindow().getDecorView().getRootView();
        if (rootView == null || (appCompatActivityI = i()) == null || rootView.getWindowToken() == null || (windowToken = rootView.getWindowToken()) == null) {
            return;
        }
        Object systemService = appCompatActivityI.getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
    }
}

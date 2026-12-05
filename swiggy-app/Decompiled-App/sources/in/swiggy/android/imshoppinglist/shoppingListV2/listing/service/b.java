package in.swiggy.android.imshoppinglist.shoppingListV2.listing.service;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.provider.j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f53141a;
    public final in.swiggy.android.dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f53142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f53145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f53146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f53148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53149j;

    public b(javax.inject.a aVar, in.swiggy.android.dagger.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f53141a = aVar;
        this.b = bVar;
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void a(IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map) {
        Object failure;
        AppCompatActivity appCompatActivityG;
        IBinder windowToken;
        iMProductWithAnalytics.getClass();
        str.getClass();
        try {
            k kVar = Result.b;
            dagger.a aVar = this.f53149j;
            if (aVar == null) {
                Intrinsics.l("instamartOverlayScreenNav");
                throw null;
            }
            ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) aVar.get()).getClass();
            if (g().getSupportFragmentManager().findFragmentByTag("MiniOverlayFragment") != null) {
                return;
            }
            View rootView = g().getWindow().getDecorView().getRootView();
            if (rootView != null && (appCompatActivityG = g()) != null && rootView.getWindowToken() != null && (windowToken = rootView.getWindowToken()) != null) {
                Object systemService = appCompatActivityG.getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
            }
            dagger.a aVar2 = this.f53149j;
            if (aVar2 == null) {
                Intrinsics.l("instamartOverlayScreenNav");
                throw null;
            }
            in.swiggy.android.imOverlay.dagger.screenNavigation.a aVar3 = (in.swiggy.android.imOverlay.dagger.screenNavigation.a) aVar2.get();
            FragmentManager supportFragmentManager = g().getSupportFragmentManager();
            supportFragmentManager.getClass();
            aVar3.getClass();
            in.swiggy.android.imOverlay.dagger.screenNavigation.a.a(iMProductWithAnalytics, str, arrayList, map, supportFragmentManager);
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("ShoppingListListingService", thA);
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void c(String str) {
        Object failure;
        str.getClass();
        try {
            k kVar = Result.b;
            dagger.a aVar = this.f53147h;
            if (aVar == null) {
                Intrinsics.l("toastHandler");
                throw null;
            }
            in.swiggy.android.imshoppinglist.shoppingListV2.toast.a aVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.toast.a) aVar.get();
            Drawable drawableF = ((in.swiggy.android.mvvm.services.k) h().get()).f(h.ic_close_icon_explicit_signal);
            aVar2.getClass();
            drawableF.getClass();
            new Handler(aVar2.f53331a.getMainLooper()).post(new j(18, aVar2, drawableF, str));
            failure = Unit.f87273a;
            Throwable thA = Result.a(failure);
            if (thA != null) {
                w.l("ShoppingListListingService", thA);
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.b
    public final void d(String str, String str2, String str3, String str4, String str5) {
        Object failure;
        str2.getClass();
        str3.getClass();
        try {
            k kVar = Result.b;
            if (g().getSupportFragmentManager().findFragmentByTag("ItemQuantityHalfCardBottomSheet") == null) {
                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.o(ItemQuantityHalfCardBottomSheet.b2, str, str2, str3, str5, str4, null, 64), g().getSupportFragmentManager(), "ItemQuantityHalfCardBottomSheet", false);
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("ShoppingListListingService", thA);
        }
    }

    public final void e(g0 g0Var) {
        g0Var.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(g()), null, null, new ShoppingListListingService$collectEvents$1(g0Var, this, null), 3);
    }

    public final void f() {
        Fragment fragmentFindFragmentByTag = g().getSupportFragmentManager().findFragmentByTag("ShoppingListGenericPopup");
        ShoppingListGenericPopup shoppingListGenericPopup = fragmentFindFragmentByTag instanceof ShoppingListGenericPopup ? (ShoppingListGenericPopup) fragmentFindFragmentByTag : null;
        if (shoppingListGenericPopup != null) {
            shoppingListGenericPopup.dismissAllowingStateLoss();
        }
    }

    public final AppCompatActivity g() {
        Object obj = this.f53141a.get();
        obj.getClass();
        return (AppCompatActivity) obj;
    }

    public final dagger.a h() {
        dagger.a aVar = this.f53142c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }
}

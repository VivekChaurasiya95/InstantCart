package in.swiggy.android.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.activities.AddressActivityV2;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.state.Spacing;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.fragments.V2SignUpFragment;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m {
    public static final in.swiggy.android.dls.titleBar.state.t a(String str, Function0 function0) {
        str.getClass();
        in.swiggy.android.dls.titleBar.state.r rVar = new in.swiggy.android.dls.titleBar.state.r(str, new in.swiggy.android.dls.titleBar.state.s(TextStyleV2.BODY1_NEUTRAL_BOLD), TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 504);
        in.swiggy.android.dls.titleBar.state.i iVar = new in.swiggy.android.dls.titleBar.state.i(Icon.GENERIC_NAV_ARROW_BACK_20_DP, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
        return new in.swiggy.android.dls.titleBar.state.t(rVar, (in.swiggy.android.dls.titleBar.state.r) null, new in.swiggy.android.dls.titleBar.state.g(new in.swiggy.android.dls.titleBar.state.p(new in.swiggy.android.dls.titleBar.state.j(iVar, new in.swiggy.android.dls.titleBar.state.e(textColor), function0, null, 926)), 2), new in.swiggy.android.dls.titleBar.state.a(textColor, new in.swiggy.android.dls.titleBar.state.o(true)), (ThemeType) null, (in.swiggy.android.dls.titleBar.state.k) null, in.swiggy.android.dls.titleBar.state.l.f45307f, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
    }

    public static in.swiggy.android.dls.titleBar.state.t b(in.swiggy.android.feature.userConsent.a aVar, String str) {
        ThemeType themeType = ThemeType.LIGHT;
        themeType.getClass();
        return new in.swiggy.android.dls.titleBar.state.t((in.swiggy.android.dls.titleBar.state.r) null, (in.swiggy.android.dls.titleBar.state.r) null, new in.swiggy.android.dls.titleBar.state.g(new in.swiggy.android.dls.titleBar.state.p(new in.swiggy.android.dls.titleBar.state.j(new in.swiggy.android.dls.titleBar.state.i(Icon.GENERIC_NAV_ARROW_BACK_20_DP, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE), in.swiggy.android.dls.titleBar.state.f.b, aVar, str, 414)), 2), in.swiggy.android.dls.titleBar.state.b.b, themeType, new in.swiggy.android.dls.titleBar.state.k(Spacing.SMALL, 2), in.swiggy.android.dls.titleBar.state.l.f45307f, 34);
    }

    public static final void c(DineoutScenesActivity dineoutScenesActivity) {
        try {
            kotlin.k kVar = Result.b;
            Field declaredField = Activity.class.getDeclaredField("mActivityTransitionState");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(dineoutScenesActivity);
            if (obj == null) {
                return;
            }
            for (String str : kotlin.collections.a0.j("mCalledExitCoordinator", "mReturnExitCoordinator")) {
                try {
                    kotlin.k kVar2 = Result.b;
                    Field declaredField2 = obj.getClass().getDeclaredField(str);
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    if (obj2 != null) {
                        Field declaredField3 = obj2.getClass().getDeclaredField("mExitCallbacks");
                        declaredField3.setAccessible(true);
                        declaredField3.set(obj2, null);
                    }
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    new Result.Failure(th);
                }
            }
            kotlin.k kVar4 = Result.b;
        } catch (Throwable th2) {
            kotlin.k kVar5 = Result.b;
            new Result.Failure(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static in.swiggy.android.view.filtergroup.r d(Context context, in.swiggy.android.view.filtergroup.u uVar) {
        in.swiggy.android.widget.list.expandable.cta.di.a jVar;
        Object next;
        Padding padding;
        context.getClass();
        if (uVar instanceof in.swiggy.android.viewmodels.e) {
            in.swiggy.android.viewmodels.e eVar = (in.swiggy.android.viewmodels.e) uVar;
            return (eVar.a2().length() <= 0 || eVar.f68467c || !eVar.f68476l) ? in.swiggy.android.view.filtergroup.t.c((in.swiggy.android.view.filtergroup.d) uVar, context) : in.swiggy.android.view.filtergroup.t.b((in.swiggy.android.view.filtergroup.b) uVar);
        }
        if (uVar instanceof in.swiggy.android.viewmodels.h) {
            in.swiggy.android.viewmodels.h hVar = (in.swiggy.android.viewmodels.h) uVar;
            return (hVar.a2().length() <= 0 || hVar.f68499l || !hVar.f68490c) ? in.swiggy.android.view.filtergroup.t.c((in.swiggy.android.view.filtergroup.d) uVar, context) : in.swiggy.android.view.filtergroup.t.b((in.swiggy.android.view.filtergroup.b) uVar);
        }
        if (uVar instanceof in.swiggy.android.viewmodels.f) {
            return in.swiggy.android.view.filtergroup.t.c((in.swiggy.android.view.filtergroup.d) uVar, context);
        }
        if (uVar instanceof in.swiggy.android.feature.search.facets.p) {
            return in.swiggy.android.view.filtergroup.t.d((in.swiggy.android.feature.search.facets.p) uVar, context);
        }
        if (uVar instanceof in.swiggy.android.view.filtergroup.d) {
            return in.swiggy.android.view.filtergroup.t.c((in.swiggy.android.view.filtergroup.d) uVar, context);
        }
        boolean z = false;
        Object[] objArr = 0;
        if (uVar instanceof in.swiggy.android.view.filtergroup.c) {
            in.swiggy.android.view.filtergroup.c cVar = (in.swiggy.android.view.filtergroup.c) uVar;
            in.swiggy.android.dls.filterchip.dropdown.k kVar = new in.swiggy.android.dls.filterchip.dropdown.k(cVar.getState(), cVar.j0(context), new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(cVar, context, z, 21));
            return cVar.m() ? new in.swiggy.android.view.filtergroup.o(kVar, cVar.getId()) : new in.swiggy.android.view.filtergroup.j(kVar, cVar.getId());
        }
        if (uVar instanceof in.swiggy.android.viewmodels.a) {
            return in.swiggy.android.view.filtergroup.t.a((in.swiggy.android.viewmodels.a) uVar, context);
        }
        if (uVar instanceof in.swiggy.android.menupage.widgetviewmodel.e) {
            in.swiggy.android.menupage.widgetviewmodel.e eVar2 = (in.swiggy.android.menupage.widgetviewmodel.e) uVar;
            String str = eVar2.f57004c;
            String str2 = eVar2.f57005d;
            int i2 = eVar2.f57006e;
            Drawable drawable = (Drawable) eVar2.f57007f.invoke(context);
            int i3 = eVar2.f57008g;
            Drawable drawable2 = eVar2.f57009h;
            FilterUiType filterUiType = eVar2.b;
            FilterUiType filterUiType2 = FilterUiType.New;
            in.swiggy.android.mvvm.services.k kVar2 = eVar2.f57003a;
            if (filterUiType == filterUiType2) {
                float fN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_7dp);
                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fN, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fN);
            } else {
                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_9dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            }
            return new in.swiggy.android.view.filtergroup.h(str, str2, i2, drawable, i3, drawable2, padding, kVar2.n(filterUiType == filterUiType2 ? in.swiggy.android.mxn.i.dimen_32dp : in.swiggy.android.commonsui.ui.g.dimen_36dp));
        }
        if (uVar instanceof in.swiggy.android.menupage.widgetviewmodel.n) {
            in.swiggy.android.menupage.widgetviewmodel.n nVar = (in.swiggy.android.menupage.widgetviewmodel.n) uVar;
            String str3 = nVar.f57057a;
            ObservableField observableField = nVar.b;
            com.google.android.material.snackbar.e eVar3 = nVar.f57064i;
            ObservableBoolean observableBoolean = nVar.f57059d;
            int i4 = nVar.f57060e;
            FilterUiType filterUiType3 = nVar.f57062g;
            FilterUiType filterUiType4 = FilterUiType.Old;
            in.swiggy.android.mvvm.services.k kVar3 = nVar.f57063h;
            return new in.swiggy.android.view.filtergroup.q(str3, observableField, eVar3, observableBoolean, i4, filterUiType3 == filterUiType4 ? kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_36dp) : kVar3.n(in.swiggy.android.dls.h.filter_chip_new_height), filterUiType3 == filterUiType4 ? kVar3.f(in.swiggy.android.menupage.h.toggle_filter_inline_chip_background) : new in.swiggy.android.dls.filterchip.inline.f(context), new in.swiggy.android.view.filtergroup.s(nVar, objArr == true ? 1 : 0));
        }
        if (!(uVar instanceof in.swiggy.android.feature.search.facets.k)) {
            return new in.swiggy.android.view.filtergroup.i(androidx.compose.ui.unit.a.g());
        }
        in.swiggy.android.feature.search.facets.k kVar4 = (in.swiggy.android.feature.search.facets.k) uVar;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(kVar4, context);
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 = kVar4.f50306a;
        in.swiggy.android.dls.filterchip.dropdown.f fVarC = kVar4.c(context);
        in.swiggy.android.commonsui.ui.view.quickfilter.a aVar2 = new in.swiggy.android.commonsui.ui.view.quickfilter.a(fVarC.f45055c, fVarC.f45056d);
        if (kVar4.f50313i) {
            List listE = eVar4.e();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listE, 10));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(new in.swiggy.android.dls.filterchip.dropdown.j(((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a().getTitle()));
            }
            Iterator it2 = eVar4.e().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((in.swiggy.android.tejas.feature.listing.facets.model.d) next).a().getSelected());
            jVar = new in.swiggy.android.commonsui.ui.view.quickfilter.i(new in.swiggy.android.dls.filterchip.dropdown.g(new in.swiggy.android.dls.filterchip.dropdown.i(arrayList, Integer.valueOf(CollectionsKt.X(eVar4.e(), (in.swiggy.android.tejas.feature.listing.facets.model.d) next))), new ArrayList(), kVar4.e().getString(in.swiggy.android.filters.h.clearall)), aVar);
        } else {
            jVar = new in.swiggy.android.commonsui.ui.view.quickfilter.j(new in.swiggy.android.searchresults.shimmer.a(kVar4, 29));
        }
        return new in.swiggy.android.view.filtergroup.m(eVar4.j(), new in.swiggy.android.commonsui.ui.view.quickfilter.c(aVar2, jVar));
    }

    public static final HashMap e() {
        String name;
        HashMap map = new HashMap();
        int i2 = AddressActivityV2.B;
        map.put("AddressActivityV2", "manage-address");
        int i3 = FiltersActivityV3.E;
        map.put("FiltersActivityV3", "filter");
        String str = ForceUpdateActivity.x;
        map.put("ForceUpdateActivity", "app-update");
        map.put("HomeActivity", "ux4-home-page");
        map.put("LoginActivity", "login-half-card");
        map.put("ForgotPasswordOTPActivityV2", "otp-verify");
        int i4 = OrderDetailsActivity.G;
        map.put("OrderDetailsActivity", "order-details");
        int i5 = SignUpActivityV2.F;
        map.put("SignUpActivityV2", "signup");
        map.put("TrackOrderActivity", "track");
        map.put("cart", "checkout");
        map.put("DeepLinkActivity", "deeplink-activity");
        map.put("WebviewActivity", "webview-activity");
        map.put("GeekStatsActivity", "geek-stats");
        int i6 = AccountFragment.U1;
        map.put("AccountFragment", CLConstants.LABEL_ACCOUNT);
        map.put("AddAddressController", "add-address");
        int i7 = AddressFragment.C0;
        map.put("AddressFragment", "manage-address");
        map.put("LoginFragment", "login-half-card");
        int i8 = V2ForgotPasswordOtpFragment.C0;
        map.put("V2ForgotPasswordOtpFragment", "forgot-password");
        int i9 = V2SignUpFragment.c1;
        if (in.swiggy.android.nux.fragments.b.class.isAnonymousClass()) {
            name = in.swiggy.android.nux.fragments.b.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = in.swiggy.android.nux.fragments.b.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        map.put(name, "signup");
        String str2 = OrderDetailsFragment.C0;
        map.put("OrderDetailsFragment", "order-details");
        map.put("OrderDetailsFragment", "order-detail");
        map.put("PhoneNumberFragmentV3", "login");
        map.put("SharedLoginOnboardingFragment", "onboarding-with-swiggy-screen");
        map.put("GiftIntrigueFragment", "onboarding-upcoming-gift");
        map.put("SignUpFragmentV3", "signup");
        map.put("GiftRevealFragment", "onboarding-gift-unlocked");
        map.put("CartLynxFragment", "LynxController");
        map.put("PrintFragment", "store-menu-print-customize-instamart");
        map.put("CustomDialog", "general-information-dialog");
        String str3 = V2ProgressiveCustomizationFragment.g2;
        map.put("V2ProgressiveCustomizationFragment", "progressive-customization-dialog");
        String str4 = V2CustomizationHalfFragment.i2;
        map.put("V2CustomizationHalfFragment", "customization-dialog");
        return map;
    }

    public static final f f(in.swiggy.android.commoninterfaces.e eVar) {
        eVar.getClass();
        String strD = ((in.swiggy.android.config.c) eVar).d("android_api_optimisation_config_v3", "{\"enableLaunchApiOptimisation\": false,\"enableSettingsApiOptimisation\": false}");
        try {
            if (StringsKt.T(strD)) {
                return new f();
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            return (f) aVar.b(strD, f.Companion.serializer());
        } catch (Exception unused) {
            return new f();
        }
    }

    public static boolean g(Activity activity) {
        List listJ = kotlin.collections.a0.j(kotlin.jvm.internal.q.a(LynxActivity.class), kotlin.jvm.internal.q.a(ViewCartLynxActivity.class));
        if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                if (((kotlin.jvm.internal.f) ((kotlin.reflect.c) it.next())).g(activity)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(Activity activity) {
        List<Fragment> fragments;
        Object obj = null;
        if (activity instanceof HomeActivity) {
            in.swiggy.android.mvvm.home.services.j jVar = (in.swiggy.android.mvvm.home.services.j) ((HomeActivity) activity).t1().get();
            return (jVar != null ? jVar.c() : null) instanceof LynxFragment;
        }
        if (!(activity instanceof FragmentActivity)) {
            return false;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        if (supportFragmentManager != null && (fragments = supportFragmentManager.getFragments()) != null) {
            for (Object obj2 : fragments) {
                Fragment fragment = (Fragment) obj2;
                if (fragment.isResumed() && fragment.isVisible()) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Fragment) obj;
        }
        return obj instanceof LynxFragment;
    }

    public static kotlinx.coroutines.flow.c i() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        return new kotlinx.coroutines.flow.c(new FlowExtensionsKt$repeatFlow$1(timeUnit, null), EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }

    public static final void j(CroutonView croutonView) {
        croutonView.getClass();
        CardContainer cardContainer = (CardContainer) croutonView.findViewById(in.swiggy.dls.componentkit.g.crouton_card_container);
        if (cardContainer != null) {
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            Context context = croutonView.getContext();
            context.getClass();
            float f2 = com.facebook.appevents.c.E(context) ? 0.6f : 1.0f;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = croutonView.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            ((ViewGroup.MarginLayoutParams) eVar).width = kotlin.math.c.b(displayMetrics.widthPixels * f2) - (croutonView.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small) * 2);
            cardContainer.setLayoutParams(eVar);
        }
    }

    public static final void k(View view, Drawable drawable) {
        view.getClass();
        drawable.getClass();
        Context context = view.getContext();
        context.getClass();
        if (com.facebook.appevents.c.E(context)) {
            drawable = new ColorDrawable(0);
        }
        view.setBackground(drawable);
    }

    public static final BusinessLineType l(BusinessLine businessLine) {
        businessLine.getClass();
        switch (o.b[businessLine.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return BusinessLineType.Food;
            case 4:
                return BusinessLineType.Instamart;
            case 5:
            case 6:
                return BusinessLineType.Dineout;
            case 7:
                return BusinessLineType.Events;
            case 8:
                return BusinessLineType.Gifting;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }
}

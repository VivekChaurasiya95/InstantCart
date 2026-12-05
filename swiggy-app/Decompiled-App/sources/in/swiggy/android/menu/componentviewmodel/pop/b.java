package in.swiggy.android.menu.componentviewmodel.pop;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.compose.ui.text.android.style.l;
import androidx.databinding.ObservableBoolean;
import androidx.work.impl.utils.g;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.base.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.compose.search.screen.a0;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.feature.featureFlags.v2.constants.d;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeBannerStyling;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeTagInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends h {
    public final Lazy A;
    public final Lazy B;
    public final ObservableBoolean C;
    public MenuOfferNudge D;
    public Font E;
    public MenuOfferNudge F;
    public DiscountInfo G;
    public Restaurant H;
    public dagger.a I;
    public in.swiggy.android.commons.utils.a J;
    public IMroCartService K;
    public final HashMap L;
    public final HashMap M;
    public final Lazy N;
    public final io.reactivex.disposables.a v;
    public final i w;
    public final Function0 x;
    public final Function1 y;
    public final Function0 z;

    public b(io.reactivex.disposables.a aVar, i iVar, Function0 function0, Function1 function1, Function0 function2) {
        aVar.getClass();
        iVar.getClass();
        function1.getClass();
        this.v = aVar;
        this.w = iVar;
        this.x = function0;
        this.y = function1;
        this.z = function2;
        this.A = LazyKt.lazy(new d(6));
        this.B = LazyKt.lazy(new d(7));
        this.C = new ObservableBoolean(false);
        this.E = Font.Regular;
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 10));
    }

    public static double n4(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, MenuOfferNudge menuOfferNudge, IFeatureFlags iFeatureFlags) {
        if (menuOfferNudge.getMovComputationType() == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL) {
            return aVar.w();
        }
        if (!y4(menuOfferNudge)) {
            DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
            if (!x.q(discountInfo != null ? discountInfo.getDiscountType() : null, "BXGY", true)) {
                if (!j.O(iFeatureFlags.getValue("enable_menu_total_disparity_for_nudge_banners"), true)) {
                    return v4(aVar);
                }
                double dI0 = aVar.i0() - aVar.m();
                return dI0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : dI0;
            }
        }
        return v4(aVar);
    }

    public static double v4(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        double dL = aVar.l() - aVar.P();
        return dL < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : dL;
    }

    public static boolean y4(MenuOfferNudge menuOfferNudge) {
        String type;
        menuOfferNudge.getClass();
        DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
        String discountType = discountInfo != null ? discountInfo.getDiscountType() : null;
        boolean zQ = x.q(discountType, "FinalPrice", true);
        boolean zQ2 = x.q(discountType, "percentage", true);
        boolean zQ3 = x.q(discountType, "flat", true);
        String couponCode = menuOfferNudge.getCouponCode();
        return zQ || ((zQ2 || zQ3) && ((couponCode == null || StringsKt.T(couponCode)) && (type = menuOfferNudge.getType()) != null && type.equalsIgnoreCase("sild")));
    }

    public static boolean z4(MenuItem menuItem) {
        menuItem.getClass();
        String str = menuItem.nudgeType;
        boolean z = str == null || str.length() == 0;
        return (!z && x.q(menuItem.nudgeType, "FinalPrice", true)) || (!z && x.q(menuItem.nudgeType, "CouponlessSild", true));
    }

    public final void A4() {
        this.D = null;
        this.C.f(false);
        this.x.invoke();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
        String strG0 = aVarL4 != null ? aVarL4.g0() : null;
        Restaurant restaurant = this.H;
        if (Intrinsics.e(strG0, restaurant != null ? restaurant.mId : null)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = l4();
            if (aVarL5 != null) {
                aVarL5.L(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL6 = l4();
            if (aVarL6 != null) {
                aVarL6.V("");
            }
        }
        this.z.invoke();
    }

    public boolean B4() {
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner;
        Long value;
        Relevance relevance;
        Restaurant restaurant = this.H;
        if (((restaurant == null || (relevance = restaurant.relevance) == null) ? null : relevance.getType()) != RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
            return false;
        }
        Restaurant restaurant2 = this.H;
        return ((restaurant2 == null || (cartOrderabilityNudgeBanner = restaurant2.cartOrderabilityNudge) == null || (value = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value.longValue()) == 0;
    }

    public final void C4(boolean z) throws JSONException {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
        if (aVarL4 == null || !aVarL4.isEmpty()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = l4();
            String strG0 = aVarL5 != null ? aVarL5.g0() : null;
            Restaurant restaurant = this.H;
            if (Intrinsics.e(strG0, restaurant != null ? restaurant.mId : null)) {
                E4(z);
                return;
            }
        }
        A4();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:148:0x0385  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:95:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r6v16, types: [in.swiggy.android.analytics.interfaces.a] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void D4(MenuOfferNudge menuOfferNudge, boolean z, boolean z2, String str, boolean z3) throws JSONException {
        boolean z4;
        int i2;
        ?? r26;
        SpannableString spannableStringU4;
        String str2;
        String unlockedMessage;
        Boolean boolValueOf;
        double dDoubleValue;
        double dI0;
        Double maxValue;
        ?? r27;
        SpannableString spannableStringT4;
        ?? r28;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4;
        menuOfferNudge.getClass();
        str.getClass();
        int iA = f4().a(f.white);
        int iA2 = f4().a(in.swiggy.android.foodcartcommons.b.offer_crouton_bg);
        String logo = menuOfferNudge.getLogo();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = menuOfferNudge;
        MenuOfferNudge menuOfferNudge2 = this.F;
        int i3 = 0;
        if (menuOfferNudge2 == null || (aVarL4 = l4()) == null) {
            z4 = z;
        } else {
            Object obj = q4().get();
            obj.getClass();
            if (n4(aVarL4, menuOfferNudge2, (IFeatureFlags) obj) < menuOfferNudge2.getMaxValue() || !z3) {
                z4 = z;
            } else {
                ref$ObjectRef.f87429a = menuOfferNudge2;
                z4 = false;
            }
        }
        ObservableBoolean observableBoolean = this.C;
        Function0 function0 = this.z;
        ArrayList arrayList = null;
        if (z4) {
            String lockedMessage = menuOfferNudge.getLockedMessage();
            if (lockedMessage != null) {
                this.F = menuOfferNudge;
                this.E = Font.Regular;
                iA2 = s4();
                MenuNudgeBannerStyling nudgeBannerStyling = menuOfferNudge.getNudgeBannerStyling();
                iA = in.swiggy.android.instamart_widgets.di.b.V(nudgeBannerStyling != null ? nudgeBannerStyling.getTextColor() : null, f4().a(f.white));
                spannableStringU4 = u4(t4(x.t(lockedMessage, "<amount>", str, false)), menuOfferNudge.getNudgeTagInfo());
                observableBoolean.f(false);
            } else {
                spannableStringU4 = null;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = l4();
            if (aVarL5 != null) {
                aVarL5.L(r4());
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL6 = l4();
            if (aVarL6 != null) {
                aVarL6.V("");
            }
            function0.invoke();
            str2 = logo;
            i2 = 0;
            r28 = 0;
        } else {
            this.F = null;
            MenuOfferNudge menuOfferNudge3 = (MenuOfferNudge) ref$ObjectRef.f87429a;
            String logo2 = menuOfferNudge3 != null ? menuOfferNudge3.getLogo() : null;
            MenuOfferNudge menuOfferNudge4 = (MenuOfferNudge) ref$ObjectRef.f87429a;
            if (menuOfferNudge4 == null || (unlockedMessage = menuOfferNudge4.getUnlockedMessage()) == null) {
                i2 = 0;
                r26 = 0;
                spannableStringU4 = null;
            } else {
                this.E = Font.Bold;
                try {
                    MenuNudgeBannerStyling unLockednudgeBannerStyling = ((MenuOfferNudge) ref$ObjectRef.f87429a).getUnLockednudgeBannerStyling();
                    iA = in.swiggy.android.instamart_widgets.di.b.V(unLockednudgeBannerStyling != null ? unLockednudgeBannerStyling.getTextColor() : null, f4().a(f.white));
                } catch (Throwable th) {
                    w.l("MenuOfferNudgeViewModel", th);
                    w4();
                    iA = f4().a(f.white);
                }
                if (!((MenuOfferNudge) ref$ObjectRef.f87429a).getLottieShown()) {
                    com.facebook.internal.x.L(new g(ref$ObjectRef, 9), 100L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
                    observableBoolean.f(!z2);
                }
                SpannableString spannableStringU5 = u4(new SpannableString(unlockedMessage), ((MenuOfferNudge) ref$ObjectRef.f87429a).getNudgeTagInfo());
                boolean zY4 = y4((MenuOfferNudge) ref$ObjectRef.f87429a);
                double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                if (zY4) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : this.M.entrySet()) {
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL7 = l4();
                        ArrayList<MenuItemInCart> arrayListB0 = aVarL7 != null ? aVarL7.b0(((MenuItemInCart) entry.getValue()).m()) : arrayList;
                        if (arrayListB0 != null) {
                            for (MenuItemInCart menuItemInCart : arrayListB0) {
                                in.swiggy.android.repositories.cart.interfaces.cart.a aVarL8 = l4();
                                int iP = aVarL8 != null ? aVarL8.p(menuItemInCart) : 0;
                                MenuItem menuItemM = menuItemInCart.m();
                                ArrayList arrayList3 = arrayList;
                                double dN = (menuItemM.mFinalPrice == null || menuItemM.e() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? 0.0d : menuItemM.n() - menuItemM.e();
                                for (int i4 = 0; i4 < iP; i4++) {
                                    arrayList2.add(Double.valueOf(dN));
                                }
                                arrayList = arrayList3;
                            }
                        }
                        arrayList = arrayList;
                    }
                    ?? r29 = arrayList;
                    double dU0 = CollectionsKt.u0(arrayList2);
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL9 = l4();
                    if (aVarL9 != null) {
                        aVarL9.L(r4() + dU0);
                    }
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL10 = l4();
                    if (aVarL10 != null) {
                        aVarL10.V("FinalPrice");
                    }
                    function0.invoke();
                    if (unlockedMessage.length() == 0) {
                        Object obj2 = q4().get();
                        obj2.getClass();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
                        in.swiggy.android.commons.utils.a aVar = this.J;
                        if (aVar == null) {
                            Intrinsics.l("appBuildDetails");
                            throw r29;
                        }
                        if (in.swiggy.android.dovoucher.di.a.u(iFeatureFlags, aVar)) {
                            spannableStringT4 = new SpannableString("");
                        } else {
                            if (dU0 > d2) {
                                unlockedMessage = defpackage.w.m(unlockedMessage, " Saving ", s.q(dU0));
                            }
                            spannableStringT4 = t4(unlockedMessage);
                        }
                    } else {
                        if (dU0 > d2) {
                            unlockedMessage = defpackage.w.m(unlockedMessage, " Saving ", s.q(dU0));
                        }
                        spannableStringT4 = t4(unlockedMessage);
                    }
                    spannableStringU4 = spannableStringT4;
                    i2 = 0;
                    r27 = r29;
                } else {
                    Object obj3 = null;
                    d2 = 0.0d;
                    String str3 = "<X>";
                    Boolean boolValueOf2 = spannableStringU5 != null ? Boolean.valueOf(StringsKt.K(spannableStringU5, "<X>", false)) : null;
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.e(boolValueOf2, bool)) {
                        int minItemCount = ((MenuOfferNudge) ref$ObjectRef.f87429a).getMinItemCount();
                        ArrayList arrayList4 = new ArrayList();
                        for (Map.Entry entry2 : this.L.entrySet()) {
                            MenuItemInCart menuItemInCart2 = (MenuItemInCart) entry2.getValue();
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL11 = l4();
                            ArrayList<MenuItemInCart> arrayListB1 = aVarL11 != null ? aVarL11.b0(menuItemInCart2.m()) : null;
                            if (arrayListB1 != null) {
                                for (MenuItemInCart menuItemInCart3 : arrayListB1) {
                                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL12 = l4();
                                    int iP2 = aVarL12 != null ? aVarL12.p(menuItemInCart3) : i3;
                                    String str4 = str3;
                                    double dL = menuItemInCart3.l() / ((double) iP2);
                                    for (int i5 = 0; i5 < iP2; i5++) {
                                        arrayList4.add(Double.valueOf(dL));
                                    }
                                    str3 = str4;
                                    i3 = 0;
                                }
                            }
                            str3 = str3;
                            i3 = 0;
                        }
                        String str5 = str3;
                        double dU1 = CollectionsKt.u0(CollectionsKt.r0(arrayList4).subList(0, minItemCount));
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL13 = l4();
                        if (aVarL13 != null) {
                            aVarL13.L(r4() + dU1);
                        }
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL14 = l4();
                        if (aVarL14 != null) {
                            aVarL14.V("");
                        }
                        function0.invoke();
                        String strQ = s.q(dU1);
                        int iA3 = f4().a(in.swiggy.android.foodcartcommons.b.laser_lemon_yellow);
                        String strT = x.t(unlockedMessage, str5, strQ, false);
                        SpannableString spannableStringT5 = t4(strT);
                        int iR = StringsKt.R(strT, strQ, 0, false, 6);
                        int length = strQ.length() + iR;
                        spannableStringT5.setSpan(new ForegroundColorSpan(iA3), iR, length, 18);
                        spannableStringT5.setSpan(new l(W3().a(Font.ExtraBold)), iR, length, 18);
                        spannableStringU4 = spannableStringT5;
                    } else if (Intrinsics.e(spannableStringU5 != null ? Boolean.valueOf(StringsKt.K(spannableStringU5, "<discounted_amount>", false)) : null, bool)) {
                        DiscountInfo discountInfo = ((MenuOfferNudge) ref$ObjectRef.f87429a).getDiscountInfo();
                        if (x.q(discountInfo != null ? discountInfo.getDiscountType() : null, "percentage", true)) {
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL15 = l4();
                            if (aVarL15 != null) {
                                dI0 = aVarL15.i0() - aVarL15.m();
                                if (dI0 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                    dI0 = 0.0d;
                                }
                            } else {
                                dI0 = 0.0d;
                            }
                            dDoubleValue = (dI0 * ((discountInfo == null || (maxValue = discountInfo.getMaxValue()) == null) ? 0.0d : maxValue.doubleValue())) / 100.0d;
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL16 = l4();
                        if (aVarL16 != null) {
                            aVarL16.L(r4() + dDoubleValue);
                        }
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL17 = l4();
                        if (aVarL17 != null) {
                            aVarL17.V("");
                        }
                        function0.invoke();
                        String strValueOf = String.valueOf((long) Math.floor(dDoubleValue));
                        String strT2 = x.t(unlockedMessage, "<discounted_amount>", strValueOf, false);
                        SpannableString spannableStringT6 = t4(strT2);
                        int iR2 = StringsKt.R(strT2, strValueOf, 0, false, 6);
                        spannableStringT6.setSpan(new l(W3().a(Font.ExtraBold)), iR2, strValueOf.length() + iR2, 18);
                        spannableStringU4 = spannableStringT6;
                    } else {
                        if (spannableStringU5 != null) {
                            i2 = 0;
                            boolValueOf = Boolean.valueOf(StringsKt.K(spannableStringU5, "<b>", false));
                        } else {
                            i2 = 0;
                            boolValueOf = null;
                        }
                        if (Intrinsics.e(boolValueOf, bool)) {
                            String string = spannableStringU5.toString();
                            string.getClass();
                            spannableStringU5 = t4(string);
                        }
                        spannableStringU4 = spannableStringU5;
                        i3 = 1;
                        r27 = obj3;
                    }
                    i3 = 0;
                    i2 = 0;
                    r27 = obj3;
                }
                iA2 = w4();
                r26 = r27;
                if (i3 != 0) {
                    r26 = r27;
                    if (r4() > d2) {
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL18 = l4();
                        if (aVarL18 != null) {
                            aVarL18.L(r4());
                        }
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL19 = l4();
                        if (aVarL19 != null) {
                            aVarL19.V("");
                        }
                        function0.invoke();
                        r26 = r27;
                    }
                }
            }
            str2 = logo2;
            r28 = r26;
        }
        SpannableString spannableString = spannableStringU4 == null ? new SpannableString("") : spannableStringU4;
        Integer numValueOf = Integer.valueOf(iA2);
        Integer numValueOf2 = Integer.valueOf(iA);
        Float fValueOf = Float.valueOf(f4().s(in.swiggy.android.commonsui.ui.g.dimen_34dp));
        Boolean boolValueOf3 = Boolean.valueOf(z);
        Boolean boolValueOf4 = Boolean.valueOf(z2);
        Boolean bool2 = Boolean.FALSE;
        Integer badgeType = menuOfferNudge.getBadgeType();
        this.w.d(spannableString, numValueOf, numValueOf2, fValueOf, boolValueOf3, str2, boolValueOf4, bool2, Integer.valueOf(badgeType != null ? badgeType.intValue() : i2));
        this.y.invoke(Boolean.TRUE);
        String strO = androidx.camera.camera2.internal.l.o(menuOfferNudge.getCouponCode(), "-offer-nudge");
        JSONObject jSONObject = new JSONObject();
        Integer badgeType2 = menuOfferNudge.getBadgeType();
        jSONObject.put("nudgeType", (badgeType2 != null && badgeType2.intValue() == 4) ? "blck" : "-");
        if (z && !menuOfferNudge.getLockedImpressionRecorded()) {
            menuOfferNudge.s();
            b4().a(b4().q("menu", strO, spannableStringU4 != null ? spannableStringU4.toString() : r28, "-", JSONObjectInstrumentation.toString(jSONObject)));
        } else {
            if (z || menuOfferNudge.getUnLockedImpressionRecorded()) {
                return;
            }
            menuOfferNudge.u();
            b4().a(b4().q("menu", strO, menuOfferNudge.getUnlockedMessage(), "-", JSONObjectInstrumentation.toString(jSONObject)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0186 A[PHI: r4
  0x0186: PHI (r4v14 int) = (r4v12 int), (r4v15 int), (r4v15 int), (r4v15 int), (r4v15 int) binds: [B:101:0x01c3, B:88:0x0180, B:87:0x017e, B:72:0x0157, B:73:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    public final void E4(final boolean z) throws JSONException {
        String croutonMessage;
        MenuOfferNudge menuOfferNudge;
        List<MenuOfferNudge> list;
        Double dValueOf;
        Double maxValue;
        Long value;
        Long value2;
        int i2 = 0;
        Restaurant restaurant = this.H;
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner = restaurant != null ? restaurant.cartOrderabilityNudge : null;
        if (cartOrderabilityNudgeBanner == null || (croutonMessage = cartOrderabilityNudgeBanner.getCroutonMessage()) == null) {
            croutonMessage = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
        double dV4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (aVarL4 != null) {
            long jLongValue = 0;
            if (v4(aVarL4) < ((cartOrderabilityNudgeBanner == null || (value2 = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value2.longValue()) && croutonMessage.length() > 0) {
                if (cartOrderabilityNudgeBanner != null && (value = cartOrderabilityNudgeBanner.getValue()) != null) {
                    jLongValue = value.longValue();
                }
                double d2 = jLongValue;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = l4();
                if (aVarL5 != null) {
                    dV4 = v4(aVarL5);
                }
                String strValueOf = String.valueOf((long) Math.ceil(d2 - dV4));
                strValueOf.getClass();
                SpannableString spannableStringT4 = t4(x.t(croutonMessage, "<amount>", strValueOf, false));
                Integer numValueOf = Integer.valueOf(in.swiggy.android.foodcartcommons.b.autopay_background_green);
                Integer numValueOf2 = Integer.valueOf(f4().a(f.white));
                Float fValueOf = Float.valueOf(f4().s(in.swiggy.android.commonsui.ui.g.dimen_34dp));
                Boolean bool = Boolean.TRUE;
                this.w.d(spannableStringT4, numValueOf, numValueOf2, fValueOf, bool, null, Boolean.FALSE, bool, 0);
                return;
            }
        }
        SpannableString spannableString = new SpannableString("");
        Integer numValueOf3 = Integer.valueOf(in.swiggy.android.foodcartcommons.b.autopay_background_green);
        Integer numValueOf4 = Integer.valueOf(f4().a(f.white));
        Float fValueOf2 = Float.valueOf(f4().s(in.swiggy.android.commonsui.ui.g.dimen_34dp));
        Boolean bool2 = Boolean.FALSE;
        this.w.d(spannableString, numValueOf3, numValueOf4, fValueOf2, bool2, null, bool2, bool2, 0);
        this.C.f(false);
        boolean zH4 = h4();
        int iJ4 = !zH4 ? j4() : 0;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL6 = l4();
        final double dV5 = aVarL6 != null ? v4(aVarL6) : 0.0d;
        Restaurant restaurant2 = this.H;
        if (restaurant2 == null || (list = restaurant2.nudgeBanners) == null) {
            menuOfferNudge = null;
        } else {
            menuOfferNudge = null;
            for (MenuOfferNudge menuOfferNudge2 : list) {
                if (zH4) {
                    menuOfferNudge2.getClass();
                    iJ4 = k4(menuOfferNudge2);
                }
                if (menuOfferNudge2.getMinValue() == dV4 && menuOfferNudge2.getMaxValue() == dV4) {
                    int iF = menuOfferNudge != null ? Intrinsics.f(menuOfferNudge.getMinItemCount(), menuOfferNudge2.getMinItemCount()) : i2;
                    String couponCode = menuOfferNudge2.getCouponCode();
                    int i3 = 1;
                    int i4 = (couponCode == null || couponCode.length() == 0) ? 1 : i2;
                    if (y4(menuOfferNudge2)) {
                        iJ4 = p4();
                    } else {
                        i3 = i2;
                    }
                    if (iJ4 >= menuOfferNudge2.getMinItemCount() && iF <= 0 && (i3 != 0 || i4 == 0)) {
                        menuOfferNudge = menuOfferNudge2;
                    } else if (i4 != 0) {
                        DiscountInfo discountInfo = menuOfferNudge2.getDiscountInfo();
                        if (dV5 > ((discountInfo == null || (maxValue = discountInfo.getMaxValue()) == null) ? dV4 : maxValue.doubleValue())) {
                            String couponCode2 = menuOfferNudge2.getCouponCode();
                            if (couponCode2 == null || couponCode2.length() == 0) {
                                this.G = menuOfferNudge2.getDiscountInfo();
                            }
                            menuOfferNudge = menuOfferNudge2;
                        }
                    }
                } else {
                    int iCompare = menuOfferNudge != null ? Double.compare(menuOfferNudge.getMinValue(), menuOfferNudge2.getMinValue()) : 0;
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL7 = l4();
                    if (aVarL7 != null) {
                        Object obj = q4().get();
                        obj.getClass();
                        dValueOf = Double.valueOf(n4(aVarL7, menuOfferNudge2, (IFeatureFlags) obj));
                    } else {
                        dValueOf = null;
                    }
                    if (dValueOf != null && dValueOf.doubleValue() >= menuOfferNudge2.getMinValue() && iCompare <= 0) {
                        menuOfferNudge = menuOfferNudge2;
                    }
                }
                i2 = 0;
                dV4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
        }
        if (menuOfferNudge == null) {
            A4();
            return;
        }
        if (Intrinsics.b(Double.valueOf(menuOfferNudge.getMinValue()), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) && Intrinsics.b(Double.valueOf(menuOfferNudge.getMaxValue()), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            MenuOfferNudge menuOfferNudge3 = this.D;
            if (((Unit) (menuOfferNudge3 != null ? new a0(iJ4, z, this, 4).invoke(menuOfferNudge3, menuOfferNudge) : null)) == null) {
                G4(menuOfferNudge, z);
                return;
            }
            return;
        }
        MenuOfferNudge menuOfferNudge4 = this.D;
        if (((Unit) (menuOfferNudge4 != null ? new Function2() { // from class: in.swiggy.android.menu.componentviewmodel.pop.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) throws JSONException {
                MenuOfferNudge menuOfferNudge5 = (MenuOfferNudge) obj2;
                MenuOfferNudge menuOfferNudge6 = (MenuOfferNudge) obj3;
                menuOfferNudge5.getClass();
                menuOfferNudge6.getClass();
                b bVar = this.f55753a;
                boolean z2 = z;
                if (menuOfferNudge5 != menuOfferNudge6) {
                    double maxValue2 = menuOfferNudge6.getMaxValue();
                    double d3 = dV5;
                    if (d3 < maxValue2 && d3 >= menuOfferNudge5.getMaxValue() && !menuOfferNudge5.getLottieShown()) {
                        bVar.F4(menuOfferNudge5, z2);
                        bVar.D = null;
                    } else {
                        bVar.F4(menuOfferNudge6, z2);
                    }
                } else {
                    bVar.F4(menuOfferNudge6, z2);
                }
                return Unit.f87273a;
            }
        }.invoke(menuOfferNudge4, menuOfferNudge) : null)) == null) {
            F4(menuOfferNudge, z);
        }
    }

    public final void F4(MenuOfferNudge menuOfferNudge, boolean z) throws JSONException {
        double dN4;
        b bVar;
        MenuOfferNudge menuOfferNudge2;
        menuOfferNudge.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
        if (aVarL4 != null) {
            Object obj = q4().get();
            obj.getClass();
            dN4 = n4(aVarL4, menuOfferNudge, (IFeatureFlags) obj);
        } else {
            dN4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        boolean z2 = dN4 < menuOfferNudge.getMaxValue();
        String strValueOf = String.valueOf((long) Math.ceil(menuOfferNudge.getMaxValue() - dN4));
        if (B4()) {
            bVar = this;
            menuOfferNudge2 = menuOfferNudge;
        } else {
            bVar = this;
            menuOfferNudge2 = menuOfferNudge;
            bVar.D4(menuOfferNudge2, z2, z, strValueOf, true);
        }
        bVar.D = menuOfferNudge2;
    }

    public final void G4(MenuOfferNudge menuOfferNudge, boolean z) throws JSONException {
        int iJ4;
        menuOfferNudge.getClass();
        if (y4(menuOfferNudge)) {
            iJ4 = p4();
        } else {
            iJ4 = j.C(Boolean.valueOf(h4())) ? j4() : k4(menuOfferNudge);
        }
        boolean z2 = iJ4 < menuOfferNudge.getMaxItemCount();
        this.D = menuOfferNudge;
        int maxItemCount = menuOfferNudge.getMaxItemCount() - iJ4;
        if (B4()) {
            return;
        }
        D4(menuOfferNudge, z2, z, String.valueOf(maxItemCount), false);
    }

    public final void H4() {
        int i2 = 27;
        this.v.b(m4().subscribeToCurrentItem().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.food.feature.offers.bottomsheet.a(this, i2), i2), new in.swiggy.android.feature.collection.compose.d(new r1(14), 28)));
    }

    public final boolean h4() {
        return com.airbnb.lottie.compose.a.h((IFeatureFlags) q4().get(), "and_bxgy_offer_enabled_v2", false).equals(Boolean.TRUE);
    }

    public final void i4() {
        Restaurant restaurant = this.H;
        String str = restaurant != null ? restaurant.mId : null;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
        if (!Intrinsics.e(str, aVarL4 != null ? aVarL4.g0() : null)) {
            H4();
            C4(true);
            return;
        }
        Restaurant restaurant2 = this.H;
        String str2 = restaurant2 != null ? restaurant2.mId : null;
        H4();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = l4();
        if (Intrinsics.e(str2, aVarL5 != null ? aVarL5.g0() : null)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL6 = l4();
            if (aVarL6 != null) {
                for (MenuItemInCart menuItemInCart : aVarL6.B()) {
                    MenuItem menuItemM = menuItemInCart.m();
                    menuItemM.getClass();
                    if (!x4(menuItemM) || menuItemInCart.m().z()) {
                        MenuItem menuItemM2 = menuItemInCart.m();
                        menuItemM2.getClass();
                        if (z4(menuItemM2) && !menuItemInCart.m().z()) {
                            this.M.put(menuItemInCart.m().mId, menuItemInCart);
                        }
                    } else {
                        this.L.put(menuItemInCart.m().mId, menuItemInCart);
                    }
                }
            }
            E4(true);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final int j4() {
        int iY = 0;
        for (Map.Entry entry : this.L.entrySet()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
            iY += aVarL4 != null ? aVarL4.Y(((MenuItemInCart) entry.getValue()).m()) : 0;
        }
        return iY;
    }

    public final int k4(MenuOfferNudge menuOfferNudge) {
        menuOfferNudge.getClass();
        int iY = 0;
        for (Map.Entry entry : this.L.entrySet()) {
            if (Intrinsics.e(((MenuItemInCart) entry.getValue()).m().nudgeType, menuOfferNudge.getType())) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
                iY += aVarL4 != null ? aVarL4.Y(((MenuItemInCart) entry.getValue()).m()) : 0;
            }
        }
        return iY;
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a l4() {
        return m4().getCart();
    }

    public final ICartService m4() {
        String str;
        IMroCartService iMroCartService = this.K;
        if (iMroCartService == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Restaurant restaurant = this.H;
        String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        return CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(string, null, 2, null));
    }

    public Function0 o4() {
        return (Function0) this.N.getF87262a();
    }

    public final int p4() {
        int iY = 0;
        for (Map.Entry entry : this.M.entrySet()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
            iY += aVarL4 != null ? aVarL4.Y(((MenuItemInCart) entry.getValue()).m()) : 0;
        }
        return iY;
    }

    public final dagger.a q4() {
        dagger.a aVar = this.I;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlag");
        throw null;
    }

    public final double r4() {
        DiscountInfo discountInfo;
        Double maxValue;
        Double maxValue2;
        DiscountInfo discountInfo2 = this.G;
        if (x.q(discountInfo2 != null ? discountInfo2.getDiscountType() : null, "flat", true)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = l4();
            double dV4 = aVarL4 != null ? v4(aVarL4) : 0.0d;
            DiscountInfo discountInfo3 = this.G;
            if (dV4 > ((discountInfo3 == null || (maxValue2 = discountInfo3.getMaxValue()) == null) ? 0.0d : maxValue2.doubleValue()) && (discountInfo = this.G) != null && (maxValue = discountInfo.getMaxValue()) != null) {
                return maxValue.doubleValue();
            }
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public int s4() {
        return ((Number) this.A.getF87262a()).intValue();
    }

    public final SpannableString t4(String str) {
        str.getClass();
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "<b>", "</b>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            int length = spannableStringBuilder.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                spannableStringBuilder.setSpan(new l(W3().a(Font.ExtraBold)), length, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) hVar.a());
                spannableStringBuilder.setSpan(new l(W3().a(this.E)), length, spannableStringBuilder.length(), 33);
            }
        }
        SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilder);
        spannableStringValueOf.getClass();
        return spannableStringValueOf;
    }

    public final SpannableString u4(SpannableString spannableString, MenuNudgeTagInfo menuNudgeTagInfo) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = new SpannableString(spannableString);
        if (StringsKt.K(spannableString, "<TagInfo>", false)) {
            String title = menuNudgeTagInfo != null ? menuNudgeTagInfo.getTitle() : null;
            in.swiggy.android.feature.landing.service.b bVar = new in.swiggy.android.feature.landing.service.b(2, spannableString, ref$ObjectRef, this);
            if (menuNudgeTagInfo != null && title != null) {
                bVar.invoke(menuNudgeTagInfo, title);
            }
        }
        return (SpannableString) ref$ObjectRef.f87429a;
    }

    public int w4() {
        return ((Number) this.B.getF87262a()).intValue();
    }

    public final boolean x4(MenuItem menuItem) {
        Boolean boolValueOf;
        List<MenuOfferNudge> list;
        boolean z;
        menuItem.getClass();
        String str = menuItem.nudgeType;
        boolean zC = j.C(Boolean.valueOf(str == null || str.length() == 0));
        boolean z2 = (x.q(menuItem.nudgeType, "FinalPrice", true) || x.q(menuItem.nudgeType, "CouponlessSild", true)) ? false : true;
        Restaurant restaurant = this.H;
        if (restaurant == null || (list = restaurant.nudgeBanners) == null) {
            boolValueOf = null;
        } else {
            List<MenuOfferNudge> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (Intrinsics.e(((MenuOfferNudge) it.next()).getType(), menuItem.nudgeType)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        boolean zE = Intrinsics.e(boolValueOf, Boolean.TRUE);
        if (j.C(Boolean.valueOf(h4()))) {
            return zC && z2;
        }
        return zC && zE && z2;
    }
}

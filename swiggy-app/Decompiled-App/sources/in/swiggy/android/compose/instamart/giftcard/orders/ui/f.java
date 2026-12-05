package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.j0;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.compose.foundation.p;
import androidx.compose.material.r0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.internal.x;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.widget.grid.dish.first.compose.kit.c0;
import in.swiggy.android.widget.grid.dish.first.compose.l0;
import in.swiggy.android.widget.grid.dish.first.compose.s0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33427a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f33434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f33435j;

    public /* synthetic */ f(q qVar, r0 r0Var, h1 h1Var, Function1 function1, in.swiggy.android.widget.rating.item.compose.kit.d dVar, b1 b1Var, l lVar, androidx.compose.foundation.shape.f fVar, y2 y2Var) {
        this.f33427a = 5;
        this.b = qVar;
        this.f33428c = r0Var;
        this.f33429d = h1Var;
        this.f33432g = function1;
        this.f33430e = dVar;
        this.f33431f = b1Var;
        this.f33433h = lVar;
        this.f33434i = fVar;
        this.f33435j = y2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        k0 k0Var;
        Window window;
        WindowManager windowManager;
        Display defaultDisplay;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        int i2 = this.f33427a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        final int i3 = 0;
        final int i4 = 2;
        Object obj3 = this.f33435j;
        Object obj4 = this.f33434i;
        Object obj5 = this.f33433h;
        Object obj6 = this.f33431f;
        Object obj7 = this.f33430e;
        Object obj8 = this.f33432g;
        Object obj9 = this.f33429d;
        Object obj10 = this.f33428c;
        Object obj11 = this.b;
        final int i5 = 1;
        switch (i2) {
            case 0:
                in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e eVar = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e) obj11;
                Function0 function0 = (Function0) obj10;
                in.swiggy.android.compose.instamart.error.j jVar = (in.swiggy.android.compose.instamart.error.j) obj7;
                in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) obj6;
                Function1 function1 = (Function1) obj8;
                Function1 function2 = (Function1) obj5;
                Function0 function3 = (Function0) obj9;
                Function1 function4 = (Function1) obj4;
                t tVar = (t) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    d0 d0VarA = g0.a(0, 0, i0Var, 3);
                    Object objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0VarA, 8));
                        i0Var.t0(objU);
                    }
                    y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) ((y2) objU).getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, "toolbarShadowAlpha", null, i0Var, 3072, 22);
                    androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    q qVarM = z2.m(p.d(k0Var2, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function5);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function7);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function8 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
                    Function1 function9 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function10);
                    i0Var.j0(1180063153);
                    boolean z2 = eVar instanceof in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a;
                    in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar2 = z2 ? (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) eVar : null;
                    String str = aVar2 != null ? aVar2.f33464a : null;
                    String strA = str != null ? str : "";
                    if (StringsKt.T(strA)) {
                        strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_screen_title);
                    }
                    i0Var.s(false);
                    k.g(strA, function0, null, i0Var, 0);
                    if (Intrinsics.e(eVar, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.d.f33468a)) {
                        i0Var.j0(1180069277);
                        k.c(null, i0Var, 0);
                        i0Var.s(false);
                    } else if (Intrinsics.e(eVar, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.c.f33467a)) {
                        i0Var.j0(1180071481);
                        in.swiggy.android.compose.instamart.error.i.b(jVar, aVar, k0Var2, 0, 0, function1, false, i0Var, 384, 88);
                        i0Var.s(false);
                    } else {
                        if (Intrinsics.e(eVar, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.b.f33466a)) {
                            i0Var.j0(1180080779);
                            in.swiggy.android.compose.instamart.error.i.b(new in.swiggy.android.compose.instamart.error.j(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_empty_title), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_empty_description), 52), aVar, k0Var2, 0, 0, null, false, i0Var, 384, 120);
                            i0Var.s(false);
                        } else {
                            if (!z2) {
                                throw defpackage.w.y(1180068713, i0Var, false);
                            }
                            i0Var.j0(1180098738);
                            q qVarL = com.facebook.appevents.codeless.i.L(n.b, 1.0f);
                            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function5);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0VarD, function6);
                            androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
                            androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
                            androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
                            k.d((in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) eVar, d0VarA, function2, function3, function4, tVar, null, i0Var, 0);
                            if (((Number) y2VarB.getValue()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                i0Var.j0(234189973);
                                k.h(((Number) y2VarB.getValue()).floatValue(), 0, i0Var, null);
                            } else {
                                i0Var.j0(227234286);
                            }
                            i0Var.s(false);
                            z = true;
                            i0Var.s(true);
                            i0Var.s(false);
                        }
                        i0Var.s(z);
                    }
                    z = true;
                    i0Var.s(z);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ViewCartLynxActivity viewCartLynxActivity = (ViewCartLynxActivity) obj11;
                String str2 = (String) obj10;
                String str3 = (String) obj9;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj7;
                String str4 = (String) obj6;
                String str5 = (String) obj8;
                in.swiggy.android.foodcart.a aVar3 = (in.swiggy.android.foodcart.a) obj5;
                Bundle bundle = (Bundle) obj4;
                Bundle bundle2 = (Bundle) obj3;
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                Integer num2 = (Integer) obj2;
                int iIntValue3 = num2.intValue();
                SharedPreferences sharedPreferences = viewCartLynxActivity.E;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.b bVar = viewCartLynxActivity.F;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsO0 = viewCartLynxActivity.O0();
                in.swiggy.android.feature.payment.services.interfaces.a aVar4 = viewCartLynxActivity.D;
                if (aVar4 == null) {
                    Intrinsics.l("paymentCartObjectService");
                    throw null;
                }
                String strF = ((in.swiggy.android.feature.payment.services.a) aVar4).f();
                IFoodCartMetadataService iFoodCartMetadataService = viewCartLynxActivity.R;
                if (iFoodCartMetadataService == null) {
                    Intrinsics.l("foodCartMetadataService");
                    throw null;
                }
                String cartSource = iFoodCartMetadataService.getCartSource(str2);
                String str6 = cartSource == null ? "" : cartSource;
                String str7 = (String) ref$ObjectRef.f87429a;
                in.swiggy.android.searchresults.guidedsearch.d dVar = viewCartLynxActivity.U;
                if (dVar == null) {
                    Intrinsics.l("r1FinalAddressUtil");
                    throw null;
                }
                in.swiggy.android.foodcart.f fVar = new in.swiggy.android.foodcart.f(false, strF, str6, str3, str7, dVar.e(), str4, str5, num, num2);
                if (viewCartLynxActivity.A == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                in.swiggy.android.repositories.cart.interfaces.c cVar = viewCartLynxActivity.O;
                if (cVar == null) {
                    Intrinsics.l("cartPrefetchService");
                    throw null;
                }
                in.swiggy.android.repositories.cart.interfaces.f fVar2 = viewCartLynxActivity.P;
                if (fVar2 == null) {
                    Intrinsics.l("mroPrefetchService");
                    throw null;
                }
                LynxData lynxDataA = in.swiggy.android.foodcart.e.a(sharedPreferences, bVar, iFeatureFlagsO0, fVar, "https://payments.swiggy.com/?flow=cart", false, cVar, fVar2, aVar3, str2, 32);
                if (bundle != null && Boolean.valueOf(bundle.containsKey("lynxData")).equals(Boolean.TRUE)) {
                    LynxData lynxData = (LynxData) bundle.getParcelable("lynxData");
                    LynxData lynxData2 = lynxData == null ? new LynxData(null, false, 0, null, null, null, false, null, 255, null) : lynxData;
                    LinkedHashMap linkedHashMapS = p0.s(lynxData2.getHeaders());
                    linkedHashMapS.put("fullscreenStatusbarHeight", String.valueOf(iIntValue2));
                    linkedHashMapS.put("fullscreenBottomOffset", String.valueOf(iIntValue3));
                    lynxDataA = LynxData.copy$default(lynxData2, null, false, 0, linkedHashMapS, null, null, false, null, 247, null);
                }
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("lynxData", lynxDataA);
                if (bundle != null) {
                    String string = bundle.getString("cartSource");
                    if (string == null) {
                        string = "";
                    }
                    bundle3.putString("cartSource", string);
                    String string2 = bundle.getString("cartEntry");
                    if (string2 == null) {
                        string2 = "";
                    }
                    bundle3.putString("cartEntry", string2);
                    String string3 = bundle.getString("source_screen");
                    if (string3 == null) {
                        string3 = "";
                    }
                    bundle3.putString("source_screen", string3);
                    String string4 = bundle.getString("extra_mro_cart_scope");
                    if (string4 == null) {
                        string4 = "";
                    }
                    bundle3.putString("extra_mro_cart_scope", string4);
                    String string5 = bundle.getString("selected_restaurant_id");
                    if (string5 == null) {
                        string5 = "";
                    }
                    bundle3.putString("selected_restaurant_id", string5);
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("selected_restaurant_ids");
                    if (stringArrayList != null) {
                        bundle3.putStringArrayList("selected_restaurant_ids", stringArrayList);
                    }
                    String string6 = bundle.getString("extra_inherited_mro_cart_scope");
                    bundle3.putString("extra_inherited_mro_cart_scope", string6 != null ? string6 : "");
                }
                if (viewCartLynxActivity.U0().c(bundle2)) {
                    viewCartLynxActivity.U0();
                    bundle3.putString("has_activity_recreated", "true");
                }
                in.swiggy.android.commonapp.navigator.a aVar5 = CartLynxFragment.j3;
                in.swiggy.android.navigation.a aVar6 = viewCartLynxActivity.L;
                if (aVar6 == null) {
                    Intrinsics.l("navigation");
                    throw null;
                }
                aVar5.getClass();
                viewCartLynxActivity.I = in.swiggy.android.commonapp.navigator.a.v(bundle3, aVar6);
                Bundle arguments = viewCartLynxActivity.S0().getArguments();
                if (arguments != null) {
                    FlowContext flowContext = bundle != null ? (FlowContext) bundle.getParcelable("flowContext") : null;
                    if (flowContext == null) {
                        flowContext = null;
                    }
                    arguments.putParcelable("flowContext", flowContext);
                }
                q1 q1VarBeginTransaction = viewCartLynxActivity.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonsui.ui.b.fragment_fade_out, 0, 0);
                q1VarBeginTransaction.j(in.swiggy.android.foodcart.i.viewCartActivityContainer, viewCartLynxActivity.S0(), "CartLynxFragment");
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                viewCartLynxActivity.U0().f(bundle2);
                viewCartLynxActivity.getOnBackPressedDispatcher().b(new j0(1, new in.swiggy.android.foodcart.k(viewCartLynxActivity, 4)), viewCartLynxActivity);
                in.swiggy.android.foodcart.viewmodels.b bVar2 = viewCartLynxActivity.g1;
                if (bVar2 != null) {
                    in.swiggy.android.foodcart.databinding.a aVar7 = viewCartLynxActivity.C;
                    if (aVar7 == null) {
                        Intrinsics.l("viewCartLynxBinding");
                        throw null;
                    }
                    CartLynxFragment cartLynxFragmentS0 = viewCartLynxActivity.S0();
                    final in.swiggy.android.foodcart.activityservices.impl.b bVar3 = bVar2.F;
                    if (bVar3 != null) {
                        bVar3.f51127h = aVar7;
                    }
                    if (bVar3 != null) {
                        bVar3.f51129j = bVar2;
                    }
                    if (bVar3 != null) {
                        bVar3.f51130k = cartLynxFragmentS0;
                    }
                    k0 k0Var3 = bVar2.P;
                    if (k0Var3 != null && (observableBoolean2 = k0Var3.k2) != null) {
                        observableBoolean2.f(true);
                    }
                    k0 k0Var4 = bVar2.P;
                    if (k0Var4 != null && (observableBoolean = k0Var4.t2) != null) {
                        observableBoolean.f(true);
                    }
                    k0 k0Var5 = bVar2.P;
                    if (k0Var5 != null) {
                        k0Var5.b0(true, false);
                    }
                    k0 k0Var6 = bVar2.P;
                    if (k0Var6 != null) {
                        x.e0(k0Var6, true, false);
                    }
                    if (bVar3 != null) {
                        Resources resources = bVar3.f51131l;
                        in.swiggy.android.mvvm.services.m mVar2 = (in.swiggy.android.mvvm.services.m) bVar3.f12629a;
                        in.swiggy.android.foodcart.databinding.a aVar8 = bVar3.f51127h;
                        if (aVar8 != null) {
                            CardView cardView = aVar8.x.B;
                            bVar3.f51128i = BottomSheetBehavior.y(cardView);
                            bVar3.H(false);
                            DisplayMetrics displayMetrics = new DisplayMetrics();
                            Activity activity = mVar2.getActivity();
                            if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                                defaultDisplay.getMetrics(displayMetrics);
                            }
                            int dimensionPixelSize = displayMetrics.heightPixels - resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_70dp);
                            int dimensionPixelSize2 = displayMetrics.widthPixels - (resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp) * 2);
                            cardView.getLayoutParams().height = dimensionPixelSize;
                            cardView.getLayoutParams().width = dimensionPixelSize2;
                            BottomSheetBehavior bottomSheetBehavior = bVar3.f51128i;
                            bottomSheetBehavior.getClass();
                            bottomSheetBehavior.L(4);
                            View view = aVar8.f10142e;
                            view.getClass();
                            com.google.common.util.concurrent.c.i(view, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(20, aVar8, bVar3));
                            Activity activity2 = mVar2.getActivity();
                            if (activity2 != null && (window = activity2.getWindow()) != null) {
                                window.setBackgroundDrawable(new ColorDrawable(0));
                            }
                            BottomSheetBehavior bottomSheetBehavior2 = bVar3.f51128i;
                            bottomSheetBehavior2.getClass();
                            bottomSheetBehavior2.s(new com.google.android.material.bottomsheet.e(bVar3, 3));
                            in.swiggy.android.foodcart.databinding.a aVar9 = bVar3.f51127h;
                            if (aVar9 != null) {
                                aVar9.x.C.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.foodcart.activityservices.impl.a
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ObservableField observableField;
                                        int i6 = i5;
                                        b bVar4 = bVar3;
                                        switch (i6) {
                                            case 0:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior3 = bVar4.f51128i;
                                                    bottomSheetBehavior3.getClass();
                                                    bottomSheetBehavior3.L(4);
                                                }
                                                break;
                                            case 1:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior4 = bVar4.f51128i;
                                                    bottomSheetBehavior4.getClass();
                                                    bottomSheetBehavior4.L(3);
                                                }
                                                break;
                                            default:
                                                in.swiggy.android.foodcart.viewmodels.b bVar5 = bVar4.f51129j;
                                                bVar4.G(String.valueOf((bVar5 == null || (observableField = bVar5.N) == null) ? null : (String) observableField.b));
                                                in.swiggy.android.foodcart.viewmodels.b bVar6 = bVar4.f51129j;
                                                if (bVar6 != null) {
                                                    bVar6.s4("content-item-detail", "click-full-menu-button", "", "", true, String.valueOf(ViewCartLynxActivity.A1.b));
                                                }
                                                CartLynxFragment cartLynxFragment = bVar4.f51130k;
                                                in.swiggy.android.swiggylynx.ui.w.l(cartLynxFragment != null ? cartLynxFragment.F2 : null, false, true);
                                                break;
                                        }
                                    }
                                });
                            }
                            in.swiggy.android.foodcart.databinding.a aVar10 = bVar3.f51127h;
                            if (aVar10 != null) {
                                aVar10.x.D.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.foodcart.activityservices.impl.a
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ObservableField observableField;
                                        int i6 = i3;
                                        b bVar4 = bVar3;
                                        switch (i6) {
                                            case 0:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior3 = bVar4.f51128i;
                                                    bottomSheetBehavior3.getClass();
                                                    bottomSheetBehavior3.L(4);
                                                }
                                                break;
                                            case 1:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior4 = bVar4.f51128i;
                                                    bottomSheetBehavior4.getClass();
                                                    bottomSheetBehavior4.L(3);
                                                }
                                                break;
                                            default:
                                                in.swiggy.android.foodcart.viewmodels.b bVar5 = bVar4.f51129j;
                                                bVar4.G(String.valueOf((bVar5 == null || (observableField = bVar5.N) == null) ? null : (String) observableField.b));
                                                in.swiggy.android.foodcart.viewmodels.b bVar6 = bVar4.f51129j;
                                                if (bVar6 != null) {
                                                    bVar6.s4("content-item-detail", "click-full-menu-button", "", "", true, String.valueOf(ViewCartLynxActivity.A1.b));
                                                }
                                                CartLynxFragment cartLynxFragment = bVar4.f51130k;
                                                in.swiggy.android.swiggylynx.ui.w.l(cartLynxFragment != null ? cartLynxFragment.F2 : null, false, true);
                                                break;
                                        }
                                    }
                                });
                            }
                            in.swiggy.android.foodcart.databinding.a aVar11 = bVar3.f51127h;
                            if (aVar11 != null) {
                                aVar11.x.A.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.foodcart.activityservices.impl.a
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ObservableField observableField;
                                        int i6 = i4;
                                        b bVar4 = bVar3;
                                        switch (i6) {
                                            case 0:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior3 = bVar4.f51128i;
                                                    bottomSheetBehavior3.getClass();
                                                    bottomSheetBehavior3.L(4);
                                                }
                                                break;
                                            case 1:
                                                if (((in.swiggy.android.commons.utils.contextservice.b) bVar4.f51124e).H()) {
                                                    BottomSheetBehavior bottomSheetBehavior4 = bVar4.f51128i;
                                                    bottomSheetBehavior4.getClass();
                                                    bottomSheetBehavior4.L(3);
                                                }
                                                break;
                                            default:
                                                in.swiggy.android.foodcart.viewmodels.b bVar5 = bVar4.f51129j;
                                                bVar4.G(String.valueOf((bVar5 == null || (observableField = bVar5.N) == null) ? null : (String) observableField.b));
                                                in.swiggy.android.foodcart.viewmodels.b bVar6 = bVar4.f51129j;
                                                if (bVar6 != null) {
                                                    bVar6.s4("content-item-detail", "click-full-menu-button", "", "", true, String.valueOf(ViewCartLynxActivity.A1.b));
                                                }
                                                CartLynxFragment cartLynxFragment = bVar4.f51130k;
                                                in.swiggy.android.swiggylynx.ui.w.l(cartLynxFragment != null ? cartLynxFragment.F2 : null, false, true);
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
                in.swiggy.android.foodcart.viewmodels.b bVar4 = viewCartLynxActivity.g1;
                if (bVar4 != null && (k0Var = bVar4.P) != null) {
                    new in.swiggy.dls.componentkit.basecrouton.ui.j(k0Var.x1, LifecycleOwnerKt.getLifecycleScope(viewCartLynxActivity), viewCartLynxActivity.getLifecycle(), new in.swiggy.android.foodcart.k(viewCartLynxActivity, i4));
                    new in.swiggy.dls.componentkit.basecrouton.ui.j(k0Var.A1, LifecycleOwnerKt.getLifecycleScope(viewCartLynxActivity), viewCartLynxActivity.getLifecycle(), new in.swiggy.android.foodcart.k(viewCartLynxActivity, 3));
                }
                ViewCartLynxActivity.C1.z(viewCartLynxActivity.C0);
                in.swiggy.android.feature.loyalty.a aVar12 = viewCartLynxActivity.V;
                if (aVar12 != null) {
                    aVar12.a();
                    return Unit.f87273a;
                }
                Intrinsics.l("loyaltyStore");
                throw null;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.d0.d((in.swiggy.android.widget.grid.dish.first.compose.kit.j0) obj11, (in.swiggy.android.widget.griddishfirst.view.di.a) obj7, (in.swiggy.android.widget.griddishfirst.view.di.a) obj6, (q) obj8, (Function0) obj10, (Function0) obj9, (Function0) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                l0.a((in.swiggy.android.widget.grid.dish.first.compose.kit.z) obj11, (in.swiggy.android.dls.imageloading.a) obj6, (q) obj7, (Function0) obj10, (Function0) obj9, (Function0) obj8, (Function0) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                s0.a((c0) obj11, (in.swiggy.android.dls.imageloading.a) obj6, (q) obj7, (Function0) obj10, (Function0) obj9, (Function0) obj8, (Function0) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                q qVar = (q) obj11;
                r0 r0Var = (r0) obj10;
                h1 h1Var = (h1) obj9;
                Function1 function11 = (Function1) obj8;
                in.swiggy.android.widget.rating.item.compose.kit.d dVar2 = (in.swiggy.android.widget.rating.item.compose.kit.d) obj7;
                b1 b1Var = (b1) obj6;
                l lVar = (l) obj5;
                androidx.compose.foundation.shape.f fVar3 = (androidx.compose.foundation.shape.f) obj4;
                y2 y2Var = (y2) obj3;
                m mVar3 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar3;
                if (i0Var2.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    String str8 = (String) h1Var.getValue();
                    q qVarE = n2.e(qVar, 1.0f);
                    androidx.compose.ui.graphics.b1 b1Var2 = new androidx.compose.ui.graphics.b1(((androidx.compose.ui.graphics.a0) r0Var.a(i0Var2).getValue()).f7017a);
                    androidx.compose.foundation.text.h1 h1Var2 = new androidx.compose.foundation.text.h1(0, 0, 7, 119);
                    boolean zG = i0Var2.g(h1Var) | i0Var2.g(function11) | i0Var2.g(dVar2);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.dish.compose.factory.j(14, function11, dVar2, h1Var);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.foundation.text.k.b(str8, (Function1) objU2, qVarE, false, false, b1Var, h1Var2, null, false, 0, 0, null, null, lVar, b1Var2, androidx.compose.runtime.internal.g.d(-946147889, new androidx.navigation3.runtime.a(lVar, fVar3, r0Var, h1Var, dVar2, y2Var, 2), i0Var2), i0Var2, 1572864, 199680, 8088);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e eVar, Function0 function0, in.swiggy.android.compose.instamart.error.j jVar, in.swiggy.android.dls.imageloading.a aVar, Function1 function1, Function1 function2, Function0 function3, Function1 function4, t tVar) {
        this.f33427a = 0;
        this.b = eVar;
        this.f33428c = function0;
        this.f33430e = jVar;
        this.f33431f = aVar;
        this.f33432g = function1;
        this.f33433h = function2;
        this.f33429d = function3;
        this.f33434i = function4;
        this.f33435j = tVar;
    }

    public /* synthetic */ f(ViewCartLynxActivity viewCartLynxActivity, String str, String str2, Ref$ObjectRef ref$ObjectRef, String str3, String str4, in.swiggy.android.foodcart.a aVar, Bundle bundle, Bundle bundle2) {
        this.f33427a = 1;
        this.b = viewCartLynxActivity;
        this.f33428c = str;
        this.f33429d = str2;
        this.f33430e = ref$ObjectRef;
        this.f33431f = str3;
        this.f33432g = str4;
        this.f33433h = aVar;
        this.f33434i = bundle;
        this.f33435j = bundle2;
    }

    public /* synthetic */ f(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i2) {
        this.f33427a = 2;
        this.b = j0Var;
        this.f33430e = aVar;
        this.f33431f = aVar2;
        this.f33432g = qVar;
        this.f33428c = function0;
        this.f33429d = function1;
        this.f33433h = function2;
        this.f33434i = function3;
        this.f33435j = function4;
    }

    public /* synthetic */ f(Object obj, in.swiggy.android.dls.imageloading.a aVar, q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i2, int i3) {
        this.f33427a = i3;
        this.b = obj;
        this.f33431f = aVar;
        this.f33430e = qVar;
        this.f33428c = function0;
        this.f33429d = function1;
        this.f33432g = function2;
        this.f33433h = function3;
        this.f33434i = function4;
        this.f33435j = function5;
    }
}

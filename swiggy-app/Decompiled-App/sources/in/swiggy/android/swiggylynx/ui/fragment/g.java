package in.swiggy.android.swiggylynx.ui.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.d2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appsflyer.AppsFlyerLib;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.WhitelistedDeeplinkDomainConfig;
import in.swiggy.android.swiggylynx.ui.u;
import in.swiggy.android.swiggylynx.utils.IllegalHostException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LynxFragment f65971a;

    public /* synthetic */ g(LynxFragment lynxFragment) {
        this.f65971a = lynxFragment;
    }

    /* JADX WARN: Code duplicated, block: B:217:0x0596  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        SwiggyLynxWebView swiggyLynxWebView;
        boolean z;
        String name2;
        String name3;
        boolean z2;
        ArrayList arrayList;
        SwiggyLynxWebView swiggyLynxWebView2;
        Object obj2;
        String str;
        boolean z3;
        String string;
        Method method;
        Bundle arguments;
        LynxFragment lynxFragment = this.f65971a;
        Stack stack = lynxFragment.S;
        q qVar = (q) obj;
        h hVar = LynxFragment.Companion;
        Object obj3 = null;
        if (qVar instanceof p) {
            r rVar = ((p) qVar).f65983a;
            boolean z4 = rVar.f65986d;
            String str2 = rVar.f65984a;
            String strSubstring = "LynxFragment";
            Context f30397e = lynxFragment.getF30397e();
            if (f30397e != null) {
                try {
                    swiggyLynxWebView = new SwiggyLynxWebView(f30397e);
                } catch (AndroidRuntimeException e2) {
                    if (LynxFragment.class.isAnonymousClass()) {
                        name = LynxFragment.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = "LynxFragment";
                    }
                    w.l(name, e2);
                    swiggyLynxWebView = null;
                }
                if (swiggyLynxWebView == null) {
                    lynxFragment.u1().G.addView(LayoutInflater.from(lynxFragment.getF30397e()).inflate(in.swiggy.android.swiggylynx.f.lynx_error_view_layout, (ViewGroup) null, false));
                } else {
                    int i2 = 1;
                    if (lynxFragment.N1() && (arguments = lynxFragment.getArguments()) != null && arguments.getBoolean("widgetBackgroundTransparency", false)) {
                        swiggyLynxWebView.setBackgroundColor(0);
                    }
                    lynxFragment.u1().G.addView(swiggyLynxWebView);
                    stack.push(swiggyLynxWebView);
                    lynxFragment.C1().c(str2);
                    swiggyLynxWebView.setViewUpdateHandler(lynxFragment);
                    if (lynxFragment.M1() || ((Boolean) lynxFragment.w2.getF87262a()).booleanValue()) {
                        com.phonepe.intent.sdk.api.c cVar = new com.phonepe.intent.sdk.api.c(13, lynxFragment, swiggyLynxWebView);
                        WeakHashMap weakHashMap = x0.f10008a;
                        o0.m(swiggyLynxWebView, cVar);
                        swiggyLynxWebView.requestApplyInsets();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (SwiggyLynxPluginData swiggyLynxPluginData : lynxFragment.I1().G) {
                        if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.SwiggyLynxCorePluginData) {
                            String str3 = rVar.f65984a;
                            String str4 = rVar.b;
                            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(m.class);
                            Bundle arguments2 = lynxFragment.getArguments();
                            if (arguments2 == null) {
                                Object obj4 = obj3;
                                d2.o(lynxFragment, "Fragment ", " has null arguments");
                                return obj4;
                            }
                            androidx.collection.g gVar = androidx.navigation.h.b;
                            Method method2 = (Method) gVar.get(fVarA);
                            if (method2 == null) {
                                method = com.facebook.appevents.internal.e.u(fVarA).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, i2));
                                gVar.put(fVarA, method);
                                method.getClass();
                            } else {
                                method = method2;
                            }
                            Object objInvoke = method.invoke(null, arguments2);
                            objInvoke.getClass();
                            String str5 = ((m) ((androidx.navigation.g) objInvoke)).f65977c;
                            Map map = ((SwiggyLynxPluginData.SwiggyLynxCorePluginData) swiggyLynxPluginData).b;
                            String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(lynxFragment.requireContext());
                            in.swiggy.android.commons.remoteConfig.a aVar = lynxFragment.l2;
                            if (aVar == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            in.swiggy.android.repositories.address.a aVar2 = lynxFragment.p2;
                            if (aVar2 == null) {
                                Intrinsics.l("addressStore");
                                throw null;
                            }
                            in.swiggy.android.dataencryption.userdetails.g gVar2 = lynxFragment.r2;
                            if (gVar2 == null) {
                                Intrinsics.l("userDetailsUseCase");
                                throw null;
                            }
                            z2 = false;
                            in.swiggy.android.swiggylynx.ui.fragment.utils.b.a(lynxFragment, str3, str4, arrayList2, str5, map, appsFlyerUID, aVar, aVar2, gVar2);
                            arrayList = arrayList2;
                            str = str2;
                            swiggyLynxWebView2 = swiggyLynxWebView;
                            obj2 = null;
                        } else {
                            SwiggyLynxWebView swiggyLynxWebView3 = swiggyLynxWebView;
                            z2 = false;
                            if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.DashPluginData) {
                                Bundle arguments3 = lynxFragment.getArguments();
                                if (arguments3 == null || (string = arguments3.getString("source_screen")) == null) {
                                    string = "";
                                }
                                String str6 = string;
                                str2.getClass();
                                io.reactivex.disposables.a aVarH1 = lynxFragment.H1();
                                in.swiggy.android.swiggylynx.headers.b bVar = lynxFragment.I1().f65993a;
                                ICartServiceProvider iCartServiceProvider = lynxFragment.C0;
                                if (iCartServiceProvider == null) {
                                    Intrinsics.l("cartServiceProvider");
                                    throw null;
                                }
                                ICartService lastInteractedCartService$default = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider, lynxFragment.w1().c(), (String) null, 2, (Object) null);
                                androidx.camera.view.c cVar2 = lynxFragment.w1().p;
                                in.swiggy.android.permission.e eVar = lynxFragment.L2;
                                in.swiggy.android.swiggylocation.base.a aVar3 = lynxFragment.t2;
                                if (aVar3 == null) {
                                    Intrinsics.l("addressPresentation");
                                    throw null;
                                }
                                String str7 = str2;
                                ArrayList arrayList3 = arrayList2;
                                arrayList3.add(new in.swiggy.android.swiggylynx.lynxFragment.a(lynxFragment, aVarH1, bVar, str7, lastInteractedCartService$default, cVar2, eVar, str6, aVar3));
                                LayoutInflater.Factory activity = lynxFragment.getActivity();
                                in.swiggy.android.bottombar.interfaces.a aVar4 = activity instanceof in.swiggy.android.bottombar.interfaces.a ? (in.swiggy.android.bottombar.interfaces.a) activity : null;
                                if (aVar4 != null) {
                                    arrayList3.add(new in.swiggy.android.swiggylynx.plugin.b(aVar4));
                                }
                                arrayList = arrayList3;
                                swiggyLynxWebView2 = swiggyLynxWebView3;
                                obj2 = null;
                                str = str7;
                            } else {
                                String str8 = str2;
                                ArrayList arrayList4 = arrayList2;
                                if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.PaymentLynxPluginData) {
                                    String str9 = ((SwiggyLynxPluginData.PaymentLynxPluginData) swiggyLynxPluginData).f64931a;
                                    if (str9 != null) {
                                        lynxFragment.D2 = str9;
                                    }
                                    str8.getClass();
                                    FragmentActivity fragmentActivityRequireActivity = lynxFragment.requireActivity();
                                    fragmentActivityRequireActivity.getClass();
                                    in.swiggy.android.repositories.interfaces.a aVar5 = lynxFragment.w1().b;
                                    in.swiggy.android.analytics.newrelic.b bVar2 = lynxFragment.w1().f65961m;
                                    SharedPreferences sharedPreferences = lynxFragment.w1().f65953e;
                                    in.swiggy.android.payment.utility.inappupi.a aVar6 = lynxFragment.a2;
                                    if (aVar6 == null) {
                                        Intrinsics.l("inAppUPIManager");
                                        throw null;
                                    }
                                    com.google.android.play.core.integrity.d dVar = lynxFragment.h2;
                                    if (dVar == null) {
                                        Intrinsics.l("juspayAnalyticsHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e eVar2 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e(fragmentActivityRequireActivity, aVar5, bVar2, sharedPreferences, aVar6, dVar, lynxFragment.w1().o);
                                    in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d dVar2 = new in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.d(lynxFragment.w1().f65953e, eVar2, lynxFragment.H1());
                                    SharedPreferences sharedPreferencesF1 = lynxFragment.F1();
                                    in.swiggy.android.payment.utility.inappupi.a aVar7 = lynxFragment.a2;
                                    if (aVar7 == null) {
                                        Intrinsics.l("inAppUPIManager");
                                        throw null;
                                    }
                                    in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d dVar3 = new in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.d(sharedPreferencesF1, eVar2, aVar7, lynxFragment.H1());
                                    FragmentActivity fragmentActivityRequireActivity2 = lynxFragment.requireActivity();
                                    fragmentActivityRequireActivity2.getClass();
                                    AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity2;
                                    ICartServiceProvider iCartServiceProvider2 = lynxFragment.C0;
                                    if (iCartServiceProvider2 == null) {
                                        Intrinsics.l("cartServiceProvider");
                                        throw null;
                                    }
                                    in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider2, lynxFragment.w1().c(), (String) null, 2, (Object) null).getCart();
                                    cart.getClass();
                                    io.reactivex.disposables.a aVarH2 = lynxFragment.H1();
                                    in.swiggy.android.analytics.impl.a aVar8 = lynxFragment.w1().f65952d;
                                    SharedPreferences sharedPreferences2 = lynxFragment.w1().f65953e;
                                    in.swiggy.android.analytics.newrelic.b bVar3 = lynxFragment.w1().f65961m;
                                    in.swiggy.android.navigation.a aVar9 = lynxFragment.w1().f65956h;
                                    in.swiggy.android.deeplink.c cVar3 = lynxFragment.w1().f65959k;
                                    boolean z5 = z4;
                                    in.swiggy.android.dash.postorder.a aVar10 = lynxFragment.c1;
                                    if (aVar10 == null) {
                                        Intrinsics.l("dashPostOrderHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.dash.postorder.c cVar4 = lynxFragment.e1;
                                    if (cVar4 == null) {
                                        Intrinsics.l("instamaxPostOrderHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.dash.postorder.b bVar4 = lynxFragment.g1;
                                    if (bVar4 == null) {
                                        Intrinsics.l("insanelygoodPostOrderHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.accounts.fragmentservices.impl.e eVar3 = lynxFragment.p1;
                                    if (eVar3 == null) {
                                        Intrinsics.l("giftingPostOrderHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.repositories.interfaces.a aVar11 = lynxFragment.A0;
                                    if (aVar11 == null) {
                                        Intrinsics.l(LogSubCategory.Action.USER);
                                        throw null;
                                    }
                                    in.swiggy.android.tejas.feature.irctc.a aVar12 = lynxFragment.d2;
                                    if (aVar12 == null) {
                                        Intrinsics.l("irctcDataProvider");
                                        throw null;
                                    }
                                    c0 c0Var = lynxFragment.k2;
                                    if (c0Var == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    ICartServiceProvider iCartServiceProvider3 = lynxFragment.C0;
                                    if (iCartServiceProvider3 == null) {
                                        Intrinsics.l("cartServiceProvider");
                                        throw null;
                                    }
                                    r rVar2 = rVar;
                                    LynxFragment lynxFragment2 = lynxFragment;
                                    rVar = rVar2;
                                    z4 = z5;
                                    swiggyLynxWebView2 = swiggyLynxWebView3;
                                    in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d dVar4 = new in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.d(appCompatActivity, str9, cart, aVarH2, aVar8, sharedPreferences2, bVar3, aVar9, null, false, cVar3, lynxFragment2, aVar10, cVar4, bVar4, eVar3, str8, aVar11, aVar12, c0Var, iCartServiceProvider3, null, null, lynxFragment.t1(), lynxFragment.w1().o, null, 39845888);
                                    lynxFragment = lynxFragment2;
                                    str = str8;
                                    SharedPreferences sharedPreferences3 = lynxFragment.w1().f65953e;
                                    in.swiggy.android.analytics.newrelic.b bVar5 = lynxFragment.w1().f65961m;
                                    in.swiggy.android.repositories.interfaces.b bVar6 = lynxFragment.x1;
                                    if (bVar6 == null) {
                                        Intrinsics.l("xpExperimentContext");
                                        throw null;
                                    }
                                    FragmentActivity fragmentActivityRequireActivity3 = lynxFragment.requireActivity();
                                    fragmentActivityRequireActivity3.getClass();
                                    in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d dVar5 = new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.d(lynxFragment, sharedPreferences3, bVar5, false, null, bVar6, LifecycleOwnerKt.getLifecycleScope(fragmentActivityRequireActivity3));
                                    io.reactivex.disposables.a aVarH3 = lynxFragment.H1();
                                    in.swiggy.android.analytics.newrelic.b bVar7 = lynxFragment.w1().f65961m;
                                    lynxFragment.requireActivity().getClass();
                                    in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar5 = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c(aVarH3, lynxFragment, bVar7, lynxFragment.F1());
                                    FragmentActivity activity2 = lynxFragment.getActivity();
                                    if (activity2 != null) {
                                        Context applicationContext = activity2.getApplicationContext();
                                        applicationContext.getClass();
                                        lynxFragment.init(applicationContext);
                                        z3 = false;
                                        obj2 = null;
                                        arrayList = arrayList4;
                                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.d(lynxFragment, lynxFragment.w1().f65961m, false, null));
                                    } else {
                                        arrayList = arrayList4;
                                        z3 = false;
                                        obj2 = null;
                                    }
                                    in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b bVar8 = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.b(cVar5, lynxFragment.w1().f65953e, lynxFragment.D1());
                                    arrayList.add(dVar4);
                                    arrayList.add(dVar5);
                                    arrayList.add(dVar2);
                                    arrayList.add(dVar3);
                                    arrayList.add(bVar8);
                                } else {
                                    rVar = rVar;
                                    z4 = z4;
                                    arrayList = arrayList4;
                                    swiggyLynxWebView2 = swiggyLynxWebView3;
                                    obj2 = null;
                                    str = str8;
                                    z3 = false;
                                    if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.PermissionPluginData) {
                                        LayoutInflater.Factory factoryRequireActivity = lynxFragment.requireActivity();
                                        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.c cVar6 = factoryRequireActivity instanceof in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.c ? (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.c) factoryRequireActivity : null;
                                        if (cVar6 != null) {
                                            arrayList.add(((HomeActivity) cVar6).x);
                                        }
                                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.LocationPluginData) {
                                        in.swiggy.koordinates.compass.core.b bVarZ1 = lynxFragment.z1();
                                        in.swiggy.android.navigation.a aVar13 = lynxFragment.w1().f65956h;
                                        in.swiggy.android.swiggylocation.reverseGeocode.a aVar14 = lynxFragment.Y1;
                                        if (aVar14 == null) {
                                            Intrinsics.l("reverseGeoCodeManager");
                                            throw null;
                                        }
                                        in.swiggy.android.repositories.interfaces.a aVar15 = lynxFragment.A0;
                                        if (aVar15 == null) {
                                            Intrinsics.l(LogSubCategory.Action.USER);
                                            throw null;
                                        }
                                        in.swiggy.android.swiggylocation.base.a aVar16 = lynxFragment.t2;
                                        if (aVar16 == null) {
                                            Intrinsics.l("addressPresentation");
                                            throw null;
                                        }
                                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.location.c(lynxFragment, bVarZ1, aVar13, aVar14, aVar15, aVar16));
                                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.MenuListPluginData) {
                                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.menulistplugin.c(lynxFragment.B1()));
                                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.IrctcPluginData) {
                                        in.swiggy.android.tejas.feature.irctc.a aVar17 = lynxFragment.d2;
                                        if (aVar17 == null) {
                                            Intrinsics.l("irctcDataProvider");
                                            throw null;
                                        }
                                        LynxFragment lynxFragment3 = lynxFragment;
                                        LynxFragment$initialisePlugins$1$2 lynxFragment$initialisePlugins$1$2 = new LynxFragment$initialisePlugins$1$2(0, lynxFragment3, LynxFragment.class, "closeView", "closeView()V", 0);
                                        LynxFragment$initialisePlugins$1$3 lynxFragment$initialisePlugins$1$3 = new LynxFragment$initialisePlugins$1$3(0, lynxFragment3, LynxFragment.class, "closeApp", "closeApp()V", 0);
                                        lynxFragment = lynxFragment3;
                                        LayoutInflater.Factory activity3 = lynxFragment.getActivity();
                                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.irctcplugin.d(aVar17, lynxFragment$initialisePlugins$1$2, lynxFragment$initialisePlugins$1$3, activity3 instanceof in.swiggy.android.pnrscan_kit.b ? (in.swiggy.android.pnrscan_kit.b) activity3 : null));
                                    } else if (swiggyLynxPluginData instanceof SwiggyLynxPluginData.AppScannerPluginData) {
                                        PackageManager packageManager = lynxFragment.requireContext().getPackageManager();
                                        packageManager.getClass();
                                        arrayList.add(new in.swiggy.android.appscanner.c(packageManager));
                                    } else if (Intrinsics.e(swiggyLynxPluginData, SwiggyLynxPluginData.DynamicHeightWebViewPluginData.f64925a)) {
                                        arrayList.add(new in.swiggy.android.swiggylynx.plugin.dynamicHeight.c((in.swiggy.android.swiggylynx.plugin.dynamicHeight.a) lynxFragment.P2.getValue(lynxFragment, LynxFragment.R2[0])));
                                    }
                                }
                            }
                            arrayList2 = arrayList;
                            obj3 = obj2;
                            z4 = z4;
                            swiggyLynxWebView = swiggyLynxWebView2;
                            i2 = 1;
                            str2 = str;
                            rVar = rVar;
                        }
                        z3 = z2;
                        arrayList2 = arrayList;
                        obj3 = obj2;
                        z4 = z4;
                        swiggyLynxWebView = swiggyLynxWebView2;
                        i2 = 1;
                        str2 = str;
                        rVar = rVar;
                    }
                    SwiggyLynxWebView swiggyLynxWebView4 = swiggyLynxWebView;
                    r rVar3 = rVar;
                    boolean z6 = z4;
                    String str10 = str2;
                    WhitelistedDeeplinkDomainConfig whitelistedDeeplinkDomainConfigV3 = lynxFragment.I1().V3();
                    String strA = k.a.A(str10);
                    if (strA.equals("invalid")) {
                        if (LynxFragment.Companion.getClass().isAnonymousClass()) {
                            name3 = h.class.getName();
                            if (name3.length() > 23) {
                                name3 = name3.substring(name3.length() - 23, name3.length());
                            }
                        } else {
                            name3 = h.class.getSimpleName();
                            if (name3.length() > 23) {
                                name3 = name3.substring(0, 23);
                            }
                        }
                        w.l(name3, new IllegalHostException(str10));
                    }
                    Bundle arguments4 = lynxFragment.getArguments();
                    if (Intrinsics.e(arguments4 != null ? arguments4.getString("source_screen") : null, "deeplink")) {
                        z = true;
                    } else {
                        Bundle arguments5 = lynxFragment.getArguments();
                        if (Intrinsics.e(arguments5 != null ? arguments5.getString("source_screen") : null, "login")) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolean z7 = in.swiggy.android.commons.utils.c.I(strA, whitelistedDeeplinkDomainConfigV3.f65939a, new in.swiggy.android.swiggylynx.plugin.cart.h(10)) || !z;
                    try {
                        com.swiggy.lynx.plugin.a[] aVarArr = (com.swiggy.lynx.plugin.a[]) arrayList2.toArray(new com.swiggy.lynx.plugin.a[0]);
                        SwiggyLynxWebView swiggyLynxWebView5 = swiggyLynxWebView4;
                        swiggyLynxWebView5.setPlugins((com.swiggy.lynx.plugin.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
                        swiggyLynxWebView5.setWhiteListedDomains(whitelistedDeeplinkDomainConfigV3.f65939a);
                        in.swiggy.android.swiggylynx.webviewclient.e eVar4 = lynxFragment.U;
                        if (eVar4 == null) {
                            Intrinsics.l("webViewClient");
                            throw null;
                        }
                        swiggyLynxWebView5.setWebViewClient(eVar4);
                        if (z7 && !strA.equals("invalid")) {
                            String str11 = rVar3.f65984a;
                            in.swiggy.android.repositories.interfaces.a aVar18 = lynxFragment.A0;
                            if (aVar18 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar7 = lynxFragment.c0;
                            if (cVar7 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.koordinates.compass.core.b bVarZ2 = lynxFragment.z1();
                            String str12 = rVar3.b;
                            in.swiggy.android.repositories.interfaces.b bVar9 = lynxFragment.x1;
                            if (bVar9 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            SharedPreferences sharedPreferencesF2 = lynxFragment.F1();
                            IFeatureFlags iFeatureFlagsX1 = lynxFragment.x1();
                            String cartAddressId$default = IFoodCartMetadataService.getCartAddressId$default(lynxFragment.w1().f65957i, null, 1, null);
                            in.swiggy.android.commons.utils.a aVarT1 = lynxFragment.t1();
                            in.swiggy.android.feature.ozone.a aVar19 = lynxFragment.Z1;
                            if (aVar19 == null) {
                                Intrinsics.l("ozoneStorageManager");
                                throw null;
                            }
                            String strValueOf = String.valueOf(lynxFragment.R1());
                            String strValueOf2 = String.valueOf(lynxFragment.I1().w);
                            Map mapD = in.swiggy.android.swiggylynx.ui.w.d(lynxFragment.I1().G);
                            String appsFlyerUID2 = AppsFlyerLib.getInstance().getAppsFlyerUID(lynxFragment.requireContext());
                            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) lynxFragment.t1()).a();
                            in.swiggy.android.commons.remoteConfig.a aVar20 = lynxFragment.l2;
                            if (aVar20 == null) {
                                Intrinsics.l("remoteConfig");
                                throw null;
                            }
                            String strValueOf3 = String.valueOf(com.payu.crashlogger.e.B(aVar20));
                            in.swiggy.android.searchresults.guidedsearch.d dVar6 = lynxFragment.n2;
                            if (dVar6 == null) {
                                Intrinsics.l("r1FinalAddressUtil");
                                throw null;
                            }
                            String strValueOf4 = String.valueOf(dVar6.e());
                            in.swiggy.android.repositories.address.a aVar21 = lynxFragment.p2;
                            if (aVar21 == null) {
                                Intrinsics.l("addressStore");
                                throw null;
                            }
                            in.swiggy.android.swiggylocation.base.a aVar22 = lynxFragment.t2;
                            if (aVar22 == null) {
                                Intrinsics.l("addressPresentation");
                                throw null;
                            }
                            in.swiggy.android.instamart.repository.k kVar = lynxFragment.v2;
                            if (kVar == null) {
                                Intrinsics.l("storeIdRepository");
                                throw null;
                            }
                            in.swiggy.android.repositories.cart.interfaces.c cVar8 = lynxFragment.x2;
                            if (cVar8 == null) {
                                Intrinsics.l("cartPrefetchService");
                                throw null;
                            }
                            in.swiggy.android.repositories.cart.interfaces.f fVar = lynxFragment.y2;
                            if (fVar == null) {
                                Intrinsics.l("mroPrefetchService");
                                throw null;
                            }
                            in.swiggy.android.swiggylynx.ui.w.b(str11, aVar18, cVar7, bVarZ2, str12, bVar9, sharedPreferencesF2, iFeatureFlagsX1, cartAddressId$default, swiggyLynxWebView5, aVarT1, aVar19, strValueOf, strValueOf2, null, null, mapD, appsFlyerUID2, null, null, null, appTypeA, strValueOf3, strValueOf4, aVar21, null, aVar22, null, kVar, cVar8, fVar, null, -1979662336);
                            in.swiggy.android.dependencyconfig.g gVarB1 = lynxFragment.B1();
                            ICartServiceProvider iCartServiceProvider4 = lynxFragment.C0;
                            if (iCartServiceProvider4 == null) {
                                Intrinsics.l("cartServiceProvider");
                                throw null;
                            }
                            ICartService lastInteractedCartService$default2 = CartServiceProviderExtensionsKt.getLastInteractedCartService$default(iCartServiceProvider4, lynxFragment.w1().c(), (String) null, 2, (Object) null);
                            IFeatureFlags iFeatureFlagsX2 = lynxFragment.x1();
                            in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar3 = lynxFragment.w1().q;
                            in.swiggy.android.analytics.newrelic.b bVarD1 = lynxFragment.D1();
                            androidx.camera.view.c cVar9 = lynxFragment.u2;
                            if (cVar9 == null) {
                                Intrinsics.l("imLynxUtils");
                                throw null;
                            }
                            in.swiggy.android.repositories.cart.interfaces.c cVar10 = lynxFragment.x2;
                            if (cVar10 == null) {
                                Intrinsics.l("cartPrefetchService");
                                throw null;
                            }
                            in.swiggy.android.repositories.cart.interfaces.f fVar2 = lynxFragment.y2;
                            if (fVar2 == null) {
                                Intrinsics.l("mroPrefetchService");
                                throw null;
                            }
                            u.a(swiggyLynxWebView5, gVarB1, lastInteractedCartService$default2, iFeatureFlagsX2, gVar3, bVarD1, cVar9, cVar10, fVar2, null, null, null, null, swiggyLynxWebView5.getContext().getPackageManager(), lynxFragment.F1(), 7680);
                            swiggyLynxWebView5 = swiggyLynxWebView5;
                            in.swiggy.android.swiggylynx.webchromeclient.c cVar11 = lynxFragment.W;
                            if (cVar11 == null) {
                                Intrinsics.l("chromeClient");
                                throw null;
                            }
                            swiggyLynxWebView5.setWebChromeClient(cVar11);
                            swiggyLynxWebView5.getSettings().setMediaPlaybackRequiresUserGesture(false);
                            swiggyLynxWebView5.f(str10, rVar3.f65985c, z6);
                            lynxFragment.A1().a(lynxFragment.A1().g("web_view", "LYNX_FRAGMENT", str10, "-"));
                        } else if (whitelistedDeeplinkDomainConfigV3.b) {
                            ErrorViewV2 errorViewV2 = lynxFragment.u1().A;
                            errorViewV2.setErrorType(5);
                            errorViewV2.setVisibility(0);
                            errorViewV2.setActionClickListener(new a(lynxFragment, 3));
                            lynxFragment.A1().a(lynxFragment.A1().g(Labels.Android.WEBVIEW, "impression-webview-error", str10, "-"));
                            HashMap map2 = new HashMap();
                            map2.put(PaymentConstants.URL, str10);
                            lynxFragment.D1().h("url_not_whitelisted_error", map2);
                        } else {
                            swiggyLynxWebView5.f(str10, new HashMap(), z6);
                            lynxFragment.A1().a(lynxFragment.A1().g("web_view", "LYNX_FRAGMENT", str10, "-"));
                        }
                        swiggyLynxWebView5.l(lynxFragment.x1());
                        swiggyLynxWebView5.setNewrelicPerformanceUtils(lynxFragment.w1().f65961m);
                        lynxFragment.b1(true);
                        SharedPreferences sharedPreferencesF3 = lynxFragment.F1();
                        Context contextRequireContext = lynxFragment.requireContext();
                        contextRequireContext.getClass();
                        com.bumptech.glide.d.T(contextRequireContext, sharedPreferencesF3);
                    } catch (Exception e3) {
                        if (LynxFragment.class.isAnonymousClass()) {
                            name2 = LynxFragment.class.getName();
                            if (name2.length() > 23) {
                                strSubstring = name2.substring(name2.length() - 23, name2.length());
                                name2 = strSubstring;
                            }
                        } else {
                            name2 = strSubstring;
                        }
                        w.l(name2, e3);
                    }
                }
            }
        } else if (qVar instanceof o) {
            boolean z8 = ((o) qVar).f65982a;
            Stack stack2 = lynxFragment.I1().n;
            if ((!stack2.isEmpty() ? (r) stack2.peek() : null) != null && z8) {
                if (lynxFragment.u1().C.getVisibility() == 0) {
                    lynxFragment.u1().C.setVisibility(8);
                }
                if (!stack.empty()) {
                    SwiggyLynxWebView swiggyLynxWebView6 = (SwiggyLynxWebView) stack.pop();
                    swiggyLynxWebView6.getViewTreeObserver().removeOnGlobalLayoutListener(lynxFragment.Q2);
                    lynxFragment.u1().G.removeView(swiggyLynxWebView6);
                    in.swiggy.android.swiggylynx.mixpanel.b bVarC1 = lynxFragment.C1();
                    SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
                    bVarC1.c(swiggyLynxWebViewV1 != null ? swiggyLynxWebViewV1.getUrl() : null);
                }
            }
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.a1;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.launchericons.LauncherType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.ChatLinkProcessor;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.model.WebViewLastState;
import in.swiggy.android.swiggylynx.plugin.dash.phoneContact.PhoneResponsePayload;
import in.swiggy.android.swiggylynx.plugin.statusbar.StatusBarColorChangePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.bottombar.WebBottomBarPresentPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeSync.WebViewCloseAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getNextStepDetails.GetNextStepDetailsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getNextStepDetails.GetNextStepDetailsResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.instamart.IMInitPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.IsLauncherEnabledPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.IsLauncherIconEnabledPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.LauncherIconsPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.mediapicker.AndroidMediaUploadRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen.NavigateToScreenRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.openSync.WebViewOpenAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.openSync.WebViewOpenAndSyncResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.popupWidget.PopupWidgetDataResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.refreshScreen.RefreshScreenPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleBottomBarViewParams.ToggleBottomBarViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleTabViewParams.ToggleTabViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.trackevent.TrackEventPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.vibrate.VibratePayload;
import in.swiggy.android.swiggylynx.ui.HelpOverlayCustomDialogFragment;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.utils.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public class i extends com.swiggy.lynx.plugin.core.c implements b {

    @NotNull
    public static final f Companion = new f();
    public static String u0 = "";
    public final in.swiggy.android.repositories.interfaces.b A;
    public final in.swiggy.android.analytics.newrelic.b B;
    public final com.google.net.cronet.okhttptransport.b C;
    public final in.swiggy.android.swiggylynx.state.b D;
    public final String E;
    public final io.reactivex.processors.c F;
    public final in.swiggy.android.commons.utils.a G;
    public final d0 H;
    public final in.swiggy.android.feature.ozone.a I;
    public final IFeatureFlags J;
    public final String K;
    public final Function1 L;
    public final Map M;
    public final Function0 N;
    public final String O;
    public final String P;
    public final boolean Q;
    public final boolean R;
    public final String S;
    public final ArrayList T;
    public final dagger.a U;
    public final s V;
    public final in.swiggy.android.permission.d W;
    public final in.swiggy.android.permission.d X;
    public final in.swiggy.android.permission.d Y;
    public final c0 Z;
    public final in.swiggy.android.commons.remoteConfig.a a0;
    public final in.swiggy.android.searchresults.guidedsearch.d b0;
    public final in.swiggy.android.permission.d c0;
    public final in.swiggy.android.repositories.address.a d0;
    public final Function0 e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatActivity f65759f;
    public final in.swiggy.android.dataencryption.userdetails.g f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f65760g;
    public final in.swiggy.android.swiggylocation.base.a g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WebView f65761h;
    public final Function0 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f65762i;
    public final k i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65763j;
    public final in.swiggy.android.repositories.cart.interfaces.c j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f65764k;
    public final in.swiggy.android.repositories.cart.interfaces.f k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Class f65765l;
    public final String l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f65766m;
    public final Function0 m0;
    public final in.swiggy.android.commons.utils.contextservice.c n;
    public final Function0 n0;
    public final in.swiggy.android.navigation.a o;
    public boolean o0;
    public final in.swiggy.android.swiggylynx.webviewclient.b p;
    public String p0;
    public final Function0 q;
    public SwiggyLynxWebView q0;
    public final Function0 r;
    public String r0;
    public final IFoodCartMetadataService s;
    public SwiggyLynxWebView s0;
    public final String t;
    public final r t0;
    public final Function1 u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final in.swiggy.android.dependencyconfig.g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar, WebView webView, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.impl.a aVar2, Class cls, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.navigation.a aVar3, in.swiggy.android.swiggylynx.webviewclient.b bVar2, Function0 function0, Function0 function1, IFoodCartMetadataService iFoodCartMetadataService, String str, Function1 function2, String str2, io.reactivex.disposables.a aVar4, in.swiggy.android.repositories.saveablecontexts.g gVar, String str3, String str4, String str5, in.swiggy.android.dependencyconfig.g gVar2, in.swiggy.android.repositories.interfaces.b bVar3, in.swiggy.android.analytics.newrelic.b bVar4, com.google.net.cronet.okhttptransport.b bVar5, in.swiggy.android.swiggylynx.state.b bVar6, String str6, io.reactivex.processors.c cVar3, in.swiggy.android.commons.utils.a aVar5, d0 d0Var, in.swiggy.android.feature.ozone.a aVar6, IFeatureFlags iFeatureFlags, String str7, Function1 function3, Map map, in.swiggy.android.swiggylynx.ui.d dVar, String str8, String str9, boolean z, boolean z2, String str10, ArrayList arrayList, dagger.a aVar7, s sVar, in.swiggy.android.permission.d dVar2, in.swiggy.android.permission.d dVar3, in.swiggy.android.permission.d dVar4, c0 c0Var, in.swiggy.android.commons.remoteConfig.a aVar8, in.swiggy.android.searchresults.guidedsearch.d dVar5, in.swiggy.android.permission.d dVar6, in.swiggy.android.repositories.address.a aVar9, Function0 function4, in.swiggy.android.dataencryption.userdetails.g gVar3, in.swiggy.android.swiggylocation.base.a aVar10, in.swiggy.android.swiggylynx.ui.d dVar7, k kVar, in.swiggy.android.repositories.cart.interfaces.c cVar4, in.swiggy.android.repositories.cart.interfaces.f fVar, String str11, in.swiggy.android.foodcart.fragments.a aVar11, Function0 function5, int i2, int i3) {
        super(appCompatActivity);
        in.swiggy.android.swiggylynx.state.b bVar7 = (i2 & 134217728) != 0 ? null : bVar6;
        String str12 = (i2 & 268435456) != 0 ? null : str6;
        io.reactivex.processors.c cVar5 = (i2 & 536870912) != 0 ? null : cVar3;
        Function1 function6 = (i3 & 8) != 0 ? null : function3;
        in.swiggy.android.swiggylynx.ui.d dVar8 = (i3 & 32) != 0 ? null : dVar;
        ArrayList arrayList2 = (i3 & Barcode.FORMAT_PDF417) != 0 ? null : arrayList;
        Function0 aVar12 = (4194304 & i3) != 0 ? new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(2) : function4;
        Function0 aVar13 = (33554432 & i3) != 0 ? new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(3) : dVar7;
        String str13 = (536870912 & i3) != 0 ? null : str11;
        in.swiggy.android.foodcart.fragments.a aVar14 = (1073741824 & i3) != 0 ? null : aVar11;
        Function0 function7 = (i3 & Integer.MIN_VALUE) == 0 ? function5 : null;
        cVar.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        cVar2.getClass();
        iFoodCartMetadataService.getClass();
        str.getClass();
        str2.getClass();
        aVar4.getClass();
        gVar.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        bVar5.getClass();
        d0Var.getClass();
        iFeatureFlags.getClass();
        map.getClass();
        str10.getClass();
        aVar7.getClass();
        sVar.getClass();
        gVar3.getClass();
        this.f65759f = appCompatActivity;
        this.f65760g = cVar;
        this.f65761h = webView;
        this.f65762i = aVar;
        this.f65763j = bVar;
        this.f65764k = aVar2;
        this.f65765l = cls;
        this.f65766m = sharedPreferences;
        this.n = cVar2;
        this.o = aVar3;
        this.p = bVar2;
        this.q = function0;
        this.r = function1;
        this.s = iFoodCartMetadataService;
        this.t = str;
        this.u = function2;
        this.v = str2;
        this.w = str3;
        this.x = str4;
        this.y = str5;
        this.z = gVar2;
        this.A = bVar3;
        this.B = bVar4;
        this.C = bVar5;
        this.D = bVar7;
        this.E = str12;
        this.F = cVar5;
        this.G = aVar5;
        this.H = d0Var;
        this.I = aVar6;
        this.J = iFeatureFlags;
        this.K = str7;
        this.L = function6;
        this.M = map;
        this.N = dVar8;
        this.O = str8;
        this.P = str9;
        this.Q = z;
        this.R = z2;
        this.S = str10;
        this.T = arrayList2;
        this.U = aVar7;
        this.V = sVar;
        this.W = dVar2;
        this.X = dVar3;
        this.Y = dVar4;
        this.Z = c0Var;
        this.a0 = aVar8;
        this.b0 = dVar5;
        this.c0 = dVar6;
        this.d0 = aVar9;
        this.e0 = aVar12;
        this.f0 = gVar3;
        this.g0 = aVar10;
        this.h0 = aVar13;
        this.i0 = kVar;
        this.j0 = cVar4;
        this.k0 = fVar;
        this.l0 = str13;
        this.m0 = aVar14;
        this.n0 = function7;
        this.t0 = kotlinx.serialization.json.s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(5));
    }

    public static void G(SwiggyLynxWebView swiggyLynxWebView, String str, boolean z) {
        if (swiggyLynxWebView != null) {
            if (str == null) {
                str = "";
            }
            swiggyLynxWebView.b(str, 0, null, new GetNotificationPermissionPayload(z), GetNotificationPermissionPayload.INSTANCE.serializer());
        }
    }

    public static void H(i iVar, String str, String str2, SwiggyLynxWebView swiggyLynxWebView, Boolean bool, String str3, Boolean bool2, ArrayList arrayList, int i2) {
        SharedPreferences sharedPreferencesF;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        Boolean bool3 = (i2 & 16) != 0 ? null : bool;
        String str4 = (i2 & 32) != 0 ? null : str3;
        Boolean bool4 = (i2 & 64) != 0 ? null : bool2;
        ArrayList arrayList2 = (i2 & 128) == 0 ? arrayList : null;
        AppCompatActivity appCompatActivity = iVar.f65759f;
        AppCompatActivity appCompatActivity2 = iVar.f65759f;
        str2.getClass();
        boolean z = false;
        if (str != null && StringsKt.K(str, "tel", false)) {
            if (j.O(iVar.f65766m.getString("use_dial_intent_android", "true"), true)) {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(str));
                if (intent.resolveActivity(appCompatActivity2.getPackageManager()) != null) {
                    appCompatActivity2.startActivity(intent);
                }
            } else {
                in.swiggy.android.permission.d dVar = iVar.X;
                if (dVar != null) {
                    MutableLiveData mutableLiveData = dVar.f62156f;
                    dVar.h();
                    mutableLiveData.removeObservers(appCompatActivity);
                    dVar.f62154d.invoke();
                    mutableLiveData.observe(appCompatActivity, new in.swiggy.android.mvvm.lifecycle.c(8, new in.swiggy.android.orderdetails.viewmodel.account.c(str, iVar, 17)));
                }
            }
            iVar.i0(str2, swiggyLynxWebView);
            return;
        }
        if (str != null && StringsKt.K(str, "mailto:", false)) {
            String strJ0 = StringsKt.j0(str, "mailto:", str);
            String strM0 = StringsKt.m0(strJ0, "?", strJ0);
            String strJ1 = StringsKt.j0(str, "subject=", str);
            Intent intent2 = new Intent("android.intent.action.SENDTO");
            intent2.setData(Uri.parse("mailto:"));
            intent2.putExtra("android.intent.extra.EMAIL", new String[]{strM0});
            intent2.putExtra("android.intent.extra.SUBJECT", strJ1);
            appCompatActivity.startActivity(Intent.createChooser(intent2, appCompatActivity.getResources().getString(in.swiggy.android.swiggylynx.g.send_email)));
            iVar.i0(str2, swiggyLynxWebView);
            return;
        }
        boolean z2 = str != null && x.x(str, "http", false);
        boolean z3 = str != null && x.x(str, "swiggy://", false);
        boolean z4 = str != null && x.x(str, "swiggydiners://", false);
        boolean z5 = str != null && x.x(str, "swiggyirctc://", false);
        Boolean bool5 = bool4;
        if (str != null && x.x(str, "toing://", false)) {
            z = true;
        }
        if (!z2 && !z3 && !z4 && !z5 && !z) {
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setData(Uri.parse(str));
            appCompatActivity.startActivity(intent3);
            iVar.i0(str2, swiggyLynxWebView);
            return;
        }
        Intent intent4 = new Intent(appCompatActivity, (Class<?>) iVar.f65765l);
        intent4.setAction("android.intent.action.VIEW");
        intent4.setData(Uri.parse(str));
        intent4.addFlags(603979776);
        Boolean bool6 = Boolean.TRUE;
        if (Intrinsics.e(bool3, bool6)) {
            intent4.putExtras(com.facebook.appevents.cloudbridge.c.g(new Pair("shouldRefresh", bool6)));
            if (z4 && (sharedPreferencesF = in.swiggy.android.feature.logout.a.F(appCompatActivity.getApplicationContext())) != null && (editorEdit = sharedPreferencesF.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("home_screen_refresh_flag", true)) != null) {
                editorPutBoolean.apply();
            }
        }
        if (str4 != null && com.google.android.play.core.appupdate.b.v0(str4)) {
            intent4.putExtras(com.facebook.appevents.cloudbridge.c.g(new Pair("httpHeaders", str4)));
        }
        if (bool5 != null) {
            intent4.putExtra("overrideJSBridgeHeadersWithPassedValues", bool5.booleanValue());
        }
        if (arrayList2 != null) {
            intent4.putExtra("parentData", arrayList2);
        }
        iVar.f65760g.a(intent4, appCompatActivity2, true);
        iVar.i0(str2, swiggyLynxWebView);
    }

    public static void I(i iVar, String str, String str2, String str3, String str4, String str5, int i2) {
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        LinkedHashMap linkedHashMapI = p0.i(new Pair("source", str2), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3));
        if (str4 != null) {
            linkedHashMapI.put("error_message", str4);
        }
        if (str5 != null) {
            linkedHashMapI.put("data_size", str5);
        }
        iVar.B.a(str, linkedHashMapI);
    }

    public static HashMap K(String str) {
        HashMap map = (HashMap) GsonInstrumentation.fromJson(new Gson(), str, new SwiggyLynxCorePlugin$parseJsonToMapWithJsonObjectsForMoengage$type$1().getType());
        HashMap map2 = new HashMap();
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof LinkedTreeMap) {
                Map map3 = (Map) value;
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map3.size()));
                for (Map.Entry entry2 : map3.entrySet()) {
                    Object key = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Double) {
                        Number number = (Number) value2;
                        if (number.doubleValue() % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            value2 = Integer.valueOf((int) number.doubleValue());
                        }
                    }
                    linkedHashMap.put(key, value2);
                }
                map2.put(str2, new JSONObject(linkedHashMap));
            } else {
                map2.put(str2, value);
            }
        }
        return map2;
    }

    public static ArrayList L(kotlinx.serialization.json.d dVar) {
        ArrayList arrayList = new ArrayList();
        if (dVar != null) {
            try {
                List list = dVar.f88608a;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    l lVar = (l) list.get(i2);
                    HashMap map = new HashMap();
                    for (String str : m.j(lVar).f88705a.keySet()) {
                        l lVar2 = (l) m.j(lVar).get(str);
                        String strF = lVar2 != null ? m.f(m.k(lVar2)) : null;
                        if (strF == null) {
                            strF = "";
                        }
                        map.put(str, strF);
                    }
                    arrayList.add(map);
                }
            } catch (Exception e2) {
                w.l("SwiggyLynxCorePlugin", e2);
            }
        }
        return arrayList;
    }

    public static void h0(Location location, String str, SwiggyLynxWebView swiggyLynxWebView) {
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, new com.swiggy.lynx.plugin.core.locationrequest.f(location != null ? location.getLongitude() : -1.0d, location != null ? location.getLatitude() : -1.0d), com.swiggy.lynx.plugin.core.locationrequest.f.Companion.serializer(), 6);
    }

    public void A(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String str2;
        fVar.getClass();
        str.getClass();
        StatusBarColorChangePayload statusBarColorChangePayload = fVar instanceof StatusBarColorChangePayload ? (StatusBarColorChangePayload) fVar : null;
        if (statusBarColorChangePayload != null && (str2 = statusBarColorChangePayload.b) != null) {
            String str3 = statusBarColorChangePayload.f65694c;
            AppCompatActivity appCompatActivity = this.f65759f;
            appCompatActivity.getClass();
            in.swiggy.android.widget.grid.rxcards.view.di.b.j0(str2, str3, appCompatActivity);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public void B(ToggleTabViewRequestPayload toggleTabViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void E(NavigateToScreenRequestPayload navigateToScreenRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Function0 function0;
        String strF;
        navigateToScreenRequestPayload.getClass();
        str.getClass();
        String str2 = navigateToScreenRequestPayload.b;
        l lVar = navigateToScreenRequestPayload.f65787c;
        int iHashCode = str2.hashCode();
        String str3 = this.y;
        Function0 function1 = this.q;
        in.swiggy.android.dependencyconfig.g gVar = this.z;
        AppCompatActivity appCompatActivity = this.f65759f;
        String strN = null;
        switch (iHashCode) {
            case -335088979:
                if (str2.equals("REFUND_HISTORY")) {
                    H(this, "swiggy://refundHistory", str, swiggyLynxWebView, null, null, null, null, 242);
                    break;
                }
                break;
            case -288114315:
                if (str2.equals("COLLECTIONS")) {
                    l lVar2 = (l) m.j(lVar).get("collectionId");
                    String strF2 = lVar2 != null ? m.f(m.k(lVar2)) : null;
                    if (strF2 == null) {
                        strF2 = "";
                    }
                    l lVar3 = (l) m.j(lVar).get(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
                    String strF3 = lVar3 != null ? m.f(m.k(lVar3)) : null;
                    String str4 = strF3 != null ? strF3 : "";
                    gVar.getClass();
                    appCompatActivity.getClass();
                    str3.getClass();
                    Bundle bundle = new Bundle();
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "landingActivity", "collection");
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "collection_id", strF2);
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, CollectionLinkProcessor.QUERY_PARAM_REST_ID, str4);
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "launchReferrer", str3);
                    int i2 = HomeActivity.r2;
                    Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
                    intent.putExtras(bundle);
                    intent.addFlags(603979776);
                    appCompatActivity.startActivity(intent);
                    appCompatActivity.setResult(0);
                    function1.invoke();
                    i0(str, swiggyLynxWebView);
                    break;
                }
                break;
            case 2061088:
                if (str2.equals("CART")) {
                    Intent intent2 = new Intent();
                    l lVar4 = (l) m.j(lVar).get("refresh");
                    intent2.putExtra("refreshCart", Intrinsics.e(lVar4 != null ? Boolean.valueOf(m.e(m.k(lVar4))) : null, Boolean.TRUE));
                    appCompatActivity.setResult(0, intent2);
                    function1.invoke();
                    i0(str, swiggyLynxWebView);
                    break;
                }
                break;
            case 2067288:
                if (str2.equals("CHAT")) {
                    l lVar5 = (l) m.j(lVar).get(PaymentConstants.URL);
                    String strF4 = lVar5 != null ? m.f(m.k(lVar5)) : null;
                    if (strF4 != null) {
                        String strConcat = ChatLinkProcessor.CHAT_LINK_SCHEMA.concat(strF4);
                        if (this.o != null) {
                            in.swiggy.android.feature.chatbubble.v2.manager.b bVar = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
                            if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
                                in.swiggy.android.feature.chatbubble.v2.manager.b.d(bVar);
                            } else {
                                WindowManager windowManager = FloatingBubbleService.f47837l;
                                com.facebook.appevents.internal.e.D();
                            }
                        }
                        H(this, strConcat, str, swiggyLynxWebView, null, null, null, null, 242);
                    }
                    break;
                }
                break;
            case 2223327:
                if (str2.equals("HOME") && (function0 = this.r) != null) {
                    function0.invoke();
                    i0(str, swiggyLynxWebView);
                }
                break;
            case 2362719:
                if (str2.equals("MENU")) {
                    l lVar6 = (l) m.j(lVar).get("id");
                    String strF5 = lVar6 != null ? m.f(m.k(lVar6)) : null;
                    l lVar7 = (l) m.j(lVar).get("query");
                    String strF6 = lVar7 != null ? m.f(m.k(lVar7)) : null;
                    l lVar8 = (l) m.j(lVar).get("source");
                    String strF7 = lVar8 != null ? m.f(m.k(lVar8)) : null;
                    if (strF5 != null) {
                        Function1 function2 = this.u;
                        if (function2 != null) {
                        }
                        i0(str, swiggyLynxWebView);
                    }
                    break;
                }
                break;
            case 80083243:
                if (str2.equals("TRACK")) {
                    boolean z = lVar instanceof z;
                    z zVar = z ? (z) lVar : null;
                    l lVar9 = (zVar == null || !zVar.containsKey("data")) ? null : (l) zVar.get("data");
                    if (zVar != null && zVar.containsKey("orderId")) {
                        l lVar10 = (l) zVar.get("orderId");
                        String strF8 = lVar10 != null ? m.f(m.k(lVar10)) : null;
                        if (zVar.containsKey("hideMakePaymentButton")) {
                            l lVar11 = (l) m.j(zVar).get("hideMakePaymentButton");
                            if (lVar11 != null && (strF = m.f(m.k(lVar11))) != null) {
                                if (strF.equals("true")) {
                                    gVar.j(appCompatActivity, strF8, Boolean.TRUE);
                                } else {
                                    gVar.j(appCompatActivity, strF8, Boolean.FALSE);
                                }
                            }
                        } else if (zVar.containsKey("isIMOrder")) {
                            l lVar12 = (l) m.j(zVar).get("isIMOrder");
                            if (!Intrinsics.e(lVar12 != null ? m.f(m.k(lVar12)) : null, "true")) {
                                gVar.j(appCompatActivity, strF8, Boolean.FALSE);
                            } else if (strF8 != null) {
                                gVar.getClass();
                                appCompatActivity.getClass();
                                int i3 = TrackOrderActivity.N;
                                in.swiggy.android.mxn.feature.floatingwidget.view.a.f(appCompatActivity, strF8, null);
                            }
                        } else {
                            gVar.j(appCompatActivity, strF8, Boolean.FALSE);
                        }
                    } else if (lVar9 != null) {
                        String strA = ((kotlinx.serialization.json.d0) lVar9).a();
                        gVar.getClass();
                        appCompatActivity.getClass();
                        Order orderX = strA != null ? in.swiggy.android.widget.rxcards.viewmodels.rdg.h.x(strA) : null;
                        int i4 = TrackOrderActivity.N;
                        in.swiggy.android.mxn.feature.floatingwidget.view.a.d(appCompatActivity, orderX, this.x, str3, true);
                    }
                    z zVar2 = z ? (z) lVar : null;
                    if (zVar2 != null && zVar2.containsKey("shouldCloseWebview")) {
                        k0(navigateToScreenRequestPayload);
                        break;
                    }
                }
                break;
            case 1251256962:
                if (str2.equals("ORDER_DETAIL")) {
                    l lVar13 = (l) m.j(lVar).get("id");
                    String strF9 = lVar13 != null ? m.f(m.k(lVar13)) : null;
                    l lVar14 = (l) m.j(lVar).get("tenant");
                    String strF10 = lVar14 != null ? m.f(m.k(lVar14)) : null;
                    l lVar15 = (l) m.j(lVar).get("expandRefund");
                    Boolean boolB = lVar15 != null ? a0.b(m.k(lVar15).a()) : null;
                    if (strF9 != null) {
                        if (boolB != null) {
                            if (strF10 == null) {
                                strF10 = "SW-FOOD";
                            }
                            boolean zBooleanValue = boolB.booleanValue();
                            StringBuilder sbW = defpackage.w.w("swiggy://order-detail?id=", strF9, "&tenant=", strF10, "&expandRefund=");
                            sbW.append(zBooleanValue);
                            strN = sbW.toString();
                        } else {
                            if (strF10 == null) {
                                strF10 = "SW-FOOD";
                            }
                            strN = defpackage.w.n("swiggy://order-detail?id=", strF9, "&tenant=", strF10);
                        }
                    }
                    H(this, strN, str, swiggyLynxWebView, null, null, null, null, 242);
                    break;
                }
                break;
        }
    }

    public GetSwiggyHeaderResponsePayload F() {
        Map map;
        Map map2;
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayloadI = in.swiggy.android.swiggylynx.ui.w.i(this.v, this.f65762i, this.n, this.f65763j, this.t, this.A, this.f65766m, IFoodCartMetadataService.getCartAddressId$default(this.s, null, 1, null), this.G, this.I, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, this.K, this.L, this.O, this.P, String.valueOf(this.Q), String.valueOf(this.R), this.J, ((in.swiggy.android.dependencyconfig.d) this.G).a(), String.valueOf(com.payu.crashlogger.e.B(this.a0)), String.valueOf(this.b0.e()).toString(), this.S, this.d0, this.g0, this.i0, this.j0, this.k0, p0.c(), this.l0);
        Map map3 = this.M;
        boolean zContainsKey = map3.containsKey("foodcartheaders");
        Function0 function0 = this.N;
        String str = (function0 == null || (map2 = (Map) function0.invoke()) == null) ? null : (String) map2.get("fullscreenStatusbarHeight");
        String str2 = (function0 == null || (map = (Map) function0.invoke()) == null) ? null : (String) map.get("fullscreenBottomOffset");
        String str3 = (String) map3.get("foodcartheaders");
        return GetSwiggyHeaderResponsePayload.a(getSwiggyHeaderResponsePayloadI, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.f65741e, null, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.D, null, zContainsKey ? null : getSwiggyHeaderResponsePayloadI.L, str, str2, null, str3, -536870929, 973078495);
    }

    public final void J(SwiggyLynxWebView swiggyLynxWebView, String str, String str2, WebViewOpenAndSyncRequestPayload webViewOpenAndSyncRequestPayload) {
        try {
            Uri uri = Uri.parse(str2);
            boolean zE = Intrinsics.e(uri.getScheme(), "swiggy");
            boolean zE2 = Intrinsics.e(uri.getHost(), "webviewV2");
            AppCompatActivity appCompatActivity = this.f65759f;
            if (!zE2 || !zE) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                appCompatActivity.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(appCompatActivity, (Class<?>) this.f65765l);
            intent2.setAction("android.intent.action.VIEW");
            intent2.setData(uri);
            intent2.addFlags(603979776);
            intent2.putExtra("bridge_source", webViewOpenAndSyncRequestPayload.f65790a);
            intent2.putExtra("IS_MEDIA_UPLOAD_FLOW", true);
            intent2.putExtras(com.facebook.appevents.cloudbridge.c.g(new Pair("shouldRefresh", Boolean.TRUE)));
            this.f65760g.a(intent2, appCompatActivity, true);
        } catch (Exception e2) {
            w.l("SwiggyLynxCorePlugin", e2);
            String message = e2.getMessage();
            if (message == null) {
                message = "Unable to navigate to media upload url";
            }
            String strConcat = "navigateToMediaUploadUrl: ".concat(message);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 707, strConcat, aVar, aVar.serializer());
        }
    }

    public final void M(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String packageName;
        Intent intent;
        fVar.getClass();
        str.getClass();
        AppCompatActivity appCompatActivity = this.f65759f;
        Context applicationContext = appCompatActivity.getApplicationContext();
        if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
            packageName = "in.swiggy.android";
        }
        try {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:".concat(packageName)));
        } catch (ActivityNotFoundException e2) {
            intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
            w.l("SwiggyLynxCorePlugin", e2);
        }
        try {
            appCompatActivity.startActivity(intent);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e3) {
            w.l("SwiggyLynxCorePlugin", e3);
            String message = e3.getMessage();
            if (message == null) {
                message = "Unable to open application details settings";
            }
            String strConcat = "processApplicationDetailsSettings: ".concat(message);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, strConcat, aVar2, aVar2.serializer());
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlinx.serialization.json.l] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.swiggy.lynx.webinterface.a] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.swiggy.lynx.webinterface.a] */
    public final void N(WebViewCloseAndSyncRequestPayload webViewCloseAndSyncRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        ?? r2;
        ?? r1;
        Exception exc;
        ?? r3;
        ?? r4;
        String message;
        String str2;
        ?? r5;
        str.getClass();
        try {
            boolean z = webViewCloseAndSyncRequestPayload.b;
            r1 = webViewCloseAndSyncRequestPayload.f65726c;
            String str3 = webViewCloseAndSyncRequestPayload.f65725a;
            r2 = -1;
            AppCompatActivity appCompatActivity = this.f65759f;
            if (z) {
                try {
                    Intent intent = new Intent();
                    intent.putExtra("bridge_cancelled", true);
                    intent.putExtra("bridge_source", str3);
                    appCompatActivity.setResult(-1, intent);
                    try {
                        appCompatActivity.setResult(-1, intent);
                        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                        str2 = str;
                        r5 = swiggyLynxWebView;
                        try {
                            com.swiggy.lynx.webinterface.f.b(r5, str2, null, aVar, aVar.serializer(), 6);
                            appCompatActivity.finish();
                        } catch (Exception e2) {
                            e = e2;
                            exc = e;
                            r4 = r5;
                            r3 = str2;
                            w.l("SwiggyLynxCorePlugin", exc);
                            message = exc.getMessage();
                            if (message == null) {
                                message = "Unable to close web view for sync";
                            }
                            String strConcat = "processCloseWebViewAndSync: ".concat(message);
                            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                            r4.a(r3, 707, strConcat, aVar2, aVar2.serializer());
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str2 = str;
                        r5 = swiggyLynxWebView;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str2 = str;
                    r5 = swiggyLynxWebView;
                }
            } else {
                try {
                    if (r1 == 0 || z) {
                        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str, 707, "processCloseWebViewAndSync: No data received", aVar3, aVar3.serializer());
                        return;
                    }
                    try {
                        Intent intent2 = new Intent();
                        intent2.putExtra("bridge_data", r1.toString());
                        intent2.putExtra("bridge_cancelled", false);
                        intent2.putExtra("bridge_source", str3);
                        appCompatActivity.setResult(-1, intent2);
                        appCompatActivity.setResult(-1, intent2);
                        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                        ?? r6 = swiggyLynxWebView;
                        try {
                            com.swiggy.lynx.webinterface.f.b(r6, str, null, aVar4, aVar4.serializer(), 6);
                            appCompatActivity.finish();
                        } catch (Exception e5) {
                            e = e5;
                            r1 = r6;
                            r2 = str;
                            exc = e;
                            r4 = r1;
                            r3 = r2;
                            w.l("SwiggyLynxCorePlugin", exc);
                            message = exc.getMessage();
                            if (message == null) {
                                message = "Unable to close web view for sync";
                            }
                            String strConcat2 = "processCloseWebViewAndSync: ".concat(message);
                            com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                            r4.a(r3, 707, strConcat2, aVar5, aVar5.serializer());
                        }
                    } catch (Exception e6) {
                        e = e6;
                        r1 = swiggyLynxWebView;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            }
        } catch (Exception e8) {
            e = e8;
            r2 = str;
            r1 = swiggyLynxWebView;
        }
    }

    public final void O(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        AppCompatActivity appCompatActivity = this.f65759f;
        if (!appCompatActivity.isFinishing() && !Settings.canDrawOverlays(appCompatActivity)) {
            HelpOverlayCustomDialogFragment.Companion.getClass();
            HelpOverlayCustomDialogFragment helpOverlayCustomDialogFragmentA = in.swiggy.android.swiggylynx.ui.b.a(this.G, false);
            if (!helpOverlayCustomDialogFragmentA.isAdded()) {
                in.swiggy.android.dodineoutwidgets.di.a.M(helpOverlayCustomDialogFragmentA, appCompatActivity.getSupportFragmentManager(), "SwiggyLynxCorePlugin", false);
            }
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void P(DownloadFilePayload downloadFilePayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        in.swiggy.android.permission.d dVar;
        str.getClass();
        if (Build.VERSION.SDK_INT > 28) {
            l0(downloadFilePayload);
        } else {
            AppCompatActivity appCompatActivity = this.f65759f;
            if (androidx.compose.ui.graphics.b.a(appCompatActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                l0(downloadFilePayload);
            } else if (appCompatActivity != null && (dVar = this.c0) != null) {
                MutableLiveData mutableLiveData = dVar.f62156f;
                dVar.h();
                mutableLiveData.removeObservers(appCompatActivity);
                dVar.f62154d.invoke();
                mutableLiveData.observe(appCompatActivity, new in.swiggy.android.mvvm.lifecycle.c(8, new in.swiggy.android.orderdetails.viewmodel.account.c(18, this, downloadFilePayload)));
            }
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void Q(GetNextStepDetailsRequestPayload getNextStepDetailsRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String str2;
        String str3;
        String str4;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c.a cta;
        String link;
        str.getClass();
        String str5 = getNextStepDetailsRequestPayload.f65734a;
        if (Intrinsics.e(str5, "CP_HOMEPAGE_TAKEOVER")) {
            swiggyLynxWebView.b(str, 0, null, new GetNextStepDetailsResponsePayload((String) null, (String) null, (String) null, this.E, 7), GetNextStepDetailsResponsePayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(str5, "CP_INTERVENTION_TIMESTAMPS")) {
            com.google.net.cronet.okhttptransport.b bVar = this.C;
            in.swiggy.android.crosspollination.a aVarB = bVar.B();
            Long lValueOf = aVarB != null ? Long.valueOf(aVarB.b) : null;
            in.swiggy.android.crosspollination.a aVarL = bVar.l();
            swiggyLynxWebView.b(str, 0, null, new GetNextStepDetailsResponsePayload((String) null, (String) null, (String) null, this.t0.d(in.swiggy.android.crosspollination.model.c.Companion.serializer(), new in.swiggy.android.crosspollination.model.c(null, null, lValueOf, aVarL != null ? Long.valueOf(aVarL.b) : null)), 7), GetNextStepDetailsResponsePayload.INSTANCE.serializer());
            return;
        }
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        String str6 = this.w;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b bVar2 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b) cVarT.a(str6, in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b.class);
        if (bVar2 != null) {
            if (x.q(bVar2.getOrderType(), "SUBSCRIPTION", true)) {
                List orderSubscriptions = bVar2.getOrderSubscriptions();
                str2 = "";
                if (orderSubscriptions != null && (!orderSubscriptions.isEmpty()) && (planDetails = ((in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) bVar2.getOrderSubscriptions().get(0)).getPlanDetails()) != null && (cta = planDetails.getCta()) != null && (link = cta.getLink()) != null) {
                    str2 = link;
                }
                str4 = "DEEPLINK";
                str3 = null;
            } else {
                str2 = "TRACK";
                str3 = str6;
                str4 = "SCREEN";
            }
            swiggyLynxWebView.b(str, 0, null, new GetNextStepDetailsResponsePayload(str4, str2, str3, (String) null, 8), GetNextStepDetailsResponsePayload.INSTANCE.serializer());
        }
    }

    public final void R(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.p0 = str;
        this.q0 = swiggyLynxWebView;
        new in.swiggy.android.accounts.fragmentservices.impl.e(this.f65759f, ((in.swiggy.android.dependencyconfig.d) this.G).a(), this.W, new in.swiggy.android.swiggylynx.plugin.irctcplugin.c(this, swiggyLynxWebView, str));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x000d, B:8:0x0025, B:15:0x0032, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:22:0x005d, B:24:0x0067, B:53:0x00af, B:29:0x006f, B:31:0x0079, B:36:0x0081, B:38:0x008b, B:43:0x0093, B:45:0x009d, B:52:0x00a8), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x000d, B:8:0x0025, B:15:0x0032, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:22:0x005d, B:24:0x0067, B:53:0x00af, B:29:0x006f, B:31:0x0079, B:36:0x0081, B:38:0x008b, B:43:0x0093, B:45:0x009d, B:52:0x00a8), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x000d, B:8:0x0025, B:15:0x0032, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:22:0x005d, B:24:0x0067, B:53:0x00af, B:29:0x006f, B:31:0x0079, B:36:0x0081, B:38:0x008b, B:43:0x0093, B:45:0x009d, B:52:0x00a8), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009d A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x000d, B:8:0x0025, B:15:0x0032, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:22:0x005d, B:24:0x0067, B:53:0x00af, B:29:0x006f, B:31:0x0079, B:36:0x0081, B:38:0x008b, B:43:0x0093, B:45:0x009d, B:52:0x00a8), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x000d, B:8:0x0025, B:15:0x0032, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:22:0x005d, B:24:0x0067, B:53:0x00af, B:29:0x006f, B:31:0x0079, B:36:0x0081, B:38:0x008b, B:43:0x0093, B:45:0x009d, B:52:0x00a8), top: B:61:0x000d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v9, types: [kotlinx.serialization.json.l] */
    public final void S(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Object failure;
        l lVar;
        fVar.getClass();
        str.getClass();
        String str2 = this.E;
        if (str2 == null) {
            str2 = "";
        }
        try {
            kotlin.k kVar = Result.b;
            z zVarJ = m.j(kotlinx.serialization.json.b.f88604d.e(str2));
            Object obj = (l) zVarJ.get("cta");
            z zVar = obj instanceof z ? (z) obj : null;
            l lVar2 = zVar != null ? (l) zVar.get("analytics") : null;
            boolean z = obj instanceof z;
            ?? zVar2 = obj;
            if (z) {
                zVar2 = obj;
                if (lVar2 instanceof z) {
                    zVar2 = new z(p0.l((Map) obj, new Pair("analytics", m.c(((z) lVar2).toString()))));
                }
            }
            l dVar = (l) zVarJ.get("dynamicInfo");
            if (dVar == null) {
                dVar = (l) zVarJ.get("dynamicInfoV2");
                if (dVar != null || (dVar instanceof kotlinx.serialization.json.w)) {
                    dVar = null;
                }
                if (dVar == null) {
                    dVar = (l) zVarJ.get(CLConstants.DYNAMIC_DATA_FIELD);
                    if (dVar != null || (dVar instanceof kotlinx.serialization.json.w)) {
                        dVar = null;
                    }
                    if (dVar == null) {
                        lVar = (l) zVarJ.get("dynamicDataList");
                        if (lVar != null) {
                            if (!(lVar instanceof kotlinx.serialization.json.w)) {
                                lVar = null;
                            }
                            dVar = lVar;
                        } else {
                            dVar = null;
                        }
                        if (dVar == null) {
                            dVar = new kotlinx.serialization.json.d(EmptyList.f87280a);
                        }
                    }
                }
            } else {
                if (dVar instanceof kotlinx.serialization.json.w) {
                    dVar = null;
                }
                if (dVar == null) {
                    dVar = (l) zVarJ.get("dynamicInfoV2");
                    if (dVar != null) {
                        dVar = null;
                    } else {
                        dVar = null;
                    }
                    if (dVar == null) {
                        dVar = (l) zVarJ.get(CLConstants.DYNAMIC_DATA_FIELD);
                        if (dVar != null) {
                            dVar = null;
                        } else {
                            dVar = null;
                        }
                        if (dVar == null) {
                            lVar = (l) zVarJ.get("dynamicDataList");
                            if (lVar != null) {
                                if (!(lVar instanceof kotlinx.serialization.json.w)) {
                                    lVar = null;
                                }
                                dVar = lVar;
                            } else {
                                dVar = null;
                            }
                            if (dVar == null) {
                                dVar = new kotlinx.serialization.json.d(EmptyList.f87280a);
                            }
                        }
                    }
                }
            }
            failure = new PopupWidgetDataResponsePayload(zVar2, dVar);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        PopupWidgetDataResponsePayload popupWidgetDataResponsePayload = new PopupWidgetDataResponsePayload(null, new kotlinx.serialization.json.d(EmptyList.f87280a));
        if (failure instanceof Result.Failure) {
            failure = popupWidgetDataResponsePayload;
        }
        swiggyLynxWebView.b(str, 0, null, (PopupWidgetDataResponsePayload) failure, PopupWidgetDataResponsePayload.INSTANCE.serializer());
    }

    public final void T(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        swiggyLynxWebView.b(str, 0, null, new IMInitPayload(this.T, ((in.swiggy.android.instamart.repository.i) this.U.get()).b()), IMInitPayload.INSTANCE.serializer());
    }

    public final void U(IsLauncherIconEnabledPayload isLauncherIconEnabledPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        if (Intrinsics.e(isLauncherIconEnabledPayload.f65771a, LauncherType.IM.getIcon())) {
            swiggyLynxWebView.b(str, 0, null, new IsLauncherEnabledPayload(this.V.c()), IsLauncherEnabledPayload.INSTANCE.serializer());
        } else {
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "processIsLauncherEnabled: unsupported launcher type", aVar, aVar.serializer());
        }
    }

    public final void V(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        G(swiggyLynxWebView, str, new a1(this.f65759f).b.areNotificationsEnabled());
    }

    public final void W(LauncherIconsPayload launcherIconsPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        n.w(this.H, null, null, new SwiggyLynxCorePlugin$processLauncherIconsVisibility$1(this, launcherIconsPayload, swiggyLynxWebView, str, null), 3);
    }

    public final void X(AndroidMediaUploadRequestPayload androidMediaUploadRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        List list = androidMediaUploadRequestPayload.f65776a;
        str.getClass();
        if (j.O(this.J.getValue("enable_media_upload_bridge"), j.O("true", true))) {
            boolean z = list != null && list.contains("gallery");
            LayoutInflater.Factory factory = this.f65759f;
            in.swiggy.android.swiggylynx.webviewclient.a aVar = factory instanceof in.swiggy.android.swiggylynx.webviewclient.a ? (in.swiggy.android.swiggylynx.webviewclient.a) factory : null;
            if (aVar != null) {
                aVar.v(list);
            }
            in.swiggy.android.swiggylynx.webviewclient.b bVar = this.p;
            bVar.i(z);
            bVar.n1(androidMediaUploadRequestPayload.f65778d);
        }
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
    }

    public final void Y(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        SharedPreferences.Editor editorEdit = this.f65766m.edit();
        editorEdit.putBoolean("refresh_edit_profile", true);
        editorEdit.apply();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void Z(RefreshScreenPayload refreshScreenPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String str2 = refreshScreenPayload.f65811a;
        str.getClass();
        try {
            if (x.q(str2, "PARENT_SCREEN", true)) {
                Function0 function0 = this.m0;
                if (function0 != null) {
                    function0.invoke();
                }
            } else if (Intrinsics.e(str2, "SCREEN") && Intrinsics.e(refreshScreenPayload.b, "MENU")) {
                String str3 = refreshScreenPayload.f65812c.f65813a;
                c0 c0Var = this.Z;
                c0Var.f30304h = str3;
                c0Var.f30303g = Boolean.TRUE;
            }
        } catch (Exception e2) {
            w.l("SwiggyLynxCorePlugin", e2);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void a0(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.e0.invoke();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void b0(TrackEventPayload trackEventPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        com.bumptech.glide.f.O(new g1(trackEventPayload, this, swiggyLynxWebView, str, 7));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0105 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:12:0x0022, B:13:0x002f, B:47:0x00ff, B:49:0x0105, B:64:0x0147, B:50:0x0109, B:52:0x010f, B:54:0x0115, B:62:0x012f, B:57:0x0120, B:15:0x0034, B:18:0x003e, B:21:0x0054, B:24:0x005e, B:25:0x0070, B:28:0x007a, B:29:0x008c, B:32:0x0095, B:33:0x00a7, B:36:0x00b0, B:37:0x00c2, B:40:0x00cb, B:41:0x00dd, B:44:0x00e6, B:45:0x00f7, B:63:0x0137), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0109 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:12:0x0022, B:13:0x002f, B:47:0x00ff, B:49:0x0105, B:64:0x0147, B:50:0x0109, B:52:0x010f, B:54:0x0115, B:62:0x012f, B:57:0x0120, B:15:0x0034, B:18:0x003e, B:21:0x0054, B:24:0x005e, B:25:0x0070, B:28:0x007a, B:29:0x008c, B:32:0x0095, B:33:0x00a7, B:36:0x00b0, B:37:0x00c2, B:40:0x00cb, B:41:0x00dd, B:44:0x00e6, B:45:0x00f7, B:63:0x0137), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x010f A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:12:0x0022, B:13:0x002f, B:47:0x00ff, B:49:0x0105, B:64:0x0147, B:50:0x0109, B:52:0x010f, B:54:0x0115, B:62:0x012f, B:57:0x0120, B:15:0x0034, B:18:0x003e, B:21:0x0054, B:24:0x005e, B:25:0x0070, B:28:0x007a, B:29:0x008c, B:32:0x0095, B:33:0x00a7, B:36:0x00b0, B:37:0x00c2, B:40:0x00cb, B:41:0x00dd, B:44:0x00e6, B:45:0x00f7, B:63:0x0137), top: B:71:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c0(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        int i2;
        fVar.getClass();
        str.getClass();
        AppCompatActivity appCompatActivity = this.f65759f;
        Object systemService = appCompatActivity != null ? appCompatActivity.getSystemService("vibrator") : null;
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        try {
            long j2 = ((VibratePayload) fVar).b;
            String str2 = ((VibratePayload) fVar).f65882a;
            switch (str2.hashCode()) {
                case -1867169789:
                    if (str2.equals("success")) {
                        View decorView = appCompatActivity.getWindow().getDecorView();
                        decorView.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView, Haptic.Success);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl() || !com.google.android.play.core.appupdate.b.v0(str2)) {
                            i2 = -1;
                        } else if (str2.equals("heavy")) {
                            i2 = 200;
                        } else {
                            i2 = str2.equals("medium") ? 120 : 30;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case -891980137:
                    if (str2.equals("strong")) {
                        View decorView2 = appCompatActivity.getWindow().getDecorView();
                        decorView2.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView2, Haptic.Strong);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 3387192:
                    if (str2.equals("none")) {
                        View decorView3 = appCompatActivity.getWindow().getDecorView();
                        decorView3.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView3, Haptic.None);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 3645304:
                    if (str2.equals("weak")) {
                        View decorView4 = appCompatActivity.getWindow().getDecorView();
                        decorView4.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView4, Haptic.Weak);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 96784904:
                    if (str2.equals("error")) {
                        View decorView5 = appCompatActivity.getWindow().getDecorView();
                        decorView5.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView5, Haptic.Error);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 1124446108:
                    if (str2.equals("warning")) {
                        View decorView6 = appCompatActivity.getWindow().getDecorView();
                        decorView6.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView6, Haptic.Warning);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 1530907888:
                    if (str2.equals("edgeSwap")) {
                        View decorView7 = appCompatActivity.getWindow().getDecorView();
                        decorView7.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView7, Haptic.EdgeSwap);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                case 1844321735:
                    if (str2.equals("neutral")) {
                        View decorView8 = appCompatActivity.getWindow().getDecorView();
                        decorView8.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(decorView8, Haptic.Neutral);
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
                default:
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (vibrator.hasAmplitudeControl()) {
                            i2 = -1;
                        } else {
                            i2 = -1;
                        }
                        vibrator.vibrate(VibrationEffect.createOneShot(j2, i2));
                    } else {
                        vibrator.vibrate(j2);
                    }
                    break;
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e2) {
            w.l("SwiggyLynxCorePlugin", e2);
            String message = e2.getMessage();
            if (message == null) {
                message = "Unable to vibrate device";
            }
            String strConcat = "processVibrate: ".concat(message);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, strConcat, aVar2, aVar2.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.core.c, com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        boolean zD = super.d(cVar);
        if (zD) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.A(0, this.f65759f);
        }
        return zD;
    }

    public final void d0(WebViewLastState webViewLastState, String str, SwiggyLynxWebView swiggyLynxWebView) {
        boolean zEquals;
        str.getClass();
        in.swiggy.android.swiggylynx.state.b bVar = this.D;
        if (bVar != null) {
            SharedPreferences sharedPreferences = bVar.f65912a;
            String string = sharedPreferences.getString("android_enable_webview_refresh_handling", "true");
            if (string == null) {
                string = "";
            }
            if (string.equals("true")) {
                if (com.google.android.play.core.appupdate.b.t0(webViewLastState.a().getWpConfigValue())) {
                    zEquals = true;
                } else {
                    String string2 = sharedPreferences.getString(webViewLastState.a().getWpConfigValue(), v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    zEquals = (string2 != null ? string2 : "").equals("true");
                }
                if (zEquals) {
                    try {
                        com.facebook.appevents.internal.e.P(sharedPreferences, "webview_last_state", kotlinx.serialization.json.b.f88604d.d(WebViewLastState.INSTANCE.serializer(), webViewLastState));
                    } catch (Exception e2) {
                        w.l("LynxStateManagerImpl", e2);
                    }
                }
            }
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        ArrayList arrayList = new ArrayList();
        b.Companion.getClass();
        arrayList.add(a.b);
        arrayList.add(a.f65710c);
        arrayList.add(a.f65711d);
        arrayList.add(a.f65712e);
        arrayList.add(a.f65713f);
        arrayList.add(a.f65714g);
        arrayList.add(a.f65715h);
        arrayList.add(a.f65716i);
        arrayList.add(a.f65717j);
        arrayList.add(a.n);
        arrayList.add(a.o);
        arrayList.add(a.f65718k);
        arrayList.add(a.f65719l);
        arrayList.add(a.f65720m);
        arrayList.add(a.p);
        arrayList.add(a.q);
        arrayList.add(a.r);
        arrayList.add(a.s);
        arrayList.add(a.t);
        arrayList.add(a.u);
        arrayList.add(a.v);
        arrayList.add(a.w);
        arrayList.add(a.x);
        arrayList.add(a.z);
        arrayList.add(a.y);
        arrayList.add(a.A);
        arrayList.add(a.B);
        arrayList.add(a.C);
        arrayList.add(a.D);
        arrayList.add(a.E);
        arrayList.add(a.F);
        arrayList.add(a.G);
        arrayList.add(a.H);
        arrayList.add(a.J);
        arrayList.add(a.K);
        arrayList.add(a.L);
        arrayList.add(a.M);
        arrayList.add(a.N);
        arrayList.add(a.O);
        arrayList.add(a.P);
        arrayList.add(a.Q);
        arrayList.add(a.R);
        arrayList.add(a.S);
        arrayList.add(a.U);
        arrayList.add(a.V);
        arrayList.add(a.T);
        arrayList.add(a.W);
        arrayList.add(a.I);
        com.swiggy.lynx.plugin.core.f.f26974a.getClass();
        arrayList.addAll(kotlin.collections.a0.e(com.swiggy.lynx.plugin.core.d.b, com.swiggy.lynx.plugin.core.d.f26959c, com.swiggy.lynx.plugin.core.d.f26960d, com.swiggy.lynx.plugin.core.d.f26961e, com.swiggy.lynx.plugin.core.d.f26962f, com.swiggy.lynx.plugin.core.d.f26963g, com.swiggy.lynx.plugin.core.d.f26964h, com.swiggy.lynx.plugin.core.d.f26965i));
        return arrayList;
    }

    public final void e0(WebViewOpenAndSyncRequestPayload webViewOpenAndSyncRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        try {
            this.r0 = str;
            this.s0 = swiggyLynxWebView;
            J(swiggyLynxWebView, str, webViewOpenAndSyncRequestPayload.b, webViewOpenAndSyncRequestPayload);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Unable to open web view for sync";
            }
            String strConcat = "processWebViewOpenAndSync: ".concat(message);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 707, strConcat, aVar, aVar.serializer());
        }
    }

    public final void f0(Intent intent, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String stringExtra;
        String stringExtra2 = intent != null ? intent.getStringExtra("bridge_data") : null;
        String stringExtra3 = intent != null ? intent.getStringExtra("bridge_error") : null;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("bridge_cancelled", false) : false;
        if (intent == null || (stringExtra = intent.getStringExtra("bridge_source")) == null) {
            stringExtra = "file_upload";
        }
        if (stringExtra3 != null) {
            j0(str, swiggyLynxWebView, stringExtra3);
            return;
        }
        if (booleanExtra) {
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, new WebViewOpenAndSyncResponsePayload(stringExtra, true, null), WebViewOpenAndSyncResponsePayload.INSTANCE.serializer(), 6);
            return;
        }
        if (stringExtra2 == null || booleanExtra) {
            j0(str, swiggyLynxWebView, "No data received");
            return;
        }
        try {
            WebViewOpenAndSyncResponsePayload webViewOpenAndSyncResponsePayload = new WebViewOpenAndSyncResponsePayload(stringExtra, false, kotlinx.serialization.json.b.f88604d.e(stringExtra2));
            I(this, "webview_sync_success", stringExtra, str, null, String.valueOf(stringExtra2.length()), 8);
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, webViewOpenAndSyncResponsePayload, WebViewOpenAndSyncResponsePayload.INSTANCE.serializer(), 6);
        } catch (Exception unused) {
            j0(str, swiggyLynxWebView, "No data received");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(RefreshParentScreenRequestPayload refreshParentScreenRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        AppCompatActivity appCompatActivity = this.f65759f;
        if (appCompatActivity instanceof in.swiggy.android.swiggylynx.interfaces.a) {
            appCompatActivity.getClass();
            ((in.swiggy.android.swiggylynx.interfaces.a) appCompatActivity).X0();
        } else {
            this.o0 = true;
            Intent intent = new Intent();
            intent.putExtra("refresh", true);
            appCompatActivity.setResult(-1, intent);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public void h(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.p0 = str;
        this.q0 = swiggyLynxWebView;
        try {
            this.f65759f.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 5);
        } catch (ActivityNotFoundException e2) {
            w.l("SwiggyLynxCorePlugin", e2);
            String message = e2.getMessage();
            if (message == null) {
                message = "Unable to launch contact picker";
            }
            String strConcat = "processPhoneContact: ".concat(message);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, strConcat, aVar, aVar.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.core.f
    public void i(com.swiggy.lynx.plugin.core.webnavigate.c cVar, String str, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        str.getClass();
        cVar2.getClass();
        LynxActivity.Companion.getClass();
        LynxActivity.r3 = false;
        new Handler(this.b.getMainLooper()).post(new com.google.common.util.concurrent.h(26, cVar, cVar2));
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public final void i0(String str, com.swiggy.lynx.webinterface.a aVar) {
        str.getClass();
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        ((SwiggyLynxWebView) aVar).b(str, 0, null, aVar2, aVar2.serializer());
    }

    public final void j0(String str, com.swiggy.lynx.webinterface.a aVar, String str2) {
        I(this, "webview_sync_failure", "unknown", str, str2, null, 16);
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        aVar.a(str, 1, str2, aVar2, aVar2.serializer());
    }

    public final void k0(NavigateToScreenRequestPayload navigateToScreenRequestPayload) {
        String strF;
        l lVar = (l) m.j(navigateToScreenRequestPayload.f65787c).get("shouldCloseWebview");
        if (lVar == null || (strF = m.f(m.k(lVar))) == null || !strF.equals("true")) {
            return;
        }
        Intent intent = new Intent();
        if (this.o0) {
            intent.putExtra("refresh", true);
            this.o0 = false;
        }
        this.f65759f.setResult(0, intent);
        this.q.invoke();
    }

    public final void l0(DownloadFilePayload downloadFilePayload) {
        d0 d0Var = this.H;
        if (d0Var != null) {
            n.w(d0Var, null, null, new SwiggyLynxCorePlugin$startDownload$1(downloadFilePayload, this, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        SwiggyLynxWebView swiggyLynxWebView;
        if (i2 == 1) {
            G(this.q0, this.p0, ((in.swiggy.android.commons.utils.contextservice.b) this.n).K());
            return;
        }
        if (i2 == 5) {
            if (i3 != -1 || intent == null) {
                return;
            }
            Pair pairR = in.swiggy.android.commons.utils.c.R(this.f65759f, intent);
            String str = (String) pairR.f87263a;
            String str2 = (String) pairR.b;
            PhoneResponsePayload phoneResponsePayload = new PhoneResponsePayload();
            phoneResponsePayload.f65226a = str;
            phoneResponsePayload.b = str2;
            String str3 = this.p0;
            if (str3 == null || (swiggyLynxWebView = this.q0) == null) {
                return;
            }
            swiggyLynxWebView.b(str3, 0, null, phoneResponsePayload, PhoneResponsePayload.INSTANCE.serializer());
            return;
        }
        if (i2 == 99) {
            if (i3 == -1) {
                this.q.invoke();
            }
        } else {
            if (i2 != 987) {
                return;
            }
            String str4 = this.r0;
            SwiggyLynxWebView swiggyLynxWebView2 = this.s0;
            if (str4 == null || swiggyLynxWebView2 == null) {
                return;
            }
            if (i3 == -1) {
                try {
                    f0(intent, str4, swiggyLynxWebView2);
                } finally {
                    this.r0 = null;
                    this.s0 = null;
                }
            }
        }
    }

    public void q(WebBottomBarPresentPayload webBottomBarPresentPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    public void w(ToggleBottomBarViewRequestPayload toggleBottomBarViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        str.getClass();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }
}

package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.swiggylynx.model.WebViewLastState;
import in.swiggy.android.swiggylynx.plugin.accessibility.AccessibilityEnabledResponsePayload;
import in.swiggy.android.swiggylynx.plugin.account.VerifyMobileNumberPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.bottombar.WebBottomBarPresentPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeSync.WebViewCloseAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.closeWebViewWithParams.CloseWebViewWithParamsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getData.GetDataRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getNextStepDetails.GetNextStepDetailsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getUnreadConversationData.GetUnreadConversationsPayloadData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getUnreadConversationData.UnreadConversationsData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchBrowser.LaunchBrowserPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.IsLauncherIconEnabledPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.LauncherIconsPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.logout.LogoutRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.mediapicker.AndroidMediaUploadRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen.NavigateToScreenRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.openSync.WebViewOpenAndSyncRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.refreshScreen.RefreshScreenPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.screencapturing.StartStopScreenCapturing;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.sendClevertapEvent.SendClevertapEventRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.setlocation.SetLocationRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleBottomBarViewParams.ToggleBottomBarViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.toggleTabViewParams.ToggleTabViewRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.trackevent.TrackEventPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.updateConversation.UpdateConversationIdRequestPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo.InternationalUserInfo;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo.SuperData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo.UserInfoResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.w;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.core.f {

    @NotNull
    public static final a Companion = a.f65709a;

    void A(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView);

    void B(ToggleTabViewRequestPayload toggleTabViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    /* JADX WARN: Code duplicated, block: B:152:0x036f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object, kotlinx.serialization.json.l] */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.app.Activity, androidx.appcompat.app.AppCompatActivity] */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.swiggy.lynx.webinterface.a, in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r2v143 */
    /* JADX WARN: Type inference failed for: r2v144, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v156 */
    /* JADX WARN: Type inference failed for: r2v168 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83, types: [in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i] */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String str;
        String str2;
        String str3;
        String str4;
        IntRange intRangeH;
        Map mapC;
        int i2;
        int i3;
        int i4;
        Object failure;
        ?? r15;
        UserInfoResponsePayload userInfoResponsePayload;
        InternationalUserInfo internationalUserInfo;
        String superState;
        String superType;
        ?? r2;
        ?? r3;
        ?? r1;
        Boolean boolB;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str5 = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        Companion.getClass();
        int i5 = 1;
        boolean zBooleanValue = false;
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            NavigateToScreenRequestPayload navigateToScreenRequestPayload = (NavigateToScreenRequestPayload) fVar;
            String str6 = navigateToScreenRequestPayload.b;
            ?? r14 = navigateToScreenRequestPayload.f65787c;
            String str7 = navigateToScreenRequestPayload.f65786a;
            i iVar = (i) this;
            str5.getClass();
            try {
                boolean zE = Intrinsics.e(str7, "DEEPLINK");
                try {
                    if (!zE) {
                        iVar.E(navigateToScreenRequestPayload, str5, swiggyLynxWebView);
                        return;
                    }
                    z zVar = r14 instanceof z ? (z) r14 : null;
                    if (zVar != null && zVar.containsKey("refresh")) {
                        Intent intent = new Intent();
                        intent.putExtra(".deepLink", str6);
                        iVar.f65759f.setResult(-1, intent);
                        iVar.q.invoke();
                        return;
                    }
                    ArrayList arrayListL = i.L(navigateToScreenRequestPayload.f65789e);
                    z zVar2 = r14 instanceof z ? (z) r14 : null;
                    if (zVar2 != null && zVar2.containsKey("overrideJSBridgeHeadersWithPassedValues") && (boolB = a0.b(m.k((l) p0.d((Map) r14, "overrideJSBridgeHeadersWithPassedValues")).a())) != null) {
                        zBooleanValue = boolB.booleanValue();
                    }
                    String str8 = navigateToScreenRequestPayload.b;
                    l lVar = (l) m.j(r14).get("shouldRefresh");
                    try {
                        i.H(iVar, str8, str5, swiggyLynxWebView, Boolean.valueOf(Intrinsics.e(lVar != null ? m.f(m.k(lVar)) : null, "true")), String.valueOf(navigateToScreenRequestPayload.f65788d), Boolean.valueOf(zBooleanValue), arrayListL, 2);
                        z zVar3 = r14 instanceof z ? (z) r14 : null;
                        if (zVar3 == null || !zVar3.containsKey("shouldCloseWebview")) {
                            return;
                        }
                        iVar.k0(navigateToScreenRequestPayload);
                    } catch (Exception e2) {
                        e = e2;
                        r2 = str5;
                        r3 = iVar;
                        r1 = swiggyLynxWebView;
                        r3.B.a("navigate_to_screen_errors", p0.i(new Pair("link", str6), new Pair("params", r14), new Pair("type", str7), new Pair(LogLevel.EXCEPTION, kotlin.e.b(e))));
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Unable to navigate to screen";
                        }
                        String strConcat = "processNavigateToScreen: ".concat(message);
                        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                        r1.a(r2, 1, strConcat, aVar, aVar.serializer());
                    }
                } catch (Exception e3) {
                    e = e3;
                    r1 = iVar;
                    r2 = zE;
                    r3 = str5;
                }
            } catch (Exception e4) {
                e = e4;
                r2 = str5;
                r3 = iVar;
                r1 = swiggyLynxWebView;
            }
        } else {
            String str9 = "";
            if (Intrinsics.e(dVar, a.f65710c)) {
                i iVar2 = (i) this;
                fVar.getClass();
                str5.getClass();
                in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) iVar2.f65762i;
                if (fVar2.T()) {
                    String strT = fVar2.t();
                    strT.getClass();
                    in.swiggy.android.dataencryption.userdetails.g gVar = iVar2.f0;
                    String strE = gVar.e();
                    String strF = gVar.f();
                    String strD = gVar.d();
                    boolean zV = fVar2.V();
                    if (fVar2.S()) {
                        String strZ = fVar2.z();
                        strZ.getClass();
                        String strF2 = gVar.f();
                        String strS = fVar2.s();
                        strS.getClass();
                        internationalUserInfo = new InternationalUserInfo(strZ, strF2, strS);
                    } else {
                        internationalUserInfo = null;
                    }
                    in.swiggy.android.tejas.feature.user.a0 a0VarI = fVar2.I();
                    if (a0VarI == null || (superState = a0VarI.getSuperState()) == null) {
                        superState = "";
                    }
                    in.swiggy.android.tejas.feature.user.a0 a0VarI2 = fVar2.I();
                    if (a0VarI2 != null && (superType = a0VarI2.getSuperType()) != null) {
                        str9 = superType;
                    }
                    userInfoResponsePayload = new UserInfoResponsePayload(strT, strE, strF, strD, zV, internationalUserInfo, new SuperData(superState, str9));
                } else {
                    userInfoResponsePayload = new UserInfoResponsePayload("0", "", "", "", false, null, null);
                }
                swiggyLynxWebView.b(str5, 0, null, userInfoResponsePayload, UserInfoResponsePayload.INSTANCE.serializer());
                return;
            }
            if (Intrinsics.e(dVar, a.f65711d)) {
                fVar.getClass();
                GetDataRequestPayload getDataRequestPayload = (GetDataRequestPayload) fVar;
                i iVar3 = (i) this;
                str5.getClass();
                if (Intrinsics.e(getDataRequestPayload.f65733a, "GET_POPUP_WIDGET_DATA")) {
                    iVar3.S(getDataRequestPayload, str5, swiggyLynxWebView);
                    return;
                } else {
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str5, 1, "processGetData: unsupported data type", aVar2, aVar2.serializer());
                    return;
                }
            }
            if (Intrinsics.e(dVar, a.f65712e)) {
                ((i) this).S(fVar, str5, swiggyLynxWebView);
                return;
            }
            if (Intrinsics.e(dVar, a.f65713f)) {
                i iVar4 = (i) this;
                fVar.getClass();
                str5.getClass();
                Intent intent2 = new Intent();
                intent2.putExtra("clearCart", true);
                iVar4.f65759f.setResult(0, intent2);
                iVar4.q.invoke();
                iVar4.i0(str5, swiggyLynxWebView);
                return;
            }
            if (Intrinsics.e(dVar, a.f65714g)) {
                fVar.getClass();
                Map map = ((CloseWebViewWithParamsRequestPayload) fVar).f65727a;
                i iVar5 = (i) this;
                str5.getClass();
                SharedPreferences sharedPreferences = iVar5.f65766m;
                if (sharedPreferences.contains("payment_pending")) {
                    androidx.compose.ui.unit.a.s(sharedPreferences, "payment_pending");
                }
                Intent intent3 = new Intent();
                if (map.isEmpty()) {
                    i2 = 1;
                    i3 = 0;
                    i4 = 0;
                } else {
                    Iterator it = map.entrySet().iterator();
                    i3 = 0;
                    i4 = 0;
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        r15 = iVar5.f65759f;
                        if (!zHasNext) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        int i6 = i5;
                        intent3.putExtra((String) entry.getKey(), (String) entry.getValue());
                        if (Intrinsics.e(entry.getKey(), "isBreachResolved") && Intrinsics.e(entry.getValue(), "true")) {
                            i3 = i6;
                        } else if (Intrinsics.e(entry.getKey(), "isCurrentDeviceLoggedOut") && Intrinsics.e(entry.getValue(), "true")) {
                            i4 = i6;
                        } else if (Intrinsics.e(entry.getKey(), "shouldRefresh") && Intrinsics.e(entry.getValue(), "true")) {
                            in.swiggy.android.swiggylynx.interfaces.a aVar3 = r15 instanceof in.swiggy.android.swiggylynx.interfaces.a ? (in.swiggy.android.swiggylynx.interfaces.a) r15 : null;
                            if (aVar3 != null) {
                                aVar3.X0();
                            }
                        }
                        i5 = i6;
                    }
                    i2 = i5;
                    r15.setResult(-1, intent3);
                }
                if (i3 != 0) {
                    io.reactivex.processors.c cVar3 = iVar5.F;
                    if (i4 == 0) {
                        if (cVar3 != null) {
                            cVar3.t(Integer.valueOf(i2));
                        }
                    } else if (cVar3 != null) {
                        cVar3.t(-1);
                    }
                }
                Function0 function0 = iVar5.n0;
                if (function0 != null) {
                    IFeatureFlags iFeatureFlags = iVar5.J;
                    iFeatureFlags.getClass();
                    if (j.O(iFeatureFlags.getValue("android_im_cart_location_change_refresh_enabled"), j.O("true", false)) && map.isEmpty()) {
                        try {
                            k kVar = Result.b;
                            failure = Boolean.valueOf(((Boolean) function0.invoke()).booleanValue() == i2);
                        } catch (Throwable th) {
                            k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj;
                        }
                        if (!((Boolean) failure).booleanValue()) {
                            iVar5.q.invoke();
                        }
                    } else {
                        iVar5.q.invoke();
                    }
                } else {
                    iVar5.q.invoke();
                }
                com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str5, 0, null, aVar4, aVar4.serializer());
                return;
            }
            if (Intrinsics.e(dVar, a.f65715h)) {
                i iVar6 = (i) this;
                fVar.getClass();
                str5.getClass();
                GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayloadF = iVar6.F();
                in.swiggy.android.analytics.newrelic.b bVar = iVar6.B;
                bVar.getClass();
                String str10 = getSwiggyHeaderResponsePayloadF.y;
                String str11 = getSwiggyHeaderResponsePayloadF.z;
                if (str10 == null || str11 == null || !com.google.android.play.core.appupdate.b.v0(StringsKt.u0(str10).toString()) || !com.google.android.play.core.appupdate.b.v0(StringsKt.u0(str11).toString())) {
                    Pair pair = new Pair("invalid_lat_long_request_id", str5);
                    if (str10 == null) {
                        str10 = "null";
                    }
                    Pair pair2 = new Pair("lat", str10);
                    if (str11 == null) {
                        str11 = "null";
                    }
                    LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair("lng", str11));
                    bVar.a("invalid_lat_lng_in_swiggy_header", linkedHashMapI);
                    LogInstrumentation.d("InvalidCoordinatesLogger", "invalid_lat_lng_in_swiggy_header: " + linkedHashMapI);
                }
                if (!j.O(iVar6.J.getValue("enable_js_and_native_bridge_new_headers_flow"), false)) {
                    swiggyLynxWebView.b(str5, 0, null, getSwiggyHeaderResponsePayloadF, GetSwiggyHeaderResponsePayload.INSTANCE.serializer());
                    return;
                }
                boolean zBooleanValue2 = ((Boolean) iVar6.h0.invoke()).booleanValue();
                Map mapK = iVar6.M;
                if (zBooleanValue2) {
                    Function0 function1 = iVar6.N;
                    if (function1 == null || (mapC = (Map) function1.invoke()) == null) {
                        mapC = p0.c();
                    }
                    mapK = p0.k(mapK, mapC);
                }
                swiggyLynxWebView.b(str5, 0, null, w.j(getSwiggyHeaderResponsePayloadF, mapK), z.Companion.serializer());
                return;
            }
            if (Intrinsics.e(dVar, a.f65716i)) {
                i iVar7 = (i) this;
                fVar.getClass();
                str5.getClass();
                WebView webView = iVar7.f65761h;
                if (webView != null) {
                    webView.clearHistory();
                }
                iVar7.i0(str5, swiggyLynxWebView);
                return;
            }
            if (Intrinsics.e(dVar, a.f65717j)) {
                fVar.getClass();
                SendClevertapEventRequestPayload sendClevertapEventRequestPayload = (SendClevertapEventRequestPayload) fVar;
                str5.getClass();
                x.E(new in.juspay.airborne.ota.c(sendClevertapEventRequestPayload.f65816a, sendClevertapEventRequestPayload.b, (i) this, sendClevertapEventRequestPayload, 2), io.reactivex.schedulers.f.f86927c);
                com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str5, 0, null, aVar5, aVar5.serializer());
                return;
            }
            if (Intrinsics.e(dVar, a.n)) {
                i iVar8 = (i) this;
                fVar.getClass();
                str5.getClass();
                try {
                    ArrayList arrayList = new ArrayList();
                    String string = iVar8.f65766m.getString("multi_chat_data", null);
                    if (string != null) {
                        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                        cVarT.getClass();
                        List list = (List) cVarT.b(string, new SwiggyLynxCorePlugin$processGetUnReadConversationData$$inlined$fromJson$1().getType());
                        if (list != null) {
                            intRangeH = kotlin.collections.a0.h(list);
                        } else {
                            IntRange.f87476e.getClass();
                            intRangeH = IntRange.f87477f;
                        }
                        int i7 = intRangeH.f87487a;
                        int i8 = intRangeH.b;
                        if (i7 <= i8) {
                            while (true) {
                                list.getClass();
                                List conversations = ((in.swiggy.android.tejas.feature.chathead.models.a) list.get(i7)).getConversations();
                                if (conversations == null) {
                                    conversations = EmptyList.f87280a;
                                }
                                int size = conversations.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    in.swiggy.android.tejas.feature.chathead.models.c cVar4 = (in.swiggy.android.tejas.feature.chathead.models.c) conversations.get(i9);
                                    arrayList.add(new UnreadConversationsData(cVar4.getId(), cVar4.getAvatarUrl(), cVar4.getText(), cVar4.getType(), cVar4.getRead(), cVar4.getUpdatedAt()));
                                }
                                if (i7 == i8) {
                                    break;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    str4 = str5;
                    try {
                        swiggyLynxWebView.b(str4, 0, null, new GetUnreadConversationsPayloadData(arrayList), GetUnreadConversationsPayloadData.INSTANCE.serializer());
                    } catch (Exception e5) {
                        e = e5;
                        in.swiggy.android.commons.utils.w.l("SwiggyLynxCorePlugin", e);
                        String message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = "Unable to fetch unread conversations";
                        }
                        String strConcat2 = "processGetUnReadConversationData: ".concat(message2);
                        com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str4, 1, strConcat2, aVar6, aVar6.serializer());
                    }
                } catch (Exception e6) {
                    e = e6;
                    str4 = str5;
                }
            } else {
                if (Intrinsics.e(dVar, a.o)) {
                    fVar.getClass();
                    str5.getClass();
                    i.u0 = ((UpdateConversationIdRequestPayload) fVar).f65872a;
                    com.swiggy.lynx.model.response.a aVar7 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str5, 0, null, aVar7, aVar7.serializer());
                    return;
                }
                if (Intrinsics.e(dVar, a.f65718k)) {
                    fVar.getClass();
                    str5.getClass();
                    ((i) this).p.b1(false);
                    com.swiggy.lynx.model.response.a aVar8 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str5, 0, null, aVar8, aVar8.serializer());
                    return;
                }
                if (Intrinsics.e(dVar, a.f65719l)) {
                    fVar.getClass();
                    str5.getClass();
                    ((i) this).p.B0();
                    com.swiggy.lynx.model.response.a aVar9 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str5, 0, null, aVar9, aVar9.serializer());
                    return;
                }
                if (Intrinsics.e(dVar, a.f65720m)) {
                    fVar.getClass();
                    str5.getClass();
                    ((i) this).p.b1(true);
                    com.swiggy.lynx.model.response.a aVar10 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.b(str5, 0, null, aVar10, aVar10.serializer());
                    return;
                }
                if (Intrinsics.e(dVar, a.p)) {
                    fVar.getClass();
                    com.swiggy.lynx.plugin.core.dialogalert.c cVar5 = (com.swiggy.lynx.plugin.core.dialogalert.c) fVar;
                    i iVar9 = (i) this;
                    str5.getClass();
                    AppCompatActivity appCompatActivity = iVar9.f65759f;
                    if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
                        com.swiggy.lynx.model.response.a aVar11 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.b(str5, 0, null, aVar11, aVar11.serializer());
                        return;
                    }
                    try {
                        iVar9.D(cVar5, str5, swiggyLynxWebView);
                        return;
                    } catch (WindowManager.BadTokenException e7) {
                        in.swiggy.android.commons.utils.w.l("SwiggyLynxCorePlugin", e7);
                        com.swiggy.lynx.model.response.a aVar12 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.b(str5, 0, null, aVar12, aVar12.serializer());
                        return;
                    }
                }
                if (Intrinsics.e(dVar, a.q)) {
                    ((i) this).c0(fVar, str5, swiggyLynxWebView);
                    return;
                }
                if (Intrinsics.e(dVar, a.r)) {
                    i iVar10 = (i) this;
                    fVar.getClass();
                    str5.getClass();
                    try {
                        ClipboardManager clipboardManager = (ClipboardManager) iVar10.f65759f.getSystemService(ClipboardManager.class);
                        ClipData clipDataNewPlainText = ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, ((CopyToClipBoardPayload) fVar).f65695a);
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(clipDataNewPlainText);
                        }
                        com.swiggy.lynx.model.response.a aVar13 = com.swiggy.lynx.model.response.a.INSTANCE;
                        str3 = str5;
                        try {
                            swiggyLynxWebView.b(str3, 0, null, aVar13, aVar13.serializer());
                        } catch (Exception e8) {
                            e = e8;
                            in.swiggy.android.commons.utils.w.l("SwiggyLynxCorePlugin", e);
                            String message3 = e.getMessage();
                            if (message3 == null) {
                                message3 = "Unable to copy text to clipboard";
                            }
                            String strConcat3 = "processCopyTextToClipBoard: ".concat(message3);
                            com.swiggy.lynx.model.response.a aVar14 = com.swiggy.lynx.model.response.a.INSTANCE;
                            swiggyLynxWebView.a(str3, 1, strConcat3, aVar14, aVar14.serializer());
                        }
                    } catch (Exception e9) {
                        e = e9;
                        str3 = str5;
                    }
                } else {
                    if (Intrinsics.e(dVar, a.s)) {
                        A(fVar, str5, swiggyLynxWebView);
                        return;
                    }
                    if (Intrinsics.e(dVar, a.t)) {
                        i iVar11 = (i) this;
                        fVar.getClass();
                        str5.getClass();
                        AppCompatActivity appCompatActivity2 = iVar11.f65759f;
                        Object systemService = appCompatActivity2 != null ? appCompatActivity2.getSystemService("input_method") : null;
                        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.splashrevamped.helper.e(1, systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null, iVar11), 1000L);
                        com.swiggy.lynx.model.response.a aVar15 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.b(str5, 0, null, aVar15, aVar15.serializer());
                        return;
                    }
                    if (Intrinsics.e(dVar, a.u)) {
                        fVar.getClass();
                        LaunchBrowserPayload launchBrowserPayload = (LaunchBrowserPayload) fVar;
                        AppCompatActivity appCompatActivity3 = ((i) this).f65759f;
                        launchBrowserPayload.getClass();
                        str5.getClass();
                        String str12 = launchBrowserPayload.f65769a;
                        if (str12 == null) {
                            return;
                        }
                        try {
                            appCompatActivity3.startActivity(com.google.common.util.concurrent.c.q(appCompatActivity3, str12));
                            com.swiggy.lynx.model.response.a aVar16 = com.swiggy.lynx.model.response.a.INSTANCE;
                            str2 = str5;
                            try {
                                swiggyLynxWebView.b(str2, 0, null, aVar16, aVar16.serializer());
                            } catch (Exception e10) {
                                e = e10;
                                in.swiggy.android.commons.utils.w.l("SwiggyLynxCorePlugin", e);
                                String message4 = e.getMessage();
                                if (message4 == null) {
                                    message4 = "Unable to launch browser";
                                }
                                String strConcat4 = "processLaunchBrowser: ".concat(message4);
                                com.swiggy.lynx.model.response.a aVar17 = com.swiggy.lynx.model.response.a.INSTANCE;
                                swiggyLynxWebView.a(str2, 1, strConcat4, aVar17, aVar17.serializer());
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str2 = str5;
                        }
                    } else {
                        if (Intrinsics.e(dVar, a.v)) {
                            fVar.getClass();
                            str5.getClass();
                            String strValueOf = String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((i) this).n).H());
                            strValueOf.getClass();
                            AccessibilityEnabledResponsePayload accessibilityEnabledResponsePayload = new AccessibilityEnabledResponsePayload();
                            accessibilityEnabledResponsePayload.f64934a = strValueOf;
                            swiggyLynxWebView.b(str5, 0, null, accessibilityEnabledResponsePayload, AccessibilityEnabledResponsePayload.INSTANCE.serializer());
                            return;
                        }
                        if (!Intrinsics.e(dVar, a.y)) {
                            if (Intrinsics.e(dVar, a.z)) {
                                fVar.getClass();
                                LogoutRequestPayload logoutRequestPayload = (LogoutRequestPayload) fVar;
                                i iVar12 = (i) this;
                                str5.getClass();
                                Intent intent4 = new Intent();
                                if (iVar12.I.e()) {
                                    String str13 = logoutRequestPayload.f65774a;
                                    String str14 = logoutRequestPayload.b;
                                    boolean zV0 = com.google.android.play.core.appupdate.b.v0(str13 != null ? StringsKt.u0(str13).toString() : null);
                                    in.swiggy.android.repositories.interfaces.a aVar18 = iVar12.f65762i;
                                    if (zV0) {
                                        in.swiggy.android.repositories.saveablecontexts.f fVar3 = (in.swiggy.android.repositories.saveablecontexts.f) aVar18;
                                        if (!Intrinsics.e(str13, fVar3.K())) {
                                            fVar3.n0(str13);
                                            intent4.putExtra("guest_tid", fVar3.K());
                                        }
                                    }
                                    if (j.C(Boolean.valueOf(str14 == null || StringsKt.T(str14)))) {
                                        in.swiggy.android.repositories.saveablecontexts.f fVar4 = (in.swiggy.android.repositories.saveablecontexts.f) aVar18;
                                        fVar4.j0(str14);
                                        intent4.putExtra("guest_sid", fVar4.G());
                                    }
                                }
                                iVar12.f65759f.setResult(-1, intent4);
                                iVar12.q.invoke();
                                com.swiggy.lynx.model.response.a aVar19 = com.swiggy.lynx.model.response.a.INSTANCE;
                                swiggyLynxWebView.b(str5, 0, null, aVar19, aVar19.serializer());
                                return;
                            }
                            if (Intrinsics.e(dVar, a.w)) {
                                fVar.getClass();
                                SetLocationRequestPayload setLocationRequestPayload = (SetLocationRequestPayload) fVar;
                                i iVar13 = (i) this;
                                str5.getClass();
                                String str15 = setLocationRequestPayload.f65822g;
                                String str16 = setLocationRequestPayload.f65820e;
                                String str17 = setLocationRequestPayload.f65819d;
                                String str18 = setLocationRequestPayload.f65818c;
                                double d2 = setLocationRequestPayload.b;
                                double d3 = setLocationRequestPayload.f65817a;
                                in.swiggy.koordinates.compass.core.b bVar2 = iVar13.f65763j;
                                if (str15 == null || str15.length() == 0) {
                                    in.swiggy.koordinates.core.e eVar = new in.swiggy.koordinates.core.e(d3, d2);
                                    String str19 = setLocationRequestPayload.f65824i;
                                    ((in.swiggy.koordinates.compass.impl.c) bVar2).h(eVar, new in.swiggy.koordinates.compass.core.dataModels.k(str19 != null ? str19 : "", str16, str18, str17));
                                } else {
                                    Address address = new Address();
                                    address.T0(d3);
                                    address.U0(d2);
                                    address.A0(str18);
                                    address.z0(str17);
                                    address.v0(str16);
                                    address.Q0(str15);
                                    address.N0(setLocationRequestPayload.f65828m);
                                    address.S0(setLocationRequestPayload.f65825j);
                                    address.x0(setLocationRequestPayload.f65827l);
                                    address.f1(setLocationRequestPayload.p);
                                    address.Z0(setLocationRequestPayload.q);
                                    address.B0(setLocationRequestPayload.r);
                                    address.e1(Boolean.valueOf(setLocationRequestPayload.n == 1));
                                    address.I0(setLocationRequestPayload.o == 1);
                                    String id = address.getId();
                                    if (id != null) {
                                        ((in.swiggy.koordinates.compass.impl.c) bVar2).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
                                    }
                                }
                                iVar13.i0(str5, swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.x)) {
                                h(fVar, str5, swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.A)) {
                                ((i) this).M(fVar, str5, swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.B)) {
                                fVar.getClass();
                                ((i) this).Q((GetNextStepDetailsRequestPayload) fVar, str5, swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.C)) {
                                fVar.getClass();
                                w((ToggleBottomBarViewRequestPayload) fVar, str5, swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.D)) {
                                com.swiggy.lynx.model.request.f fVarA = cVar.a();
                                fVarA.getClass();
                                ((i) this).d0((WebViewLastState) fVarA, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.E)) {
                                com.swiggy.lynx.model.request.f fVarA2 = cVar.a();
                                fVarA2.getClass();
                                String strB = cVar.b();
                                i iVar14 = (i) this;
                                strB.getClass();
                                Object f87262a = iVar14.f26952c.getF87262a();
                                f87262a.getClass();
                                boolean z = ((StartStopScreenCapturing) fVarA2).f65815a;
                                AppCompatActivity appCompatActivity4 = iVar14.f65759f;
                                appCompatActivity4.getClass();
                                String string2 = ((SharedPreferences) f87262a).getString("disable_screen_capturing_at_payment_screen", "true");
                                if ((string2 != null ? string2 : "").equals("true")) {
                                    if (z) {
                                        appCompatActivity4.getWindow().setFlags(8192, 8192);
                                    } else {
                                        appCompatActivity4.getWindow().clearFlags(8192);
                                    }
                                }
                                com.swiggy.lynx.model.response.a aVar20 = com.swiggy.lynx.model.response.a.INSTANCE;
                                swiggyLynxWebView.b(strB, 0, null, aVar20, aVar20.serializer());
                                return;
                            }
                            if (Intrinsics.e(dVar, a.F)) {
                                com.swiggy.lynx.model.request.f fVarA3 = cVar.a();
                                String strB2 = cVar.b();
                                fVarA3.getClass();
                                strB2.getClass();
                                LocationManager locationManager = ((i) this).z.f41473a;
                                locationManager.getClass();
                                swiggyLynxWebView.b(strB2, 0, null, new IsLocationEnabledPayload(locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network")), IsLocationEnabledPayload.INSTANCE.serializer());
                                return;
                            }
                            if (Intrinsics.e(dVar, a.G)) {
                                com.swiggy.lynx.model.request.f fVarA4 = cVar.a();
                                fVarA4.getClass();
                                q((WebBottomBarPresentPayload) fVarA4, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.H)) {
                                ((i) this).R(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.I)) {
                                ((i) this).V(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.l())) {
                                com.swiggy.lynx.model.request.f fVarA5 = cVar.a();
                                fVarA5.getClass();
                                B((ToggleTabViewRequestPayload) fVarA5, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.i())) {
                                com.swiggy.lynx.model.request.f fVarA6 = cVar.a();
                                fVarA6.getClass();
                                ((i) this).g0((RefreshParentScreenRequestPayload) fVarA6, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.m())) {
                                com.swiggy.lynx.model.request.f fVarA7 = cVar.a();
                                fVarA7.getClass();
                                ((i) this).b0((TrackEventPayload) fVarA7, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.f())) {
                                ((i) this).T(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.e())) {
                                com.swiggy.lynx.model.request.f fVarA8 = cVar.a();
                                fVarA8.getClass();
                                ((i) this).W((LauncherIconsPayload) fVarA8, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.g())) {
                                com.swiggy.lynx.model.request.f fVarA9 = cVar.a();
                                fVarA9.getClass();
                                ((i) this).U((IsLauncherIconEnabledPayload) fVarA9, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.j())) {
                                com.swiggy.lynx.model.request.f fVarA10 = cVar.a();
                                fVarA10.getClass();
                                ((i) this).Z((RefreshScreenPayload) fVarA10, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.d())) {
                                com.swiggy.lynx.model.request.f fVarA11 = cVar.a();
                                fVarA11.getClass();
                                ((i) this).P((DownloadFilePayload) fVarA11, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.k())) {
                                ((i) this).a0(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.a())) {
                                com.swiggy.lynx.model.request.f fVarA12 = cVar.a();
                                fVarA12.getClass();
                                ((i) this).X((AndroidMediaUploadRequestPayload) fVarA12, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.n())) {
                                com.swiggy.lynx.model.request.f fVarA13 = cVar.a();
                                WebViewOpenAndSyncRequestPayload webViewOpenAndSyncRequestPayload = fVarA13 instanceof WebViewOpenAndSyncRequestPayload ? (WebViewOpenAndSyncRequestPayload) fVarA13 : null;
                                if (webViewOpenAndSyncRequestPayload == null) {
                                    webViewOpenAndSyncRequestPayload = new WebViewOpenAndSyncRequestPayload();
                                }
                                ((i) this).e0(webViewOpenAndSyncRequestPayload, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.b())) {
                                com.swiggy.lynx.model.request.f fVarA14 = cVar.a();
                                WebViewCloseAndSyncRequestPayload webViewCloseAndSyncRequestPayload = fVarA14 instanceof WebViewCloseAndSyncRequestPayload ? (WebViewCloseAndSyncRequestPayload) fVarA14 : null;
                                if (webViewCloseAndSyncRequestPayload == null) {
                                    webViewCloseAndSyncRequestPayload = new WebViewCloseAndSyncRequestPayload();
                                }
                                ((i) this).N(webViewCloseAndSyncRequestPayload, cVar.b(), swiggyLynxWebView);
                                return;
                            }
                            if (Intrinsics.e(dVar, a.c())) {
                                ((i) this).O(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            } else if (Intrinsics.e(dVar, a.h())) {
                                ((i) this).Y(cVar.a(), cVar.b(), swiggyLynxWebView);
                                return;
                            } else {
                                com.swiggy.lynx.plugin.core.e.a(this, cVar, swiggyLynxWebView, cVar2);
                                return;
                            }
                        }
                        fVar.getClass();
                        VerifyMobileNumberPayload verifyMobileNumberPayload = (VerifyMobileNumberPayload) fVar;
                        i iVar15 = (i) this;
                        verifyMobileNumberPayload.getClass();
                        str5.getClass();
                        String str20 = verifyMobileNumberPayload.f64935a;
                        if (str20 == null) {
                            return;
                        }
                        try {
                            if (iVar15.o != null) {
                                AppCompatActivity appCompatActivity5 = iVar15.f65759f;
                                appCompatActivity5.getClass();
                                int i10 = ForgotPasswordOTPActivityV2.D;
                                Intent intent5 = new Intent(appCompatActivity5, (Class<?>) ForgotPasswordOTPActivityV2.class);
                                intent5.putExtra("userPhoneNumber", str20);
                                intent5.putExtra("comingFrom", "webEditProfile");
                                appCompatActivity5.startActivityForResult(intent5, 99);
                            }
                            com.swiggy.lynx.model.response.a aVar21 = com.swiggy.lynx.model.response.a.INSTANCE;
                            str = str5;
                            try {
                                swiggyLynxWebView.b(str, 0, null, aVar21, aVar21.serializer());
                            } catch (Exception e12) {
                                e = e12;
                                in.swiggy.android.commons.utils.w.l("SwiggyLynxCorePlugin", e);
                                String message5 = e.getMessage();
                                if (message5 == null) {
                                    message5 = "Unable to verify mobile number";
                                }
                                String strConcat5 = "processVerifyMobileNumber: ".concat(message5);
                                com.swiggy.lynx.model.response.a aVar22 = com.swiggy.lynx.model.response.a.INSTANCE;
                                swiggyLynxWebView.a(str, 1, strConcat5, aVar22, aVar22.serializer());
                            }
                        } catch (Exception e13) {
                            e = e13;
                            str = str5;
                        }
                    }
                }
            }
        }
    }

    void h(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView);

    void q(WebBottomBarPresentPayload webBottomBarPresentPayload, String str, SwiggyLynxWebView swiggyLynxWebView);

    void w(ToggleBottomBarViewRequestPayload toggleBottomBarViewRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView);
}

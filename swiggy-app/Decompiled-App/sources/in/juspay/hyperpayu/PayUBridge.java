package in.juspay.hyperpayu;

import android.app.Activity;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import androidx.camera.camera2.internal.f2;
import androidx.camera.core.imagecapture.k;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsbase.enums.CardScheme;
import com.payu.threedsbase.enums.PayUCurrency;
import com.payu.threedsui.uiCustomisation.a;
import com.payu.threedsui.uiCustomisation.b;
import com.payu.threedsui.uiCustomisation.c;
import com.payu.threedsui.uiCustomisation.d;
import com.payu.threedsui.uiCustomisation.e;
import com.payu.threedsui.uiCustomisation.enums.ButtonTextCaseType;
import com.payu.threedsui.uiCustomisation.f;
import com.payu.threedsui.uiCustomisation.g;
import defpackage.w;
import in.juspay.hyper.bridge.HyperBridge;
import in.juspay.hyper.bridge.ThreeDS2Bridge;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hyper.core.BridgeComponents;
import in.juspay.hyper.core.CallbackInvoker;
import in.juspay.hyper.core.JuspayLogger;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\u0014\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0011J-\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lin/juspay/hyperpayu/PayUBridge;", "Lin/juspay/hyper/bridge/HyperBridge;", "Lin/juspay/hyper/bridge/ThreeDS2Bridge;", "Lin/juspay/hyper/core/BridgeComponents;", "bridgeComponents", "<init>", "(Lin/juspay/hyper/core/BridgeComponents;)V", "Lorg/json/JSONObject;", PaymentConstants.PAYLOAD, "Lcom/payu/threedsui/uiCustomisation/g;", "getUICustomisation", "(Lorg/json/JSONObject;)Lcom/payu/threedsui/uiCustomisation/g;", "", "callback", "response", "", "invokeCallbackInDUI", "(Ljava/lang/String;Ljava/lang/String;)V", "paramName", "onNullParam", "initPayU3DS2SDK", "cardScheme", APIConstants.BIN_INFO_MESSAGE_VERSION, "extractDeviceDetailsFromPayU", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", APIConstants.ACS_SIGNED_CONTENT, "acsRefNumber", APIConstants.ACS_TXN_ID, "threeDSServerTransactionID", "initiatePayU3DSChallenge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getThreeDS2SdkName", "()Ljava/lang/String;", "threeDS2SdkName", "Companion", "hyper-payu_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PayUBridge extends HyperBridge implements ThreeDS2Bridge {

    @NotNull
    private static final String PAYU_UTIL = "payu_3ds_util";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayUBridge(@NotNull BridgeComponents bridgeComponents) {
        super(bridgeComponents);
        bridgeComponents.getClass();
    }

    private final g getUICustomisation(JSONObject payload) {
        b bVar;
        d dVar;
        f fVar;
        e eVar;
        a aVar;
        j jVar;
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject("primaryButton");
        JSONObject jSONObjectOptJSONObject2 = payload.optJSONObject("secondaryButton");
        if (jSONObjectOptJSONObject != null) {
            int iOptDouble = (int) jSONObjectOptJSONObject.optDouble("cornerRadius");
            b bVar2 = new b();
            bVar2.f25276a = jSONObjectOptJSONObject.optString("backgroundColor");
            bVar2.b = Integer.valueOf(iOptDouble);
            bVar2.f25278d = jSONObjectOptJSONObject.optString("textColor");
            bVar2.f25279e = Integer.valueOf(jSONObjectOptJSONObject.optInt("fontSize", 14));
            bVar2.f25277c = Intrinsics.e(jSONObjectOptJSONObject.optString("textStyle"), "UPPER_CASE") ? ButtonTextCaseType.UPPER_CASE : ButtonTextCaseType.LOWER_CASE;
            if (jSONObjectOptJSONObject2 != null) {
                bVar2.f25280f = jSONObjectOptJSONObject2.optString("textColor");
            }
            bVar = new b();
            bVar.f25276a = bVar2.f25276a;
            bVar.b = bVar2.b;
            bVar.f25277c = bVar2.f25277c;
            bVar.f25278d = bVar2.f25278d;
            bVar.f25279e = bVar2.f25279e;
            bVar.f25280f = bVar2.f25280f;
        } else {
            bVar = null;
        }
        JSONObject jSONObjectOptJSONObject3 = payload.optJSONObject(Constants.ScionAnalytics.PARAM_LABEL);
        if (jSONObjectOptJSONObject3 != null) {
            d dVar2 = new d();
            dVar2.f25282a = jSONObjectOptJSONObject3.optString("headingTextColor");
            dVar2.b = Integer.valueOf(jSONObjectOptJSONObject3.optInt("headingFontSize"));
            dVar2.f25283c = jSONObjectOptJSONObject3.optString("textColor");
            dVar2.f25284d = Integer.valueOf(jSONObjectOptJSONObject3.optInt("textFontSize"));
            dVar = new d();
            dVar.f25282a = dVar2.f25282a;
            dVar.b = dVar2.b;
            dVar.f25283c = dVar2.f25283c;
            dVar.f25284d = dVar2.f25284d;
        } else {
            dVar = null;
        }
        JSONObject jSONObjectOptJSONObject4 = payload.optJSONObject("toolbar");
        if (jSONObjectOptJSONObject4 != null) {
            String strOptString = jSONObjectOptJSONObject4.optString("buttonText");
            f fVar2 = new f();
            fVar2.f25289a = jSONObjectOptJSONObject4.optString("backgroundColor");
            fVar2.b = jSONObjectOptJSONObject4.optString("textColor");
            strOptString.getClass();
            fVar2.f25290c = Intrinsics.e(StringsKt.u0(strOptString).toString(), "") ? null : strOptString;
            fVar2.f25291d = jSONObjectOptJSONObject4.optString("headerText");
            fVar2.f25292e = Integer.valueOf(jSONObjectOptJSONObject4.optInt("textFontSize"));
            fVar = new f();
            fVar.f25289a = fVar2.f25289a;
            fVar.b = fVar2.b;
            fVar.f25290c = fVar2.f25290c;
            fVar.f25291d = fVar2.f25291d;
            fVar.f25292e = fVar2.f25292e;
        } else {
            fVar = null;
        }
        JSONObject jSONObjectOptJSONObject5 = payload.optJSONObject("editTextBox");
        if (jSONObjectOptJSONObject5 != null) {
            int iOptDouble2 = (int) jSONObjectOptJSONObject5.optDouble("cornerRadius");
            e eVar2 = new e();
            eVar2.f25285a = jSONObjectOptJSONObject5.optString("textColor");
            eVar2.b = jSONObjectOptJSONObject5.optString("borderColor");
            eVar2.f25286c = Integer.valueOf(jSONObjectOptJSONObject5.optInt("borderWidth"));
            eVar2.f25287d = Integer.valueOf(iOptDouble2);
            eVar2.f25288e = Integer.valueOf(jSONObjectOptJSONObject5.optInt("textFontSize"));
            eVar = new e();
            eVar.f25285a = eVar2.f25285a;
            eVar.b = eVar2.b;
            eVar.f25286c = eVar2.f25286c;
            eVar.f25287d = eVar2.f25287d;
            eVar.f25288e = eVar2.f25288e;
        } else {
            eVar = null;
        }
        JSONObject jSONObjectOptJSONObject6 = payload.optJSONObject("bottomSheetConfig");
        if (jSONObjectOptJSONObject6 != null) {
            a aVar2 = new a();
            aVar2.f25272e = Integer.valueOf(jSONObjectOptJSONObject6.optInt("labelTextSize"));
            aVar2.f25273f = Integer.valueOf(jSONObjectOptJSONObject6.optInt("headingTextSize"));
            aVar2.f25274g = Intrinsics.e(jSONObjectOptJSONObject6.optString("textStyle"), "LOWER_CASE") ? ButtonTextCaseType.LOWER_CASE : ButtonTextCaseType.UPPER_CASE;
            if (jSONObjectOptJSONObject != null) {
                int iOptDouble3 = (int) jSONObjectOptJSONObject.optDouble("cornerRadius", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                aVar2.f25269a = jSONObjectOptJSONObject.optString("backgroundColor");
                aVar2.b = jSONObjectOptJSONObject.optString("textColor");
                aVar2.f25270c = Integer.valueOf(iOptDouble3);
                aVar2.f25271d = Integer.valueOf(jSONObjectOptJSONObject.optInt("fontSize"));
                aVar2.f25274g = Intrinsics.e(jSONObjectOptJSONObject.optString("textStyle"), "LOWER_CASE") ? ButtonTextCaseType.LOWER_CASE : ButtonTextCaseType.UPPER_CASE;
            }
            if (jSONObjectOptJSONObject2 != null) {
                aVar2.f25275h = jSONObjectOptJSONObject2.optString("textColor");
            }
            aVar = new a();
            aVar.f25269a = aVar2.f25269a;
            aVar.f25270c = aVar2.f25270c;
            aVar.f25274g = aVar2.f25274g;
            aVar.f25271d = aVar2.f25271d;
            aVar.b = aVar2.b;
            aVar.f25272e = aVar2.f25272e;
            aVar.f25273f = aVar2.f25273f;
            aVar.f25275h = aVar2.f25275h;
        } else {
            aVar = null;
        }
        if (jSONObjectOptJSONObject3 != null) {
            String strOptString2 = jSONObjectOptJSONObject3.optString("headingFontName");
            String strOptString3 = jSONObjectOptJSONObject3.optString("textFontName");
            c cVar = new c();
            cVar.f25281a = strOptString2;
            cVar.b = strOptString3;
            jVar = new j(cVar);
        } else {
            jVar = null;
        }
        f2 f2Var = new f2();
        f2Var.b = dVar;
        f2Var.f1067a = bVar;
        f2Var.f1068c = eVar;
        f2Var.f1069d = fVar;
        f2Var.f1070e = aVar;
        f2Var.f1071f = jVar;
        return new g(f2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeCallbackInDUI(String callback, String response) {
        getBridgeComponents().getCallbackInvoker().invokeCallbackInDUIWebview(callback, response);
    }

    private final void onNullParam(String paramName, String callback) {
        JuspayLogger.d(getInterfaceName(), "'" + paramName + "' is null, returning.");
        CallbackInvoker callbackInvoker = getBridgeComponents().getCallbackInvoker();
        byte[] bytes = w.D("'", paramName, "' NOT PROVIDED").getBytes(Charsets.UTF_8);
        bytes.getClass();
        callbackInvoker.invokeCallbackInDUIWebview(callback, String.format("{\"error\":\"true\",\"data\":\"%s\"}", Arrays.copyOf(new Object[]{Base64.encodeToString(bytes, 2)}, 1)));
    }

    @JavascriptInterface
    public final void extractDeviceDetailsFromPayU(String cardScheme, String messageVersion, String callback) {
        if (cardScheme == null) {
            onNullParam("cardScheme", callback);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            CardScheme cardSchemeValueOf = CardScheme.valueOf(cardScheme);
            com.payu.threedsbase.data.a aVar = new com.payu.threedsbase.data.a();
            aVar.f25250a = cardSchemeValueOf;
            aVar.b = messageVersion;
            com.payu.threedsbase.data.e eVarA = com.payu.threeDS2.a.a(aVar);
            getBridgeComponents().getTrackerInterface().trackApiCalls(LogSubCategory.ApiCall.SDK, "info", PAYU_UTIL, null, null, null, null, "extractDeviceDetails", eVarA.toString(), null);
            Object obj = eVarA.f25264c;
            com.payu.threedsbase.data.c cVar = obj instanceof com.payu.threedsbase.data.c ? (com.payu.threedsbase.data.c) obj : null;
            if (cVar != null) {
                jSONObject.put("sdkAppId", cVar.f25254a);
                jSONObject.put("EncData", cVar.b);
                jSONObject.put("Crv", cVar.f25255c);
                jSONObject.put("Kty", cVar.f25256d);
                jSONObject.put("X", cVar.f25257e);
                jSONObject.put(APIConstants.CHALLENGE_SUCCESS_VALUE, cVar.f25258f);
                jSONObject.put("sdkTransId", cVar.f25259g);
                jSONObject.put("SdkReferenceNumber", cVar.f25260h);
            } else {
                getBridgeComponents().getTrackerInterface().trackApiCalls(LogSubCategory.ApiCall.SDK, "error", PAYU_UTIL, null, null, null, null, "extractDeviceDetails", "Null Device Details from PayU 3DS 2.0", null);
            }
        } catch (Exception e2) {
            getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception in Extracting Device Details from PayU 3DS 2.0", e2);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        invokeCallbackInDUI(callback, string);
    }

    @Override // in.juspay.hyper.bridge.ThreeDS2Bridge
    @NotNull
    public String getThreeDS2SdkName() {
        return "PAYU";
    }

    @JavascriptInterface
    public final void initPayU3DS2SDK(String payload, String callback) {
        JSONObject jSONObject;
        Exception exc;
        boolean z;
        Object obj;
        String str;
        Activity activity = getBridgeComponents().getActivity();
        com.payu.threeDS2.config.a aVar = new com.payu.threeDS2.config.a();
        aVar.f25245i = PayUCurrency.INR;
        JSONObject jSONObject2 = new JSONObject();
        if (payload != null) {
            try {
                jSONObject = new JSONObject(payload);
            } catch (Exception e2) {
                exc = e2;
                z = false;
                obj = null;
                try {
                    jSONObject2.put("status", z);
                    jSONObject2.put("errorMessage", "Exception while initiating PayU 3DS2.0 SDK.");
                    jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
                } catch (Exception unused) {
                }
                getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception while initiating PayU 3DS2 SDK", exc);
                String string = JSONObjectInstrumentation.toString(jSONObject2);
                string.getClass();
                invokeCallbackInDUI(callback, string);
                return;
            }
        } else {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e3) {
                exc = e3;
                z = false;
                obj = null;
                jSONObject2.put("status", z);
                jSONObject2.put("errorMessage", "Exception while initiating PayU 3DS2.0 SDK.");
                jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
                getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception while initiating PayU 3DS2 SDK", exc);
                String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                string2.getClass();
                invokeCallbackInDUI(callback, string2);
                return;
            }
        }
        boolean z2 = true;
        jSONObject.optBoolean("isProduction", true);
        aVar.f25238a = jSONObject.optBoolean("shouldFallbackTo3DS1", true);
        aVar.f25239c = jSONObject.optBoolean("autoReadOtp", false);
        aVar.f25240d = jSONObject.optBoolean("autoSubmitOtp", false);
        String strOptString = jSONObject.optString("merchantKey");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.Category.CONFIG);
        String strOptString2 = jSONObject.optString("requestId");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("loaderConfig");
            if (jSONObjectOptJSONObject2 != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("showDefaultLoader", false);
                String strOptString3 = jSONObjectOptJSONObject2.optString("loaderColor");
                aVar.f25242f = zOptBoolean;
                aVar.f25241e = strOptString3;
            }
            String strOptString4 = jSONObject.optString("orderAmount");
            String strOptString5 = jSONObjectOptJSONObject.optString("merchantName");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("payuCustomizedSdkConfigs");
            strOptString4.getClass();
            if (strOptString4.length() > 0) {
                strOptString5.getClass();
                if (strOptString5.length() > 0 && jSONObjectOptJSONObject3 != null) {
                    aVar.f25244h = strOptString4;
                    aVar.f25243g = strOptString5;
                    aVar.f25246j = jSONObjectOptJSONObject3.optBoolean("enablePayUCustomizedOtpUIFlow", true);
                    aVar.f25247k = jSONObjectOptJSONObject3.optBoolean("enableTxnTimeoutTimer", true);
                    k kVar = new k(14);
                    kVar.f1367e = jSONObjectOptJSONObject3.optString("otpContent");
                    kVar.f1366d = jSONObjectOptJSONObject3.optString("resendButtonTitle");
                    kVar.f1365c = jSONObjectOptJSONObject3.optString("submitButtonTitle");
                    kVar.b = jSONObjectOptJSONObject3.optString("resendInfoContent");
                    kVar.f1368f = jSONObjectOptJSONObject3.optString("maxResendInfoContent");
                    aVar.f25248l = kVar;
                }
            }
            aVar.b = getUICustomisation(jSONObjectOptJSONObject);
        }
        try {
            if (activity != null) {
                strOptString.getClass();
                strOptString2.getClass();
                com.payu.threedsbase.data.e eVarB = com.payu.threeDS2.a.b(strOptString, strOptString2, activity, aVar);
                int i2 = eVarB.f25263a;
                str = eVarB.b;
                Object obj2 = str != null ? eVarB.f25264c : null;
                if (i2 != 0) {
                    try {
                        getBridgeComponents().getTrackerInterface().trackApiCalls(LogSubCategory.ApiCall.SDK, "error", PAYU_UTIL, null, null, null, null, "initPayU3DS2SDK", obj2, null);
                        obj = obj2;
                    } catch (Exception e4) {
                        exc = e4;
                        obj = obj2;
                        z = false;
                        jSONObject2.put("status", z);
                        jSONObject2.put("errorMessage", "Exception while initiating PayU 3DS2.0 SDK.");
                        jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
                        getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception while initiating PayU 3DS2 SDK", exc);
                        String string3 = JSONObjectInstrumentation.toString(jSONObject2);
                        string3.getClass();
                        invokeCallbackInDUI(callback, string3);
                        return;
                    }
                } else {
                    obj = obj2;
                }
                jSONObject2.put("status", z2);
                jSONObject2.put("errorMessage", str);
                jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
                String string4 = JSONObjectInstrumentation.toString(jSONObject2);
                string4.getClass();
                invokeCallbackInDUI(callback, string4);
                return;
            }
            str = "Activity should not be null";
            obj = null;
            jSONObject2.put("status", z2);
            jSONObject2.put("errorMessage", str);
            jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
            String string5 = JSONObjectInstrumentation.toString(jSONObject2);
            string5.getClass();
            invokeCallbackInDUI(callback, string5);
            return;
        } catch (Exception e5) {
            exc = e5;
            z = false;
            jSONObject2.put("status", z);
            jSONObject2.put("errorMessage", "Exception while initiating PayU 3DS2.0 SDK.");
            jSONObject2.put(APIConstants.PAYMENT_API_RESULT, obj);
            getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception while initiating PayU 3DS2 SDK", exc);
            String string6 = JSONObjectInstrumentation.toString(jSONObject2);
            string6.getClass();
            invokeCallbackInDUI(callback, string6);
            return;
        }
        z2 = false;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [in.juspay.hyperpayu.PayUBridge$initiatePayU3DSChallenge$1] */
    @JavascriptInterface
    public final void initiatePayU3DSChallenge(String acsSignedContent, String acsRefNumber, String acsTransactionID, String threeDSServerTransactionID, final String callback) {
        if (acsSignedContent == null) {
            onNullParam(APIConstants.ACS_SIGNED_CONTENT, callback);
            return;
        }
        if (acsRefNumber == null) {
            onNullParam("acsRefNumber", callback);
            return;
        }
        if (acsTransactionID == null) {
            onNullParam(APIConstants.ACS_TXN_ID, callback);
            return;
        }
        if (threeDSServerTransactionID == null) {
            onNullParam("threeDSServerTransactionID", callback);
            return;
        }
        com.payu.threedsbase.data.b bVar = new com.payu.threedsbase.data.b(acsSignedContent, acsRefNumber, acsTransactionID, threeDSServerTransactionID);
        final JSONObject jSONObject = new JSONObject();
        try {
            Activity activity = getBridgeComponents().getActivity();
            if (activity != null) {
                com.payu.threeDS2.a.c(activity, bVar, new com.payu.threedsbase.interfaces.listeners.a() { // from class: in.juspay.hyperpayu.PayUBridge.initiatePayU3DSChallenge.1
                    @Override // com.payu.threedsbase.interfaces.listeners.a
                    public void onError(int errorCode, @NotNull String errorMessage) {
                        errorMessage.getClass();
                        try {
                            jSONObject.put("isAuthNCompleted", false);
                            jSONObject.put(CLConstants.FIELD_ERROR_CODE, errorCode);
                            jSONObject.put("errorMessage", errorMessage);
                        } catch (JSONException unused) {
                        }
                        PayUBridge payUBridge = this;
                        String str = callback;
                        JSONObject jSONObject2 = jSONObject;
                        String string = jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
                        string.getClass();
                        payUBridge.invokeCallbackInDUI(str, string);
                    }

                    @Override // com.payu.threedsbase.interfaces.listeners.a
                    public void onSuccess(@NotNull Object response) {
                        response.getClass();
                        try {
                            jSONObject.put("isAuthNCompleted", Intrinsics.e(response.toString(), APIConstants.CHALLENGE_SUCCESS_VALUE));
                        } catch (JSONException unused) {
                        }
                        PayUBridge payUBridge = this;
                        String str = callback;
                        JSONObject jSONObject2 = jSONObject;
                        String string = jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
                        string.getClass();
                        payUBridge.invokeCallbackInDUI(str, string);
                    }
                });
                return;
            }
            getBridgeComponents().getTrackerInterface().trackApiCalls(LogSubCategory.ApiCall.SDK, "error", PAYU_UTIL, null, null, null, null, "initiatePayU3DSChallenge", "activity is null, not calling challenge", null);
            jSONObject.put("isAuthNCompleted", false);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            invokeCallbackInDUI(callback, string);
        } catch (Exception e2) {
            getBridgeComponents().getTrackerInterface().trackAndLogException(getInterfaceName(), LogCategory.API_CALL, LogSubCategory.ApiCall.SDK, PAYU_UTIL, "Exception in initiateChallenge with PayU 3DS 2.0", e2);
            try {
                jSONObject.put("isAuthNCompleted", false);
                jSONObject.put("errorMessage", "Exception in initiateChallenge with PayU 3DS 2.0");
            } catch (JSONException unused) {
            }
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            invokeCallbackInDUI(callback, string2);
        }
    }
}

package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.SubRegion;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.env.LWAEnvironment;
import com.amazon.identity.auth.device.utils.PackageSignatureUtil;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class AuthorizationHelper {
    public static final String AUTHZ_QUERY_PARAMS = "authzParams";

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder(URLEncoder.encode(str));
        sb.append("=");
        if (str2 != null) {
            sb.append(URLEncoder.encode(str2));
        }
        return sb.toString();
    }

    public static String[] getCommonScopesForAuthorization(Context context, String[] strArr, List<RequestedScope> list) {
        List listAsList = Arrays.asList(strArr);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listAsList);
        if (list != null) {
            Iterator<RequestedScope> it = list.iterator();
            while (it.hasNext()) {
                String str = it.next().b;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String getCustomQueryParams(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(AUTHZ_QUERY_PARAMS);
        StringBuffer stringBuffer = new StringBuffer("");
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                stringBuffer.append('&');
                stringBuffer.append(a(str, bundle2.getString(str)));
            }
        }
        return stringBuffer.toString();
    }

    public static String getOAuth2ErrorUrl(Context context) {
        h.a endpointDomainBuilder = LWAEnvironment.getEndpointDomainBuilder(context, null);
        endpointDomainBuilder.b = Service.AUTHORIZATION;
        String strA = endpointDomainBuilder.a();
        StringBuilder sb = new StringBuilder("/ap/oacerror");
        sb.append("?" + a(CLConstants.FIELD_ERROR_CODE, "400") + "&" + a(EntityTileTextContainer.TITLE, "lwa-android-session-expired-title") + "&" + a("message", "lwa-android-session-expired-body") + "&" + a("applicationName", ""));
        StringBuilder sb2 = new StringBuilder("&language=");
        sb2.append(Locale.getDefault().toString());
        sb.append(sb2.toString());
        try {
            URL url = new URL("https", strA, sb.toString());
            url.toString();
            return url.toString();
        } catch (MalformedURLException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0309 A[LOOP:2: B:97:0x02fc->B:101:0x0309, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x031d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x02e6 A[EDGE_INSN: B:132:0x02e6->B:131:0x02e6 BREAK  A[LOOP:2: B:97:0x02fc->B:101:0x0309], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0218  */
    /* JADX WARN: Code duplicated, block: B:66:0x021c A[Catch: JSONException -> 0x0232, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0232, blocks: (B:70:0x0234, B:66:0x021c, B:74:0x0251), top: B:113:0x0234 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0277  */
    /* JADX WARN: Code duplicated, block: B:81:0x0281  */
    /* JADX WARN: Code duplicated, block: B:83:0x0291  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    public static String getOAuth2Url(Context context, String str, String str2, String[] strArr, String str3, boolean z, boolean z2, Bundle bundle, AppInfo appInfo) throws Throwable {
        String strA;
        Throwable th;
        int i2;
        String strEncodeToString;
        AuthzConstants.BUNDLE_KEY bundle_key;
        StringBuilder sb;
        AuthzConstants.BUNDLE_KEY bundle_key2;
        Bundle bundle2;
        StringBuilder sb2;
        String string;
        String string2;
        AuthzConstants.BUNDLE_KEY[] bundle_keyArrValues;
        int length;
        int i3;
        String str4;
        PackageInfo packageInfo;
        Object[] objArr;
        int length2;
        Context context2 = context;
        String str5 = str;
        String str6 = str2;
        h.a endpointDomainBuilder = LWAEnvironment.getEndpointDomainBuilder(context2, appInfo);
        endpointDomainBuilder.b = Service.AUTHORIZATION;
        if (bundle.containsKey("com.amazon.identity.auth.device.authorization.region")) {
            endpointDomainBuilder.f27488d = RegionUtil.regionForString(bundle.getString("com.amazon.identity.auth.device.authorization.region"));
        }
        Throwable th2 = null;
        if (bundle.containsKey("com.amazon.identity.auth.device.authorization.splitSignInSubRegion")) {
            InstrumentUtil.addMetricEvent("SubRegionPassed", "LWA_LITE_SDK.SPLIT_SIGN_IN_EXPERIENCE_FLAG", context2, (String) null, (String) null);
            try {
                endpointDomainBuilder.f27489e = RegionUtil.SubRegionUtil.subRegionForString(bundle.getString("com.amazon.identity.auth.device.authorization.splitSignInSubRegion"));
            } catch (IllegalArgumentException e2) {
                e2.getMessage();
                bundle.remove("com.amazon.identity.auth.device.authorization.splitSignInSubRegion");
                InstrumentUtil.addMetricEvent("InvalidSubRegionFoundInOptions", "LWA_LITE_SDK.SPLIT_SIGN_IN_EXPERIENCE_FLAG", context2, (String) null, (String) null);
            }
        }
        if (bundle.containsKey("com.amazon.identity.auth.device.authorization.splitSignInSubRegion")) {
            SubRegion subRegion = endpointDomainBuilder.f27489e;
            if (subRegion == null || !subRegion.isInRegion(endpointDomainBuilder.f27488d)) {
                InstrumentUtil.addMetricEvent("ImpairedSubRegionToRegion", "LWA_LITE_SDK.SPLIT_SIGN_IN_EXPERIENCE_FLAG", context2, (String) null, (String) null);
                endpointDomainBuilder.f27489e = null;
                strA = endpointDomainBuilder.a();
            } else {
                String strB = h.a.b(endpointDomainBuilder.b, endpointDomainBuilder.f27486a, endpointDomainBuilder.f27487c, endpointDomainBuilder.f27489e);
                InstrumentUtil.addMetricEvent("SubRegionSpecificDomainFetched", "LWA_LITE_SDK.SPLIT_SIGN_IN_EXPERIENCE_FLAG", context2, (String) null, (String) null);
                InstrumentUtil.addMetricEvent("SplitSignInExperience", "LWA_LITE_SDK.BUSINESS_METRICS", context2, (String) null, (String) null);
                strA = (String) h.a.f27484g.get(strB);
            }
        } else {
            strA = bundle.containsKey("com.amazon.identity.auth.device.authorization.region") ? endpointDomainBuilder.a() : null;
        }
        StringBuffer stringBuffer = new StringBuffer("?");
        String strK = w.k("amzn://", str5);
        stringBuffer.append(a("response_type", "code"));
        stringBuffer.append("&");
        stringBuffer.append(a("redirect_uri", strK));
        if (str6 != null) {
            stringBuffer.append("&");
            stringBuffer.append(a(PaymentConstants.CLIENT_ID, str6));
        }
        stringBuffer.append("&");
        if (z) {
            stringBuffer.append(a("amzn_respectRmrMeAuthState", "1"));
            stringBuffer.append("&");
            stringBuffer.append(a("amzn_showRmrMe", "1"));
            stringBuffer.append("&");
            stringBuffer.append(a("amzn_rmrMeDefaultSelected", "1"));
            stringBuffer.append("&");
        }
        if (z2) {
            stringBuffer.append(a("skipSignIn", "1"));
            stringBuffer.append("&");
        }
        int i4 = 0;
        if (bundle.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false)) {
            stringBuffer.append(a(PaymentConstants.ENVIRONMENT.SANDBOX, "true"));
            stringBuffer.append("&");
        }
        if (str6 == null) {
            str6 = str3;
        }
        AuthzConstants.BUNDLE_KEY bundle_key3 = AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE;
        boolean z3 = bundle.getBoolean(bundle_key3.val, false);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("clientId=" + str6 + "&");
        sb3.append("redirectUri=" + strK + "&");
        sb3.append("clientRequestId=" + str3.toString() + "&");
        if (bundle.containsKey("InteractiveRequestType")) {
            sb3.append("InteractiveRequestType=" + bundle.getString("InteractiveRequestType") + "&");
        }
        sb3.append(bundle_key3.val + "=" + String.valueOf(z3));
        stringBuffer.append(a("state", sb3.toString()));
        stringBuffer.append("&");
        stringBuffer.append(a(AuthorizationResponseParser.SCOPE, ScopesHelper.getScopesString(strArr)));
        stringBuffer.append("&");
        JSONObject jSONObject = new JSONObject();
        int i5 = 1;
        try {
            jSONObject.put(Constants.PACKAGE_DIR_NAME, str5);
            int i6 = 2;
            int[] iArr = new int[2];
            System.arraycopy(c.b.f12950a, 0, iArr, 0, 2);
            int i7 = 0;
            while (i7 < i6) {
                int i8 = iArr[i7];
                if (i8 != i5) {
                    if (i8 != i6) {
                        th = th2;
                        throw th;
                    }
                    str4 = "SHA-256";
                    i2 = 0;
                    strEncodeToString = th;
                    stringBuffer.append(a("appIdentifier", strEncodeToString));
                    bundle_key = AuthzConstants.BUNDLE_KEY.SDK_VERSION;
                    if (bundle.containsKey(bundle_key.val) || bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                        stringBuffer.append("&");
                        sb = new StringBuilder();
                        if (bundle.containsKey(bundle_key.val)) {
                            sb.append(bundle.getString(bundle_key.val));
                            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                                sb.append("-");
                            }
                        }
                        bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
                        if (bundle.containsKey(bundle_key2.val)) {
                            sb.append(bundle.getString(bundle_key2.val));
                        }
                        stringBuffer.append(a("sw_ver", sb.toString()));
                    }
                    stringBuffer.append("&");
                    bundle2 = bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val);
                    if (bundle2 == null) {
                        string = "";
                    } else {
                        sb2 = new StringBuilder();
                        for (String str7 : bundle2.keySet()) {
                            string2 = bundle2.getString(str7);
                            bundle_keyArrValues = AuthzConstants.BUNDLE_KEY.values();
                            length = bundle_keyArrValues.length;
                            i3 = i2;
                            while (true) {
                                if (i3 < length) {
                                    sb2.append(a(str7, string2));
                                    sb2.append("&");
                                    break;
                                }
                                if (bundle_keyArrValues[i3].val.equalsIgnoreCase(str7)) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        string = sb2.toString();
                    }
                    stringBuffer.append(string);
                    String string3 = stringBuffer.toString();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(strA);
                    sb4.append("/ap/oa");
                    sb4.append(string3);
                    sb4.append("&language=" + Locale.getDefault().toString());
                    sb4.append(getCustomQueryParams(bundle));
                    return new URL(sb4.toString()).toString();
                }
                str4 = "MD5";
                int i9 = i5;
                try {
                    ArrayList arrayList = new ArrayList();
                    PackageManager packageManager = context2.getPackageManager();
                    try {
                        if (packageManager == null) {
                            th = th2;
                        } else {
                            th = th2;
                            try {
                                packageInfo = packageManager.getPackageInfo(str5, 64);
                            } catch (PackageManager.NameNotFoundException unused) {
                                packageInfo = th;
                            }
                            if (packageInfo != 0) {
                                objArr = packageInfo.signatures;
                            }
                            if (objArr == 0) {
                                try {
                                    length2 = objArr.length;
                                    while (i4 < length2) {
                                        try {
                                            arrayList.add(PackageSignatureUtil.a(objArr[i4], i8).toLowerCase(Locale.US));
                                        } catch (Exception unused2) {
                                        }
                                        i4++;
                                    }
                                } catch (JSONException unused3) {
                                    i2 = i4;
                                    strEncodeToString = th;
                                    stringBuffer.append(a("appIdentifier", strEncodeToString));
                                    bundle_key = AuthzConstants.BUNDLE_KEY.SDK_VERSION;
                                    if (bundle.containsKey(bundle_key.val)) {
                                        stringBuffer.append("&");
                                        sb = new StringBuilder();
                                        if (bundle.containsKey(bundle_key.val)) {
                                            sb.append(bundle.getString(bundle_key.val));
                                            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                                                sb.append("-");
                                            }
                                        }
                                        bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
                                        if (bundle.containsKey(bundle_key2.val)) {
                                            sb.append(bundle.getString(bundle_key2.val));
                                        }
                                        stringBuffer.append(a("sw_ver", sb.toString()));
                                    } else {
                                        stringBuffer.append("&");
                                        sb = new StringBuilder();
                                        if (bundle.containsKey(bundle_key.val)) {
                                            sb.append(bundle.getString(bundle_key.val));
                                            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                                                sb.append("-");
                                            }
                                        }
                                        bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
                                        if (bundle.containsKey(bundle_key2.val)) {
                                            sb.append(bundle.getString(bundle_key2.val));
                                        }
                                        stringBuffer.append(a("sw_ver", sb.toString()));
                                    }
                                    stringBuffer.append("&");
                                    bundle2 = bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val);
                                    if (bundle2 == null) {
                                        string = "";
                                    } else {
                                        sb2 = new StringBuilder();
                                        while (r6.hasNext()) {
                                            string2 = bundle2.getString(str7);
                                            bundle_keyArrValues = AuthzConstants.BUNDLE_KEY.values();
                                            length = bundle_keyArrValues.length;
                                            i3 = i2;
                                            while (true) {
                                                if (i3 < length) {
                                                    sb2.append(a(str7, string2));
                                                    sb2.append("&");
                                                    break;
                                                    break;
                                                }
                                                if (bundle_keyArrValues[i3].val.equalsIgnoreCase(str7)) {
                                                    break;
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                        if (sb2.length() > 0) {
                                            sb2.deleteCharAt(sb2.length() - 1);
                                        }
                                        string = sb2.toString();
                                    }
                                    stringBuffer.append(string);
                                    String string4 = stringBuffer.toString();
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append(strA);
                                    sb5.append("/ap/oa");
                                    sb5.append(string4);
                                    sb5.append("&language=" + Locale.getDefault().toString());
                                    sb5.append(getCustomQueryParams(bundle));
                                    return new URL(sb5.toString()).toString();
                                }
                            }
                            jSONObject.put(str4, new JSONArray((Collection) arrayList));
                            i7++;
                            context2 = context;
                            str5 = str;
                            i5 = i9;
                            th2 = th;
                            i6 = 2;
                            i4 = 0;
                        }
                        jSONObject.put(str4, new JSONArray((Collection) arrayList));
                        i7++;
                        context2 = context;
                        str5 = str;
                        i5 = i9;
                        th2 = th;
                        i6 = 2;
                        i4 = 0;
                    } catch (JSONException unused4) {
                        i2 = 0;
                    }
                    objArr = th;
                    if (objArr == 0) {
                        length2 = objArr.length;
                        while (i4 < length2) {
                            arrayList.add(PackageSignatureUtil.a(objArr[i4], i8).toLowerCase(Locale.US));
                            i4++;
                        }
                    }
                } catch (JSONException unused5) {
                    th = th2;
                    i2 = i4;
                    strEncodeToString = th;
                    stringBuffer.append(a("appIdentifier", strEncodeToString));
                    bundle_key = AuthzConstants.BUNDLE_KEY.SDK_VERSION;
                    if (bundle.containsKey(bundle_key.val)) {
                        stringBuffer.append("&");
                        sb = new StringBuilder();
                        if (bundle.containsKey(bundle_key.val)) {
                            sb.append(bundle.getString(bundle_key.val));
                            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                                sb.append("-");
                            }
                        }
                        bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
                        if (bundle.containsKey(bundle_key2.val)) {
                            sb.append(bundle.getString(bundle_key2.val));
                        }
                        stringBuffer.append(a("sw_ver", sb.toString()));
                    } else {
                        stringBuffer.append("&");
                        sb = new StringBuilder();
                        if (bundle.containsKey(bundle_key.val)) {
                            sb.append(bundle.getString(bundle_key.val));
                            if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                                sb.append("-");
                            }
                        }
                        bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
                        if (bundle.containsKey(bundle_key2.val)) {
                            sb.append(bundle.getString(bundle_key2.val));
                        }
                        stringBuffer.append(a("sw_ver", sb.toString()));
                    }
                    stringBuffer.append("&");
                    bundle2 = bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val);
                    if (bundle2 == null) {
                        string = "";
                    } else {
                        sb2 = new StringBuilder();
                        while (r6.hasNext()) {
                            string2 = bundle2.getString(str7);
                            bundle_keyArrValues = AuthzConstants.BUNDLE_KEY.values();
                            length = bundle_keyArrValues.length;
                            i3 = i2;
                            while (true) {
                                if (i3 < length) {
                                    sb2.append(a(str7, string2));
                                    sb2.append("&");
                                    break;
                                    break;
                                }
                                if (bundle_keyArrValues[i3].val.equalsIgnoreCase(str7)) {
                                    break;
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        string = sb2.toString();
                    }
                    stringBuffer.append(string);
                    String string5 = stringBuffer.toString();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strA);
                    sb6.append("/ap/oa");
                    sb6.append(string5);
                    sb6.append("&language=" + Locale.getDefault().toString());
                    sb6.append(getCustomQueryParams(bundle));
                    return new URL(sb6.toString()).toString();
                }
            }
            i2 = 0;
            strEncodeToString = Base64.encodeToString(JSONObjectInstrumentation.toString(jSONObject).getBytes(), 0);
        } catch (JSONException unused6) {
        }
        stringBuffer.append(a("appIdentifier", strEncodeToString));
        bundle_key = AuthzConstants.BUNDLE_KEY.SDK_VERSION;
        if (bundle.containsKey(bundle_key.val)) {
            stringBuffer.append("&");
            sb = new StringBuilder();
            if (bundle.containsKey(bundle_key.val)) {
                sb.append(bundle.getString(bundle_key.val));
                if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                    sb.append("-");
                }
            }
            bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
            if (bundle.containsKey(bundle_key2.val)) {
                sb.append(bundle.getString(bundle_key2.val));
            }
            stringBuffer.append(a("sw_ver", sb.toString()));
        } else {
            stringBuffer.append("&");
            sb = new StringBuilder();
            if (bundle.containsKey(bundle_key.val)) {
                sb.append(bundle.getString(bundle_key.val));
                if (bundle.containsKey(AuthzConstants.BUNDLE_KEY.SSO_VERSION.val)) {
                    sb.append("-");
                }
            }
            bundle_key2 = AuthzConstants.BUNDLE_KEY.SSO_VERSION;
            if (bundle.containsKey(bundle_key2.val)) {
                sb.append(bundle.getString(bundle_key2.val));
            }
            stringBuffer.append(a("sw_ver", sb.toString()));
        }
        stringBuffer.append("&");
        bundle2 = bundle.getBundle(AuthzConstants.BUNDLE_KEY.EXTRA_URL_PARAMS.val);
        if (bundle2 == null) {
            string = "";
        } else {
            sb2 = new StringBuilder();
            while (r6.hasNext()) {
                string2 = bundle2.getString(str7);
                bundle_keyArrValues = AuthzConstants.BUNDLE_KEY.values();
                length = bundle_keyArrValues.length;
                i3 = i2;
                while (true) {
                    if (i3 < length) {
                        sb2.append(a(str7, string2));
                        sb2.append("&");
                        break;
                        break;
                    }
                    if (bundle_keyArrValues[i3].val.equalsIgnoreCase(str7)) {
                        break;
                        break;
                    }
                    i3++;
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            string = sb2.toString();
        }
        stringBuffer.append(string);
        String string6 = stringBuffer.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(strA);
        sb7.append("/ap/oa");
        sb7.append(string6);
        sb7.append("&language=" + Locale.getDefault().toString());
        sb7.append(getCustomQueryParams(bundle));
        return new URL(sb7.toString()).toString();
    }

    public static void sendAuthorizationCodeAsResponse(String str, String str2, String str3, AuthorizationListener authorizationListener) {
        try {
            if (TextUtils.isEmpty(str)) {
                throw new AuthError("Response bundle from Authorization does not contain authorization code", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
            Bundle bundle = new Bundle();
            bundle.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val, str);
            bundle.putString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val, str2);
            bundle.putString(AuthzConstants.BUNDLE_KEY.REDIRECT_URI.val, str3);
            bundle.toString();
            if (authorizationListener != null) {
                authorizationListener.onSuccess(bundle);
            }
        } catch (AuthError e2) {
            e2.getMessage();
            if (authorizationListener != null) {
                authorizationListener.onError(e2);
            }
        }
    }
}

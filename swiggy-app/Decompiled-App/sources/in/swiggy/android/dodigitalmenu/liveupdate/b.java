package in.swiggy.android.dodigitalmenu.liveupdate;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.Locale;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.notificationkit.pushnotification.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45931a = new b();
    public static final b b = new b();

    public static void a(DoDigitalMenuActivity doDigitalMenuActivity, Uri uri, String str) {
        uri.getClass();
        if (str == null) {
            str = "";
        }
        String string = uri.toString();
        string.getClass();
        String strC = c(str, string);
        Fragment fragmentFindFragmentByTag = doDigitalMenuActivity.getSupportFragmentManager().findFragmentByTag("DoDigitalMenuFragment");
        DoDigitalMenuFragment doDigitalMenuFragment = fragmentFindFragmentByTag instanceof DoDigitalMenuFragment ? (DoDigitalMenuFragment) fragmentFindFragmentByTag : null;
        if (doDigitalMenuFragment != null) {
            doDigitalMenuFragment.E1(uri, strC);
        } else {
            doDigitalMenuActivity.v = new a(uri, strC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    public static boolean b(Context context, SwiggyLynxWebView swiggyLynxWebView, String str, String str2) throws JSONException {
        String str3;
        JSONObject jSONObjectPut;
        String string;
        Object failure;
        String queryParameter;
        String queryParameter2;
        JSONObject jSONObjectPut2 = new JSONObject().put("userJourney", "LIVE_NOTIFICATION");
        int iHashCode = str.hashCode();
        String str4 = null;
        str4 = null;
        str4 = null;
        str4 = null;
        if (iHashCode != -2113129122) {
            if (iHashCode != 323407331) {
                if (iHashCode == 1242919609 && str.equals("VIEW_MENU")) {
                    str3 = "DO_DIGITAL_MENU_OPEN_MENU";
                    jSONObjectPut = new JSONObject().put("type", str3).put("data", jSONObjectPut2);
                    if (jSONObjectPut == null) {
                        string = jSONObjectPut.toString();
                    } else {
                        string = JSONObjectInstrumentation.toString(jSONObjectPut);
                    }
                    str4 = string;
                }
            } else if (str.equals("CALL_WAITER")) {
                try {
                    k kVar = Result.b;
                    failure = Uri.parse(str2);
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Uri uri = (Uri) (failure instanceof Result.Failure ? null : failure);
                if (uri == null || (queryParameter = uri.getQueryParameter("actionId")) == null) {
                    queryParameter = "callWaiter";
                }
                jSONObjectPut2.put("actionId", queryParameter);
                if (uri == null || (queryParameter2 = uri.getQueryParameter("actionName")) == null) {
                    queryParameter2 = "call waiter";
                }
                jSONObjectPut2.put("actionName", queryParameter2);
                str3 = "DO_DIGITAL_MENU_QUICK_ACTION";
                jSONObjectPut = new JSONObject().put("type", str3).put("data", jSONObjectPut2);
                if (jSONObjectPut == null) {
                    string = jSONObjectPut.toString();
                } else {
                    string = JSONObjectInstrumentation.toString(jSONObjectPut);
                }
                str4 = string;
            }
        } else if (str.equals("PAY_BILL")) {
            str3 = "DO_DIGITAL_MENU_BILL_SUMMARY";
            jSONObjectPut = new JSONObject().put("type", str3).put("data", jSONObjectPut2);
            if (jSONObjectPut == null) {
                string = jSONObjectPut.toString();
            } else {
                string = JSONObjectInstrumentation.toString(jSONObjectPut);
            }
            str4 = string;
        }
        if (str4 == null) {
            return false;
        }
        swiggyLynxWebView.post(new com.moengage.pushbase.activities.d(19, swiggyLynxWebView, w.D("(function(){try{window.globalJSBridgeHandler && window.globalJSBridgeHandler(", JSONObject.quote(str4), ");}catch(e){}})()"), context.getApplicationContext()));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0080, code lost:
    
        if (r8.equals("DO_DIGITAL_MENU_OPEN_MENU") == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str, String str2) {
        Object failure;
        String queryParameter;
        String lastPathSegment;
        String str3;
        String path;
        if (StringsKt.T(str) || str.equalsIgnoreCase("CONTENT")) {
            str = null;
        }
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            String strReplace = upperCase.replace('-', '_');
            strReplace.getClass();
            return strReplace;
        }
        try {
            k kVar = Result.b;
            failure = Uri.parse(str2);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Uri uri = (Uri) (failure instanceof Result.Failure ? null : failure);
        if (uri != null) {
            String queryParameter2 = uri.getQueryParameter("type");
            if (queryParameter2 != null) {
                int iHashCode = queryParameter2.hashCode();
                if (iHashCode != -1754836305) {
                    if (iHashCode != -32919923) {
                        if (iHashCode == 1755585779 && queryParameter2.equals("DO_DIGITAL_MENU_BILL_SUMMARY")) {
                            return "PAY_BILL";
                        }
                    } else if (!queryParameter2.equals("DO_DIGITAL_MENU_QUICK_ACTION")) {
                    }
                }
                queryParameter = uri.getQueryParameter("actionId");
                if (queryParameter != null) {
                }
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "";
                }
                String queryParameter3 = uri.getQueryParameter("tab");
                if (queryParameter3 != null) {
                }
                if (!StringsKt.K(lastPathSegment, "quickActions", true)) {
                    if (str3.equalsIgnoreCase("payBill")) {
                    }
                    return "PAY_BILL";
                }
                return "CALL_WAITER";
            }
            queryParameter = uri.getQueryParameter("actionId");
            if (queryParameter != null || StringsKt.T(queryParameter)) {
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "";
                }
                String queryParameter4 = uri.getQueryParameter("tab");
                str3 = queryParameter4 != null ? queryParameter4 : "";
                if (!StringsKt.K(lastPathSegment, "quickActions", true) && ((path = uri.getPath()) == null || !StringsKt.K(path, "quickActions", true))) {
                    if (!str3.equalsIgnoreCase("payBill") || lastPathSegment.equalsIgnoreCase("pay-bill") || lastPathSegment.equalsIgnoreCase("bill-summary")) {
                        return "PAY_BILL";
                    }
                    if (!lastPathSegment.equalsIgnoreCase("call-waiter")) {
                        return "VIEW_MENU";
                    }
                }
                return "CALL_WAITER";
            }
            return "CALL_WAITER";
        }
        return "VIEW_MENU";
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.e
    public int resolve(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            return 0;
        }
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1996687060) {
            if (lowerCase.equals("hero_bill")) {
                return in.swiggy.dls.dodigitalmenu.b.ic_dm_live_hero_bill;
            }
            return 0;
        }
        if (iHashCode == 3198970) {
            if (lowerCase.equals("hero")) {
                return in.swiggy.dls.dodigitalmenu.b.ic_dm_live_hero;
            }
            return 0;
        }
        if (iHashCode == 1783998949 && lowerCase.equals("hero_prebill")) {
            return in.swiggy.dls.dodigitalmenu.b.ic_dm_live_hero_prebill;
        }
        return 0;
    }
}

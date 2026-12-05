package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.Profile;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.endpoint.ServerCommunication;
import com.amazon.identity.auth.device.shared.APIListener;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import g.o;
import g.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class ProfileHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ServerCommunication f14746a = new ServerCommunication();

    public static String[] a(Context context, AppInfo appInfo) {
        f.i iVarJ = f.i.J(context);
        String str = appInfo.b;
        iVarJ.getClass();
        ArrayList arrayListI = iVarJ.i(new String[]{RequestedScope.f14813g[2]}, new String[]{str});
        String[] strArr = new String[arrayListI.size()];
        Iterator it = arrayListI.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = ((RequestedScope) it.next()).b;
            i2++;
        }
        return strArr;
    }

    public static void getProfile(Context context, String str, Bundle bundle, APIListener aPIListener) {
        new AppIdentifier();
        AppInfo appInfoA = AppIdentifier.a(context, str);
        if (appInfoA == null) {
            aPIListener.onError(new AuthError("App info is null", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        try {
            TokenHelper.getToken(context, str, appInfoA.f14797e, a(context, appInfoA), new f(context, bundle, aPIListener, appInfoA), new AppIdentifier(), bundle);
        } catch (AuthError e2) {
            aPIListener.onError(e2);
        }
    }

    public static void a(Context context, String str, JSONObject jSONObject) {
        f.h hVarJ = f.h.J(context);
        hVarJ.j();
        String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        Date date = new Date(Calendar.getInstance().getTime().getTime() + 3600000);
        Profile profile = new Profile();
        profile.b = str;
        profile.f14811c = string;
        profile.f14812d = date;
        hVarJ.f(profile, null);
    }

    public static Bundle a(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jSONObject.getString(next));
        }
        bundle.toString();
        return bundle;
    }

    public static boolean a(Bundle bundle) {
        return bundle != null && bundle.containsKey("com.amazon.identity.auth.device.authorization.failOnInsufficientScope");
    }

    public static JSONObject a(Context context, Bundle bundle, AppInfo appInfo, String str) throws AuthError, IOException {
        f14746a.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
            p pVar = (p) new o(context, bundle, appInfo, str).k();
            pVar.f();
            return pVar.f27477d;
        }
        kotlinx.io.a.B("Network is unavailable");
        return null;
    }
}

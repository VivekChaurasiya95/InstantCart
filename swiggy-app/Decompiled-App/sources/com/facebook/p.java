package com.facebook;

import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f16375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f16376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile String f16377l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessToken f16378a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f16379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f16380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f16383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpMethod f16384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16385i;

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        charArray.getClass();
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i2 = 0; i2 < iNextInt; i2++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        f16375j = sb.toString();
        f16376k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public p(AccessToken accessToken, String str, Bundle bundle, HttpMethod httpMethod, m mVar) {
        this.f16378a = accessToken;
        this.b = str;
        this.f16382f = null;
        j(mVar);
        this.f16384h = httpMethod == null ? HttpMethod.GET : httpMethod;
        if (bundle != null) {
            this.f16380d = new Bundle(bundle);
        } else {
            this.f16380d = new Bundle();
        }
        String str2 = k.f16356k;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str2}, 1));
        this.f16382f = str2;
    }

    public static String f() {
        String strB = k.b();
        com.facebook.appevents.cloudbridge.c.W();
        String str = k.f16351f;
        if (str == null) {
            throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        if (strB.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return strB + '|' + str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public final void a() {
        Bundle bundle = this.f16380d;
        String strE = e();
        boolean zK = strE != null ? StringsKt.K(strE, CLConstants.SALT_DELIMETER, false) : false;
        if (strE == null || !x.x(strE, "IG", false) || zK || !i()) {
            if ((Intrinsics.e(k.d(), "instagram.com") ? true ^ i() : true) || zK) {
                String strE2 = e();
                if (strE2 != null) {
                    bundle.putString("access_token", strE2);
                }
            } else {
                bundle.putString("access_token", f());
            }
        } else {
            bundle.putString("access_token", f());
        }
        if (!bundle.containsKey("access_token")) {
            k kVar = k.f16347a;
            com.facebook.appevents.cloudbridge.c.W();
            String str = k.f16351f;
            if (str == null) {
                throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
            }
            if (com.facebook.internal.x.n0(str)) {
                LogInstrumentation.w("p", "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
            }
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        k.g(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        k.g(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
    }

    public final String b(String str, boolean z) {
        if (!z && this.f16384h == HttpMethod.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f16380d.keySet()) {
            Object obj = this.f16380d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (com.moengage.pushbase.a.E(obj)) {
                builderBuildUpon.appendQueryParameter(str2, com.moengage.pushbase.a.r(obj).toString());
            } else if (this.f16384h != HttpMethod.GET) {
                com.google.gson.internal.c.t(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
                return null;
            }
        }
        String string = builderBuildUpon.toString();
        string.getClass();
        return string;
    }

    public final s c() {
        List listS = kotlin.collections.x.S(new p[]{this});
        listS.getClass();
        ArrayList arrayListU = com.moengage.pushbase.a.u(new r(listS));
        if (arrayListU.size() == 1) {
            return (s) arrayListU.get(0);
        }
        throw new FacebookException("invalid state: expected a single response");
    }

    public final void d() {
        List listS = kotlin.collections.x.S(new p[]{this});
        listS.getClass();
        r rVar = new r(listS);
        com.facebook.appevents.cloudbridge.c.O(rVar);
        AsyncTaskInstrumentation.executeOnExecutor(new q(rVar), k.c(), new Void[0]);
    }

    public final String e() {
        Bundle bundle = this.f16380d;
        AccessToken accessToken = this.f16378a;
        if (accessToken != null) {
            if (!bundle.containsKey("access_token")) {
                String str = accessToken.f15884e;
                com.facebook.internal.r.f16328d.R(str);
                return str;
            }
        } else if (!bundle.containsKey("access_token")) {
            return f();
        }
        return this.f16380d.getString("access_token");
    }

    public final String g() {
        String str;
        String str2;
        if (this.f16384h == HttpMethod.POST && (str2 = this.b) != null && x.p(str2, "/videos", false)) {
            str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{k.d()}, 1));
        } else {
            String strD = k.d();
            strD.getClass();
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{strD}, 1));
        }
        String strH = h(str);
        a();
        return b(strH, false);
    }

    public final String h(String str) {
        if (!(!Intrinsics.e(k.d(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{k.f16358m}, 1));
        }
        Pattern pattern = f16376k;
        String str2 = this.b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f16382f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(k.b());
        sb.append("/?.*");
        return this.f16385i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(m mVar) {
        k.g(LoggingBehavior.GRAPH_API_DEBUG_INFO);
        k.g(LoggingBehavior.GRAPH_API_DEBUG_WARNING);
        this.f16383g = mVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.f16378a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.b);
        sb.append(", graphObject: ");
        sb.append(this.f16379c);
        sb.append(", httpMethod: ");
        sb.append(this.f16384h);
        sb.append(", parameters: ");
        sb.append(this.f16380d);
        sb.append("}");
        return sb.toString();
    }
}

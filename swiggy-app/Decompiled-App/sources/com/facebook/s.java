package com.facebook;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f16394e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f16395a;
    public final JSONObject b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FacebookRequestError f16396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f16397d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(p pVar, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(pVar, httpURLConnection, jSONObject, null, null);
        pVar.getClass();
        str.getClass();
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f16395a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder sbV = defpackage.w.v("{Response:  responseCode: ", str, ", graphObject: ");
        sbV.append(this.b);
        sbV.append(", error: ");
        sbV.append(this.f16396c);
        sbV.append("}");
        return sbV.toString();
    }

    public s(p pVar, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        pVar.getClass();
        this.f16395a = httpURLConnection;
        this.b = jSONObject;
        this.f16396c = facebookRequestError;
        this.f16397d = jSONObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(p pVar, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(pVar, httpURLConnection, null, null, facebookRequestError);
        pVar.getClass();
    }
}

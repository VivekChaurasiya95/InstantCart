package com.facebook.appevents.codeless.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16003a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16009h;

    public c(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("class_name");
        string.getClass();
        this.f16003a = string;
        this.b = jSONObject.optInt(FirebaseAnalytics.Param.INDEX, -1);
        this.f16004c = jSONObject.optInt("id");
        String strOptString = jSONObject.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        strOptString.getClass();
        this.f16005d = strOptString;
        String strOptString2 = jSONObject.optString("tag");
        strOptString2.getClass();
        this.f16006e = strOptString2;
        String strOptString3 = jSONObject.optString(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        strOptString3.getClass();
        this.f16007f = strOptString3;
        String strOptString4 = jSONObject.optString("hint");
        strOptString4.getClass();
        this.f16008g = strOptString4;
        this.f16009h = jSONObject.optInt("match_bitmask");
    }

    public final String a() {
        return this.f16003a;
    }

    public final String b() {
        return this.f16007f;
    }

    public final String c() {
        return this.f16008g;
    }

    public final int d() {
        return this.f16004c;
    }

    public final int e() {
        return this.b;
    }

    public final int f() {
        return this.f16009h;
    }

    public final String g() {
        return this.f16006e;
    }

    public final String h() {
        return this.f16005d;
    }
}

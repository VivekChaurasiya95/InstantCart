package com.mixpanel.android.mpmetrics;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23525a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f23526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONObject f23529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f23530g;

    public n(String str, String str2, Long l2, String str3, String str4, JSONObject jSONObject, v vVar) {
        if (str.isEmpty()) {
            com.google.gson.internal.c.t("flagKey cannot be empty");
            throw null;
        }
        if (str2.isEmpty()) {
            com.google.gson.internal.c.t("flagId cannot be empty");
            throw null;
        }
        if (str3.isEmpty()) {
            com.google.gson.internal.c.t("firstTimeEventHash cannot be empty");
            throw null;
        }
        if (str4.isEmpty()) {
            com.google.gson.internal.c.t("eventName cannot be empty");
            throw null;
        }
        this.f23525a = str;
        this.b = str2;
        this.f23526c = l2;
        this.f23527d = str3;
        this.f23528e = str4;
        this.f23529f = jSONObject;
        this.f23530g = vVar;
    }

    public final String a() {
        return this.f23525a + ":" + this.f23527d;
    }
}

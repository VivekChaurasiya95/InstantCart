package com.moengage.pushbase.internal.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24694a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f24695c;

    public a(String str, String str2, JSONObject jSONObject) {
        this.f24694a = str;
        this.b = str2;
        this.f24695c = jSONObject;
    }

    public final String toString() {
        return "{\n\"title\": \"" + this.f24694a + "\" ,\n \"actionId\": \"" + this.b + "\" ,\n \"action\": " + this.f24695c + ",\n}";
    }
}

package com.moengage.pushbase.model.action;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24738a;
    public final JSONObject b;

    public a(String str, JSONObject jSONObject) {
        str.getClass();
        jSONObject.getClass();
        this.f24738a = str;
        this.b = jSONObject;
    }

    public String toString() {
        return "Action(actionType='" + this.f24738a + "', payload=" + this.b + ')';
    }
}

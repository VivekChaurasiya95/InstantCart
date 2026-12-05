package com.amazon.identity.auth.device.api.authorization;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ScopeFactory {
    public static Scope scopeNamed(String str) {
        return new a(str, null);
    }

    public static Scope scopeNamed(String str, JSONObject jSONObject) {
        return new a(str, jSONObject);
    }
}

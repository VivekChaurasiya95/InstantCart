package com.amazon.identity.auth.device.api.authorization;

import com.google.gson.internal.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Scope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14732a;
    public final JSONObject b;

    public a(String str, JSONObject jSONObject) {
        if (str == null) {
            c.t("Scope must have a name");
            throw null;
        }
        this.f14732a = str;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = aVar.f14732a;
        String str2 = this.f14732a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        JSONObject jSONObject = aVar.b;
        JSONObject jSONObject2 = this.b;
        if (jSONObject2 == null) {
            if (jSONObject != null) {
                return false;
            }
        } else if (!jSONObject2.equals(jSONObject)) {
            return false;
        }
        return true;
    }

    @Override // com.amazon.identity.auth.device.api.authorization.Scope
    public final String getName() {
        return this.f14732a;
    }

    @Override // com.amazon.identity.auth.device.api.authorization.Scope
    public final JSONObject getScopeData() {
        return this.b;
    }

    public final int hashCode() {
        String str = this.f14732a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }
}

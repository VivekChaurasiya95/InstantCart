package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.Listener;
import com.amazon.identity.auth.device.authorization.InternalAuthManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class User {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f14731a;

    public User(HashMap map) {
        this.f14731a = map;
    }

    public static void fetch(Context context, Listener<User, AuthError> listener) {
        InternalAuthManager internalAuthManager = InternalAuthManager.getInstance(context);
        context.getPackageName();
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.amazon.identity.auth.device.authorization.failOnInsufficientScope", true);
        internalAuthManager.getProfile(context, bundle, new c.a(listener));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || User.class != obj.getClass()) {
            return false;
        }
        Map<String, String> map = this.f14731a;
        Map<String, String> map2 = ((User) obj).f14731a;
        if (map == null) {
            if (map2 != null) {
                return false;
            }
        } else if (!map.equals(map2)) {
            return false;
        }
        return true;
    }

    public String getUserEmail() {
        return this.f14731a.get("email");
    }

    public String getUserId() {
        return this.f14731a.get("user_id");
    }

    public Map<String, String> getUserInfo() {
        return this.f14731a;
    }

    public String getUserName() {
        return this.f14731a.get("name");
    }

    public String getUserPostalCode() {
        return this.f14731a.get("postal_code");
    }

    public int hashCode() {
        Map<String, String> map = this.f14731a;
        return (map == null ? 0 : map.hashCode()) + 31;
    }

    public String toString() {
        return String.format("%s={userInfo=%s}", super.toString(), this.f14731a);
    }
}

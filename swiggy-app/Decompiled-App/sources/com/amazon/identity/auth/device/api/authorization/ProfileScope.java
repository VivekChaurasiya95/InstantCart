package com.amazon.identity.auth.device.api.authorization;

/* JADX INFO: loaded from: classes3.dex */
public final class ProfileScope {
    public static Scope postalCode() {
        return ScopeFactory.scopeNamed("postal_code");
    }

    public static Scope profile() {
        return ScopeFactory.scopeNamed("profile");
    }

    public static Scope userId() {
        return ScopeFactory.scopeNamed("profile:user_id");
    }
}

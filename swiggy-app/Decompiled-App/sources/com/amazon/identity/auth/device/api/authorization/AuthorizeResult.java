package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthorizeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14724a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final User f14725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14727e;

    public AuthorizeResult(Bundle bundle, User user) {
        this.f14724a = bundle.getString(AuthzConstants.BUNDLE_KEY.TOKEN.val);
        this.b = bundle.getString(AuthzConstants.BUNDLE_KEY.AUTHORIZATION_CODE.val);
        this.f14726d = bundle.getString(AuthzConstants.BUNDLE_KEY.CLIENT_ID.val);
        this.f14727e = bundle.getString(AuthzConstants.BUNDLE_KEY.REDIRECT_URI.val);
        this.f14725c = user;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuthorizeResult.class != obj.getClass()) {
            return false;
        }
        AuthorizeResult authorizeResult = (AuthorizeResult) obj;
        String str = this.f14724a;
        String str2 = authorizeResult.f14724a;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.b;
        String str4 = authorizeResult.b;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        User user = this.f14725c;
        User user2 = authorizeResult.f14725c;
        if (user == null) {
            if (user2 != null) {
                return false;
            }
        } else if (!user.equals(user2)) {
            return false;
        }
        String str5 = this.f14726d;
        String str6 = authorizeResult.f14726d;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        String str7 = this.f14727e;
        String str8 = authorizeResult.f14727e;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        return true;
    }

    public String getAccessToken() {
        return this.f14724a;
    }

    public String getAuthorizationCode() {
        return this.b;
    }

    public String getClientId() {
        return this.f14726d;
    }

    public String getRedirectURI() {
        return this.f14727e;
    }

    public User getUser() {
        return this.f14725c;
    }

    public int hashCode() {
        String str = this.f14724a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.f14725c;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        String str3 = this.f14726d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f14727e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public AuthorizeResult(Bundle bundle) {
        this(bundle, null);
    }
}

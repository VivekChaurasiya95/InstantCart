package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthCancellation {
    public static final int CAUSE_FAILED_AUTHENTICATION = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cause f14707a;
    public final String b;

    public enum Cause {
        FAILED_AUTHENTICATION;

        public static Cause a() {
            return FAILED_AUTHENTICATION;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthCancellation(Bundle bundle) {
        this(Cause.a(), bundle.getString(AuthzConstants.BUNDLE_KEY.ON_CANCEL_DESCRIPTION.val));
        bundle.getInt(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuthCancellation.class != obj.getClass()) {
            return false;
        }
        AuthCancellation authCancellation = (AuthCancellation) obj;
        if (this.f14707a != authCancellation.f14707a) {
            return false;
        }
        String str = this.b;
        String str2 = authCancellation.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public Cause getCause() {
        return this.f14707a;
    }

    public String getDescription() {
        return this.b;
    }

    public int hashCode() {
        Cause cause = this.f14707a;
        int iHashCode = ((cause == null ? 0 : cause.hashCode()) + 31) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return super.toString() + " {cause='" + this.f14707a.toString() + "', description='" + this.b + "'}";
    }

    public AuthCancellation(Cause cause, String str) {
        this.f14707a = cause;
        this.b = str;
    }
}

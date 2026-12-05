package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.workflow.RequestContext;
import com.amazon.identity.auth.device.interactive.InteractiveRequest;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthorizeRequest extends InteractiveRequest<AuthorizeListener, AuthorizeResult, AuthCancellation, AuthError> {
    public List<Scope> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GrantType f14716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SubRegion f14721h;

    public enum GrantType {
        ACCESS_TOKEN,
        AUTHORIZATION_CODE
    }

    public AuthorizeRequest(RequestContext requestContext) {
        super(requestContext);
        this.b = new LinkedList();
        this.f14716c = GrantType.ACCESS_TOKEN;
        this.f14720g = true;
        this.f14719f = true;
    }

    public void addScope(Scope scope) {
        this.b.add(scope);
    }

    public void addScopes(Scope... scopeArr) {
        Collections.addAll(this.b, scopeArr);
    }

    public String getCodeChallenge() {
        return this.f14717d;
    }

    public String getCodeChallengeMethod() {
        return this.f14718e;
    }

    public GrantType getGrantType() {
        return this.f14716c;
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveRequest
    public final Class<AuthorizeListener> getListenerClass() {
        return AuthorizeListener.class;
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveRequest
    public final Bundle getRequestExtras() {
        Bundle bundle = new Bundle();
        String[] strArr = new String[this.b.size()];
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            strArr[i2] = this.b.get(i2).getName();
        }
        bundle.putStringArray("requestedScopes", strArr);
        bundle.putBoolean("shouldReturnUserData", shouldReturnUserData());
        bundle.putBoolean("com.amazon.identity.auth.device.authorizationshowProgress", this.f14719f);
        return bundle;
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveAPI
    public final String getRequestType() {
        return "com.amazon.identity.auth.device.authorization.request.authorize";
    }

    public List<Scope> getScopes() {
        return this.b;
    }

    public SubRegion getSplitSignInForSubRegion() {
        return this.f14721h;
    }

    public void setCodeChallenge(String str) {
        this.f14717d = str;
    }

    public void setCodeChallengeMethod(String str) {
        this.f14718e = str;
    }

    public void setGrantType(GrantType grantType) {
        this.f14716c = grantType;
    }

    public void setProofKeyParameters(String str, String str2) {
        setCodeChallenge(str);
        setCodeChallengeMethod(str2);
    }

    public void setScopes(List<Scope> list) {
        this.b = list;
    }

    public void setShouldReturnUserData(boolean z) {
        this.f14720g = z;
    }

    public void setSplitSignInForSubRegion(SubRegion subRegion) {
        this.f14721h = subRegion;
    }

    public boolean shouldReturnUserData() {
        return this.f14720g;
    }

    public boolean shouldShowProgress() {
        return this.f14719f;
    }

    public void showProgress(boolean z) {
        this.f14719f = z;
    }

    public static final class Builder extends InteractiveRequest.Builder<AuthorizeRequest> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AuthorizeRequest f14722a;

        public Builder(RequestContext requestContext) {
            super(requestContext);
            this.f14722a = new AuthorizeRequest(this.requestContext);
        }

        public Builder addScope(Scope scope) {
            this.f14722a.addScope(scope);
            return this;
        }

        public Builder addScopes(Scope... scopeArr) {
            this.f14722a.addScopes(scopeArr);
            return this;
        }

        public Builder forGrantType(GrantType grantType) {
            this.f14722a.setGrantType(grantType);
            return this;
        }

        public Builder shouldReturnUserData(boolean z) {
            this.f14722a.setShouldReturnUserData(z);
            return this;
        }

        public Builder showProgress(boolean z) {
            this.f14722a.showProgress(z);
            return this;
        }

        public Builder splitSignInForSubRegion(SubRegion subRegion) {
            this.f14722a.setSplitSignInForSubRegion(subRegion);
            return this;
        }

        public Builder withProofKeyParameters(String str, String str2) {
            this.f14722a.setProofKeyParameters(str, str2);
            return this;
        }

        @Override // com.amazon.identity.auth.device.interactive.InteractiveRequest.Builder
        public AuthorizeRequest build() {
            return this.f14722a;
        }
    }
}

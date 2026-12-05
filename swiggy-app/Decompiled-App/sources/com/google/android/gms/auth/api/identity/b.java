package com.google.android.gms.auth.api.identity;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BeginSignInRequest.PasswordRequestOptions f20444a;
    public BeginSignInRequest.GoogleIdTokenRequestOptions b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BeginSignInRequest.PasskeysRequestOptions f20445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BeginSignInRequest.PasskeyJsonRequestOptions f20446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f20447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20450h;

    public final BeginSignInRequest a() {
        return new BeginSignInRequest(this.f20444a, this.b, this.f20447e, this.f20448f, this.f20449g, this.f20445c, this.f20446d, this.f20450h);
    }

    public final void b(String str) {
        this.f20447e = str;
    }
}

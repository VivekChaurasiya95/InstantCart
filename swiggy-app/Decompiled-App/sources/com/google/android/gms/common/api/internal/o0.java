package com.google.android.gms.common.api.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends zab implements com.google.android.gms.common.api.l, com.google.android.gms.common.api.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.auth.account.f f20653h = com.google.android.gms.signin.b.f21778a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20654a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.auth.account.f f20655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f20656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.common.internal.h f20657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.signin.internal.a f20658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e0 f20659g;

    public o0(Context context, Handler handler, com.google.android.gms.common.internal.h hVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f20654a = context;
        this.b = handler;
        this.f20657e = hVar;
        this.f20656d = hVar.f20758a;
        this.f20655c = f20653h;
    }

    public final void d(e0 e0Var) {
        com.google.android.gms.signin.internal.a aVar = this.f20658f;
        if (aVar != null) {
            aVar.disconnect();
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
        com.google.android.gms.common.internal.h hVar = this.f20657e;
        hVar.f20763g = numValueOf;
        Handler handler = this.b;
        this.f20658f = (com.google.android.gms.signin.internal.a) this.f20655c.buildClient(this.f20654a, handler.getLooper(), hVar, (Object) hVar.f20762f, (com.google.android.gms.common.api.l) this, (com.google.android.gms.common.api.m) this);
        this.f20659g = e0Var;
        Set set = this.f20656d;
        if (set == null || set.isEmpty()) {
            handler.post(new androidx.appcompat.app.y(this, 26));
            return;
        }
        com.google.android.gms.signin.internal.a aVar2 = this.f20658f;
        aVar2.getClass();
        aVar2.connect(new com.google.android.exoplayer2.text.pgs.c(aVar2));
    }

    public final void k() {
        com.google.android.gms.signin.internal.a aVar = this.f20658f;
        if (aVar != null) {
            aVar.disconnect();
        }
    }

    @Override // com.google.android.gms.common.api.internal.g
    public final void onConnected(Bundle bundle) {
        com.google.android.gms.signin.internal.a aVar = this.f20658f;
        aVar.getClass();
        try {
            aVar.b.getClass();
            Account account = new Account(com.google.android.gms.common.internal.f.DEFAULT_ACCOUNT, "com.google");
            GoogleSignInAccount googleSignInAccountB = com.google.android.gms.common.internal.f.DEFAULT_ACCOUNT.equals(account.name) ? com.google.android.gms.auth.api.signin.internal.a.a(aVar.getContext()).b() : null;
            Integer num = aVar.f21781d;
            com.google.android.gms.common.internal.c0.i(num);
            zat zatVar = new zat(2, account, num.intValue(), googleSignInAccountB);
            com.google.android.gms.signin.internal.b bVar = (com.google.android.gms.signin.internal.b) aVar.getService();
            zai zaiVar = new zai(1, zatVar);
            Parcel parcelZaa = bVar.zaa();
            zac.zab(parcelZaa, zaiVar);
            zac.zac(parcelZaa, this);
            bVar.zac(12, parcelZaa);
        } catch (RemoteException e2) {
            LogInstrumentation.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.b.post(new com.google.common.util.concurrent.h(this, new zak(1, new ConnectionResult(8, null, null), null), false, 9));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e2);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f20659g.e(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.g
    public final void onConnectionSuspended(int i2) {
        e0 e0Var = this.f20659g;
        c0 c0Var = (c0) ((h) e0Var.f20623f).f20632j.get((a) e0Var.f20620c);
        if (c0Var != null) {
            if (c0Var.f20613i) {
                c0Var.k(new ConnectionResult(17, null, null));
            } else {
                c0Var.onConnectionSuspended(i2);
            }
        }
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i2, Parcel parcel, Parcel parcel2, int i3) {
        switch (i2) {
            case 3:
                zac.zad(parcel);
                break;
            case 4:
                zac.zad(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                zac.zad(parcel);
                break;
            case 7:
                zac.zad(parcel);
                break;
            case 8:
                zak zakVar = (zak) zac.zaa(parcel, zak.CREATOR);
                zac.zad(parcel);
                this.b.post(new com.google.common.util.concurrent.h(this, zakVar, false, 9));
                break;
            case 9:
                zac.zad(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}

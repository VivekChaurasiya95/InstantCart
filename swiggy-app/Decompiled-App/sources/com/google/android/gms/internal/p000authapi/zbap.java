package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.w0;
import androidx.work.impl.model.p;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.identity.b;
import com.google.android.gms.auth.api.identity.j;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;
import in.swiggy.android.listingkit.e;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zbap extends k {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;
    private final String zbd;

    static {
        h hVar = new h();
        zba = hVar;
        zbak zbakVar = new zbak();
        zbb = zbakVar;
        zbc = new i("Auth.Api.Identity.SignIn.API", zbakVar, hVar);
    }

    public zbap(@NonNull Activity activity, @NonNull j jVar) {
        super(activity, activity, zbc, jVar, com.google.android.gms.common.api.j.f20687c);
        this.zbd = zbas.zba();
    }

    public final Task<BeginSignInResult> beginSignIn(@NonNull BeginSignInRequest beginSignInRequest) {
        c0.i(beginSignInRequest);
        b bVarA = BeginSignInRequest.a(beginSignInRequest);
        bVarA.b(this.zbd);
        final BeginSignInRequest beginSignInRequestA = bVarA.a();
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{new Feature("auth_api_credentials_begin_sign_in", 8L)};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbai
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zbal zbalVar = new zbal(this.zba, (com.google.android.gms.tasks.i) obj2);
                zbv zbvVar = (zbv) ((zbaq) obj).getService();
                BeginSignInRequest beginSignInRequest2 = beginSignInRequestA;
                c0.i(beginSignInRequest2);
                zbvVar.zbc(zbalVar, beginSignInRequest2);
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 1553;
        return doRead(wVarBuilder.a());
    }

    public final String getPhoneNumberFromIntent(Intent intent) throws ApiException {
        Status status = Status.f20588g;
        if (intent == null) {
            throw new ApiException(status);
        }
        Status status2 = (Status) e.v(intent, "status", Status.CREATOR);
        if (status2 == null) {
            throw new ApiException(Status.f20590i);
        }
        if (!status2.a()) {
            throw new ApiException(status2);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new ApiException(status);
    }

    public final Task<PendingIntent> getPhoneNumberHintIntent(@NonNull final GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest) {
        c0.i(getPhoneNumberHintIntentRequest);
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbh};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbag
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                this.zba.zba(getPhoneNumberHintIntentRequest, (zbaq) obj, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.f20674d = 1653;
        return doRead(wVarBuilder.a());
    }

    public final SignInCredential getSignInCredentialFromIntent(Intent intent) throws ApiException {
        Status status = Status.f20588g;
        if (intent == null) {
            throw new ApiException(status);
        }
        Status status2 = (Status) e.v(intent, "status", Status.CREATOR);
        if (status2 == null) {
            throw new ApiException(Status.f20590i);
        }
        if (!status2.a()) {
            throw new ApiException(status2);
        }
        SignInCredential signInCredential = (SignInCredential) e.v(intent, "sign_in_credential", SignInCredential.CREATOR);
        if (signInCredential != null) {
            return signInCredential;
        }
        throw new ApiException(status);
    }

    public final Task<PendingIntent> getSignInIntent(@NonNull GetSignInIntentRequest getSignInIntentRequest) {
        c0.i(getSignInIntentRequest);
        w0 w0VarA = GetSignInIntentRequest.a(getSignInIntentRequest);
        w0VarA.c(this.zbd);
        final GetSignInIntentRequest getSignInIntentRequestA = w0VarA.a();
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbf};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbaj
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zban zbanVar = new zban(this.zba, (com.google.android.gms.tasks.i) obj2);
                zbv zbvVar = (zbv) ((zbaq) obj).getService();
                GetSignInIntentRequest getSignInIntentRequest2 = getSignInIntentRequestA;
                c0.i(getSignInIntentRequest2);
                zbvVar.zbe(zbanVar, getSignInIntentRequest2);
            }
        };
        wVarBuilder.f20674d = 1555;
        return doRead(wVarBuilder.a());
    }

    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = n.f20689a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((n) it.next()).getClass();
            p.k();
            return null;
        }
        com.google.android.gms.common.api.internal.h.a();
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbb};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbah
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                this.zba.zbb((zbaq) obj, (com.google.android.gms.tasks.i) obj2);
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 1554;
        return doWrite(wVarBuilder.a());
    }

    public final /* synthetic */ void zba(GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest, zbaq zbaqVar, com.google.android.gms.tasks.i iVar) throws RemoteException {
        ((zbv) zbaqVar.getService()).zbd(new zbao(this, iVar), getPhoneNumberHintIntentRequest, this.zbd);
    }

    public final /* synthetic */ void zbb(zbaq zbaqVar, com.google.android.gms.tasks.i iVar) throws RemoteException {
        ((zbv) zbaqVar.getService()).zbf(new zbam(this, iVar), this.zbd);
    }

    public zbap(@NonNull Context context, @NonNull j jVar) {
        super(context, null, zbc, jVar, com.google.android.gms.common.api.j.f20687c);
        this.zbd = zbas.zba();
    }
}

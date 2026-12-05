package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.c;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;
import in.swiggy.android.listingkit.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zbz extends k {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;

    static {
        h hVar = new h();
        zba = hVar;
        zbx zbxVar = new zbx();
        zbb = zbxVar;
        zbc = new i("Auth.Api.Identity.Authorization.API", zbxVar, hVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zbz(@NonNull Activity activity, @NonNull c cVar) {
        i iVar = zbc;
        String str = cVar.f20451a;
        if (str != null) {
            c0.f(str);
        }
        String strZba = zbas.zba();
        c0.f(strZba);
        super(activity, activity, iVar, new c(strZba), j.f20687c);
    }

    public final Task<AuthorizationResult> authorize(@NonNull AuthorizationRequest authorizationRequest) {
        c0.i(authorizationRequest);
        com.google.android.gms.auth.api.identity.a aVarA = AuthorizationRequest.a(authorizationRequest);
        final AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(aVarA.f20437a, aVarA.b, aVarA.f20438c, aVarA.f20439d, aVarA.f20440e, aVarA.f20441f, ((c) getApiOptions()).f20451a, aVarA.f20442g, aVarA.f20443h);
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbc};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbw
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zby zbyVar = new zby(this.zba, (com.google.android.gms.tasks.i) obj2);
                zbj zbjVar = (zbj) ((zbf) obj).getService();
                AuthorizationRequest authorizationRequest3 = authorizationRequest2;
                c0.i(authorizationRequest3);
                zbjVar.zbc(zbyVar, authorizationRequest3);
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 1534;
        return doRead(wVarBuilder.a());
    }

    public final AuthorizationResult getAuthorizationResultFromIntent(Intent intent) throws ApiException {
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
        AuthorizationResult authorizationResult = (AuthorizationResult) e.v(intent, "authorization_result", AuthorizationResult.CREATOR);
        if (authorizationResult != null) {
            return authorizationResult;
        }
        throw new ApiException(status);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zbz(@NonNull Context context, @NonNull c cVar) {
        i iVar = zbc;
        String str = cVar.f20451a;
        if (str != null) {
            c0.f(str);
        }
        String strZba = zbas.zba();
        c0.f(strZba);
        super(context, null, iVar, new c(strZba), j.f20687c);
    }
}

package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.e;
import com.google.android.gms.common.Feature;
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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zbaf extends k {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;
    private final String zbd;

    static {
        h hVar = new h();
        zba = hVar;
        zbac zbacVar = new zbac();
        zbb = zbacVar;
        zbc = new i("Auth.Api.Identity.CredentialSaving.API", zbacVar, hVar);
    }

    public zbaf(@NonNull Activity activity, @NonNull e eVar) {
        super(activity, activity, zbc, eVar, j.f20687c);
        this.zbd = zbas.zba();
    }

    public final Status getStatusFromIntent(Intent intent) {
        Status status;
        Status status2 = Status.f20588g;
        return (intent == null || (status = (Status) in.swiggy.android.listingkit.e.v(intent, "status", Status.CREATOR)) == null) ? status2 : status;
    }

    public final Task<SaveAccountLinkingTokenResult> saveAccountLinkingToken(@NonNull SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest) {
        c0.i(saveAccountLinkingTokenRequest);
        new ArrayList();
        List list = saveAccountLinkingTokenRequest.f20421d;
        String str = saveAccountLinkingTokenRequest.f20420c;
        PendingIntent pendingIntent = saveAccountLinkingTokenRequest.f20419a;
        String str2 = saveAccountLinkingTokenRequest.b;
        int i2 = saveAccountLinkingTokenRequest.f20423f;
        TextUtils.isEmpty(saveAccountLinkingTokenRequest.f20422e);
        String str3 = this.zbd;
        c0.b(pendingIntent != null, "Consent PendingIntent cannot be null");
        c0.b("auth_code".equals(str2), "Invalid tokenType");
        c0.b(!TextUtils.isEmpty(str), "serviceId cannot be null or empty");
        c0.b(list != null, "scopes cannot be null");
        final SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest2 = new SaveAccountLinkingTokenRequest(pendingIntent, str2, str, list, str3, i2);
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbg};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbaa
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zbad zbadVar = new zbad(this.zba, (com.google.android.gms.tasks.i) obj2);
                zbm zbmVar = (zbm) ((zbg) obj).getService();
                SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest3 = saveAccountLinkingTokenRequest2;
                c0.i(saveAccountLinkingTokenRequest3);
                zbmVar.zbc(zbadVar, saveAccountLinkingTokenRequest3);
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 1535;
        return doRead(wVarBuilder.a());
    }

    public final Task<SavePasswordResult> savePassword(@NonNull SavePasswordRequest savePasswordRequest) {
        c0.i(savePasswordRequest);
        final SavePasswordRequest savePasswordRequest2 = new SavePasswordRequest(savePasswordRequest.f20425a, this.zbd, savePasswordRequest.f20426c);
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zbar.zbe};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth-api.zbab
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zbae zbaeVar = new zbae(this.zba, (com.google.android.gms.tasks.i) obj2);
                zbm zbmVar = (zbm) ((zbg) obj).getService();
                SavePasswordRequest savePasswordRequest3 = savePasswordRequest2;
                c0.i(savePasswordRequest3);
                zbmVar.zbd(zbaeVar, savePasswordRequest3);
            }
        };
        wVarBuilder.b = false;
        wVarBuilder.f20674d = 1536;
        return doRead(wVarBuilder.a());
    }

    public zbaf(@NonNull Context context, @NonNull e eVar) {
        super(context, null, zbc, eVar, j.f20687c);
        this.zbd = zbas.zba();
    }
}

package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.b;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
final class zzab extends k implements zzg {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;
    private static final com.google.android.gms.common.logging.a zzd;
    private final Context zze;

    static {
        h hVar = new h();
        zza = hVar;
        zzv zzvVar = new zzv();
        zzb = zzvVar;
        zzc = new i("GoogleAuthService.API", zzvVar, hVar);
        zzd = new com.google.android.gms.common.logging.a("Auth", "GoogleAuthServiceClient");
    }

    public zzab(@NonNull Context context) {
        super(context, null, zzc, e.d1, j.f20687c);
        this.zze = context;
    }

    public static void zzf(Status status, Object obj, com.google.android.gms.tasks.i iVar) {
        if (b.M0(status, obj, iVar)) {
            return;
        }
        com.google.android.gms.common.logging.a aVar = zzd;
        LogInstrumentation.w(aVar.f20823a, aVar.b("The task is already complete.", new Object[0]));
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zza(final zzbw zzbwVar) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{com.google.android.gms.auth.a.f20345c};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzt
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzab zzabVar = this.zza;
                ((zzp) ((zzi) obj).getService()).zzd(new zzx(zzabVar, (com.google.android.gms.tasks.i) obj2), zzbwVar);
            }
        };
        wVarBuilder.f20674d = 1513;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzb(@NonNull final AccountChangeEventsRequest accountChangeEventsRequest) {
        c0.j(accountChangeEventsRequest, "request cannot be null.");
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{com.google.android.gms.auth.a.b};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzu
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzab zzabVar = this.zza;
                AccountChangeEventsRequest accountChangeEventsRequest2 = accountChangeEventsRequest;
                ((zzp) ((zzi) obj).getService()).zze(new zzz(zzabVar, (com.google.android.gms.tasks.i) obj2), accountChangeEventsRequest2);
            }
        };
        wVarBuilder.f20674d = 1515;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzc(@NonNull final Account account, @NonNull final String str, final Bundle bundle) {
        c0.j(account, "Account name cannot be null!");
        c0.g(str, "Scope cannot be null!");
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{com.google.android.gms.auth.a.f20345c};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzs
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzab zzabVar = this.zza;
                ((zzp) ((zzi) obj).getService()).zzf(new zzw(zzabVar, (com.google.android.gms.tasks.i) obj2), account, str, bundle);
            }
        };
        wVarBuilder.f20674d = 1512;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzd(@NonNull final Account account) {
        c0.j(account, "account cannot be null.");
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{com.google.android.gms.auth.a.b};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzr
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzab zzabVar = this.zza;
                ((zzp) ((zzi) obj).getService()).zzg(new zzaa(zzabVar, (com.google.android.gms.tasks.i) obj2), account);
            }
        };
        wVarBuilder.f20674d = 1517;
        return doWrite(wVarBuilder.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zze(@NonNull final String str) {
        c0.j(str, "Client package name cannot be null!");
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{com.google.android.gms.auth.a.b};
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.auth.zzq
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzab zzabVar = this.zza;
                ((zzp) ((zzi) obj).getService()).zzh(new zzy(zzabVar, (com.google.android.gms.tasks.i) obj2), str);
            }
        };
        wVarBuilder.f20674d = 1514;
        return doWrite(wVarBuilder.a());
    }
}

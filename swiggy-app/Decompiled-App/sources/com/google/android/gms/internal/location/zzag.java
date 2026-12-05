package com.google.android.gms.internal.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.g;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag extends k {
    static final h zza;
    public static final i zzb;

    static {
        h hVar = new h();
        zza = hVar;
        zzb = new i("ActivityRecognition.API", new zzad(), hVar);
    }

    public zzag(Activity activity) {
        super(activity, activity, zzb, e.d1, j.f20687c);
    }

    public final Task<Void> removeActivityTransitionUpdates(final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzx
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                ((zzo) ((zzf) obj).getService()).zzl(pendingIntent2, new t(new zzaf((com.google.android.gms.tasks.i) obj2)));
            }
        };
        wVarBuilder.f20674d = 2406;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> removeActivityUpdates(final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzy
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                ((zzf) obj).zzp(pendingIntent2);
                ((com.google.android.gms.tasks.i) obj2).b(null);
            }
        };
        wVarBuilder.f20674d = 2402;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> removeSleepSegmentUpdates(final PendingIntent pendingIntent) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzab
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((com.google.android.gms.tasks.i) obj2);
                c0.j(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzp(pendingIntent2, new t(zzafVar));
            }
        };
        wVarBuilder.f20674d = 2411;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> requestActivityTransitionUpdates(final ActivityTransitionRequest activityTransitionRequest, final PendingIntent pendingIntent) {
        activityTransitionRequest.f21089d = getContextAttributionTag();
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzaa
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ActivityTransitionRequest activityTransitionRequest2 = activityTransitionRequest;
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((com.google.android.gms.tasks.i) obj2);
                c0.j(activityTransitionRequest2, "activityTransitionRequest must be specified.");
                c0.j(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzq(activityTransitionRequest2, pendingIntent2, new t(zzafVar));
            }
        };
        wVarBuilder.f20674d = 2405;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> requestActivityUpdates(long j2, final PendingIntent pendingIntent) {
        c0.b(j2 >= 0, "intervalMillis can't be negative.");
        c0.l(j2 != Long.MIN_VALUE, "Must set intervalMillis.");
        final com.google.android.gms.location.zzb zzbVar = new com.google.android.gms.location.zzb(j2, true, null, null, null, false, null, 0L, null);
        zzbVar.f21167i = getContextAttributionTag();
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzz
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                com.google.android.gms.location.zzb zzbVar2 = zzbVar;
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((com.google.android.gms.tasks.i) obj2);
                c0.j(zzbVar2, "ActivityRecognitionRequest can't be null.");
                c0.j(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzs(zzbVar2, pendingIntent2, new t(zzafVar));
            }
        };
        wVarBuilder.f20674d = 2401;
        return doWrite(wVarBuilder.a());
    }

    public final Task<Void> requestSleepSegmentUpdates(final PendingIntent pendingIntent, final SleepSegmentRequest sleepSegmentRequest) {
        c0.j(pendingIntent, "PendingIntent must be specified.");
        w wVarBuilder = x.builder();
        wVarBuilder.f20672a = new s() { // from class: com.google.android.gms.internal.location.zzac
            @Override // com.google.android.gms.common.api.internal.s
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzag zzagVar = this.zza;
                ((zzo) ((zzf) obj).getService()).zzt(pendingIntent, sleepSegmentRequest, new zzae(zzagVar, (com.google.android.gms.tasks.i) obj2));
            }
        };
        wVarBuilder.f20673c = new Feature[]{g.f21148a};
        wVarBuilder.f20674d = 2410;
        return doRead(wVarBuilder.a());
    }

    public zzag(Context context) {
        super(context, null, zzb, e.d1, j.f20687c);
    }
}

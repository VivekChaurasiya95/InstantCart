package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.e;
import androidx.work.g;
import androidx.work.impl.model.j;
import androidx.work.impl.q;
import androidx.work.impl.utils.d;
import androidx.work.t;
import androidx.work.u;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.google.android.gms.dynamic.a;
import com.google.android.gms.dynamic.b;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public class WorkManagerUtil extends zzayl implements IInterface {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            a aVarD = b.d(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            zzaym.zzc(parcel);
            boolean zZzf = zzf(aVarD, string, string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZzf ? 1 : 0);
        } else if (i2 == 2) {
            a aVarD2 = b.d(parcel.readStrongBinder());
            zzaym.zzc(parcel);
            zze(aVarD2);
            parcel2.writeNoException();
        } else {
            if (i2 != 3) {
                return false;
            }
            a aVarD3 = b.d(parcel.readStrongBinder());
            zza zzaVar = (zza) zzaym.zza(parcel, zza.CREATOR);
            zzaym.zzc(parcel);
            boolean zZzg = zzg(aVarD3, zzaVar);
            parcel2.writeNoException();
            parcel2.writeInt(zZzg ? 1 : 0);
        }
        return true;
    }

    public final void zze(@NonNull a aVar) {
        Context context = (Context) b.k(aVar);
        try {
            Context applicationContext = context.getApplicationContext();
            androidx.work.b bVar = new androidx.work.b(new j());
            applicationContext.getClass();
            q.g(applicationContext, bVar);
        } catch (IllegalStateException unused) {
        }
        try {
            context.getClass();
            q qVarE = q.e(context);
            qVarE.getClass();
            d.e(qVarE, "offline_ping_sender_work");
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            e eVar = new e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            t tVar = new t(OfflinePingSender.class);
            tVar.f12388c.f12662j = eVar;
            qVarE.a((u) ((t) tVar.a("offline_ping_sender_work")).b());
        } catch (IllegalStateException e2) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to instantiate WorkManager.", e2);
        }
    }

    public final boolean zzf(@NonNull a aVar, @NonNull String str, @NonNull String str2) {
        return zzg(aVar, new zza(str, str2, ""));
    }

    public final boolean zzg(a aVar, zza zzaVar) {
        Context context = (Context) b.k(aVar);
        try {
            Context applicationContext = context.getApplicationContext();
            androidx.work.b bVar = new androidx.work.b(new j());
            applicationContext.getClass();
            q.g(applicationContext, bVar);
        } catch (IllegalStateException unused) {
        }
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        e eVar = new e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("uri", zzaVar.f20210a);
        linkedHashMap.put("gws_query_id", zzaVar.b);
        linkedHashMap.put("image_url", zzaVar.f20211c);
        g gVar = new g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        t tVar = new t(OfflineNotificationPoster.class);
        tVar.f12388c.f12662j = eVar;
        tVar.f12388c.f12657e = gVar;
        u uVar = (u) ((t) tVar.a("offline_notification_work")).b();
        try {
            context.getClass();
            q qVarE = q.e(context);
            qVarE.getClass();
            qVarE.a(uVar);
            return true;
        } catch (IllegalStateException e2) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to instantiate WorkManager.", e2);
            return false;
        }
    }
}

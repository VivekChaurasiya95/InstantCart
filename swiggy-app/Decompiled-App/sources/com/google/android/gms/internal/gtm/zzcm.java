package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.browser.customtabs.d;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.analytics.f;
import com.google.android.gms.analytics.i;
import com.google.android.gms.analytics.n;
import com.google.android.gms.analytics.o;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;
import com.google.common.util.concurrent.h;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import defpackage.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcm extends zzbu {
    private boolean zza;
    private final zzcg zzb;
    private final zzfg zzc;
    private final zzfe zzd;
    private final zzce zze;
    private long zzf;
    private final zzcy zzg;
    private final zzcy zzh;
    private final zzfq zzi;
    private long zzj;
    private boolean zzk;

    public zzcm(zzbx zzbxVar, zzby zzbyVar) {
        super(zzbxVar);
        c0.i(zzbyVar);
        this.zzf = Long.MIN_VALUE;
        this.zzd = new zzfe(zzbxVar);
        this.zzb = new zzcg(zzbxVar);
        this.zzc = new zzfg(zzbxVar);
        this.zze = new zzce(zzbxVar);
        this.zzi = new zzfq(zzC());
        this.zzg = new zzci(this, zzbxVar);
        this.zzh = new zzcj(this, zzbxVar);
    }

    private final void zzaf() {
        zzda zzdaVarZzy = zzy();
        if (zzdaVarZzy.zze()) {
            zzdaVarZzy.zza();
        }
    }

    private final void zzag() {
        if (this.zzg.zzh()) {
            zzN("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzg.zzf();
    }

    private final void zzah() {
        long jZzc;
        zzda zzdaVarZzy = zzy();
        if (zzdaVarZzy.zzc() && !zzdaVarZzy.zze()) {
            n.b();
            zzV();
            try {
                jZzc = this.zzb.zzc();
            } catch (SQLiteException e2) {
                zzJ("Failed to get min/max hit times from local store", e2);
                jZzc = 0;
            }
            if (jZzc != 0) {
                ((c) zzC()).getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jZzc);
                zzw();
                if (jAbs <= ((Long) zzew.zzn.zzb()).longValue()) {
                    zzw();
                    zzO("Dispatch alarm scheduled (ms)", Long.valueOf(zzcv.zzd()));
                    zzdaVarZzy.zzb();
                }
            }
        }
    }

    private final void zzai(zzbz zzbzVar, zzay zzayVar) {
        c0.i(zzbzVar);
        c0.i(zzayVar);
        d dVar = new d(zzt());
        zzbx zzbxVar = (zzbx) dVar.f899f;
        String strZzc = zzbzVar.zzc();
        c0.f(strZzc);
        i iVar = (i) dVar.f897d;
        c0.f(strZzc);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(strZzc);
        Uri uriBuild = builder.build();
        ListIterator listIterator = iVar.f20306h.listIterator();
        while (listIterator.hasNext()) {
            if (uriBuild.equals(((o) listIterator.next()).zzb())) {
                listIterator.remove();
            }
        }
        iVar.f20306h.add(new f(zzbxVar, strZzc));
        dVar.b = zzbzVar.zzf();
        i iVar2 = new i(iVar);
        iVar2.c(zzbxVar.zzh().zza());
        iVar2.c(zzbxVar.zzk().zza());
        Iterator it = ((ArrayList) dVar.f898e).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            e.c();
            return;
        }
        zzbg zzbgVar = (zzbg) iVar2.a(zzbg.class);
        zzbgVar.zzk("data");
        zzbgVar.zzl(true);
        iVar2.c(zzayVar);
        zzbb zzbbVar = (zzbb) iVar2.a(zzbb.class);
        zzax zzaxVar = (zzax) iVar2.a(zzax.class);
        for (Map.Entry entry : zzbzVar.zzd().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ("an".equals(str)) {
                zzaxVar.zzk(str2);
            } else if ("av".equals(str)) {
                zzaxVar.zzl(str2);
            } else if ("aid".equals(str)) {
                zzaxVar.zzi(str2);
            } else if ("aiid".equals(str)) {
                zzaxVar.zzj(str2);
            } else if ("uid".equals(str)) {
                zzbgVar.zzm(str2);
            } else {
                zzbbVar.zze(str, str2);
            }
        }
        zzG("Sending installation campaign to", zzbzVar.zzc(), zzayVar);
        iVar2.f20303e = zzA().zza();
        n nVar = (n) iVar2.f20300a.f896c;
        nVar.getClass();
        if (iVar2.f20304f) {
            e.f("Measurement prototype can't be submitted");
            return;
        }
        if (iVar2.f20301c) {
            e.f("Measurement can only be submitted once");
            return;
        }
        i iVar3 = new i(iVar2);
        ((c) iVar3.b).getClass();
        SystemClock.elapsedRealtime();
        long j2 = iVar3.f20303e;
        if (j2 != 0) {
            iVar3.f20302d = j2;
        } else {
            iVar3.f20302d = System.currentTimeMillis();
        }
        iVar3.f20301c = true;
        nVar.f20311c.execute(new h(nVar, iVar3, false, 8));
    }

    private final boolean zzaj(String str) {
        return ((Context) com.google.android.gms.common.wrappers.c.a(zzo()).f6878a).checkCallingOrSelfPermission(str) == 0;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzcm zzcmVar) {
        try {
            zzcmVar.zzb.zza();
            zzcmVar.zzad();
        } catch (SQLiteException e2) {
            zzcmVar.zzR("Failed to delete stale hits", e2);
        }
        zzcy zzcyVar = zzcmVar.zzh;
        zzcmVar.zzw();
        zzcyVar.zzg(86400000L);
    }

    public final void zzY(long j2) {
        n.b();
        zzV();
        if (j2 < 0) {
            j2 = 0;
        }
        this.zzf = j2;
        zzad();
    }

    public final void zzZ() {
        zzV();
        c0.l(!this.zza, "Analytics backend already started");
        this.zza = true;
        n nVarZzq = zzq();
        zzck zzckVar = new zzck(this);
        nVarZzq.getClass();
        nVarZzq.f20311c.submit(zzckVar);
    }

    public final long zza() {
        long j2 = this.zzf;
        if (j2 != Long.MIN_VALUE) {
            return j2;
        }
        zzw();
        long jLongValue = ((Long) zzew.zzi.zzb()).longValue();
        zzfv zzfvVarZzB = zzB();
        zzfvVarZzB.zzV();
        if (!zzfvVarZzB.zzc) {
            return jLongValue;
        }
        zzfv zzfvVarZzB2 = zzB();
        zzfvVarZzB2.zzV();
        return ((long) zzfvVarZzB2.zzd) * 1000;
    }

    public final void zzaa() {
        zzV();
        zzw();
        n.b();
        Context contextZza = zzt().zza();
        if (!zzfk.zzb(contextZza)) {
            zzQ("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzfp.zzh(contextZza)) {
            zzI("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzb(contextZza)) {
            zzQ("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzA().zza();
        if (!zzaj("android.permission.ACCESS_NETWORK_STATE")) {
            zzI("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (!zzaj("android.permission.INTERNET")) {
            zzI("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (zzfp.zzh(zzo())) {
            zzN("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzw();
            zzQ("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzk) {
            zzw();
            if (!this.zzb.zzab()) {
                zzi();
            }
        }
        zzad();
    }

    public final void zzab() {
        n.b();
        zzV();
        zzE("Sync dispatching local hits");
        long j2 = this.zzj;
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (this.zzj != j2) {
                this.zzd.zzb();
            }
        } catch (Exception e2) {
            zzJ("Sync local dispatch failed", e2);
            zzad();
        }
    }

    public final void zzac() {
        zzV();
        n.b();
        this.zzk = true;
        this.zze.zzc();
        zzad();
    }

    public final void zzad() {
        long jMin;
        n.b();
        zzV();
        if (!this.zzk) {
            zzw();
            if (zza() > 0) {
                if (this.zzb.zzab()) {
                    this.zzd.zzc();
                    zzag();
                    zzaf();
                    return;
                }
                if (!((Boolean) zzew.zzJ.zzb()).booleanValue()) {
                    this.zzd.zza();
                    if (!this.zzd.zzd()) {
                        zzag();
                        zzaf();
                        zzah();
                        return;
                    }
                }
                zzah();
                long jZza = zza();
                long jZzb = zzA().zzb();
                if (jZzb != 0) {
                    ((c) zzC()).getClass();
                    jMin = jZza - Math.abs(System.currentTimeMillis() - jZzb);
                    if (jMin <= 0) {
                        zzw();
                        jMin = Math.min(zzcv.zze(), jZza);
                    }
                } else {
                    zzw();
                    jMin = Math.min(zzcv.zze(), jZza);
                }
                zzO("Dispatch scheduled (ms)", Long.valueOf(jMin));
                boolean zZzh = this.zzg.zzh();
                zzcy zzcyVar = this.zzg;
                if (!zZzh) {
                    zzcyVar.zzg(jMin);
                    return;
                } else {
                    this.zzg.zze(Math.max(1L, jMin + zzcyVar.zzb()));
                    return;
                }
            }
        }
        this.zzd.zzc();
        zzag();
        zzaf();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zzae() {
        boolean z;
        n.b();
        zzV();
        zzN("Dispatching a batch of local hits");
        if (this.zze.zzg()) {
            z = false;
        } else {
            zzw();
            z = true;
        }
        boolean zZze = this.zzc.zze();
        if (z && !zZze) {
            zzN("No network or service available. Will retry later");
            return false;
        }
        zzw();
        int iZzh = zzcv.zzh();
        zzw();
        long jMax = Math.max(iZzh, zzcv.zzg());
        ArrayList arrayList = new ArrayList();
        long jMax2 = 0;
        while (true) {
            try {
                try {
                    this.zzb.zzm();
                    arrayList.clear();
                    try {
                        List listZzj = this.zzb.zzj(jMax);
                        if (listZzj.isEmpty()) {
                            zzN("Store is empty, nothing to dispatch");
                            zzag();
                            zzaf();
                            try {
                                this.zzb.zzaa();
                                this.zzb.zzZ();
                                return false;
                            } catch (SQLiteException e2) {
                                zzJ("Failed to commit local dispatch transaction", e2);
                                zzag();
                                zzaf();
                                return false;
                            }
                        }
                        zzO("Hits loaded from store. count", Integer.valueOf(listZzj.size()));
                        Iterator it = listZzj.iterator();
                        while (it.hasNext()) {
                            if (((zzez) it.next()).zzb() == jMax2) {
                                zzK("Database contains successfully uploaded hit", Long.valueOf(jMax2), Integer.valueOf(listZzj.size()));
                                zzag();
                                zzaf();
                                try {
                                    this.zzb.zzaa();
                                    this.zzb.zzZ();
                                    return false;
                                } catch (SQLiteException e3) {
                                    zzJ("Failed to commit local dispatch transaction", e3);
                                    zzag();
                                    zzaf();
                                    return false;
                                }
                            }
                        }
                        if (this.zze.zzg()) {
                            zzw();
                            zzN("Service connected, sending hits to the service");
                            while (!listZzj.isEmpty()) {
                                zzez zzezVar = (zzez) listZzj.get(0);
                                if (!this.zze.zzh(zzezVar)) {
                                    break;
                                }
                                jMax2 = Math.max(jMax2, zzezVar.zzb());
                                listZzj.remove(zzezVar);
                                zzF("Hit sent do device AnalyticsService for delivery", zzezVar);
                                try {
                                    this.zzb.zzn(zzezVar.zzb());
                                    arrayList.add(Long.valueOf(zzezVar.zzb()));
                                } catch (SQLiteException e4) {
                                    zzJ("Failed to remove hit that was send for delivery", e4);
                                    zzag();
                                    zzaf();
                                    try {
                                        this.zzb.zzaa();
                                        this.zzb.zzZ();
                                        return false;
                                    } catch (SQLiteException e5) {
                                        zzJ("Failed to commit local dispatch transaction", e5);
                                        zzag();
                                        zzaf();
                                        return false;
                                    }
                                }
                            }
                        }
                        if (this.zzc.zze()) {
                            List listZzc = this.zzc.zzc(listZzj);
                            Iterator it2 = listZzc.iterator();
                            while (it2.hasNext()) {
                                jMax2 = Math.max(jMax2, ((Long) it2.next()).longValue());
                            }
                            try {
                                this.zzb.zzY(listZzc);
                                arrayList.addAll(listZzc);
                            } catch (SQLiteException e6) {
                                zzJ("Failed to remove successfully uploaded hits", e6);
                                zzag();
                                zzaf();
                                try {
                                    this.zzb.zzaa();
                                    this.zzb.zzZ();
                                    return false;
                                } catch (SQLiteException e7) {
                                    zzJ("Failed to commit local dispatch transaction", e7);
                                    zzag();
                                    zzaf();
                                    return false;
                                }
                            }
                        }
                        boolean zIsEmpty = arrayList.isEmpty();
                        zzcg zzcgVar = this.zzb;
                        if (zIsEmpty) {
                            try {
                                zzcgVar.zzaa();
                                this.zzb.zzZ();
                                return false;
                            } catch (SQLiteException e8) {
                                zzJ("Failed to commit local dispatch transaction", e8);
                                zzag();
                                zzaf();
                                return false;
                            }
                        }
                        try {
                            zzcgVar.zzaa();
                            this.zzb.zzZ();
                        } catch (SQLiteException e9) {
                            zzJ("Failed to commit local dispatch transaction", e9);
                            zzag();
                            zzaf();
                            return false;
                        }
                    } catch (SQLiteException e10) {
                        zzR("Failed to read hits from persisted store", e10);
                        zzag();
                        zzaf();
                        try {
                            this.zzb.zzaa();
                            this.zzb.zzZ();
                            return false;
                        } catch (SQLiteException e11) {
                            zzJ("Failed to commit local dispatch transaction", e11);
                            zzag();
                            zzaf();
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    this.zzb.zzaa();
                    this.zzb.zzZ();
                    throw th;
                }
                this.zzb.zzaa();
                this.zzb.zzZ();
                throw th;
            } catch (SQLiteException e12) {
                zzJ("Failed to commit local dispatch transaction", e12);
                zzag();
                zzaf();
                return false;
            }
        }
    }

    public final long zzb(zzbz zzbzVar, boolean z) {
        c0.i(zzbzVar);
        zzV();
        n.b();
        try {
            this.zzb.zzm();
            zzcg zzcgVar = this.zzb;
            String strZzb = zzbzVar.zzb();
            c0.f(strZzb);
            zzcgVar.zzV();
            n.b();
            SQLiteDatabase sQLiteDatabaseZzf = zzcgVar.zzf();
            String[] strArr = {"0", strZzb};
            int iDelete = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.delete("properties", "app_uid=? AND cid<>?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseZzf, "properties", "app_uid=? AND cid<>?", strArr);
            if (iDelete > 0) {
                zzcgVar.zzO("Deleted property records", Integer.valueOf(iDelete));
            }
            long jZze = this.zzb.zze(0L, zzbzVar.zzb(), zzbzVar.zzc());
            zzbzVar.zze(1 + jZze);
            zzcg zzcgVar2 = this.zzb;
            zzcgVar2.zzV();
            n.b();
            SQLiteDatabase sQLiteDatabaseZzf2 = zzcgVar2.zzf();
            Map mapZzd = zzbzVar.zzd();
            c0.i(mapZzd);
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry entry : mapZzd.entrySet()) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_uid", (Long) 0L);
            contentValues.put("cid", zzbzVar.zzb());
            contentValues.put("tid", zzbzVar.zzc());
            contentValues.put("adid", Integer.valueOf(zzbzVar.zzf() ? 1 : 0));
            contentValues.put("hits_count", Long.valueOf(zzbzVar.zza()));
            contentValues.put("params", encodedQuery);
            try {
                if ((sQLiteDatabaseZzf2 == null ? sQLiteDatabaseZzf2.insertWithOnConflict("properties", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseZzf2, "properties", null, contentValues, 5)) == -1) {
                    zzcgVar2.zzI("Failed to insert/update a property (got -1)");
                }
            } catch (SQLiteException e2) {
                zzcgVar2.zzJ("Error storing a property", e2);
            }
            this.zzb.zzaa();
            return jZze;
        } catch (SQLiteException e3) {
            zzJ("Failed to update Analytics property", e3);
            return -1L;
        } finally {
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e4) {
                zzJ("Failed to end transaction", e4);
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
        this.zzb.zzW();
        this.zzc.zzW();
        this.zze.zzW();
    }

    public final void zzf(zzdb zzdbVar) {
        zzg(zzdbVar, this.zzj);
    }

    public final void zzg(zzdb zzdbVar, long j2) {
        long jAbs;
        n.b();
        zzV();
        long jZzb = zzA().zzb();
        if (jZzb != 0) {
            ((c) zzC()).getClass();
            jAbs = Math.abs(System.currentTimeMillis() - jZzb);
        } else {
            jAbs = -1;
        }
        zzF("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(jAbs));
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (zzdbVar != null) {
                zzdbVar.zza(null);
            }
            if (this.zzj != j2) {
                this.zzd.zzb();
            }
        } catch (Exception e2) {
            zzJ("Local dispatch failed", e2);
            zzA().zzi();
            zzad();
            if (zzdbVar != null) {
                zzdbVar.zza(e2);
            }
        }
    }

    public final void zzh() {
        n.b();
        zzV();
        zzw();
        zzN("Delete all hits from local store");
        try {
            zzcg zzcgVar = this.zzb;
            n.b();
            zzcgVar.zzV();
            SQLiteDatabase sQLiteDatabaseZzf = zzcgVar.zzf();
            if (sQLiteDatabaseZzf == null) {
                sQLiteDatabaseZzf.delete("hits2", null, null);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseZzf, "hits2", null, null);
            }
            zzcg zzcgVar2 = this.zzb;
            n.b();
            zzcgVar2.zzV();
            SQLiteDatabase sQLiteDatabaseZzf2 = zzcgVar2.zzf();
            if (sQLiteDatabaseZzf2 == null) {
                sQLiteDatabaseZzf2.delete("properties", null, null);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseZzf2, "properties", null, null);
            }
            zzad();
        } catch (SQLiteException e2) {
            zzR("Failed to delete hits from store", e2);
        }
        zzi();
        if (this.zze.zze()) {
            zzN("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    public final void zzi() {
        if (this.zzk) {
            return;
        }
        zzw();
        if (zzcv.zzl() && !this.zze.zzg()) {
            zzw();
            if (this.zzi.zzc(((Long) zzew.zzO.zzb()).longValue())) {
                this.zzi.zzb();
                zzN("Connecting to service");
                if (this.zze.zzf()) {
                    zzN("Connected to service");
                    this.zzi.zza();
                    zzm();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0194 A[Catch: SQLiteException -> 0x00c9, TryCatch #1 {SQLiteException -> 0x00c9, blocks: (B:16:0x0079, B:17:0x0095, B:19:0x009b, B:21:0x00af, B:23:0x00b7, B:25:0x00bf, B:28:0x00cc, B:31:0x00d8, B:33:0x00e1, B:86:0x0204, B:34:0x00ec, B:36:0x0107, B:38:0x0118, B:65:0x0181, B:39:0x011c, B:63:0x017d, B:67:0x0194, B:68:0x0197, B:69:0x0198, B:71:0x01c6, B:73:0x01d5, B:85:0x01ff, B:72:0x01ce, B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:90:0x0079, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6 A[Catch: SQLiteException -> 0x00c9, TryCatch #1 {SQLiteException -> 0x00c9, blocks: (B:16:0x0079, B:17:0x0095, B:19:0x009b, B:21:0x00af, B:23:0x00b7, B:25:0x00bf, B:28:0x00cc, B:31:0x00d8, B:33:0x00e1, B:86:0x0204, B:34:0x00ec, B:36:0x0107, B:38:0x0118, B:65:0x0181, B:39:0x011c, B:63:0x017d, B:67:0x0194, B:68:0x0197, B:69:0x0198, B:71:0x01c6, B:73:0x01d5, B:85:0x01ff, B:72:0x01ce, B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:90:0x0079, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce A[Catch: SQLiteException -> 0x00c9, TryCatch #1 {SQLiteException -> 0x00c9, blocks: (B:16:0x0079, B:17:0x0095, B:19:0x009b, B:21:0x00af, B:23:0x00b7, B:25:0x00bf, B:28:0x00cc, B:31:0x00d8, B:33:0x00e1, B:86:0x0204, B:34:0x00ec, B:36:0x0107, B:38:0x0118, B:65:0x0181, B:39:0x011c, B:63:0x017d, B:67:0x0194, B:68:0x0197, B:69:0x0198, B:71:0x01c6, B:73:0x01d5, B:85:0x01ff, B:72:0x01ce, B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:90:0x0079, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01de A[Catch: SQLiteException -> 0x01e3, TryCatch #2 {SQLiteException -> 0x01e3, blocks: (B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:91:0x01dc, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e5 A[Catch: SQLiteException -> 0x01e3, TryCatch #2 {SQLiteException -> 0x01e3, blocks: (B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:91:0x01dc, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ef A[Catch: SQLiteException -> 0x01e3, TryCatch #2 {SQLiteException -> 0x01e3, blocks: (B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:91:0x01dc, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f5 A[Catch: SQLiteException -> 0x01e3, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x01e3, blocks: (B:76:0x01de, B:82:0x01ef, B:83:0x01f5, B:79:0x01e5), top: B:91:0x01dc, outer: #1 }] */
    public final void zzj(zzez zzezVar) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzf;
        ContentValues contentValues;
        String strZzk;
        long jInsert;
        Cursor cursorQuery;
        List list;
        Pair pairZza;
        zzez zzezVarZze = zzezVar;
        c0.i(zzezVarZze);
        n.b();
        zzV();
        if (this.zzk) {
            zzE("Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions");
        } else {
            zzO("Delivering hit", zzezVarZze);
        }
        if (TextUtils.isEmpty(zzezVarZze.zzf()) && (pairZza = zzA().zze().zza()) != null) {
            String str = ((Long) pairZza.second) + ":" + ((String) pairZza.first);
            HashMap map = new HashMap(zzezVarZze.zzg());
            map.put("_m", str);
            zzezVarZze = zzez.zze(this, zzezVarZze, map);
        }
        zzez zzezVar2 = zzezVarZze;
        zzi();
        if (this.zze.zzh(zzezVar2)) {
            zzE("Hit sent to the device AnalyticsService for delivery");
            return;
        }
        zzw();
        try {
            zzcg zzcgVar = this.zzb;
            c0.i(zzezVar2);
            n.b();
            zzcgVar.zzV();
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry entry : zzezVar2.zzg().entrySet()) {
                String str2 = (String) entry.getKey();
                if (!"ht".equals(str2) && !"qt".equals(str2) && !"AppUID".equals(str2)) {
                    builder.appendQueryParameter(str2, (String) entry.getValue());
                }
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            String str3 = encodedQuery;
            if (str3.length() > 8192) {
                zzcgVar.zzz().zzb(zzezVar2, "Hit length exceeds the maximum allowed size");
            } else {
                zzcgVar.zzw();
                int iIntValue = ((Integer) zzew.zzf.zzb()).intValue();
                long jZzb = zzcgVar.zzb();
                Cursor cursor = null;
                if (jZzb > iIntValue - 1) {
                    n.b();
                    zzcgVar.zzV();
                    long j2 = (jZzb - ((long) iIntValue)) + 1;
                    if (j2 <= 0) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        SQLiteDatabase sQLiteDatabaseZzf2 = zzcgVar.zzf();
                        ArrayList arrayList = new ArrayList();
                        try {
                            String[] strArr = {"hit_id"};
                            String str4 = "hit_id ASC";
                            String string = Long.toString(j2);
                            cursorQuery = sQLiteDatabaseZzf2 == null ? sQLiteDatabaseZzf2.query("hits2", strArr, null, null, null, null, str4, string) : SQLiteInstrumentation.query(sQLiteDatabaseZzf2, "hits2", strArr, null, null, null, null, str4, string);
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        do {
                                            arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
                                        } while (cursorQuery.moveToNext());
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    zzcgVar.zzR("Error selecting hit ids", e);
                                    if (cursorQuery != null) {
                                    }
                                    list = arrayList;
                                    zzcgVar.zzR("Store full, deleting hits to make room, count", Integer.valueOf(list.size()));
                                    zzcgVar.zzY(list);
                                    sQLiteDatabaseZzf = zzcgVar.zzf();
                                    contentValues = new ContentValues();
                                    contentValues.put("hit_string", str3);
                                    contentValues.put("hit_time", Long.valueOf(zzezVar2.zzd()));
                                    contentValues.put("hit_app_id", Integer.valueOf(zzezVar2.zza()));
                                    if (zzezVar2.zzh()) {
                                        zzcgVar.zzw();
                                        strZzk = zzcv.zzi();
                                    } else {
                                        zzcgVar.zzw();
                                        strZzk = zzcv.zzk();
                                    }
                                    contentValues.put("hit_url", strZzk);
                                    if (sQLiteDatabaseZzf == null) {
                                        jInsert = sQLiteDatabaseZzf.insert("hits2", null, contentValues);
                                    } else {
                                        jInsert = SQLiteInstrumentation.insert(sQLiteDatabaseZzf, "hits2", null, contentValues);
                                    }
                                    if (jInsert == -1) {
                                        zzcgVar.zzI("Failed to insert a hit (got -1)");
                                    } else {
                                        zzcgVar.zzG("Hit saved to database. db-id, hit", Long.valueOf(jInsert), zzezVar2);
                                    }
                                    zzad();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            cursorQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                        cursorQuery.close();
                        list = arrayList;
                    }
                    zzcgVar.zzR("Store full, deleting hits to make room, count", Integer.valueOf(list.size()));
                    zzcgVar.zzY(list);
                }
                sQLiteDatabaseZzf = zzcgVar.zzf();
                contentValues = new ContentValues();
                contentValues.put("hit_string", str3);
                contentValues.put("hit_time", Long.valueOf(zzezVar2.zzd()));
                contentValues.put("hit_app_id", Integer.valueOf(zzezVar2.zza()));
                if (zzezVar2.zzh()) {
                    zzcgVar.zzw();
                    strZzk = zzcv.zzi();
                } else {
                    zzcgVar.zzw();
                    strZzk = zzcv.zzk();
                }
                contentValues.put("hit_url", strZzk);
                try {
                    if (sQLiteDatabaseZzf == null) {
                        jInsert = sQLiteDatabaseZzf.insert("hits2", null, contentValues);
                    } else {
                        jInsert = SQLiteInstrumentation.insert(sQLiteDatabaseZzf, "hits2", null, contentValues);
                    }
                    if (jInsert == -1) {
                        zzcgVar.zzI("Failed to insert a hit (got -1)");
                    } else {
                        zzcgVar.zzG("Hit saved to database. db-id, hit", Long.valueOf(jInsert), zzezVar2);
                    }
                } catch (SQLiteException e4) {
                    zzcgVar.zzJ("Error storing a hit", e4);
                }
            }
            zzad();
        } catch (SQLiteException e5) {
            zzJ("Delivery failed to save hit to a database", e5);
            zzz().zzb(zzezVar2, "deliver: failed to insert hit to database");
        }
    }

    public final void zzk(zzbz zzbzVar) {
        n.b();
        zzF("Sending first hit to property", zzbzVar.zzc());
        zzfq zzfqVarZzf = zzA().zzf();
        zzw();
        if (zzfqVarZzf.zzc(zzcv.zzc())) {
            return;
        }
        String strZzg = zzA().zzg();
        if (TextUtils.isEmpty(strZzg)) {
            return;
        }
        zzay zzayVarZzb = zzfu.zzb(zzz(), strZzg);
        zzF("Found relevant installation campaign", zzayVarZzb);
        zzai(zzbzVar, zzayVarZzb);
    }

    public final void zzl() {
        n.b();
        ((c) zzC()).getClass();
        this.zzj = System.currentTimeMillis();
    }

    public final void zzm() {
        n.b();
        zzw();
        n.b();
        zzV();
        zzw();
        zzw();
        if (!zzcv.zzl()) {
            zzQ("Service client disabled. Can't dispatch local hits to device AnalyticsService");
        }
        if (!this.zze.zzg()) {
            zzN("Service not connected");
            return;
        }
        if (this.zzb.zzab()) {
            return;
        }
        zzN("Dispatching local hits to device AnalyticsService");
        while (true) {
            try {
                zzcg zzcgVar = this.zzb;
                zzw();
                List listZzj = zzcgVar.zzj(zzcv.zzh());
                if (listZzj.isEmpty()) {
                    zzad();
                    return;
                }
                while (!listZzj.isEmpty()) {
                    zzez zzezVar = (zzez) listZzj.get(0);
                    if (!this.zze.zzh(zzezVar)) {
                        zzad();
                        return;
                    }
                    listZzj.remove(zzezVar);
                    try {
                        this.zzb.zzn(zzezVar.zzb());
                    } catch (SQLiteException e2) {
                        zzJ("Failed to remove hit that was send for delivery", e2);
                        zzag();
                        zzaf();
                        return;
                    }
                }
            } catch (SQLiteException e3) {
                zzJ("Failed to read hits from store", e3);
                zzag();
                zzaf();
                return;
            }
        }
    }

    public final void zzn(String str) {
        c0.f(str);
        n.b();
        zzw();
        zzay zzayVarZzb = zzfu.zzb(zzz(), str);
        if (zzayVarZzb == null) {
            zzR("Parsing failed. Ignoring invalid campaign data", str);
            return;
        }
        String strZzg = zzA().zzg();
        if (str.equals(strZzg)) {
            zzQ("Ignoring duplicate install campaign");
            return;
        }
        if (!TextUtils.isEmpty(strZzg)) {
            zzK("Ignoring multiple install campaigns. original, new", strZzg, str);
            return;
        }
        zzA().zzh(str);
        zzfq zzfqVarZzf = zzA().zzf();
        zzw();
        if (zzfqVarZzf.zzc(zzcv.zzc())) {
            zzR("Campaign received too late, ignoring", zzayVarZzb);
            return;
        }
        zzF("Received installation campaign", zzayVarZzb);
        zzcg zzcgVar = this.zzb;
        zzcgVar.zzV();
        n.b();
        SQLiteDatabase sQLiteDatabaseZzf = zzcgVar.zzf();
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {"cid", "tid", "adid", "hits_count", "params"};
                zzcgVar.zzw();
                int iIntValue = ((Integer) zzew.zzh.zzb()).intValue();
                String strValueOf = String.valueOf(iIntValue);
                String[] strArr2 = {"0"};
                cursorQuery = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.query("properties", strArr, "app_uid=?", strArr2, null, null, null, strValueOf) : SQLiteInstrumentation.query(sQLiteDatabaseZzf, "properties", strArr, "app_uid=?", strArr2, null, null, null, strValueOf);
                ArrayList arrayList = new ArrayList();
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        boolean z = cursorQuery.getInt(2) != 0;
                        long j2 = cursorQuery.getInt(3);
                        Map mapZzl = zzcgVar.zzl(cursorQuery.getString(4));
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            zzcgVar.zzS("Read property with empty client id or tracker id", string, string2);
                        } else {
                            arrayList.add(new zzbz(0L, string, string2, z, j2, mapZzl));
                        }
                    } while (cursorQuery.moveToNext());
                }
                if (arrayList.size() >= iIntValue) {
                    zzcgVar.zzQ("Sending hits to too many properties. Campaign report might be incorrect");
                }
                cursorQuery.close();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzai((zzbz) it.next(), zzayVarZzb);
                }
            } catch (SQLiteException e2) {
                zzcgVar.zzJ("Error loading hits from the database", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}

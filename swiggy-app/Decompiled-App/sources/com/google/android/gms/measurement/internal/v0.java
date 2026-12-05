package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzhg;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzlk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends p3 implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.g f21672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.g f21673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.g f21674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.g f21675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.collection.g f21676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.collection.g f21677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final coil.memory.d f21678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f21679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.collection.g f21680m;
    public final androidx.collection.g n;
    public final androidx.collection.g o;

    public v0(u3 u3Var) {
        super(u3Var);
        this.f21672e = new androidx.collection.g(0);
        this.f21673f = new androidx.collection.g(0);
        this.f21674g = new androidx.collection.g(0);
        this.f21675h = new androidx.collection.g(0);
        this.f21676i = new androidx.collection.g(0);
        this.f21680m = new androidx.collection.g(0);
        this.n = new androidx.collection.g(0);
        this.o = new androidx.collection.g(0);
        this.f21677j = new androidx.collection.g(0);
        this.f21678k = new coil.memory.d(this);
        this.f21679l = new g(this, 3);
    }

    public static androidx.collection.g D(zzfx.zzd zzdVar) {
        androidx.collection.g gVar = new androidx.collection.g(0);
        if (zzdVar != null) {
            for (zzfx.zzh zzhVar : zzdVar.zzn()) {
                gVar.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return gVar;
    }

    public static zzjc$zza G(zzfx.zza.zze zzeVar) {
        int i2 = y0.b[zzeVar.ordinal()];
        if (i2 == 1) {
            return zzjc$zza.AD_STORAGE;
        }
        if (i2 == 2) {
            return zzjc$zza.ANALYTICS_STORAGE;
        }
        if (i2 == 3) {
            return zzjc$zza.AD_USER_DATA;
        }
        if (i2 != 4) {
            return null;
        }
        return zzjc$zza.AD_PERSONALIZATION;
    }

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        return false;
    }

    public final long C(String str) {
        String strA = a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException e2) {
            zzj().f21446j.a(h0.z(str), "Unable to parse timezone offset. appId", e2);
            return 0L;
        }
    }

    public final zzfx.zzd E(String str, byte[] bArr) {
        if (bArr == null) {
            return zzfx.zzd.zzg();
        }
        try {
            zzfx.zzd zzdVar = (zzfx.zzd) ((zzlc) ((zzfx.zzd.zza) x3.J(zzfx.zzd.zze(), bArr)).zzai());
            zzj().o.a(zzdVar.zzs() ? Long.valueOf(zzdVar.zzc()) : null, "Parsed config. version, gmp_app_id", zzdVar.zzq() ? zzdVar.zzi() : null);
            return zzdVar;
        } catch (zzlk e2) {
            zzj().f21446j.a(h0.z(str), "Unable to merge remote config. appId", e2);
            return zzfx.zzd.zzg();
        } catch (RuntimeException e3) {
            zzj().f21446j.a(h0.z(str), "Unable to merge remote config. appId", e3);
            return zzfx.zzd.zzg();
        }
    }

    public final zzjb F(String str, zzjc$zza zzjc_zza) {
        v();
        U(str);
        zzfx.zza zzaVarL = L(str);
        if (zzaVarL == null) {
            return zzjb.UNINITIALIZED;
        }
        for (zzfx.zza.zzb zzbVar : zzaVarL.zzf()) {
            if (G(zzbVar.zzc()) == zzjc_zza) {
                int i2 = y0.f21723c[zzbVar.zzb().ordinal()];
                if (i2 != 1) {
                    return i2 != 2 ? zzjb.UNINITIALIZED : zzjb.GRANTED;
                }
                return zzjb.DENIED;
            }
        }
        return zzjb.UNINITIALIZED;
    }

    public final void H(String str, zzfx.zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        androidx.collection.g gVar = new androidx.collection.g(0);
        androidx.collection.g gVar2 = new androidx.collection.g(0);
        androidx.collection.g gVar3 = new androidx.collection.g(0);
        if (zzaVar != null) {
            Iterator<zzfx.zzb> it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().zzb());
            }
            for (int i2 = 0; i2 < zzaVar.zza(); i2++) {
                zzfx.zzc.zza zzaVarZzcd = zzaVar.zza(i2).zzcd();
                if (zzaVarZzcd.zzb().isEmpty()) {
                    zzj().f21446j.b("EventConfig contained null event name");
                } else {
                    String strZzb = zzaVarZzcd.zzb();
                    String strH = s1.h(zzaVarZzcd.zzb());
                    if (!TextUtils.isEmpty(strH)) {
                        zzaVarZzcd = zzaVarZzcd.zza(strH);
                        zzaVar.zza(i2, zzaVarZzcd);
                    }
                    if (zzaVarZzcd.zze() && zzaVarZzcd.zzc()) {
                        gVar.put(strZzb, Boolean.TRUE);
                    }
                    if (zzaVarZzcd.zzf() && zzaVarZzcd.zzd()) {
                        gVar2.put(zzaVarZzcd.zzb(), Boolean.TRUE);
                    }
                    if (zzaVarZzcd.zzg()) {
                        if (zzaVarZzcd.zza() < 2 || zzaVarZzcd.zza() > 65535) {
                            zzj().f21446j.a(zzaVarZzcd.zzb(), "Invalid sampling rate. Event name, sample rate", Integer.valueOf(zzaVarZzcd.zza()));
                        } else {
                            gVar3.put(zzaVarZzcd.zzb(), Integer.valueOf(zzaVarZzcd.zza()));
                        }
                    }
                }
            }
        }
        this.f21673f.put(str, hashSet);
        this.f21674g.put(str, gVar);
        this.f21675h.put(str, gVar2);
        this.f21677j.put(str, gVar3);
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
    public final void I(String str, zzfx.zzd zzdVar) {
        int iZza = zzdVar.zza();
        coil.memory.d dVar = this.f21678k;
        if (iZza == 0) {
            dVar.remove(str);
            return;
        }
        zzj().o.c("EES programs found", Integer.valueOf(zzdVar.zza()));
        int i2 = 0;
        zzhg.zzc zzcVar = zzdVar.zzm().get(0);
        try {
            zzb zzbVar = new zzb();
            w0 w0Var = new w0(i2);
            w0Var.b = this;
            w0Var.f21695c = str;
            zzbVar.zza("internal.remoteConfig", w0Var);
            w0 w0Var2 = new w0(2);
            w0Var2.b = this;
            w0Var2.f21695c = str;
            zzbVar.zza("internal.appMetadata", w0Var2);
            x0 x0Var = new x0();
            x0Var.b = this;
            zzbVar.zza("internal.logger", x0Var);
            zzbVar.zza(zzcVar);
            dVar.put(str, zzbVar);
            zzj().o.a(str, "EES program loaded for appId, activities", Integer.valueOf(zzcVar.zza().zza()));
            Iterator<zzhg.zzb> it = zzcVar.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().o.c("EES program activity", it.next().zzb());
            }
        } catch (zzc unused) {
            zzj().f21443g.c("Failed to load EES program. appId", str);
        }
    }

    public final boolean J(String str, String str2, String str3, byte[] bArr) {
        byte[] bArrZzca;
        boolean z;
        boolean z2;
        z();
        v();
        com.google.android.gms.common.internal.c0.f(str);
        zzfx.zzd.zza zzaVarZzcd = E(str, bArr).zzcd();
        int i2 = 0;
        if (zzaVarZzcd == null) {
            return false;
        }
        H(str, zzaVarZzcd);
        I(str, (zzfx.zzd) ((zzlc) zzaVarZzcd.zzai()));
        zzfx.zzd zzdVar = (zzfx.zzd) ((zzlc) zzaVarZzcd.zzai());
        androidx.collection.g gVar = this.f21676i;
        gVar.put(str, zzdVar);
        this.f21680m.put(str, zzaVarZzcd.zzc());
        this.n.put(str, str2);
        this.o.put(str, str3);
        this.f21672e.put(str, D((zzfx.zzd) ((zzlc) zzaVarZzcd.zzai())));
        i iVarX = x();
        ArrayList<zzfn.zza> arrayList = new ArrayList(zzaVarZzcd.zzd());
        int i3 = 0;
        while (i3 < arrayList.size()) {
            zzfn.zza.C0030zza c0030zzaZzcd = ((zzfn.zza) arrayList.get(i3)).zzcd();
            if (c0030zzaZzcd.zza() != 0) {
                for (int i4 = i2; i4 < c0030zzaZzcd.zza(); i4++) {
                    zzfn.zzb.zza zzaVarZzcd2 = c0030zzaZzcd.zza(i4).zzcd();
                    zzfn.zzb.zza zzaVar = (zzfn.zzb.zza) ((zzlc.zzb) zzaVarZzcd2.clone());
                    String strH = s1.h(zzaVarZzcd2.zzb());
                    if (strH != null) {
                        zzaVar.zza(strH);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z3 = z2;
                    for (int i5 = 0; i5 < zzaVarZzcd2.zza(); i5++) {
                        zzfn.zzc zzcVarZza = zzaVarZzcd2.zza(i5);
                        String strD = s1.d(zzcVarZza.zze(), r1.f21599a, r1.b);
                        if (strD != null) {
                            zzaVar.zza(i5, (zzfn.zzc) ((zzlc) zzcVarZza.zzcd().zza(strD).zzai()));
                            z3 = true;
                        }
                    }
                    if (z3) {
                        zzfn.zza.C0030zza c0030zzaZza = c0030zzaZzcd.zza(i4, zzaVar);
                        arrayList.set(i3, (zzfn.zza) ((zzlc) c0030zzaZza.zzai()));
                        c0030zzaZzcd = c0030zzaZza;
                    }
                }
            }
            if (c0030zzaZzcd.zzb() != 0) {
                for (int i6 = 0; i6 < c0030zzaZzcd.zzb(); i6++) {
                    zzfn.zze zzeVarZzb = c0030zzaZzcd.zzb(i6);
                    String strD2 = s1.d(zzeVarZzb.zze(), u1.f21651a, u1.b);
                    if (strD2 != null) {
                        zzfn.zza.C0030zza c0030zzaZza2 = c0030zzaZzcd.zza(i6, zzeVarZzb.zzcd().zza(strD2));
                        arrayList.set(i3, (zzfn.zza) ((zzlc) c0030zzaZza2.zzai()));
                        c0030zzaZzcd = c0030zzaZza2;
                    }
                }
            }
            i3++;
            i2 = 0;
        }
        iVarX.z();
        iVarX.v();
        com.google.android.gms.common.internal.c0.f(str);
        SQLiteDatabase sQLiteDatabaseD = iVarX.D();
        sQLiteDatabaseD.beginTransaction();
        try {
            iVarX.z();
            iVarX.v();
            com.google.android.gms.common.internal.c0.f(str);
            SQLiteDatabase sQLiteDatabaseD2 = iVarX.D();
            String[] strArr = {str};
            if (sQLiteDatabaseD2 == null) {
                sQLiteDatabaseD2.delete("property_filters", "app_id=?", strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD2, "property_filters", "app_id=?", strArr);
            }
            String[] strArr2 = {str};
            if (sQLiteDatabaseD2 == null) {
                sQLiteDatabaseD2.delete("event_filters", "app_id=?", strArr2);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD2, "event_filters", "app_id=?", strArr2);
            }
            for (zzfn.zza zzaVar2 : arrayList) {
                iVarX.z();
                iVarX.v();
                com.google.android.gms.common.internal.c0.f(str);
                com.google.android.gms.common.internal.c0.i(zzaVar2);
                if (zzaVar2.zzg()) {
                    int iZza = zzaVar2.zza();
                    Iterator<zzfn.zzb> it = zzaVar2.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zzl()) {
                                iVarX.zzj().f21446j.a(h0.z(str), "Event filter with no ID. Audience definition ignored. appId, audienceId", Integer.valueOf(iZza));
                                break;
                            }
                        } else {
                            Iterator<zzfn.zze> it2 = zzaVar2.zzf().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator<zzfn.zzb> it3 = zzaVar2.zze().iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        if (!iVarX.f0(str, iZza, it3.next())) {
                                            z = false;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzfn.zze> it4 = zzaVar2.zzf().iterator();
                                        while (it4.hasNext()) {
                                            if (!iVarX.g0(str, iZza, it4.next())) {
                                                z = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        iVarX.z();
                                        iVarX.v();
                                        com.google.android.gms.common.internal.c0.f(str);
                                        SQLiteDatabase sQLiteDatabaseD3 = iVarX.D();
                                        String[] strArr3 = {str, String.valueOf(iZza)};
                                        if (sQLiteDatabaseD3 == null) {
                                            sQLiteDatabaseD3.delete("property_filters", "app_id=? and audience_id=?", strArr3);
                                        } else {
                                            SQLiteInstrumentation.delete(sQLiteDatabaseD3, "property_filters", "app_id=? and audience_id=?", strArr3);
                                        }
                                        String[] strArr4 = {str, String.valueOf(iZza)};
                                        if (sQLiteDatabaseD3 != null) {
                                            SQLiteInstrumentation.delete(sQLiteDatabaseD3, "event_filters", "app_id=? and audience_id=?", strArr4);
                                            break;
                                        }
                                        sQLiteDatabaseD3.delete("event_filters", "app_id=? and audience_id=?", strArr4);
                                        break;
                                    }
                                    break;
                                }
                                if (!it2.next().zzi()) {
                                    iVarX.zzj().f21446j.a(h0.z(str), "Property filter with no ID. Audience definition ignored. appId, audienceId", Integer.valueOf(iZza));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    iVarX.zzj().f21446j.c("Audience with no ID. appId", h0.z(str));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (zzfn.zza zzaVar3 : arrayList) {
                arrayList2.add(zzaVar3.zzg() ? Integer.valueOf(zzaVar3.zza()) : null);
            }
            iVarX.n0(str, arrayList2);
            sQLiteDatabaseD.setTransactionSuccessful();
            sQLiteDatabaseD.endTransaction();
            try {
                zzaVarZzcd.zzb();
                bArrZzca = ((zzfx.zzd) ((zzlc) zzaVarZzcd.zzai())).zzca();
            } catch (RuntimeException e2) {
                zzj().f21446j.a(h0.z(str), "Unable to serialize reduced-size config. Storing full config instead. appId", e2);
                bArrZzca = bArr;
            }
            i iVarX2 = x();
            com.google.android.gms.common.internal.c0.f(str);
            iVarX2.v();
            iVarX2.z();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrZzca);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                SQLiteDatabase sQLiteDatabaseD4 = iVarX2.D();
                String[] strArr5 = {str};
                if ((sQLiteDatabaseD4 == null ? sQLiteDatabaseD4.update("apps", contentValues, "app_id = ?", strArr5) : SQLiteInstrumentation.update(sQLiteDatabaseD4, "apps", contentValues, "app_id = ?", strArr5)) == 0) {
                    iVarX2.zzj().f21443g.c("Failed to update remote config (got 0). appId", h0.z(str));
                }
            } catch (SQLiteException e3) {
                iVarX2.zzj().f21443g.a(h0.z(str), "Error storing remote config. appId", e3);
            }
            gVar.put(str, (zzfx.zzd) ((zzlc) zzaVarZzcd.zzai()));
            return true;
        } catch (Throwable th) {
            sQLiteDatabaseD.endTransaction();
            throw th;
        }
    }

    public final int K(String str, String str2) {
        Integer num;
        v();
        U(str);
        Map map = (Map) this.f21677j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final zzfx.zza L(String str) {
        v();
        U(str);
        zzfx.zzd zzdVarN = N(str);
        if (zzdVarN == null || !zzdVarN.zzp()) {
            return null;
        }
        return zzdVarN.zzd();
    }

    public final zzjc$zza M(String str, zzjc$zza zzjc_zza) {
        v();
        U(str);
        zzfx.zza zzaVarL = L(str);
        if (zzaVarL == null) {
            return null;
        }
        for (zzfx.zza.zzc zzcVar : zzaVarL.zze()) {
            if (zzjc_zza == G(zzcVar.zzc())) {
                return G(zzcVar.zzb());
            }
        }
        return null;
    }

    public final zzfx.zzd N(String str) {
        z();
        v();
        com.google.android.gms.common.internal.c0.f(str);
        U(str);
        return (zzfx.zzd) this.f21676i.get(str);
    }

    public final boolean O(String str, zzjc$zza zzjc_zza) {
        v();
        U(str);
        zzfx.zza zzaVarL = L(str);
        if (zzaVarL == null) {
            return false;
        }
        for (zzfx.zza.zzb zzbVar : zzaVarL.zzd()) {
            if (zzjc_zza == G(zzbVar.zzc())) {
                return zzbVar.zzb() == zzfx.zza.zzd.GRANTED;
            }
        }
        return false;
    }

    public final boolean P(String str, String str2) {
        Boolean bool;
        v();
        U(str);
        if ("ecommerce_purchase".equals(str2) || FirebaseAnalytics.Event.PURCHASE.equals(str2) || FirebaseAnalytics.Event.REFUND.equals(str2)) {
            return true;
        }
        Map map = (Map) this.f21675h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean Q(String str, String str2) {
        Boolean bool;
        v();
        U(str);
        if ("1".equals(a(str, "measurement.upload.blacklist_internal")) && a4.B0(str2)) {
            return true;
        }
        if ("1".equals(a(str, "measurement.upload.blacklist_public")) && a4.D0(str2)) {
            return true;
        }
        Map map = (Map) this.f21674g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String R(String str) {
        v();
        U(str);
        return (String) this.f21680m.get(str);
    }

    public final boolean S(String str) {
        v();
        U(str);
        androidx.collection.g gVar = this.f21673f;
        return gVar.get(str) != null && ((Set) gVar.get(str)).contains("app_instance_id");
    }

    public final boolean T(String str) {
        v();
        U(str);
        androidx.collection.g gVar = this.f21673f;
        if (gVar.get(str) != null) {
            return ((Set) gVar.get(str)).contains("os_version") || ((Set) gVar.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x0125  */
    /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
    public final void U(String str) {
        Throwable th;
        Cursor cursorQuery;
        org.jose4j.jwa.e eVar;
        androidx.collection.g gVar;
        androidx.collection.g gVar2;
        androidx.collection.g gVar3;
        androidx.collection.g gVar4;
        z();
        v();
        com.google.android.gms.common.internal.c0.f(str);
        androidx.collection.g gVar5 = this.f21676i;
        if (gVar5.get(str) == null) {
            i iVarX = x();
            com.google.android.gms.common.internal.c0.f(str);
            iVarX.v();
            iVarX.z();
            Cursor cursor = null;
            try {
                SQLiteDatabase sQLiteDatabaseD = iVarX.D();
                String[] strArr = {"remote_config", "config_last_modified_time", "e_tag"};
                String[] strArr2 = {str};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("apps", strArr, "app_id=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "apps", strArr, "app_id=?", strArr2, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                iVarX.zzj().f21443g.c("Got multiple records for app config, expected one. appId", h0.z(str));
                            }
                            if (blob == null) {
                                cursorQuery.close();
                            } else {
                                eVar = new org.jose4j.jwa.e(12, blob, string, string2);
                                cursorQuery.close();
                            }
                            gVar = this.o;
                            gVar2 = this.n;
                            gVar3 = this.f21680m;
                            gVar4 = this.f21672e;
                            if (eVar == null) {
                                zzfx.zzd.zza zzaVarZzcd = E(str, (byte[]) eVar.b).zzcd();
                                H(str, zzaVarZzcd);
                                gVar4.put(str, D((zzfx.zzd) ((zzlc) zzaVarZzcd.zzai())));
                                gVar5.put(str, (zzfx.zzd) ((zzlc) zzaVarZzcd.zzai()));
                                I(str, (zzfx.zzd) ((zzlc) zzaVarZzcd.zzai()));
                                gVar3.put(str, zzaVarZzcd.zzc());
                                gVar2.put(str, (String) eVar.f90186c);
                                gVar.put(str, (String) eVar.f90187d);
                                return;
                            }
                            gVar4.put(str, null);
                            this.f21674g.put(str, null);
                            this.f21673f.put(str, null);
                            this.f21675h.put(str, null);
                            gVar5.put(str, null);
                            gVar3.put(str, null);
                            gVar2.put(str, null);
                            gVar.put(str, null);
                            this.f21677j.put(str, null);
                        }
                        cursorQuery.close();
                    } catch (SQLiteException e2) {
                        e = e2;
                        iVarX.zzj().f21443g.a(h0.z(str), "Error querying remote config. appId", e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            eVar = null;
            gVar = this.o;
            gVar2 = this.n;
            gVar3 = this.f21680m;
            gVar4 = this.f21672e;
            if (eVar == null) {
                zzfx.zzd.zza zzaVarZzcd2 = E(str, (byte[]) eVar.b).zzcd();
                H(str, zzaVarZzcd2);
                gVar4.put(str, D((zzfx.zzd) ((zzlc) zzaVarZzcd2.zzai())));
                gVar5.put(str, (zzfx.zzd) ((zzlc) zzaVarZzcd2.zzai()));
                I(str, (zzfx.zzd) ((zzlc) zzaVarZzcd2.zzai()));
                gVar3.put(str, zzaVarZzcd2.zzc());
                gVar2.put(str, (String) eVar.f90186c);
                gVar.put(str, (String) eVar.f90187d);
                return;
            }
            gVar4.put(str, null);
            this.f21674g.put(str, null);
            this.f21673f.put(str, null);
            this.f21675h.put(str, null);
            gVar5.put(str, null);
            gVar3.put(str, null);
            gVar2.put(str, null);
            gVar.put(str, null);
            this.f21677j.put(str, null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.h
    public final String a(String str, String str2) {
        v();
        U(str);
        Map map = (Map) this.f21672e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }
}

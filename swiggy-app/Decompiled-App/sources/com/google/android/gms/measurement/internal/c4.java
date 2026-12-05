package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzqb;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 extends p3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashSet f21367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.g f21368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f21369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Long f21370i;

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        return false;
    }

    public final d4 C(Integer num) {
        if (this.f21368g.containsKey(num)) {
            return (d4) this.f21368g.get(num);
        }
        d4 d4Var = new d4(this, this.f21366e);
        this.f21368g.put(num, d4Var);
        return d4Var;
    }

    public final ArrayList D(String str, List list, List list2, Long l2, Long l3) {
        return E(str, list, list2, l2, l3, false);
    }

    /* JADX WARN: Code duplicated, block: B:267:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList E(String str, List list, List list2, Long l2, Long l3, boolean z) throws Throwable {
        boolean z2;
        ?? r13;
        Cursor cursorQuery;
        Map map;
        Map map2;
        Map map3;
        List list3;
        boolean z3;
        ?? r14;
        Cursor cursorRawQuery;
        Map map4;
        Map map5;
        Iterator it;
        Cursor cursor;
        Cursor cursorQuery2;
        f1 f1Var = (f1) this.b;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(list);
        com.google.android.gms.common.internal.c0.i(list2);
        this.f21366e = str;
        this.f21367f = new HashSet();
        int i2 = 0;
        this.f21368g = new androidx.collection.g(0);
        this.f21369h = l2;
        this.f21370i = l3;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((zzgn.zzf) it2.next()).zzg())) {
                z2 = true;
                break;
            }
        }
        boolean z4 = zzqb.zza() && f1Var.f21416g.I(this.f21366e, t.n0);
        boolean z5 = zzqb.zza() && f1Var.f21416g.I(this.f21366e, t.m0);
        if (z2) {
            i iVarX = x();
            String str2 = this.f21366e;
            iVarX.z();
            iVarX.v();
            com.google.android.gms.common.internal.c0.f(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseD = iVarX.D();
                String[] strArr = {str2};
                if (sQLiteDatabaseD == null) {
                    sQLiteDatabaseD.update("events", contentValues, "app_id = ?", strArr);
                } else {
                    SQLiteInstrumentation.update(sQLiteDatabaseD, "events", contentValues, "app_id = ?", strArr);
                }
            } catch (SQLiteException e2) {
                iVarX.zzj().f21443g.a(h0.z(str2), "Error resetting session-scoped event counts. appId", e2);
            }
        }
        Map map6 = Collections.EMPTY_MAP;
        if (z5 && z4) {
            i iVarX2 = x();
            String str3 = this.f21366e;
            com.google.android.gms.common.internal.c0.f(str3);
            androidx.collection.g gVar = new androidx.collection.g(0);
            SQLiteDatabase sQLiteDatabaseD2 = iVarX2.D();
            try {
                String[] strArr2 = {"audience_id", "data"};
                String[] strArr3 = {str3};
                cursorQuery2 = sQLiteDatabaseD2 == null ? sQLiteDatabaseD2.query("event_filters", strArr2, "app_id=?", strArr3, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD2, "event_filters", strArr2, "app_id=?", strArr3, null, null, null);
                try {
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    zzfn.zzb zzbVar = (zzfn.zzb) ((zzlc) ((zzfn.zzb.zza) x3.J(zzfn.zzb.zzc(), cursorQuery2.getBlob(1))).zzai());
                                    if (zzbVar.zzk()) {
                                        int i3 = cursorQuery2.getInt(i2);
                                        List arrayList = (List) gVar.get(Integer.valueOf(i3));
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            gVar.put(Integer.valueOf(i3), arrayList);
                                        }
                                        arrayList.add(zzbVar);
                                    }
                                } catch (IOException e3) {
                                    iVarX2.zzj().f21443g.a(h0.z(str3), "Failed to merge filter. appId", e3);
                                }
                                try {
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                    }
                                    z2 = z2;
                                    i2 = 0;
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    iVarX2.zzj().f21443g.a(h0.z(str3), "Database error querying filters. appId", e);
                                    map6 = Collections.EMPTY_MAP;
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                }
                            }
                            cursorQuery2.close();
                            map6 = gVar;
                        } else {
                            cursorQuery2.close();
                            z2 = z2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e5) {
                    e = e5;
                    z2 = z2;
                }
            } catch (SQLiteException e6) {
                e = e6;
                z2 = z2;
                cursorQuery2 = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } else {
            z2 = z2;
        }
        Map map7 = map6;
        i iVarX3 = x();
        String str4 = this.f21366e;
        iVarX3.z();
        iVarX3.v();
        com.google.android.gms.common.internal.c0.f(str4);
        SQLiteDatabase sQLiteDatabaseD3 = iVarX3.D();
        try {
            try {
                String[] strArr4 = {"audience_id", "current_results"};
                String[] strArr5 = {str4};
                cursorQuery = sQLiteDatabaseD3 == null ? sQLiteDatabaseD3.query("audience_filter_values", strArr4, "app_id=?", strArr5, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD3, "audience_filter_values", strArr4, "app_id=?", strArr5, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i4 = 0;
                        androidx.collection.g gVar2 = new androidx.collection.g(0);
                        while (true) {
                            int i5 = cursorQuery.getInt(i4);
                            try {
                                gVar2.put(Integer.valueOf(i5), (zzgn.zzm) ((zzlc) ((zzgn.zzm.zza) x3.J(zzgn.zzm.zze(), cursorQuery.getBlob(1))).zzai()));
                            } catch (IOException e7) {
                                iVarX3.zzj().f21443g.d("Failed to merge filter results. appId, audienceId, error", h0.z(str4), Integer.valueOf(i5), e7);
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                iVarX3 = iVarX3;
                                i4 = 0;
                            } catch (SQLiteException e8) {
                                e = e8;
                                iVarX3.zzj().f21443g.a(h0.z(str4), "Database error querying filter results. appId", e);
                                map = Collections.EMPTY_MAP;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = map;
                            }
                        }
                        cursorQuery.close();
                        map2 = gVar2;
                    } else {
                        map = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map2 = map;
                    }
                } catch (SQLiteException e9) {
                    e = e9;
                    iVarX3 = iVarX3;
                }
            } catch (Throwable th3) {
                th = th3;
                r13 = "audience_id";
                if (r13 != 0) {
                    r13.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e = e10;
            iVarX3 = iVarX3;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            r13 = 0;
            if (r13 != 0) {
                r13.close();
            }
            throw th;
        }
        if (!map2.isEmpty()) {
            HashSet<Integer> hashSet = new HashSet(map2.keySet());
            if (z2) {
                String str5 = this.f21366e;
                i iVarX4 = x();
                String str6 = this.f21366e;
                iVarX4.z();
                iVarX4.v();
                com.google.android.gms.common.internal.c0.f(str6);
                androidx.collection.g gVar3 = new androidx.collection.g(0);
                SQLiteDatabase sQLiteDatabaseD4 = iVarX4.D();
                try {
                    try {
                        String[] strArr6 = {str6, str6};
                        cursorRawQuery = sQLiteDatabaseD4 == null ? sQLiteDatabaseD4.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr6) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD4, "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", strArr6);
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    int i6 = cursorRawQuery.getInt(0);
                                    List arrayList2 = (List) gVar3.get(Integer.valueOf(i6));
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        gVar3.put(Integer.valueOf(i6), arrayList2);
                                    }
                                    arrayList2.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                } while (cursorRawQuery.moveToNext());
                                cursorRawQuery.close();
                                map4 = gVar3;
                            } else {
                                Map map8 = Collections.EMPTY_MAP;
                                cursorRawQuery.close();
                                map4 = map8;
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            iVarX4.zzj().f21443g.a(h0.z(str6), "Database error querying scoped filters. appId", e);
                            Map map9 = Collections.EMPTY_MAP;
                            map4 = map9;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                map4 = map9;
                            }
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        cursorRawQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        r14 = 0;
                        if (r14 != 0) {
                            r14.close();
                        }
                        throw th;
                    }
                    com.google.android.gms.common.internal.c0.f(str5);
                    androidx.collection.g gVar4 = new androidx.collection.g(0);
                    if (!map2.isEmpty()) {
                        Iterator it3 = map2.keySet().iterator();
                        while (it3.hasNext()) {
                            Integer num = (Integer) it3.next();
                            num.getClass();
                            zzgn.zzm zzmVar = (zzgn.zzm) map2.get(num);
                            List list4 = (List) map4.get(num);
                            if (list4 == null || list4.isEmpty()) {
                                map5 = map4;
                                it = it3;
                                gVar4.put(num, zzmVar);
                                map4 = map5;
                                it3 = it;
                            } else {
                                Map map10 = map4;
                                List listQ = w().Q(zzmVar.zzi(), list4);
                                if (listQ.isEmpty()) {
                                    map4 = map10;
                                } else {
                                    zzgn.zzm.zza zzaVarZzb = zzmVar.zzcd().zzb().zzb(listQ);
                                    zzaVarZzb.zzd().zzd(w().Q(zzmVar.zzk(), list4));
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator<zzgn.zze> it4 = zzmVar.zzh().iterator();
                                    while (it4.hasNext()) {
                                        Iterator it5 = it3;
                                        zzgn.zze next = it4.next();
                                        Iterator<zzgn.zze> it6 = it4;
                                        if (!list4.contains(Integer.valueOf(next.zza()))) {
                                            arrayList3.add(next);
                                        }
                                        it3 = it5;
                                        it4 = it6;
                                    }
                                    it = it3;
                                    zzaVarZzb.zza().zza(arrayList3);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (zzgn.zzn zznVar : zzmVar.zzj()) {
                                        if (!list4.contains(Integer.valueOf(zznVar.zzb()))) {
                                            arrayList4.add(zznVar);
                                        }
                                    }
                                    zzaVarZzb.zzc().zzc(arrayList4);
                                    gVar4.put(num, (zzgn.zzm) ((zzlc) zzaVarZzb.zzai()));
                                    map5 = map10;
                                    map4 = map5;
                                    it3 = it;
                                }
                            }
                        }
                    }
                    map3 = gVar4;
                } catch (Throwable th6) {
                    th = th6;
                    r14 = hashSet;
                }
            } else {
                map3 = map2;
            }
            for (Integer num2 : hashSet) {
                num2.getClass();
                zzgn.zzm zzmVar2 = (zzgn.zzm) map3.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                androidx.collection.g gVar5 = new androidx.collection.g(0);
                if (zzmVar2 != null && zzmVar2.zza() != 0) {
                    for (zzgn.zze zzeVar : zzmVar2.zzh()) {
                        if (zzeVar.zzf()) {
                            gVar5.put(Integer.valueOf(zzeVar.zza()), zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                        } else {
                            zzmVar2 = zzmVar2;
                        }
                        zzmVar2 = zzmVar2;
                        map3 = map3;
                    }
                }
                Map map11 = map3;
                zzgn.zzm zzmVar3 = zzmVar2;
                androidx.collection.g gVar6 = new androidx.collection.g(0);
                if (zzmVar3 != null && zzmVar3.zzc() != 0) {
                    Iterator<zzgn.zzn> it7 = zzmVar3.zzj().iterator();
                    while (it7.hasNext()) {
                        zzgn.zzn next2 = it7.next();
                        if (next2.zzf() && next2.zza() > 0) {
                            gVar6.put(Integer.valueOf(next2.zzb()), Long.valueOf(next2.zza(next2.zza() - 1)));
                        }
                        it7 = it7;
                        z4 = z4;
                    }
                }
                boolean z6 = z4;
                if (zzmVar3 != null) {
                    int i7 = 0;
                    while (i7 < (zzmVar3.zzd() << 6)) {
                        if (x3.d0(i7, zzmVar3.zzk())) {
                            z3 = z5;
                            zzj().o.a(num2, "Filter already evaluated. audience ID, filter ID", Integer.valueOf(i7));
                            bitSet2.set(i7);
                            if (x3.d0(i7, zzmVar3.zzi())) {
                                bitSet.set(i7);
                            }
                            i7++;
                            z5 = z3;
                        } else {
                            z3 = z5;
                        }
                        gVar5.remove(Integer.valueOf(i7));
                        i7++;
                        z5 = z3;
                    }
                }
                boolean z7 = z5;
                zzgn.zzm zzmVar4 = (zzgn.zzm) map2.get(num2);
                if (z7 && z6 && (list3 = (List) map7.get(num2)) != null && this.f21370i != null && this.f21369h != null) {
                    Iterator it8 = list3.iterator();
                    while (it8.hasNext()) {
                        zzfn.zzb zzbVar2 = (zzfn.zzb) it8.next();
                        int iZzb = zzbVar2.zzb();
                        Iterator it9 = it8;
                        long jLongValue = this.f21370i.longValue() / 1000;
                        if (zzbVar2.zzi()) {
                            jLongValue = this.f21369h.longValue() / 1000;
                        }
                        if (gVar5.containsKey(Integer.valueOf(iZzb))) {
                            gVar5.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (gVar6.containsKey(Integer.valueOf(iZzb))) {
                            gVar6.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        it8 = it9;
                    }
                }
                this.f21368g.put(num2, new d4(this, this.f21366e, zzmVar4, bitSet, bitSet2, gVar5, gVar6));
                z5 = z7;
                map3 = map11;
                z4 = z6;
            }
        }
        if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1)) {
            F(list, true);
            G(list2);
            return H();
        }
        F(list, z);
        if (z) {
            return new ArrayList();
        }
        G(list2);
        return H();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0210  */
    /* JADX WARN: Code duplicated, block: B:123:0x0278  */
    /* JADX WARN: Code duplicated, block: B:125:0x028e  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0309  */
    /* JADX WARN: Code duplicated, block: B:131:0x0314 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0329  */
    /* JADX WARN: Code duplicated, block: B:148:0x036f A[Catch: all -> 0x03f2, SQLiteException -> 0x03f5, TRY_ENTER, TRY_LEAVE, TryCatch #24 {SQLiteException -> 0x03f5, all -> 0x03f2, blocks: (B:138:0x0345, B:148:0x036f), top: B:452:0x0345 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x037a A[Catch: all -> 0x0383, SQLiteException -> 0x0387, TRY_LEAVE, TryCatch #15 {all -> 0x0383, blocks: (B:150:0x0374, B:152:0x037a, B:159:0x038c, B:160:0x0390, B:162:0x03a3, B:164:0x03b3, B:166:0x03ba, B:170:0x03c6, B:175:0x03e0, B:185:0x03fb, B:172:0x03cd, B:174:0x03d9), top: B:436:0x0374 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x038b A[LOOP:7: B:158:0x038b->B:178:0x03eb, LOOP_START, PHI: r4 r8
  0x038b: PHI (r4v52 com.google.android.gms.internal.measurement.zzgn$zzf) = 
  (r4v6 com.google.android.gms.internal.measurement.zzgn$zzf)
  (r4v55 com.google.android.gms.internal.measurement.zzgn$zzf)
 binds: [B:151:0x0378, B:178:0x03eb] A[DONT_GENERATE, DONT_INLINE]
  0x038b: PHI (r8v61 com.google.android.gms.measurement.internal.i) = (r8v54 com.google.android.gms.measurement.internal.i), (r8v63 com.google.android.gms.measurement.internal.i) binds: [B:151:0x0378, B:178:0x03eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x03b3 A[Catch: all -> 0x0383, SQLiteException -> 0x0387, TRY_LEAVE, TryCatch #15 {all -> 0x0383, blocks: (B:150:0x0374, B:152:0x037a, B:159:0x038c, B:160:0x0390, B:162:0x03a3, B:164:0x03b3, B:166:0x03ba, B:170:0x03c6, B:175:0x03e0, B:185:0x03fb, B:172:0x03cd, B:174:0x03d9), top: B:436:0x0374 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:178:0x03eb A[LOOP:7: B:158:0x038b->B:178:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x040e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0417  */
    /* JADX WARN: Code duplicated, block: B:192:0x041b  */
    /* JADX WARN: Code duplicated, block: B:196:0x042b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0459  */
    /* JADX WARN: Code duplicated, block: B:204:0x0480  */
    /* JADX WARN: Code duplicated, block: B:205:0x0482  */
    /* JADX WARN: Code duplicated, block: B:208:0x048e  */
    /* JADX WARN: Code duplicated, block: B:210:0x049a  */
    /* JADX WARN: Code duplicated, block: B:211:0x049c  */
    /* JADX WARN: Code duplicated, block: B:215:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:217:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:220:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:222:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:227:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:228:0x0511  */
    /* JADX WARN: Code duplicated, block: B:231:0x053f  */
    /* JADX WARN: Code duplicated, block: B:234:0x054b  */
    /* JADX WARN: Code duplicated, block: B:237:0x055b  */
    /* JADX WARN: Code duplicated, block: B:240:0x056e A[LOOP:3: B:238:0x0568->B:240:0x056e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:242:0x058c  */
    /* JADX WARN: Code duplicated, block: B:245:0x059b  */
    /* JADX WARN: Code duplicated, block: B:273:0x0607  */
    /* JADX WARN: Code duplicated, block: B:276:0x061a  */
    /* JADX WARN: Code duplicated, block: B:279:0x063c A[LOOP:4: B:274:0x0614->B:279:0x063c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x0658  */
    /* JADX WARN: Code duplicated, block: B:287:0x066e  */
    /* JADX WARN: Code duplicated, block: B:289:0x0678  */
    /* JADX WARN: Code duplicated, block: B:290:0x0683  */
    /* JADX WARN: Code duplicated, block: B:293:0x068a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0690  */
    /* JADX WARN: Code duplicated, block: B:297:0x069a  */
    /* JADX WARN: Code duplicated, block: B:298:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:300:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:302:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:308:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:313:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:317:0x071a  */
    /* JADX WARN: Code duplicated, block: B:322:0x0741  */
    /* JADX WARN: Code duplicated, block: B:328:0x075c  */
    /* JADX WARN: Code duplicated, block: B:332:0x076a  */
    /* JADX WARN: Code duplicated, block: B:337:0x078d  */
    /* JADX WARN: Code duplicated, block: B:343:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:348:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:350:0x07be  */
    /* JADX WARN: Code duplicated, block: B:351:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:353:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:355:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:357:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:364:0x0806  */
    /* JADX WARN: Code duplicated, block: B:367:0x080f  */
    /* JADX WARN: Code duplicated, block: B:371:0x084a A[EDGE_INSN: B:371:0x084a->B:374:0x087f BREAK  A[LOOP:4: B:274:0x0614->B:279:0x063c]] */
    /* JADX WARN: Code duplicated, block: B:372:0x0864  */
    /* JADX WARN: Code duplicated, block: B:401:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:403:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:404:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:407:0x08f8 A[LOOP:2: B:200:0x0453->B:407:0x08f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:412:0x0926  */
    /* JADX WARN: Code duplicated, block: B:446:0x07f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x035d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x0939 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x031d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x0917 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x090f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x0644 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x062a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x06ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x06da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x06d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x0668 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0728 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x05fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x0762 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x07b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x0774 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x05fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x07b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0707 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x076e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x0848 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x082f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0816 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x05fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x080c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0722 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x03e6 A[EDGE_INSN: B:500:0x03e6->B:177:0x03e6 BREAK  A[LOOP:7: B:158:0x038b->B:178:0x03eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x014c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.collection.z0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.collection.z0] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v71 */
    public final void F(List list, boolean z) throws Throwable {
        Iterable<? extends zzgn.zzh> iterable;
        zzgn.zzf zzfVar;
        i iVarX;
        String str;
        String strZzg;
        r rVarR0;
        r rVar;
        Cursor cursor;
        String strZzg2;
        Map map;
        zzgn.zzf zzfVar2;
        Iterator it;
        Integer num;
        Iterator it2;
        boolean z2;
        ?? r3;
        Map map2;
        ?? r19;
        Iterator it3;
        r rVar2;
        zzfn.zzb zzbVar;
        d dVar;
        String str2;
        int iZzb;
        ?? r110;
        d4 d4Var;
        boolean z3;
        boolean z4;
        long j2;
        zzfn.zzb zzbVar2;
        boolean z5;
        Integer numValueOf;
        HashSet hashSet;
        Iterator<zzfn.zzc> it4;
        androidx.collection.g gVar;
        Iterator<zzgn.zzh> it5;
        Iterator<zzfn.zzc> it6;
        Boolean bool;
        zzfn.zzc next;
        boolean z6;
        String strZze;
        Object obj;
        Boolean boolD;
        Boolean boolD2;
        String str3;
        zzfn.zzd zzdVarZzc;
        Iterator<zzfn.zzc> it7;
        androidx.collection.g gVar2;
        long j3;
        Boolean boolD3;
        zzgn.zzh next2;
        Double dValueOf;
        Long lValueOf;
        zzfn.zzc next3;
        Boolean boolD4;
        Integer numValueOf2;
        x3 x3VarW;
        StringBuilder sbY;
        int i2;
        String strN;
        Iterator<zzfn.zzc> it8;
        i iVarX2;
        String str4;
        androidx.collection.g gVar3;
        SQLiteDatabase sQLiteDatabaseD;
        Cursor cursor2;
        Cursor cursor3;
        String[] strArr;
        String[] strArr2;
        Cursor cursorQuery;
        int i3;
        List arrayList;
        Cursor cursor4;
        zzgn.zzf zzfVar3;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj2;
        Cursor cursor5;
        Iterable<? extends zzgn.zzh> iterable2;
        f1 f1Var = (f1) this.b;
        if (list.isEmpty()) {
            return;
        }
        boolean z7 = false;
        ?? gVar4 = new androidx.collection.g(0);
        Iterator it9 = list.iterator();
        zzgn.zzf zzfVar4 = null;
        Long l2 = null;
        long jLongValue = 0;
        while (it9.hasNext()) {
            zzgn.zzf zzfVar5 = (zzgn.zzf) it9.next();
            String str5 = this.f21366e;
            String strZzg3 = zzfVar5.zzg();
            List<zzgn.zzh> listZzh = zzfVar5.zzh();
            w();
            Long l3 = (Long) x3.f0(zzfVar5, "_eid");
            boolean z8 = l3 != null ? true : z7;
            if (z8 && strZzg3.equals("_ep")) {
                com.google.android.gms.common.internal.c0.i(l3);
                w();
                String str6 = (String) x3.f0(zzfVar5, "_en");
                if (TextUtils.isEmpty(str6)) {
                    zzj().f21444h.c("Extra parameter without an event name. eventId", l3);
                    it9 = it9;
                } else {
                    if (zzfVar4 == null || l2 == null || l3.longValue() != l2.longValue()) {
                        i iVarX3 = x();
                        iVarX3.v();
                        iVarX3.z();
                        try {
                            try {
                                SQLiteDatabase sQLiteDatabaseD2 = iVarX3.D();
                                it9 = it9;
                                try {
                                    String[] strArr3 = {str5, String.valueOf(l3)};
                                    cursorRawQuery = sQLiteDatabaseD2 == null ? sQLiteDatabaseD2.rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr3) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD2, "select main_event, children_to_process from main_event_params where app_id=? and event_id=?", strArr3);
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            cursor5 = cursorRawQuery;
                                            try {
                                                try {
                                                    try {
                                                        pairCreate = Pair.create((zzgn.zzf) ((zzlc) ((zzgn.zzf.zza) x3.J(zzgn.zzf.zze(), cursorRawQuery.getBlob(0))).zzai()), Long.valueOf(cursorRawQuery.getLong(1)));
                                                        cursor5.close();
                                                        zzfVar3 = zzfVar4;
                                                    } catch (SQLiteException e2) {
                                                        e = e2;
                                                        zzfVar3 = zzfVar4;
                                                        cursorRawQuery = cursor5;
                                                        iVarX3.zzj().f21443g.c("Error selecting main event", e);
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        pairCreate = null;
                                                    }
                                                } catch (IOException e3) {
                                                    zzfVar3 = zzfVar4;
                                                    try {
                                                        iVarX3.zzj().f21443g.d("Failed to merge main event. appId, eventId", h0.z(str5), l3, e3);
                                                        cursor5.close();
                                                    } catch (SQLiteException e4) {
                                                        e = e4;
                                                        cursorRawQuery = cursor5;
                                                        iVarX3.zzj().f21443g.c("Error selecting main event", e);
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                    }
                                                    pairCreate = null;
                                                }
                                                if (pairCreate != null || (obj2 = pairCreate.first) == null) {
                                                    zzj().f21444h.a(str6, "Extra parameter without existing main event. eventName, eventId", l3);
                                                    zzfVar4 = zzfVar3;
                                                } else {
                                                    zzfVar4 = (zzgn.zzf) obj2;
                                                    jLongValue = ((Long) pairCreate.second).longValue();
                                                    w();
                                                    l2 = (Long) x3.f0(zzfVar4, "_eid");
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor4 = cursor5;
                                                if (cursor4 != null) {
                                                    cursor4.close();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            try {
                                                try {
                                                    iVarX3.zzj().o.b("Main event not found");
                                                    cursorRawQuery.close();
                                                    zzfVar3 = zzfVar4;
                                                } catch (SQLiteException e5) {
                                                    e = e5;
                                                    zzfVar3 = zzfVar4;
                                                    iVarX3.zzj().f21443g.c("Error selecting main event", e);
                                                    if (cursorRawQuery != null) {
                                                        cursorRawQuery.close();
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor4 = cursorRawQuery;
                                                if (cursor4 != null) {
                                                    cursor4.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor5 = cursorRawQuery;
                                    }
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    zzfVar3 = zzfVar4;
                                    cursorRawQuery = null;
                                    iVarX3.zzj().f21443g.c("Error selecting main event", e);
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    pairCreate = null;
                                    if (pairCreate != null) {
                                    }
                                    zzj().f21444h.a(str6, "Extra parameter without existing main event. eventName, eventId", l3);
                                    zzfVar4 = zzfVar3;
                                    zzfVar = null;
                                    if (zzfVar != null) {
                                        iVarX = x();
                                        str = this.f21366e;
                                        strZzg = zzfVar.zzg();
                                        rVarR0 = iVarX.r0("events", str, zzfVar5.zzg());
                                        if (rVarR0 == null) {
                                            iVarX.zzj().f21446j.a(h0.z(str), "Event aggregate wasn't created during raw event logging. appId, event", ((f1) iVarX.b).f21422m.c(strZzg));
                                            rVar = new r(str, zzfVar5.zzg(), 1L, 1L, 1L, zzfVar5.zzd(), 0L, null, null, null, null);
                                        } else {
                                            rVar = new r(rVarR0.f21588a, rVarR0.b, rVarR0.f21589c + 1, rVarR0.f21590d + 1, rVarR0.f21591e + 1, rVarR0.f21592f, rVarR0.f21593g, rVarR0.f21594h, rVarR0.f21595i, rVarR0.f21596j, rVarR0.f21597k);
                                        }
                                        x().W("events", rVar);
                                        if (zzpd.zza()) {
                                            cursor = null;
                                            if (!f1Var.f21416g.I(null, t.b1)) {
                                            }
                                        } else {
                                            cursor = null;
                                        }
                                        strZzg2 = zzfVar.zzg();
                                        map = (Map) gVar4.get(strZzg2);
                                        if (map == null) {
                                            iVarX2 = x();
                                            str4 = this.f21366e;
                                            iVarX2.z();
                                            iVarX2.v();
                                            com.google.android.gms.common.internal.c0.f(str4);
                                            com.google.android.gms.common.internal.c0.f(strZzg2);
                                            gVar3 = new androidx.collection.g(0);
                                            sQLiteDatabaseD = iVarX2.D();
                                            try {
                                                strArr = new String[]{"audience_id", "data"};
                                                strArr2 = new String[]{str4, strZzg2};
                                                if (sQLiteDatabaseD == null) {
                                                    try {
                                                        cursorQuery = sQLiteDatabaseD.query("event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                                                    } catch (SQLiteException e8) {
                                                        e = e8;
                                                        zzfVar2 = zzfVar;
                                                        cursor3 = cursor;
                                                        iVarX2 = iVarX2;
                                                        iVarX2.zzj().f21443g.a(h0.z(str4), "Database error querying filters. appId", e);
                                                        map = Collections.EMPTY_MAP;
                                                        if (cursor3 != null) {
                                                            cursor3.close();
                                                        }
                                                        gVar4.put(strZzg2, map);
                                                        it = map.keySet().iterator();
                                                        while (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            num.intValue();
                                                            if (this.f21367f.contains(num)) {
                                                                zzj().o.c("Skipping failed audience ID", num);
                                                            } else {
                                                                it2 = ((List) map.get(num)).iterator();
                                                                z2 = true;
                                                                r3 = gVar4;
                                                                while (true) {
                                                                    if (!it2.hasNext()) {
                                                                        map2 = map;
                                                                        r19 = r3;
                                                                        it3 = it;
                                                                        rVar2 = rVar;
                                                                        zzfVar4 = zzfVar4;
                                                                        l2 = l2;
                                                                        break;
                                                                    }
                                                                    zzbVar = (zzfn.zzb) it2.next();
                                                                    str2 = this.f21366e;
                                                                    dVar = new d();
                                                                    dVar.f21371e = zzbVar;
                                                                    Long l4 = this.f21369h;
                                                                    map2 = map;
                                                                    Long l5 = this.f21370i;
                                                                    iZzb = zzbVar.zzb();
                                                                    r110 = r3;
                                                                    d4Var = (d4) this.f21368g.get(num);
                                                                    if (d4Var == null) {
                                                                        z3 = false;
                                                                    } else {
                                                                        z3 = d4Var.f21389d.get(iZzb);
                                                                    }
                                                                    if (zzqb.zza()) {
                                                                        z4 = z3;
                                                                        boolean z9 = f1Var.f21416g.I(str2, t.n0);
                                                                        it3 = it;
                                                                        if (zzbVar.zzj()) {
                                                                            j2 = rVar.f21591e;
                                                                        } else {
                                                                            j2 = rVar.f21589c;
                                                                        }
                                                                        boolean z10 = z9;
                                                                        rVar2 = rVar;
                                                                        if (zzj().D(2)) {
                                                                            j0 j0Var = zzj().o;
                                                                            if (zzbVar.zzl()) {
                                                                                numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                                            } else {
                                                                                numValueOf2 = null;
                                                                            }
                                                                            zzbVar2 = zzbVar;
                                                                            j0Var.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                                            j0 j0Var2 = zzj().o;
                                                                            x3VarW = w();
                                                                            sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                                            if (zzbVar2.zzl()) {
                                                                                i2 = 0;
                                                                                x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                                            } else {
                                                                                i2 = 0;
                                                                            }
                                                                            x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                                            strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                                            if (!strN.isEmpty()) {
                                                                                x3.a0(sbY, 0, "filter_type", strN);
                                                                            }
                                                                            if (zzbVar2.zzk()) {
                                                                                x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                                            }
                                                                            if (zzbVar2.zza() > 0) {
                                                                                sbY.append("  filters {\n");
                                                                                it8 = zzbVar2.zzg().iterator();
                                                                                while (it8.hasNext()) {
                                                                                    x3VarW.Y(sbY, 2, it8.next());
                                                                                }
                                                                            }
                                                                            z5 = true;
                                                                            x3.X(sbY, 1);
                                                                            sbY.append("}\n}\n");
                                                                            j0Var2.c("Filter definition", sbY.toString());
                                                                        } else {
                                                                            zzbVar2 = zzbVar;
                                                                            zzfVar4 = zzfVar4;
                                                                            l2 = l2;
                                                                            z5 = true;
                                                                        }
                                                                        if (!zzbVar2.zzl()) {
                                                                            j0 j0Var3 = zzj().f21446j;
                                                                            l0 l0VarZ = h0.z(str2);
                                                                            if (zzbVar2.zzl()) {
                                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                            } else {
                                                                                numValueOf = null;
                                                                            }
                                                                            j0Var3.a(l0VarZ, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                            z2 = false;
                                                                        } else {
                                                                            j0 j0Var4 = zzj().f21446j;
                                                                            l0 l0VarZ2 = h0.z(str2);
                                                                            if (zzbVar2.zzl()) {
                                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                            } else {
                                                                                numValueOf = null;
                                                                            }
                                                                            j0Var4.a(l0VarZ2, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                            z2 = false;
                                                                        }
                                                                        if (!z2) {
                                                                            this.f21367f.add(num);
                                                                            r19 = r110;
                                                                            break;
                                                                        }
                                                                        C(num).a(dVar);
                                                                        map = map2;
                                                                        r3 = r110;
                                                                        it = it3;
                                                                        rVar = rVar2;
                                                                        it2 = it2;
                                                                        zzfVar4 = zzfVar4;
                                                                        l2 = l2;
                                                                    } else {
                                                                        z4 = z3;
                                                                    }
                                                                    it3 = it;
                                                                    if (zzbVar.zzj()) {
                                                                        j2 = rVar.f21591e;
                                                                    } else {
                                                                        j2 = rVar.f21589c;
                                                                    }
                                                                    boolean z11 = z9;
                                                                    rVar2 = rVar;
                                                                    if (zzj().D(2)) {
                                                                        j0 j0Var5 = zzj().o;
                                                                        if (zzbVar.zzl()) {
                                                                            numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                                        } else {
                                                                            numValueOf2 = null;
                                                                        }
                                                                        zzbVar2 = zzbVar;
                                                                        j0Var5.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                                        j0 j0Var6 = zzj().o;
                                                                        x3VarW = w();
                                                                        sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                                        if (zzbVar2.zzl()) {
                                                                            i2 = 0;
                                                                            x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                                        } else {
                                                                            i2 = 0;
                                                                        }
                                                                        x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                                        strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                                        if (!strN.isEmpty()) {
                                                                            x3.a0(sbY, 0, "filter_type", strN);
                                                                        }
                                                                        if (zzbVar2.zzk()) {
                                                                            x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                                        }
                                                                        if (zzbVar2.zza() > 0) {
                                                                            sbY.append("  filters {\n");
                                                                            it8 = zzbVar2.zzg().iterator();
                                                                            while (it8.hasNext()) {
                                                                                x3VarW.Y(sbY, 2, it8.next());
                                                                            }
                                                                        }
                                                                        z5 = true;
                                                                        x3.X(sbY, 1);
                                                                        sbY.append("}\n}\n");
                                                                        j0Var6.c("Filter definition", sbY.toString());
                                                                    } else {
                                                                        zzbVar2 = zzbVar;
                                                                        zzfVar4 = zzfVar4;
                                                                        l2 = l2;
                                                                        z5 = true;
                                                                    }
                                                                    if (!zzbVar2.zzl()) {
                                                                        j0 j0Var7 = zzj().f21446j;
                                                                        l0 l0VarZ3 = h0.z(str2);
                                                                        if (zzbVar2.zzl()) {
                                                                            numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                        } else {
                                                                            numValueOf = null;
                                                                        }
                                                                        j0Var7.a(l0VarZ3, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                        z2 = false;
                                                                    } else {
                                                                        j0 j0Var8 = zzj().f21446j;
                                                                        l0 l0VarZ4 = h0.z(str2);
                                                                        if (zzbVar2.zzl()) {
                                                                            numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                        } else {
                                                                            numValueOf = null;
                                                                        }
                                                                        j0Var8.a(l0VarZ4, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                        z2 = false;
                                                                    }
                                                                    if (!z2) {
                                                                        this.f21367f.add(num);
                                                                        r19 = r110;
                                                                        break;
                                                                    }
                                                                    C(num).a(dVar);
                                                                    map = map2;
                                                                    r3 = r110;
                                                                    it = it3;
                                                                    rVar = rVar2;
                                                                    it2 = it2;
                                                                    zzfVar4 = zzfVar4;
                                                                    l2 = l2;
                                                                }
                                                                if (!z2) {
                                                                    this.f21367f.add(num);
                                                                }
                                                                map = map2;
                                                                gVar4 = r19;
                                                                it = it3;
                                                                rVar = rVar2;
                                                                zzfVar4 = zzfVar4;
                                                                l2 = l2;
                                                            }
                                                        }
                                                        z7 = false;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        cursor2 = cursor;
                                                        if (cursor2 != null) {
                                                            cursor2.close();
                                                        }
                                                        throw th;
                                                    }
                                                } else {
                                                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseD, "event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                                                }
                                                cursor3 = cursorQuery;
                                                try {
                                                    try {
                                                        if (cursor3.moveToFirst()) {
                                                            while (true) {
                                                                try {
                                                                    zzfn.zzb zzbVar3 = (zzfn.zzb) ((zzlc) ((zzfn.zzb.zza) x3.J(zzfn.zzb.zzc(), cursor3.getBlob(1))).zzai());
                                                                    i3 = cursor3.getInt(0);
                                                                    arrayList = (List) gVar3.get(Integer.valueOf(i3));
                                                                    if (arrayList == null) {
                                                                        arrayList = new ArrayList();
                                                                        zzfVar2 = zzfVar;
                                                                        try {
                                                                            gVar3.put(Integer.valueOf(i3), arrayList);
                                                                        } catch (SQLiteException e9) {
                                                                            e = e9;
                                                                            iVarX2 = iVarX2;
                                                                            iVarX2.zzj().f21443g.a(h0.z(str4), "Database error querying filters. appId", e);
                                                                            map = Collections.EMPTY_MAP;
                                                                            if (cursor3 != null) {
                                                                                cursor3.close();
                                                                            }
                                                                            gVar4.put(strZzg2, map);
                                                                            it = map.keySet().iterator();
                                                                            while (it.hasNext()) {
                                                                                num = (Integer) it.next();
                                                                                num.intValue();
                                                                                if (this.f21367f.contains(num)) {
                                                                                    zzj().o.c("Skipping failed audience ID", num);
                                                                                } else {
                                                                                    it2 = ((List) map.get(num)).iterator();
                                                                                    z2 = true;
                                                                                    r3 = gVar4;
                                                                                    while (true) {
                                                                                        if (!it2.hasNext()) {
                                                                                            map2 = map;
                                                                                            r19 = r3;
                                                                                            it3 = it;
                                                                                            rVar2 = rVar;
                                                                                            zzfVar4 = zzfVar4;
                                                                                            l2 = l2;
                                                                                            break;
                                                                                        }
                                                                                        zzbVar = (zzfn.zzb) it2.next();
                                                                                        str2 = this.f21366e;
                                                                                        dVar = new d();
                                                                                        dVar.f21371e = zzbVar;
                                                                                        Long l6 = this.f21369h;
                                                                                        map2 = map;
                                                                                        Long l7 = this.f21370i;
                                                                                        iZzb = zzbVar.zzb();
                                                                                        r110 = r3;
                                                                                        d4Var = (d4) this.f21368g.get(num);
                                                                                        if (d4Var == null) {
                                                                                            z3 = false;
                                                                                        } else {
                                                                                            z3 = d4Var.f21389d.get(iZzb);
                                                                                        }
                                                                                        if (zzqb.zza()) {
                                                                                            z4 = z3;
                                                                                            if (f1Var.f21416g.I(str2, t.n0)) {
                                                                                            }
                                                                                            it3 = it;
                                                                                            if (zzbVar.zzj()) {
                                                                                                j2 = rVar.f21591e;
                                                                                            } else {
                                                                                                j2 = rVar.f21589c;
                                                                                            }
                                                                                            boolean z12 = z9;
                                                                                            rVar2 = rVar;
                                                                                            if (zzj().D(2)) {
                                                                                                j0 j0Var9 = zzj().o;
                                                                                                if (zzbVar.zzl()) {
                                                                                                    numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                                                                } else {
                                                                                                    numValueOf2 = null;
                                                                                                }
                                                                                                zzbVar2 = zzbVar;
                                                                                                j0Var9.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                                                                j0 j0Var10 = zzj().o;
                                                                                                x3VarW = w();
                                                                                                sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                                                                if (zzbVar2.zzl()) {
                                                                                                    i2 = 0;
                                                                                                    x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                                                                } else {
                                                                                                    i2 = 0;
                                                                                                }
                                                                                                x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                                                                strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                                                                if (!strN.isEmpty()) {
                                                                                                    x3.a0(sbY, 0, "filter_type", strN);
                                                                                                }
                                                                                                if (zzbVar2.zzk()) {
                                                                                                    x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                                                                }
                                                                                                if (zzbVar2.zza() > 0) {
                                                                                                    sbY.append("  filters {\n");
                                                                                                    it8 = zzbVar2.zzg().iterator();
                                                                                                    while (it8.hasNext()) {
                                                                                                        x3VarW.Y(sbY, 2, it8.next());
                                                                                                    }
                                                                                                }
                                                                                                z5 = true;
                                                                                                x3.X(sbY, 1);
                                                                                                sbY.append("}\n}\n");
                                                                                                j0Var10.c("Filter definition", sbY.toString());
                                                                                            } else {
                                                                                                zzbVar2 = zzbVar;
                                                                                                zzfVar4 = zzfVar4;
                                                                                                l2 = l2;
                                                                                                z5 = true;
                                                                                            }
                                                                                            if (!zzbVar2.zzl()) {
                                                                                                j0 j0Var11 = zzj().f21446j;
                                                                                                l0 l0VarZ5 = h0.z(str2);
                                                                                                if (zzbVar2.zzl()) {
                                                                                                    numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                                                } else {
                                                                                                    numValueOf = null;
                                                                                                }
                                                                                                j0Var11.a(l0VarZ5, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                                                z2 = false;
                                                                                            } else {
                                                                                                j0 j0Var12 = zzj().f21446j;
                                                                                                l0 l0VarZ6 = h0.z(str2);
                                                                                                if (zzbVar2.zzl()) {
                                                                                                    numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                                                } else {
                                                                                                    numValueOf = null;
                                                                                                }
                                                                                                j0Var12.a(l0VarZ6, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                                                z2 = false;
                                                                                            }
                                                                                            if (!z2) {
                                                                                                this.f21367f.add(num);
                                                                                                r19 = r110;
                                                                                                break;
                                                                                            }
                                                                                            C(num).a(dVar);
                                                                                            map = map2;
                                                                                            r3 = r110;
                                                                                            it = it3;
                                                                                            rVar = rVar2;
                                                                                            it2 = it2;
                                                                                            zzfVar4 = zzfVar4;
                                                                                            l2 = l2;
                                                                                        } else {
                                                                                            z4 = z3;
                                                                                        }
                                                                                        it3 = it;
                                                                                        if (zzbVar.zzj()) {
                                                                                            j2 = rVar.f21591e;
                                                                                        } else {
                                                                                            j2 = rVar.f21589c;
                                                                                        }
                                                                                        boolean z13 = z9;
                                                                                        rVar2 = rVar;
                                                                                        if (zzj().D(2)) {
                                                                                            j0 j0Var13 = zzj().o;
                                                                                            if (zzbVar.zzl()) {
                                                                                                numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                                                            } else {
                                                                                                numValueOf2 = null;
                                                                                            }
                                                                                            zzbVar2 = zzbVar;
                                                                                            j0Var13.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                                                            j0 j0Var14 = zzj().o;
                                                                                            x3VarW = w();
                                                                                            sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                                                            if (zzbVar2.zzl()) {
                                                                                                i2 = 0;
                                                                                                x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                                                            } else {
                                                                                                i2 = 0;
                                                                                            }
                                                                                            x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                                                            strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                                                            if (!strN.isEmpty()) {
                                                                                                x3.a0(sbY, 0, "filter_type", strN);
                                                                                            }
                                                                                            if (zzbVar2.zzk()) {
                                                                                                x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                                                            }
                                                                                            if (zzbVar2.zza() > 0) {
                                                                                                sbY.append("  filters {\n");
                                                                                                it8 = zzbVar2.zzg().iterator();
                                                                                                while (it8.hasNext()) {
                                                                                                    x3VarW.Y(sbY, 2, it8.next());
                                                                                                }
                                                                                            }
                                                                                            z5 = true;
                                                                                            x3.X(sbY, 1);
                                                                                            sbY.append("}\n}\n");
                                                                                            j0Var14.c("Filter definition", sbY.toString());
                                                                                        } else {
                                                                                            zzbVar2 = zzbVar;
                                                                                            zzfVar4 = zzfVar4;
                                                                                            l2 = l2;
                                                                                            z5 = true;
                                                                                        }
                                                                                        if (!zzbVar2.zzl()) {
                                                                                            j0 j0Var15 = zzj().f21446j;
                                                                                            l0 l0VarZ7 = h0.z(str2);
                                                                                            if (zzbVar2.zzl()) {
                                                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                                            } else {
                                                                                                numValueOf = null;
                                                                                            }
                                                                                            j0Var15.a(l0VarZ7, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                                            z2 = false;
                                                                                        } else {
                                                                                            j0 j0Var16 = zzj().f21446j;
                                                                                            l0 l0VarZ8 = h0.z(str2);
                                                                                            if (zzbVar2.zzl()) {
                                                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                                                            } else {
                                                                                                numValueOf = null;
                                                                                            }
                                                                                            j0Var16.a(l0VarZ8, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                                                            z2 = false;
                                                                                        }
                                                                                        if (!z2) {
                                                                                            this.f21367f.add(num);
                                                                                            r19 = r110;
                                                                                            break;
                                                                                        }
                                                                                        C(num).a(dVar);
                                                                                        map = map2;
                                                                                        r3 = r110;
                                                                                        it = it3;
                                                                                        rVar = rVar2;
                                                                                        it2 = it2;
                                                                                        zzfVar4 = zzfVar4;
                                                                                        l2 = l2;
                                                                                    }
                                                                                    if (!z2) {
                                                                                        this.f21367f.add(num);
                                                                                    }
                                                                                    map = map2;
                                                                                    gVar4 = r19;
                                                                                    it = it3;
                                                                                    rVar = rVar2;
                                                                                    zzfVar4 = zzfVar4;
                                                                                    l2 = l2;
                                                                                }
                                                                            }
                                                                            z7 = false;
                                                                        }
                                                                    } else {
                                                                        zzfVar2 = zzfVar;
                                                                    }
                                                                    arrayList.add(zzbVar3);
                                                                } catch (IOException e10) {
                                                                    zzfVar2 = zzfVar;
                                                                    iVarX2.zzj().f21443g.a(h0.z(str4), "Failed to merge filter. appId", e10);
                                                                }
                                                                try {
                                                                    if (!cursor3.moveToNext()) {
                                                                        break;
                                                                    }
                                                                    iVarX2 = iVarX2;
                                                                    zzfVar = zzfVar2;
                                                                } catch (SQLiteException e11) {
                                                                    e = e11;
                                                                    iVarX2.zzj().f21443g.a(h0.z(str4), "Database error querying filters. appId", e);
                                                                    map = Collections.EMPTY_MAP;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                }
                                                            }
                                                            cursor3.close();
                                                            map = gVar3;
                                                        } else {
                                                            map = Collections.EMPTY_MAP;
                                                            cursor3.close();
                                                            zzfVar2 = zzfVar;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        cursor2 = cursor3;
                                                        if (cursor2 != null) {
                                                            cursor2.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (SQLiteException e12) {
                                                    e = e12;
                                                    zzfVar2 = zzfVar;
                                                }
                                            } catch (SQLiteException e13) {
                                                e = e13;
                                                zzfVar2 = zzfVar;
                                                iVarX2 = iVarX2;
                                                cursor3 = null;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                cursor2 = null;
                                            }
                                            gVar4.put(strZzg2, map);
                                        } else {
                                            zzfVar2 = zzfVar;
                                        }
                                        it = map.keySet().iterator();
                                        while (it.hasNext()) {
                                            num = (Integer) it.next();
                                            num.intValue();
                                            if (this.f21367f.contains(num)) {
                                                zzj().o.c("Skipping failed audience ID", num);
                                            } else {
                                                it2 = ((List) map.get(num)).iterator();
                                                z2 = true;
                                                r3 = gVar4;
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        map2 = map;
                                                        r19 = r3;
                                                        it3 = it;
                                                        rVar2 = rVar;
                                                        zzfVar4 = zzfVar4;
                                                        l2 = l2;
                                                        break;
                                                    }
                                                    zzbVar = (zzfn.zzb) it2.next();
                                                    str2 = this.f21366e;
                                                    dVar = new d();
                                                    dVar.f21371e = zzbVar;
                                                    Long l8 = this.f21369h;
                                                    map2 = map;
                                                    Long l9 = this.f21370i;
                                                    iZzb = zzbVar.zzb();
                                                    r110 = r3;
                                                    d4Var = (d4) this.f21368g.get(num);
                                                    if (d4Var == null) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = d4Var.f21389d.get(iZzb);
                                                    }
                                                    if (zzqb.zza()) {
                                                        z4 = z3;
                                                        if (f1Var.f21416g.I(str2, t.n0)) {
                                                        }
                                                        it3 = it;
                                                        if (zzbVar.zzj()) {
                                                            j2 = rVar.f21591e;
                                                        } else {
                                                            j2 = rVar.f21589c;
                                                        }
                                                        boolean z14 = z9;
                                                        rVar2 = rVar;
                                                        if (zzj().D(2)) {
                                                            j0 j0Var17 = zzj().o;
                                                            if (zzbVar.zzl()) {
                                                                numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                            } else {
                                                                numValueOf2 = null;
                                                            }
                                                            zzbVar2 = zzbVar;
                                                            j0Var17.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                            j0 j0Var18 = zzj().o;
                                                            x3VarW = w();
                                                            sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                            if (zzbVar2.zzl()) {
                                                                i2 = 0;
                                                                x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                            } else {
                                                                i2 = 0;
                                                            }
                                                            x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                            strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                            if (!strN.isEmpty()) {
                                                                x3.a0(sbY, 0, "filter_type", strN);
                                                            }
                                                            if (zzbVar2.zzk()) {
                                                                x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                            }
                                                            if (zzbVar2.zza() > 0) {
                                                                sbY.append("  filters {\n");
                                                                it8 = zzbVar2.zzg().iterator();
                                                                while (it8.hasNext()) {
                                                                    x3VarW.Y(sbY, 2, it8.next());
                                                                }
                                                            }
                                                            z5 = true;
                                                            x3.X(sbY, 1);
                                                            sbY.append("}\n}\n");
                                                            j0Var18.c("Filter definition", sbY.toString());
                                                        } else {
                                                            zzbVar2 = zzbVar;
                                                            zzfVar4 = zzfVar4;
                                                            l2 = l2;
                                                            z5 = true;
                                                        }
                                                        if (!zzbVar2.zzl()) {
                                                            j0 j0Var19 = zzj().f21446j;
                                                            l0 l0VarZ9 = h0.z(str2);
                                                            if (zzbVar2.zzl()) {
                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            j0Var19.a(l0VarZ9, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                            z2 = false;
                                                        } else {
                                                            j0 j0Var110 = zzj().f21446j;
                                                            l0 l0VarZ10 = h0.z(str2);
                                                            if (zzbVar2.zzl()) {
                                                                numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            j0Var110.a(l0VarZ10, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                            z2 = false;
                                                        }
                                                        if (!z2) {
                                                            this.f21367f.add(num);
                                                            r19 = r110;
                                                            break;
                                                        }
                                                        C(num).a(dVar);
                                                        map = map2;
                                                        r3 = r110;
                                                        it = it3;
                                                        rVar = rVar2;
                                                        it2 = it2;
                                                        zzfVar4 = zzfVar4;
                                                        l2 = l2;
                                                    } else {
                                                        z4 = z3;
                                                    }
                                                    it3 = it;
                                                    if (zzbVar.zzj()) {
                                                        j2 = rVar.f21591e;
                                                    } else {
                                                        j2 = rVar.f21589c;
                                                    }
                                                    boolean z15 = z9;
                                                    rVar2 = rVar;
                                                    if (zzj().D(2)) {
                                                        j0 j0Var111 = zzj().o;
                                                        if (zzbVar.zzl()) {
                                                            numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                                        } else {
                                                            numValueOf2 = null;
                                                        }
                                                        zzbVar2 = zzbVar;
                                                        j0Var111.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                                        j0 j0Var112 = zzj().o;
                                                        x3VarW = w();
                                                        sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                                        if (zzbVar2.zzl()) {
                                                            i2 = 0;
                                                            x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                                        strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                                        if (!strN.isEmpty()) {
                                                            x3.a0(sbY, 0, "filter_type", strN);
                                                        }
                                                        if (zzbVar2.zzk()) {
                                                            x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                                        }
                                                        if (zzbVar2.zza() > 0) {
                                                            sbY.append("  filters {\n");
                                                            it8 = zzbVar2.zzg().iterator();
                                                            while (it8.hasNext()) {
                                                                x3VarW.Y(sbY, 2, it8.next());
                                                            }
                                                        }
                                                        z5 = true;
                                                        x3.X(sbY, 1);
                                                        sbY.append("}\n}\n");
                                                        j0Var112.c("Filter definition", sbY.toString());
                                                    } else {
                                                        zzbVar2 = zzbVar;
                                                        zzfVar4 = zzfVar4;
                                                        l2 = l2;
                                                        z5 = true;
                                                    }
                                                    if (!zzbVar2.zzl()) {
                                                        j0 j0Var113 = zzj().f21446j;
                                                        l0 l0VarZ11 = h0.z(str2);
                                                        if (zzbVar2.zzl()) {
                                                            numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                        } else {
                                                            numValueOf = null;
                                                        }
                                                        j0Var113.a(l0VarZ11, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                        z2 = false;
                                                    } else {
                                                        j0 j0Var114 = zzj().f21446j;
                                                        l0 l0VarZ12 = h0.z(str2);
                                                        if (zzbVar2.zzl()) {
                                                            numValueOf = Integer.valueOf(zzbVar2.zzb());
                                                        } else {
                                                            numValueOf = null;
                                                        }
                                                        j0Var114.a(l0VarZ12, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                                        z2 = false;
                                                    }
                                                    if (!z2) {
                                                        this.f21367f.add(num);
                                                        r19 = r110;
                                                        break;
                                                    }
                                                    C(num).a(dVar);
                                                    map = map2;
                                                    r3 = r110;
                                                    it = it3;
                                                    rVar = rVar2;
                                                    it2 = it2;
                                                    zzfVar4 = zzfVar4;
                                                    l2 = l2;
                                                }
                                                if (!z2) {
                                                    this.f21367f.add(num);
                                                }
                                                map = map2;
                                                gVar4 = r19;
                                                it = it3;
                                                rVar = rVar2;
                                                zzfVar4 = zzfVar4;
                                                l2 = l2;
                                            }
                                        }
                                    }
                                    z7 = false;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursor4 = null;
                            }
                        } catch (SQLiteException e14) {
                            e = e14;
                            it9 = it9;
                        }
                        pairCreate = null;
                        if (pairCreate != null) {
                        }
                        zzj().f21444h.a(str6, "Extra parameter without existing main event. eventName, eventId", l3);
                        zzfVar4 = zzfVar3;
                    } else {
                        it9 = it9;
                    }
                    zzgn.zzf zzfVar6 = zzfVar4;
                    long j4 = jLongValue - 1;
                    if (j4 <= 0) {
                        i iVarX4 = x();
                        iVarX4.v();
                        iVarX4.zzj().o.c("Clearing complex main event info. appId", str5);
                        try {
                            SQLiteDatabase sQLiteDatabaseD3 = iVarX4.D();
                            String[] strArr4 = {str5};
                            if (sQLiteDatabaseD3 == null) {
                                sQLiteDatabaseD3.execSQL("delete from main_event_params where app_id=?", strArr4);
                            } else {
                                SQLiteInstrumentation.execSQL(sQLiteDatabaseD3, "delete from main_event_params where app_id=?", strArr4);
                            }
                        } catch (SQLiteException e15) {
                            iVarX4.zzj().f21443g.c("Error clearing complex main event", e15);
                        }
                    } else {
                        x().Z(str5, l3, j4, zzfVar6);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (zzgn.zzh zzhVar : zzfVar6.zzh()) {
                        w();
                        if (x3.I(zzfVar5, zzhVar.zzg()) == null) {
                            arrayList2.add(zzhVar);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        zzj().f21444h.c("No unique parameters in main event. eventName", str6);
                        iterable2 = listZzh;
                    } else {
                        arrayList2.addAll(listZzh);
                        iterable2 = arrayList2;
                    }
                    strZzg3 = str6;
                    zzfVar5 = zzfVar5;
                    jLongValue = j4;
                    zzfVar4 = zzfVar6;
                    iterable = iterable2;
                }
                zzfVar = null;
                if (zzfVar != null) {
                    iVarX = x();
                    str = this.f21366e;
                    strZzg = zzfVar.zzg();
                    rVarR0 = iVarX.r0("events", str, zzfVar5.zzg());
                    if (rVarR0 == null) {
                        iVarX.zzj().f21446j.a(h0.z(str), "Event aggregate wasn't created during raw event logging. appId, event", ((f1) iVarX.b).f21422m.c(strZzg));
                        rVar = new r(str, zzfVar5.zzg(), 1L, 1L, 1L, zzfVar5.zzd(), 0L, null, null, null, null);
                    } else {
                        rVar = new r(rVarR0.f21588a, rVarR0.b, rVarR0.f21589c + 1, rVarR0.f21590d + 1, rVarR0.f21591e + 1, rVarR0.f21592f, rVarR0.f21593g, rVarR0.f21594h, rVarR0.f21595i, rVarR0.f21596j, rVarR0.f21597k);
                    }
                    x().W("events", rVar);
                    if (zzpd.zza()) {
                        cursor = null;
                        if (!f1Var.f21416g.I(null, t.b1) && z) {
                            z7 = false;
                        }
                    } else {
                        cursor = null;
                    }
                    strZzg2 = zzfVar.zzg();
                    map = (Map) gVar4.get(strZzg2);
                    if (map == null) {
                        iVarX2 = x();
                        str4 = this.f21366e;
                        iVarX2.z();
                        iVarX2.v();
                        com.google.android.gms.common.internal.c0.f(str4);
                        com.google.android.gms.common.internal.c0.f(strZzg2);
                        gVar3 = new androidx.collection.g(0);
                        sQLiteDatabaseD = iVarX2.D();
                        strArr = new String[]{"audience_id", "data"};
                        strArr2 = new String[]{str4, strZzg2};
                        if (sQLiteDatabaseD == null) {
                            cursorQuery = sQLiteDatabaseD.query("event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                        } else {
                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseD, "event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                        }
                        cursor3 = cursorQuery;
                        if (cursor3.moveToFirst()) {
                            map = Collections.EMPTY_MAP;
                            cursor3.close();
                            zzfVar2 = zzfVar;
                        } else {
                            while (true) {
                                zzfn.zzb zzbVar4 = (zzfn.zzb) ((zzlc) ((zzfn.zzb.zza) x3.J(zzfn.zzb.zzc(), cursor3.getBlob(1))).zzai());
                                i3 = cursor3.getInt(0);
                                arrayList = (List) gVar3.get(Integer.valueOf(i3));
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    zzfVar2 = zzfVar;
                                    gVar3.put(Integer.valueOf(i3), arrayList);
                                } else {
                                    zzfVar2 = zzfVar;
                                }
                                arrayList.add(zzbVar4);
                                if (!cursor3.moveToNext()) {
                                    break;
                                    break;
                                } else {
                                    iVarX2 = iVarX2;
                                    zzfVar = zzfVar2;
                                }
                            }
                            cursor3.close();
                            map = gVar3;
                        }
                        gVar4.put(strZzg2, map);
                    } else {
                        zzfVar2 = zzfVar;
                    }
                    it = map.keySet().iterator();
                    while (it.hasNext()) {
                        num = (Integer) it.next();
                        num.intValue();
                        if (this.f21367f.contains(num)) {
                            zzj().o.c("Skipping failed audience ID", num);
                        } else {
                            it2 = ((List) map.get(num)).iterator();
                            z2 = true;
                            r3 = gVar4;
                            while (true) {
                                if (!it2.hasNext()) {
                                    map2 = map;
                                    r19 = r3;
                                    it3 = it;
                                    rVar2 = rVar;
                                    zzfVar4 = zzfVar4;
                                    l2 = l2;
                                    break;
                                }
                                zzbVar = (zzfn.zzb) it2.next();
                                str2 = this.f21366e;
                                dVar = new d();
                                dVar.f21371e = zzbVar;
                                Long l10 = this.f21369h;
                                map2 = map;
                                Long l11 = this.f21370i;
                                iZzb = zzbVar.zzb();
                                r110 = r3;
                                d4Var = (d4) this.f21368g.get(num);
                                if (d4Var == null) {
                                    z3 = false;
                                } else {
                                    z3 = d4Var.f21389d.get(iZzb);
                                }
                                if (zzqb.zza()) {
                                    z4 = z3;
                                    if (f1Var.f21416g.I(str2, t.n0)) {
                                    }
                                    it3 = it;
                                    if (zzbVar.zzj()) {
                                        j2 = rVar.f21591e;
                                    } else {
                                        j2 = rVar.f21589c;
                                    }
                                    boolean z16 = z9;
                                    rVar2 = rVar;
                                    if (zzj().D(2)) {
                                        j0 j0Var115 = zzj().o;
                                        if (zzbVar.zzl()) {
                                            numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        zzbVar2 = zzbVar;
                                        j0Var115.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                        j0 j0Var116 = zzj().o;
                                        x3VarW = w();
                                        sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                        if (zzbVar2.zzl()) {
                                            i2 = 0;
                                            x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                        } else {
                                            i2 = 0;
                                        }
                                        x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                        strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                        if (!strN.isEmpty()) {
                                            x3.a0(sbY, 0, "filter_type", strN);
                                        }
                                        if (zzbVar2.zzk()) {
                                            x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                        }
                                        if (zzbVar2.zza() > 0) {
                                            sbY.append("  filters {\n");
                                            it8 = zzbVar2.zzg().iterator();
                                            while (it8.hasNext()) {
                                                x3VarW.Y(sbY, 2, it8.next());
                                            }
                                        }
                                        z5 = true;
                                        x3.X(sbY, 1);
                                        sbY.append("}\n}\n");
                                        j0Var116.c("Filter definition", sbY.toString());
                                    } else {
                                        zzbVar2 = zzbVar;
                                        zzfVar4 = zzfVar4;
                                        l2 = l2;
                                        z5 = true;
                                    }
                                    if (!zzbVar2.zzl() && zzbVar2.zzb() <= 256) {
                                        boolean z17 = (zzbVar2.zzh() || zzbVar2.zzi() || zzbVar2.zzj()) ? z5 : false;
                                        if (!z4 || z17) {
                                            String strZzg4 = zzfVar2.zzg();
                                            if (!zzbVar2.zzk()) {
                                                hashSet = new HashSet();
                                                it4 = zzbVar2.zzg().iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        gVar = new androidx.collection.g(0);
                                                        it5 = zzfVar2.zzh().iterator();
                                                        while (true) {
                                                            if (it5.hasNext()) {
                                                                it6 = zzbVar2.zzg().iterator();
                                                                while (true) {
                                                                    if (it6.hasNext()) {
                                                                        bool = Boolean.TRUE;
                                                                        break;
                                                                    }
                                                                    next = it6.next();
                                                                    if (next.zzg()) {
                                                                        z6 = false;
                                                                    } else {
                                                                        z6 = false;
                                                                    }
                                                                    strZze = next.zze();
                                                                    if (strZze.isEmpty()) {
                                                                        zzj().f21446j.c("Event has empty param name. event", f1Var.f21422m.c(strZzg4));
                                                                    } else {
                                                                        obj = gVar.get(strZze);
                                                                        if (obj instanceof Long) {
                                                                            if (!next.zzh()) {
                                                                                boolD = c.d(new BigDecimal(((Long) obj).longValue()), next.zzc(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                                                                if (boolD == null) {
                                                                                    if (boolD.booleanValue() == z6) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No number filter for long param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                        } else if (obj instanceof Double) {
                                                                            if (!next.zzh()) {
                                                                                double dDoubleValue = ((Double) obj).doubleValue();
                                                                                boolD2 = c.d(new BigDecimal(dDoubleValue), next.zzc(), Math.ulp(dDoubleValue));
                                                                                if (boolD2 == null) {
                                                                                    if (boolD2.booleanValue() == z6) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No number filter for double param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                        } else if (obj instanceof String) {
                                                                            if (next.zzj()) {
                                                                                boolD3 = c.c((String) obj, next.zzd(), zzj());
                                                                                it7 = it6;
                                                                                gVar2 = gVar;
                                                                                j3 = 0;
                                                                            } else if (next.zzh()) {
                                                                                str3 = (String) obj;
                                                                                if (x3.g0(str3)) {
                                                                                    zzdVarZzc = next.zzc();
                                                                                    if (x3.g0(str3)) {
                                                                                        it7 = it6;
                                                                                        gVar2 = gVar;
                                                                                        j3 = 0;
                                                                                        boolD3 = c.d(new BigDecimal(str3), zzdVarZzc, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                                                                    } else {
                                                                                        it7 = it6;
                                                                                        gVar2 = gVar;
                                                                                        j3 = 0;
                                                                                        boolD3 = null;
                                                                                    }
                                                                                } else {
                                                                                    zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Invalid param value for number filter. event, param", f1Var.f21422m.f(strZze));
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No filter for String param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                            if (boolD3 == null) {
                                                                                if (boolD3.booleanValue() == z6) {
                                                                                    bool = Boolean.FALSE;
                                                                                    break;
                                                                                } else {
                                                                                    gVar = gVar2;
                                                                                    it6 = it7;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (obj == null) {
                                                                                zzj().o.a(f1Var.f21422m.c(strZzg4), "Missing param for filter. event, param", f1Var.f21422m.f(strZze));
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                            zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Unknown param type. event, param", f1Var.f21422m.f(strZze));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                next2 = it5.next();
                                                                if (!hashSet.contains(next2.zzg())) {
                                                                    if (next2.zzl()) {
                                                                        String strZzg5 = next2.zzg();
                                                                        if (next2.zzl()) {
                                                                            lValueOf = Long.valueOf(next2.zzd());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        gVar.put(strZzg5, lValueOf);
                                                                    } else if (next2.zzj()) {
                                                                        String strZzg6 = next2.zzg();
                                                                        if (next2.zzj()) {
                                                                            dValueOf = Double.valueOf(next2.zza());
                                                                        } else {
                                                                            dValueOf = null;
                                                                        }
                                                                        gVar.put(strZzg6, dValueOf);
                                                                    } else if (next2.zzn()) {
                                                                        gVar.put(next2.zzg(), next2.zzh());
                                                                    } else {
                                                                        zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Unknown value for param. event, param", f1Var.f21422m.f(next2.zzg()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        next3 = it4.next();
                                                        if (next3.zze().isEmpty()) {
                                                            zzj().f21446j.c("null or empty param name in filter. event", f1Var.f21422m.c(strZzg4));
                                                        } else {
                                                            hashSet.add(next3.zze());
                                                        }
                                                    }
                                                    bool = null;
                                                    break;
                                                }
                                            }
                                            try {
                                                boolD4 = c.d(new BigDecimal(j2), zzbVar2.zze(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                            } catch (NumberFormatException unused) {
                                                boolD4 = null;
                                            }
                                            if (boolD4 == null) {
                                                bool = null;
                                                break;
                                            }
                                            if (boolD4.booleanValue()) {
                                                hashSet = new HashSet();
                                                it4 = zzbVar2.zzg().iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        gVar = new androidx.collection.g(0);
                                                        it5 = zzfVar2.zzh().iterator();
                                                        while (true) {
                                                            if (it5.hasNext()) {
                                                                it6 = zzbVar2.zzg().iterator();
                                                                while (true) {
                                                                    if (it6.hasNext()) {
                                                                        bool = Boolean.TRUE;
                                                                        break;
                                                                    }
                                                                    next = it6.next();
                                                                    if (next.zzg() || !next.zzf()) {
                                                                        z6 = false;
                                                                    } else {
                                                                        z6 = true;
                                                                    }
                                                                    strZze = next.zze();
                                                                    if (strZze.isEmpty()) {
                                                                        zzj().f21446j.c("Event has empty param name. event", f1Var.f21422m.c(strZzg4));
                                                                    } else {
                                                                        obj = gVar.get(strZze);
                                                                        if (obj instanceof Long) {
                                                                            if (!next.zzh()) {
                                                                                try {
                                                                                    boolD = c.d(new BigDecimal(((Long) obj).longValue()), next.zzc(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                                                                } catch (NumberFormatException unused2) {
                                                                                    boolD = null;
                                                                                }
                                                                                if (boolD == null) {
                                                                                    if (boolD.booleanValue() == z6) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No number filter for long param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                        } else if (obj instanceof Double) {
                                                                            if (!next.zzh()) {
                                                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                                                try {
                                                                                    boolD2 = c.d(new BigDecimal(dDoubleValue2), next.zzc(), Math.ulp(dDoubleValue2));
                                                                                } catch (NumberFormatException unused3) {
                                                                                    boolD2 = null;
                                                                                }
                                                                                if (boolD2 == null) {
                                                                                    if (boolD2.booleanValue() == z6) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No number filter for double param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                        } else if (obj instanceof String) {
                                                                            if (next.zzj()) {
                                                                                boolD3 = c.c((String) obj, next.zzd(), zzj());
                                                                                it7 = it6;
                                                                                gVar2 = gVar;
                                                                                j3 = 0;
                                                                            } else if (next.zzh()) {
                                                                                str3 = (String) obj;
                                                                                if (x3.g0(str3)) {
                                                                                    zzdVarZzc = next.zzc();
                                                                                    if (x3.g0(str3)) {
                                                                                        it7 = it6;
                                                                                        gVar2 = gVar;
                                                                                        j3 = 0;
                                                                                        boolD3 = null;
                                                                                    } else {
                                                                                        try {
                                                                                            it7 = it6;
                                                                                            gVar2 = gVar;
                                                                                            j3 = 0;
                                                                                            try {
                                                                                                boolD3 = c.d(new BigDecimal(str3), zzdVarZzc, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                                                                            } catch (NumberFormatException unused4) {
                                                                                                boolD3 = null;
                                                                                            }
                                                                                        } catch (NumberFormatException unused5) {
                                                                                            it7 = it6;
                                                                                            gVar2 = gVar;
                                                                                            j3 = 0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Invalid param value for number filter. event, param", f1Var.f21422m.f(strZze));
                                                                                }
                                                                            } else {
                                                                                zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "No filter for String param. event, param", f1Var.f21422m.f(strZze));
                                                                            }
                                                                            if (boolD3 == null) {
                                                                                if (boolD3.booleanValue() == z6) {
                                                                                    bool = Boolean.FALSE;
                                                                                    break;
                                                                                } else {
                                                                                    gVar = gVar2;
                                                                                    it6 = it7;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (obj == null) {
                                                                                zzj().o.a(f1Var.f21422m.c(strZzg4), "Missing param for filter. event, param", f1Var.f21422m.f(strZze));
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                            zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Unknown param type. event, param", f1Var.f21422m.f(strZze));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                next2 = it5.next();
                                                                if (!hashSet.contains(next2.zzg())) {
                                                                    if (next2.zzl()) {
                                                                        String strZzg7 = next2.zzg();
                                                                        if (next2.zzl()) {
                                                                            lValueOf = Long.valueOf(next2.zzd());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        gVar.put(strZzg7, lValueOf);
                                                                    } else if (next2.zzj()) {
                                                                        String strZzg8 = next2.zzg();
                                                                        if (next2.zzj()) {
                                                                            dValueOf = Double.valueOf(next2.zza());
                                                                        } else {
                                                                            dValueOf = null;
                                                                        }
                                                                        gVar.put(strZzg8, dValueOf);
                                                                    } else if (next2.zzn()) {
                                                                        gVar.put(next2.zzg(), next2.zzh());
                                                                    } else {
                                                                        zzj().f21446j.a(f1Var.f21422m.c(strZzg4), "Unknown value for param. event, param", f1Var.f21422m.f(next2.zzg()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        next3 = it4.next();
                                                        if (next3.zze().isEmpty()) {
                                                            zzj().f21446j.c("null or empty param name in filter. event", f1Var.f21422m.c(strZzg4));
                                                        } else {
                                                            hashSet.add(next3.zze());
                                                        }
                                                    }
                                                    bool = null;
                                                    break;
                                                }
                                            }
                                            bool = Boolean.FALSE;
                                            zzj().o.c("Event filter result", bool == null ? "null" : bool);
                                            if (bool != null) {
                                                Boolean bool2 = Boolean.TRUE;
                                                dVar.f21357a = bool2;
                                                if (bool.booleanValue()) {
                                                    dVar.b = bool2;
                                                    if (z17 && zzfVar2.zzk()) {
                                                        Long lValueOf2 = Long.valueOf(zzfVar2.zzd());
                                                        if (zzbVar2.zzi()) {
                                                            if (!z16 || !zzbVar2.zzk()) {
                                                                l10 = lValueOf2;
                                                            }
                                                            dVar.f21359d = l10;
                                                        } else {
                                                            if (z16 && zzbVar2.zzk()) {
                                                                lValueOf2 = l11;
                                                            }
                                                            dVar.f21358c = lValueOf2;
                                                        }
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else {
                                            zzj().o.a(num, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", zzbVar2.zzl() ? Integer.valueOf(zzbVar2.zzb()) : null);
                                            z2 = z5;
                                        }
                                        if (!z2) {
                                            this.f21367f.add(num);
                                            r19 = r110;
                                            break;
                                        }
                                        C(num).a(dVar);
                                        map = map2;
                                        r3 = r110;
                                        it = it3;
                                        rVar = rVar2;
                                        it2 = it2;
                                        zzfVar4 = zzfVar4;
                                        l2 = l2;
                                    } else {
                                        j0 j0Var117 = zzj().f21446j;
                                        l0 l0VarZ13 = h0.z(str2);
                                        if (zzbVar2.zzl()) {
                                            numValueOf = Integer.valueOf(zzbVar2.zzb());
                                        } else {
                                            numValueOf = null;
                                        }
                                        j0Var117.a(l0VarZ13, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                    }
                                    z2 = false;
                                    if (!z2) {
                                        this.f21367f.add(num);
                                        r19 = r110;
                                        break;
                                    }
                                    C(num).a(dVar);
                                    map = map2;
                                    r3 = r110;
                                    it = it3;
                                    rVar = rVar2;
                                    it2 = it2;
                                    zzfVar4 = zzfVar4;
                                    l2 = l2;
                                } else {
                                    z4 = z3;
                                }
                                it3 = it;
                                if (zzbVar.zzj()) {
                                    j2 = rVar.f21591e;
                                } else {
                                    j2 = rVar.f21589c;
                                }
                                boolean z18 = z9;
                                rVar2 = rVar;
                                if (zzj().D(2)) {
                                    j0 j0Var118 = zzj().o;
                                    if (zzbVar.zzl()) {
                                        numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    zzbVar2 = zzbVar;
                                    j0Var118.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                    j0 j0Var119 = zzj().o;
                                    x3VarW = w();
                                    sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                    if (zzbVar2.zzl()) {
                                        i2 = 0;
                                        x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                    } else {
                                        i2 = 0;
                                    }
                                    x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                    strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                    if (!strN.isEmpty()) {
                                        x3.a0(sbY, 0, "filter_type", strN);
                                    }
                                    if (zzbVar2.zzk()) {
                                        x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                    }
                                    if (zzbVar2.zza() > 0) {
                                        sbY.append("  filters {\n");
                                        it8 = zzbVar2.zzg().iterator();
                                        while (it8.hasNext()) {
                                            x3VarW.Y(sbY, 2, it8.next());
                                        }
                                    }
                                    z5 = true;
                                    x3.X(sbY, 1);
                                    sbY.append("}\n}\n");
                                    j0Var119.c("Filter definition", sbY.toString());
                                } else {
                                    zzbVar2 = zzbVar;
                                    zzfVar4 = zzfVar4;
                                    l2 = l2;
                                    z5 = true;
                                }
                                if (!zzbVar2.zzl()) {
                                    j0 j0Var1110 = zzj().f21446j;
                                    l0 l0VarZ14 = h0.z(str2);
                                    if (zzbVar2.zzl()) {
                                        numValueOf = Integer.valueOf(zzbVar2.zzb());
                                    } else {
                                        numValueOf = null;
                                    }
                                    j0Var1110.a(l0VarZ14, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                    z2 = false;
                                } else {
                                    j0 j0Var1111 = zzj().f21446j;
                                    l0 l0VarZ15 = h0.z(str2);
                                    if (zzbVar2.zzl()) {
                                        numValueOf = Integer.valueOf(zzbVar2.zzb());
                                    } else {
                                        numValueOf = null;
                                    }
                                    j0Var1111.a(l0VarZ15, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                    z2 = false;
                                }
                                if (!z2) {
                                    this.f21367f.add(num);
                                    r19 = r110;
                                    break;
                                }
                                C(num).a(dVar);
                                map = map2;
                                r3 = r110;
                                it = it3;
                                rVar = rVar2;
                                it2 = it2;
                                zzfVar4 = zzfVar4;
                                l2 = l2;
                            }
                            if (!z2) {
                                this.f21367f.add(num);
                            }
                            map = map2;
                            gVar4 = r19;
                            it = it3;
                            rVar = rVar2;
                            zzfVar4 = zzfVar4;
                            l2 = l2;
                        }
                    }
                }
                z7 = false;
            } else {
                it9 = it9;
                zzgn.zzf zzfVar7 = zzfVar4;
                if (z8) {
                    w();
                    Serializable serializableF0 = x3.f0(zzfVar5, "_epc");
                    long jLongValue2 = ((Long) (serializableF0 != null ? serializableF0 : 0L)).longValue();
                    if (jLongValue2 <= 0) {
                        zzj().f21444h.c("Complex event with zero extra param count. eventName", strZzg3);
                        zzfVar5 = zzfVar5;
                    } else {
                        i iVarX5 = x();
                        com.google.android.gms.common.internal.c0.i(l3);
                        iVarX5.Z(str5, l3, jLongValue2, zzfVar5);
                        zzfVar5 = zzfVar5;
                    }
                    zzfVar4 = zzfVar5;
                    l2 = l3;
                    jLongValue = jLongValue2;
                } else {
                    zzfVar5 = zzfVar5;
                    zzfVar4 = zzfVar7;
                }
                iterable = listZzh;
            }
            zzfVar = (zzgn.zzf) ((zzlc) zzfVar5.zzcd().zza(strZzg3).zzd().zza(iterable).zzai());
            if (zzfVar != null) {
                iVarX = x();
                str = this.f21366e;
                strZzg = zzfVar.zzg();
                rVarR0 = iVarX.r0("events", str, zzfVar5.zzg());
                if (rVarR0 == null) {
                    iVarX.zzj().f21446j.a(h0.z(str), "Event aggregate wasn't created during raw event logging. appId, event", ((f1) iVarX.b).f21422m.c(strZzg));
                    rVar = new r(str, zzfVar5.zzg(), 1L, 1L, 1L, zzfVar5.zzd(), 0L, null, null, null, null);
                } else {
                    rVar = new r(rVarR0.f21588a, rVarR0.b, rVarR0.f21589c + 1, rVarR0.f21590d + 1, rVarR0.f21591e + 1, rVarR0.f21592f, rVarR0.f21593g, rVarR0.f21594h, rVarR0.f21595i, rVarR0.f21596j, rVarR0.f21597k);
                }
                x().W("events", rVar);
                if (zzpd.zza()) {
                    cursor = null;
                    if (!f1Var.f21416g.I(null, t.b1)) {
                    }
                } else {
                    cursor = null;
                }
                strZzg2 = zzfVar.zzg();
                map = (Map) gVar4.get(strZzg2);
                if (map == null) {
                    iVarX2 = x();
                    str4 = this.f21366e;
                    iVarX2.z();
                    iVarX2.v();
                    com.google.android.gms.common.internal.c0.f(str4);
                    com.google.android.gms.common.internal.c0.f(strZzg2);
                    gVar3 = new androidx.collection.g(0);
                    sQLiteDatabaseD = iVarX2.D();
                    strArr = new String[]{"audience_id", "data"};
                    strArr2 = new String[]{str4, strZzg2};
                    if (sQLiteDatabaseD == null) {
                        cursorQuery = sQLiteDatabaseD.query("event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                    } else {
                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseD, "event_filters", strArr, "app_id=? AND event_name=?", strArr2, null, null, null);
                    }
                    cursor3 = cursorQuery;
                    if (cursor3.moveToFirst()) {
                        map = Collections.EMPTY_MAP;
                        cursor3.close();
                        zzfVar2 = zzfVar;
                    } else {
                        while (true) {
                            zzfn.zzb zzbVar5 = (zzfn.zzb) ((zzlc) ((zzfn.zzb.zza) x3.J(zzfn.zzb.zzc(), cursor3.getBlob(1))).zzai());
                            i3 = cursor3.getInt(0);
                            arrayList = (List) gVar3.get(Integer.valueOf(i3));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                zzfVar2 = zzfVar;
                                gVar3.put(Integer.valueOf(i3), arrayList);
                            } else {
                                zzfVar2 = zzfVar;
                            }
                            arrayList.add(zzbVar5);
                            if (!cursor3.moveToNext()) {
                                break;
                                break;
                            } else {
                                iVarX2 = iVarX2;
                                zzfVar = zzfVar2;
                            }
                        }
                        cursor3.close();
                        map = gVar3;
                    }
                    gVar4.put(strZzg2, map);
                } else {
                    zzfVar2 = zzfVar;
                }
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    num = (Integer) it.next();
                    num.intValue();
                    if (this.f21367f.contains(num)) {
                        zzj().o.c("Skipping failed audience ID", num);
                    } else {
                        it2 = ((List) map.get(num)).iterator();
                        z2 = true;
                        r3 = gVar4;
                        while (true) {
                            if (!it2.hasNext()) {
                                map2 = map;
                                r19 = r3;
                                it3 = it;
                                rVar2 = rVar;
                                zzfVar4 = zzfVar4;
                                l2 = l2;
                                break;
                            }
                            zzbVar = (zzfn.zzb) it2.next();
                            str2 = this.f21366e;
                            dVar = new d();
                            dVar.f21371e = zzbVar;
                            Long l12 = this.f21369h;
                            map2 = map;
                            Long l13 = this.f21370i;
                            iZzb = zzbVar.zzb();
                            r110 = r3;
                            d4Var = (d4) this.f21368g.get(num);
                            if (d4Var == null) {
                                z3 = false;
                            } else {
                                z3 = d4Var.f21389d.get(iZzb);
                            }
                            if (zzqb.zza()) {
                                z4 = z3;
                                if (f1Var.f21416g.I(str2, t.n0)) {
                                }
                                it3 = it;
                                if (zzbVar.zzj()) {
                                    j2 = rVar.f21591e;
                                } else {
                                    j2 = rVar.f21589c;
                                }
                                boolean z19 = z9;
                                rVar2 = rVar;
                                if (zzj().D(2)) {
                                    j0 j0Var1112 = zzj().o;
                                    if (zzbVar.zzl()) {
                                        numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    zzbVar2 = zzbVar;
                                    j0Var1112.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                    j0 j0Var1113 = zzj().o;
                                    x3VarW = w();
                                    sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                    if (zzbVar2.zzl()) {
                                        i2 = 0;
                                        x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                    } else {
                                        i2 = 0;
                                    }
                                    x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                    strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                    if (!strN.isEmpty()) {
                                        x3.a0(sbY, 0, "filter_type", strN);
                                    }
                                    if (zzbVar2.zzk()) {
                                        x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                    }
                                    if (zzbVar2.zza() > 0) {
                                        sbY.append("  filters {\n");
                                        it8 = zzbVar2.zzg().iterator();
                                        while (it8.hasNext()) {
                                            x3VarW.Y(sbY, 2, it8.next());
                                        }
                                    }
                                    z5 = true;
                                    x3.X(sbY, 1);
                                    sbY.append("}\n}\n");
                                    j0Var1113.c("Filter definition", sbY.toString());
                                } else {
                                    zzbVar2 = zzbVar;
                                    zzfVar4 = zzfVar4;
                                    l2 = l2;
                                    z5 = true;
                                }
                                if (!zzbVar2.zzl()) {
                                    j0 j0Var1114 = zzj().f21446j;
                                    l0 l0VarZ16 = h0.z(str2);
                                    if (zzbVar2.zzl()) {
                                        numValueOf = Integer.valueOf(zzbVar2.zzb());
                                    } else {
                                        numValueOf = null;
                                    }
                                    j0Var1114.a(l0VarZ16, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                    z2 = false;
                                } else {
                                    j0 j0Var1115 = zzj().f21446j;
                                    l0 l0VarZ17 = h0.z(str2);
                                    if (zzbVar2.zzl()) {
                                        numValueOf = Integer.valueOf(zzbVar2.zzb());
                                    } else {
                                        numValueOf = null;
                                    }
                                    j0Var1115.a(l0VarZ17, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                    z2 = false;
                                }
                                if (!z2) {
                                    this.f21367f.add(num);
                                    r19 = r110;
                                    break;
                                }
                                C(num).a(dVar);
                                map = map2;
                                r3 = r110;
                                it = it3;
                                rVar = rVar2;
                                it2 = it2;
                                zzfVar4 = zzfVar4;
                                l2 = l2;
                            } else {
                                z4 = z3;
                            }
                            it3 = it;
                            if (zzbVar.zzj()) {
                                j2 = rVar.f21591e;
                            } else {
                                j2 = rVar.f21589c;
                            }
                            boolean z110 = z9;
                            rVar2 = rVar;
                            if (zzj().D(2)) {
                                j0 j0Var1116 = zzj().o;
                                if (zzbVar.zzl()) {
                                    numValueOf2 = Integer.valueOf(zzbVar.zzb());
                                } else {
                                    numValueOf2 = null;
                                }
                                zzbVar2 = zzbVar;
                                j0Var1116.d("Evaluating filter. audience, filter, event", num, numValueOf2, f1Var.f21422m.c(zzbVar2.zzf()));
                                j0 j0Var1117 = zzj().o;
                                x3VarW = w();
                                sbY = androidx.camera.camera2.internal.l.y("\nevent_filter {\n");
                                if (zzbVar2.zzl()) {
                                    i2 = 0;
                                    x3.a0(sbY, 0, "filter_id", Integer.valueOf(zzbVar2.zzb()));
                                } else {
                                    i2 = 0;
                                }
                                x3.a0(sbY, i2, "event_name", ((f1) x3VarW.b).f21422m.c(zzbVar2.zzf()));
                                strN = x3.N(zzbVar2.zzh(), zzbVar2.zzi(), zzbVar2.zzj());
                                if (!strN.isEmpty()) {
                                    x3.a0(sbY, 0, "filter_type", strN);
                                }
                                if (zzbVar2.zzk()) {
                                    x3.Z(sbY, 1, "event_count_filter", zzbVar2.zze());
                                }
                                if (zzbVar2.zza() > 0) {
                                    sbY.append("  filters {\n");
                                    it8 = zzbVar2.zzg().iterator();
                                    while (it8.hasNext()) {
                                        x3VarW.Y(sbY, 2, it8.next());
                                    }
                                }
                                z5 = true;
                                x3.X(sbY, 1);
                                sbY.append("}\n}\n");
                                j0Var1117.c("Filter definition", sbY.toString());
                            } else {
                                zzbVar2 = zzbVar;
                                zzfVar4 = zzfVar4;
                                l2 = l2;
                                z5 = true;
                            }
                            if (!zzbVar2.zzl()) {
                                j0 j0Var1118 = zzj().f21446j;
                                l0 l0VarZ18 = h0.z(str2);
                                if (zzbVar2.zzl()) {
                                    numValueOf = Integer.valueOf(zzbVar2.zzb());
                                } else {
                                    numValueOf = null;
                                }
                                j0Var1118.a(l0VarZ18, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                z2 = false;
                            } else {
                                j0 j0Var1119 = zzj().f21446j;
                                l0 l0VarZ19 = h0.z(str2);
                                if (zzbVar2.zzl()) {
                                    numValueOf = Integer.valueOf(zzbVar2.zzb());
                                } else {
                                    numValueOf = null;
                                }
                                j0Var1119.a(l0VarZ19, "Invalid event filter ID. appId, id", String.valueOf(numValueOf));
                                z2 = false;
                            }
                            if (!z2) {
                                this.f21367f.add(num);
                                r19 = r110;
                                break;
                            }
                            C(num).a(dVar);
                            map = map2;
                            r3 = r110;
                            it = it3;
                            rVar = rVar2;
                            it2 = it2;
                            zzfVar4 = zzfVar4;
                            l2 = l2;
                        }
                        if (!z2) {
                            this.f21367f.add(num);
                        }
                        map = map2;
                        gVar4 = r19;
                        it = it3;
                        rVar = rVar2;
                        zzfVar4 = zzfVar4;
                        l2 = l2;
                    }
                }
            }
            z7 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026b  */
    /* JADX WARN: Code duplicated, block: B:104:0x027f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x0302  */
    /* JADX WARN: Code duplicated, block: B:127:0x0308  */
    /* JADX WARN: Code duplicated, block: B:129:0x030e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0314  */
    /* JADX WARN: Code duplicated, block: B:132:0x032b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0335  */
    /* JADX WARN: Code duplicated, block: B:136:0x0343  */
    /* JADX WARN: Code duplicated, block: B:142:0x035b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0379  */
    /* JADX WARN: Code duplicated, block: B:144:0x0391  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:151:0x03be  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:160:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:163:0x03de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:178:0x040a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0412  */
    /* JADX WARN: Code duplicated, block: B:181:0x041c A[LOOP:3: B:54:0x0131->B:181:0x041c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0348 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0241  */
    public final void G(List list) throws Throwable {
        Map map;
        androidx.collection.g gVar;
        Iterator it;
        zzgn.zzo zzoVar;
        boolean z;
        boolean zZzf;
        boolean zZzh;
        boolean z2;
        zzfn.zzc zzcVarZzb;
        boolean z3;
        boolean zZzf2;
        androidx.collection.g gVar2;
        Boolean boolB;
        String strZzh;
        zzfn.zzd zzdVarZzc;
        Boolean boolD;
        Boolean boolD2;
        androidx.collection.g gVar3;
        androidx.collection.g gVar4;
        Object obj;
        long jZzd;
        androidx.collection.g gVar5;
        androidx.collection.g gVar6;
        Boolean boolD3;
        androidx.collection.g gVar7;
        androidx.collection.g gVar8;
        Cursor cursor;
        Cursor cursorQuery;
        f1 f1Var = (f1) this.b;
        if (list.isEmpty()) {
            return;
        }
        int i2 = 0;
        androidx.collection.g gVar9 = new androidx.collection.g(0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzgn.zzo zzoVar2 = (zzgn.zzo) it2.next();
            String strZzg = zzoVar2.zzg();
            Map map2 = (Map) gVar9.get(strZzg);
            boolean z4 = true;
            if (map2 == null) {
                i iVarX = x();
                String str = this.f21366e;
                iVarX.z();
                iVarX.v();
                com.google.android.gms.common.internal.c0.f(str);
                com.google.android.gms.common.internal.c0.f(strZzg);
                androidx.collection.g gVar10 = new androidx.collection.g(i2);
                SQLiteDatabase sQLiteDatabaseD = iVarX.D();
                try {
                    String[] strArr = {"audience_id", "data"};
                    String[] strArr2 = {str, strZzg};
                    cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("property_filters", strArr, "app_id=? AND property_name=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "property_filters", strArr, "app_id=? AND property_name=?", strArr2, null, null, null);
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    try {
                                        zzfn.zze zzeVar = (zzfn.zze) ((zzlc) ((zzfn.zze.zza) x3.J(zzfn.zze.zzc(), cursorQuery.getBlob(1))).zzai());
                                        int i3 = cursorQuery.getInt(i2);
                                        List arrayList = (List) gVar10.get(Integer.valueOf(i3));
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            gVar10.put(Integer.valueOf(i3), arrayList);
                                        }
                                        arrayList.add(zzeVar);
                                    } catch (IOException e2) {
                                        iVarX.zzj().f21443g.a(h0.z(str), "Failed to merge filter", e2);
                                    }
                                } while (cursorQuery.moveToNext());
                                cursorQuery.close();
                                map2 = gVar10;
                            } else {
                                map2 = Collections.EMPTY_MAP;
                                cursorQuery.close();
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            iVarX.zzj().f21443g.a(h0.z(str), "Database error querying filters. appId", e);
                            map2 = Collections.EMPTY_MAP;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
                gVar9.put(strZzg, map2);
            }
            Iterator it3 = map2.keySet().iterator();
            gVar9 = gVar9;
            while (it3.hasNext()) {
                Integer num = (Integer) it3.next();
                num.intValue();
                if (this.f21367f.contains(num)) {
                    zzj().o.c("Skipping failed audience ID", num);
                    break;
                }
                Iterator it4 = ((List) map2.get(num)).iterator();
                boolean z5 = z4;
                androidx.collection.g gVar11 = gVar9;
                while (true) {
                    if (!it4.hasNext()) {
                        map = map2;
                        gVar = gVar11;
                        it = it2;
                        zzoVar = zzoVar2;
                        it3 = it3;
                        break;
                    }
                    zzfn.zze zzeVar2 = (zzfn.zze) it4.next();
                    if (zzj().D(2)) {
                        zzj().o.d("Evaluating filter. audience, filter, property", num, zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null, f1Var.f21422m.g(zzeVar2.zze()));
                        j0 j0Var = zzj().o;
                        x3 x3VarW = w();
                        StringBuilder sbY = androidx.camera.camera2.internal.l.y("\nproperty_filter {\n");
                        if (zzeVar2.zzi()) {
                            x3.a0(sbY, i2, "filter_id", Integer.valueOf(zzeVar2.zza()));
                        }
                        x3.a0(sbY, i2, "property_name", ((f1) x3VarW.b).f21422m.g(zzeVar2.zze()));
                        String strN = x3.N(zzeVar2.zzf(), zzeVar2.zzg(), zzeVar2.zzh());
                        if (!strN.isEmpty()) {
                            x3.a0(sbY, 0, "filter_type", strN);
                        }
                        x3VarW.Y(sbY, 1, zzeVar2.zzb());
                        sbY.append("}\n");
                        j0Var.c("Filter definition", sbY.toString());
                    }
                    if (zzeVar2.zzi() && zzeVar2.zza() <= 256) {
                        String str2 = this.f21366e;
                        e eVar = new e();
                        eVar.f21394e = zzeVar2;
                        Long l2 = this.f21369h;
                        Long l3 = this.f21370i;
                        int iZza = zzeVar2.zza();
                        d4 d4Var = (d4) this.f21368g.get(num);
                        boolean z6 = d4Var == null ? false : d4Var.f21389d.get(iZza);
                        if (zzqb.zza()) {
                            map = map2;
                            z = f1Var.f21416g.I(str2, t.l0);
                            zZzf = zzeVar2.zzf();
                            boolean zZzg = zzeVar2.zzg();
                            zZzh = zzeVar2.zzh();
                            if (!zZzf || zZzg || zZzh) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z6 || z2) {
                                zzcVarZzb = zzeVar2.zzb();
                                z3 = z;
                                zZzf2 = zzcVarZzb.zzf();
                                it = it2;
                                zzoVar = zzoVar2;
                                if (!zzoVar2.zzk()) {
                                    gVar2 = gVar11;
                                    if (!zzoVar.zzi()) {
                                        if (!zzoVar.zzm()) {
                                            zzj().f21446j.c("User property has no value, property", f1Var.f21422m.g(zzoVar.zzg()));
                                            gVar5 = gVar2;
                                        } else if (zzcVarZzb.zzj()) {
                                            it3 = it3;
                                            z6 = z6;
                                            boolB = c.b(c.c(zzoVar.zzh(), zzcVarZzb.zzd(), zzj()), zZzf2);
                                            gVar4 = gVar2;
                                        } else if (!zzcVarZzb.zzh()) {
                                            zzj().f21446j.c("No string or number filter defined. property", f1Var.f21422m.g(zzoVar.zzg()));
                                            gVar6 = gVar2;
                                        } else if (x3.g0(zzoVar.zzh())) {
                                            strZzh = zzoVar.zzh();
                                            zzdVarZzc = zzcVarZzb.zzc();
                                            if (x3.g0(strZzh)) {
                                                try {
                                                    BigDecimal bigDecimal = new BigDecimal(strZzh);
                                                    it3 = it3;
                                                    z6 = z6;
                                                    try {
                                                        boolD = c.d(bigDecimal, zzdVarZzc, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                                    } catch (NumberFormatException unused) {
                                                        boolD = null;
                                                    }
                                                } catch (NumberFormatException unused2) {
                                                    it3 = it3;
                                                    z6 = z6;
                                                }
                                            } else {
                                                it3 = it3;
                                                z6 = z6;
                                                boolD = null;
                                            }
                                            boolB = c.b(boolD, zZzf2);
                                            gVar4 = gVar2;
                                        } else {
                                            zzj().f21446j.a(f1Var.f21422m.g(zzoVar.zzg()), "Invalid user property value for Numeric number filter. property, value", zzoVar.zzh());
                                            gVar5 = gVar2;
                                        }
                                        boolB = null;
                                        gVar4 = gVar5;
                                    } else if (zzcVarZzb.zzh()) {
                                        double dZza = zzoVar.zza();
                                        try {
                                            boolD2 = c.d(new BigDecimal(dZza), zzcVarZzb.zzc(), Math.ulp(dZza));
                                        } catch (NumberFormatException unused3) {
                                            boolD2 = null;
                                        }
                                        boolB = c.b(boolD2, zZzf2);
                                        gVar3 = gVar2;
                                        it3 = it3;
                                        z6 = z6;
                                        gVar4 = gVar3;
                                    } else {
                                        zzj().f21446j.c("No number filter for double property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                        gVar6 = gVar2;
                                    }
                                    gVar5 = gVar6;
                                    boolB = null;
                                    gVar4 = gVar5;
                                } else if (zzcVarZzb.zzh()) {
                                    gVar3 = gVar11;
                                    try {
                                        boolD3 = c.d(new BigDecimal(zzoVar.zzc()), zzcVarZzb.zzc(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                    } catch (NumberFormatException unused4) {
                                        boolD3 = null;
                                    }
                                    boolB = c.b(boolD3, zZzf2);
                                    it3 = it3;
                                    z6 = z6;
                                    gVar4 = gVar3;
                                } else {
                                    zzj().f21446j.c("No number filter for long property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                    gVar6 = gVar11;
                                    gVar5 = gVar6;
                                    boolB = null;
                                    gVar4 = gVar5;
                                }
                                j0 j0Var2 = zzj().o;
                                if (boolB == null) {
                                    obj = "null";
                                } else {
                                    obj = boolB;
                                }
                                j0Var2.c("Property filter result", obj);
                                if (boolB == null) {
                                    z5 = false;
                                    gVar7 = gVar4;
                                } else {
                                    eVar.f21357a = Boolean.TRUE;
                                    if (zZzh) {
                                        gVar8 = gVar4;
                                        if (boolB.booleanValue()) {
                                            if (z6 || zzeVar2.zzf()) {
                                                eVar.b = boolB;
                                            }
                                            gVar8 = gVar4;
                                            gVar8 = gVar4;
                                            if (boolB.booleanValue() && z2) {
                                                gVar8 = gVar4;
                                                if (zzoVar.zzl()) {
                                                    jZzd = zzoVar.zzd();
                                                    if (l2 != null) {
                                                        jZzd = l2.longValue();
                                                    }
                                                    if (z3 && zzeVar2.zzf() && !zzeVar2.zzg() && l3 != null) {
                                                        jZzd = l3.longValue();
                                                    }
                                                    if (zzeVar2.zzg()) {
                                                        eVar.f21359d = Long.valueOf(jZzd);
                                                        gVar8 = gVar4;
                                                    } else {
                                                        eVar.f21358c = Long.valueOf(jZzd);
                                                        gVar8 = gVar4;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (z6) {
                                            eVar.b = boolB;
                                        } else {
                                            eVar.b = boolB;
                                        }
                                        gVar8 = gVar4;
                                        gVar8 = gVar4;
                                        if (boolB.booleanValue()) {
                                            gVar8 = gVar4;
                                            if (zzoVar.zzl()) {
                                                jZzd = zzoVar.zzd();
                                                if (l2 != null) {
                                                    jZzd = l2.longValue();
                                                }
                                                if (z3) {
                                                    jZzd = l3.longValue();
                                                }
                                                if (zzeVar2.zzg()) {
                                                    eVar.f21359d = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                } else {
                                                    eVar.f21358c = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!z5) {
                                    this.f21367f.add(num);
                                    gVar = gVar7;
                                    break;
                                }
                                C(num).a(eVar);
                                it3 = it3;
                                map2 = map;
                                gVar11 = gVar7;
                                it2 = it;
                                zzoVar2 = zzoVar;
                                i2 = 0;
                            } else {
                                zzj().o.a(num, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null);
                                gVar8 = gVar11;
                                it = it2;
                                zzoVar = zzoVar2;
                                it3 = it3;
                            }
                            z5 = true;
                            gVar7 = gVar8;
                            if (!z5) {
                                this.f21367f.add(num);
                                gVar = gVar7;
                                break;
                            }
                            C(num).a(eVar);
                            it3 = it3;
                            map2 = map;
                            gVar11 = gVar7;
                            it2 = it;
                            zzoVar2 = zzoVar;
                            i2 = 0;
                        } else {
                            map = map2;
                        }
                        zZzf = zzeVar2.zzf();
                        boolean zZzg2 = zzeVar2.zzg();
                        zZzh = zzeVar2.zzh();
                        if (zZzf) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        if (z6) {
                            zzcVarZzb = zzeVar2.zzb();
                            z3 = z;
                            zZzf2 = zzcVarZzb.zzf();
                            it = it2;
                            zzoVar = zzoVar2;
                            if (!zzoVar2.zzk()) {
                                gVar2 = gVar11;
                                if (!zzoVar.zzi()) {
                                    if (!zzoVar.zzm()) {
                                        zzj().f21446j.c("User property has no value, property", f1Var.f21422m.g(zzoVar.zzg()));
                                        gVar5 = gVar2;
                                    } else if (zzcVarZzb.zzj()) {
                                        it3 = it3;
                                        z6 = z6;
                                        boolB = c.b(c.c(zzoVar.zzh(), zzcVarZzb.zzd(), zzj()), zZzf2);
                                        gVar4 = gVar2;
                                    } else if (!zzcVarZzb.zzh()) {
                                        zzj().f21446j.c("No string or number filter defined. property", f1Var.f21422m.g(zzoVar.zzg()));
                                        gVar6 = gVar2;
                                    } else if (x3.g0(zzoVar.zzh())) {
                                        strZzh = zzoVar.zzh();
                                        zzdVarZzc = zzcVarZzb.zzc();
                                        if (x3.g0(strZzh)) {
                                            it3 = it3;
                                            z6 = z6;
                                            boolD = null;
                                        } else {
                                            BigDecimal bigDecimal2 = new BigDecimal(strZzh);
                                            it3 = it3;
                                            z6 = z6;
                                            boolD = c.d(bigDecimal2, zzdVarZzc, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                        }
                                        boolB = c.b(boolD, zZzf2);
                                        gVar4 = gVar2;
                                    } else {
                                        zzj().f21446j.a(f1Var.f21422m.g(zzoVar.zzg()), "Invalid user property value for Numeric number filter. property, value", zzoVar.zzh());
                                        gVar5 = gVar2;
                                    }
                                    boolB = null;
                                    gVar4 = gVar5;
                                } else if (zzcVarZzb.zzh()) {
                                    zzj().f21446j.c("No number filter for double property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                    gVar6 = gVar2;
                                } else {
                                    double dZza2 = zzoVar.zza();
                                    boolD2 = c.d(new BigDecimal(dZza2), zzcVarZzb.zzc(), Math.ulp(dZza2));
                                    boolB = c.b(boolD2, zZzf2);
                                    gVar3 = gVar2;
                                    it3 = it3;
                                    z6 = z6;
                                    gVar4 = gVar3;
                                }
                                gVar5 = gVar6;
                                boolB = null;
                                gVar4 = gVar5;
                            } else if (zzcVarZzb.zzh()) {
                                zzj().f21446j.c("No number filter for long property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                gVar6 = gVar11;
                                gVar5 = gVar6;
                                boolB = null;
                                gVar4 = gVar5;
                            } else {
                                gVar3 = gVar11;
                                boolD3 = c.d(new BigDecimal(zzoVar.zzc()), zzcVarZzb.zzc(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                boolB = c.b(boolD3, zZzf2);
                                it3 = it3;
                                z6 = z6;
                                gVar4 = gVar3;
                            }
                            j0 j0Var3 = zzj().o;
                            if (boolB == null) {
                                obj = "null";
                            } else {
                                obj = boolB;
                            }
                            j0Var3.c("Property filter result", obj);
                            if (boolB == null) {
                                z5 = false;
                                gVar7 = gVar4;
                            } else {
                                eVar.f21357a = Boolean.TRUE;
                                if (zZzh) {
                                    gVar8 = gVar4;
                                    if (boolB.booleanValue()) {
                                        if (z6) {
                                            eVar.b = boolB;
                                        } else {
                                            eVar.b = boolB;
                                        }
                                        gVar8 = gVar4;
                                        gVar8 = gVar4;
                                        if (boolB.booleanValue()) {
                                            gVar8 = gVar4;
                                            if (zzoVar.zzl()) {
                                                jZzd = zzoVar.zzd();
                                                if (l2 != null) {
                                                    jZzd = l2.longValue();
                                                }
                                                if (z3) {
                                                    jZzd = l3.longValue();
                                                }
                                                if (zzeVar2.zzg()) {
                                                    eVar.f21359d = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                } else {
                                                    eVar.f21358c = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (z6) {
                                        eVar.b = boolB;
                                    } else {
                                        eVar.b = boolB;
                                    }
                                    gVar8 = gVar4;
                                    gVar8 = gVar4;
                                    if (boolB.booleanValue()) {
                                        gVar8 = gVar4;
                                        if (zzoVar.zzl()) {
                                            jZzd = zzoVar.zzd();
                                            if (l2 != null) {
                                                jZzd = l2.longValue();
                                            }
                                            if (z3) {
                                                jZzd = l3.longValue();
                                            }
                                            if (zzeVar2.zzg()) {
                                                eVar.f21359d = Long.valueOf(jZzd);
                                                gVar8 = gVar4;
                                            } else {
                                                eVar.f21358c = Long.valueOf(jZzd);
                                                gVar8 = gVar4;
                                            }
                                        }
                                    }
                                }
                                z5 = true;
                                gVar7 = gVar8;
                            }
                        } else {
                            zzcVarZzb = zzeVar2.zzb();
                            z3 = z;
                            zZzf2 = zzcVarZzb.zzf();
                            it = it2;
                            zzoVar = zzoVar2;
                            if (!zzoVar2.zzk()) {
                                gVar2 = gVar11;
                                if (!zzoVar.zzi()) {
                                    if (!zzoVar.zzm()) {
                                        zzj().f21446j.c("User property has no value, property", f1Var.f21422m.g(zzoVar.zzg()));
                                        gVar5 = gVar2;
                                    } else if (zzcVarZzb.zzj()) {
                                        it3 = it3;
                                        z6 = z6;
                                        boolB = c.b(c.c(zzoVar.zzh(), zzcVarZzb.zzd(), zzj()), zZzf2);
                                        gVar4 = gVar2;
                                    } else if (!zzcVarZzb.zzh()) {
                                        zzj().f21446j.c("No string or number filter defined. property", f1Var.f21422m.g(zzoVar.zzg()));
                                        gVar6 = gVar2;
                                    } else if (x3.g0(zzoVar.zzh())) {
                                        strZzh = zzoVar.zzh();
                                        zzdVarZzc = zzcVarZzb.zzc();
                                        if (x3.g0(strZzh)) {
                                            it3 = it3;
                                            z6 = z6;
                                            boolD = null;
                                        } else {
                                            BigDecimal bigDecimal3 = new BigDecimal(strZzh);
                                            it3 = it3;
                                            z6 = z6;
                                            boolD = c.d(bigDecimal3, zzdVarZzc, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                        }
                                        boolB = c.b(boolD, zZzf2);
                                        gVar4 = gVar2;
                                    } else {
                                        zzj().f21446j.a(f1Var.f21422m.g(zzoVar.zzg()), "Invalid user property value for Numeric number filter. property, value", zzoVar.zzh());
                                        gVar5 = gVar2;
                                    }
                                    boolB = null;
                                    gVar4 = gVar5;
                                } else if (zzcVarZzb.zzh()) {
                                    zzj().f21446j.c("No number filter for double property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                    gVar6 = gVar2;
                                } else {
                                    double dZza3 = zzoVar.zza();
                                    boolD2 = c.d(new BigDecimal(dZza3), zzcVarZzb.zzc(), Math.ulp(dZza3));
                                    boolB = c.b(boolD2, zZzf2);
                                    gVar3 = gVar2;
                                    it3 = it3;
                                    z6 = z6;
                                    gVar4 = gVar3;
                                }
                                gVar5 = gVar6;
                                boolB = null;
                                gVar4 = gVar5;
                            } else if (zzcVarZzb.zzh()) {
                                zzj().f21446j.c("No number filter for long property. property", f1Var.f21422m.g(zzoVar.zzg()));
                                gVar6 = gVar11;
                                gVar5 = gVar6;
                                boolB = null;
                                gVar4 = gVar5;
                            } else {
                                gVar3 = gVar11;
                                boolD3 = c.d(new BigDecimal(zzoVar.zzc()), zzcVarZzb.zzc(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                                boolB = c.b(boolD3, zZzf2);
                                it3 = it3;
                                z6 = z6;
                                gVar4 = gVar3;
                            }
                            j0 j0Var4 = zzj().o;
                            if (boolB == null) {
                                obj = "null";
                            } else {
                                obj = boolB;
                            }
                            j0Var4.c("Property filter result", obj);
                            if (boolB == null) {
                                z5 = false;
                                gVar7 = gVar4;
                            } else {
                                eVar.f21357a = Boolean.TRUE;
                                if (zZzh) {
                                    gVar8 = gVar4;
                                    if (boolB.booleanValue()) {
                                        if (z6) {
                                            eVar.b = boolB;
                                        } else {
                                            eVar.b = boolB;
                                        }
                                        gVar8 = gVar4;
                                        gVar8 = gVar4;
                                        if (boolB.booleanValue()) {
                                            gVar8 = gVar4;
                                            if (zzoVar.zzl()) {
                                                jZzd = zzoVar.zzd();
                                                if (l2 != null) {
                                                    jZzd = l2.longValue();
                                                }
                                                if (z3) {
                                                    jZzd = l3.longValue();
                                                }
                                                if (zzeVar2.zzg()) {
                                                    eVar.f21359d = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                } else {
                                                    eVar.f21358c = Long.valueOf(jZzd);
                                                    gVar8 = gVar4;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (z6) {
                                        eVar.b = boolB;
                                    } else {
                                        eVar.b = boolB;
                                    }
                                    gVar8 = gVar4;
                                    gVar8 = gVar4;
                                    if (boolB.booleanValue()) {
                                        gVar8 = gVar4;
                                        if (zzoVar.zzl()) {
                                            jZzd = zzoVar.zzd();
                                            if (l2 != null) {
                                                jZzd = l2.longValue();
                                            }
                                            if (z3) {
                                                jZzd = l3.longValue();
                                            }
                                            if (zzeVar2.zzg()) {
                                                eVar.f21359d = Long.valueOf(jZzd);
                                                gVar8 = gVar4;
                                            } else {
                                                eVar.f21358c = Long.valueOf(jZzd);
                                                gVar8 = gVar4;
                                            }
                                        }
                                    }
                                }
                                z5 = true;
                                gVar7 = gVar8;
                            }
                        }
                        if (!z5) {
                            this.f21367f.add(num);
                            gVar = gVar7;
                            break;
                        }
                        C(num).a(eVar);
                        it3 = it3;
                        map2 = map;
                        gVar11 = gVar7;
                        it2 = it;
                        zzoVar2 = zzoVar;
                        i2 = 0;
                    } else {
                        map = map2;
                        gVar = gVar11;
                        it = it2;
                        zzoVar = zzoVar2;
                        it3 = it3;
                        zzj().f21446j.a(h0.z(this.f21366e), "Invalid property filter ID. appId, id", String.valueOf(zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null));
                        z5 = false;
                        break;
                    }
                }
                if (!z5) {
                    this.f21367f.add(num);
                }
                it3 = it3;
                map2 = map;
                gVar9 = gVar;
                it2 = it;
                zzoVar2 = zzoVar;
                i2 = 0;
                z4 = true;
            }
        }
    }

    public final ArrayList H() {
        ArrayList arrayList;
        List list;
        ArrayList arrayList2 = new ArrayList();
        androidx.collection.c<Integer> cVar = (androidx.collection.c) this.f21368g.keySet();
        cVar.removeAll(this.f21367f);
        for (Integer num : cVar) {
            int iIntValue = num.intValue();
            d4 d4Var = (d4) this.f21368g.get(num);
            com.google.android.gms.common.internal.c0.i(d4Var);
            androidx.collection.g gVar = d4Var.f21392g;
            androidx.collection.g gVar2 = d4Var.f21391f;
            zzgn.zzd.zza zzaVarZzb = zzgn.zzd.zzb();
            zzaVarZzb.zza(iIntValue);
            zzaVarZzb.zza(d4Var.b);
            zzgn.zzm zzmVar = d4Var.f21388c;
            if (zzmVar != null) {
                zzaVarZzb.zza(zzmVar);
            }
            zzgn.zzm.zza zzaVarZzd = zzgn.zzm.zze().zzb(x3.O(d4Var.f21389d)).zzd(x3.O(d4Var.f21390e));
            if (gVar2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(gVar2.f2218c);
                for (Integer num2 : (androidx.collection.c) gVar2.keySet()) {
                    int iIntValue2 = num2.intValue();
                    Long l2 = (Long) gVar2.get(num2);
                    if (l2 != null) {
                        arrayList.add((zzgn.zze) ((zzlc) zzgn.zze.zzc().zza(iIntValue2).zza(l2.longValue()).zzai()));
                    }
                }
            }
            if (arrayList != null) {
                zzaVarZzd.zza(arrayList);
            }
            if (gVar == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList3 = new ArrayList(gVar.f2218c);
                Iterator it = ((androidx.collection.c) gVar.keySet()).iterator();
                while (true) {
                    androidx.collection.l lVar = (androidx.collection.l) it;
                    if (!lVar.hasNext()) {
                        break;
                    }
                    Integer num3 = (Integer) lVar.next();
                    zzgn.zzn.zza zzaVarZza = zzgn.zzn.zzc().zza(num3.intValue());
                    List list2 = (List) gVar.get(num3);
                    if (list2 != null) {
                        Collections.sort(list2);
                        zzaVarZza.zza(list2);
                    }
                    arrayList3.add((zzgn.zzn) ((zzlc) zzaVarZza.zzai()));
                }
                list = arrayList3;
            }
            zzaVarZzd.zzc(list);
            zzaVarZzb.zza(zzaVarZzd);
            zzgn.zzd zzdVar = (zzgn.zzd) ((zzlc) zzaVarZzb.zzai());
            arrayList2.add(zzdVar);
            i iVarX = x();
            String str = this.f21366e;
            zzgn.zzm zzmVarZzd = zzdVar.zzd();
            iVarX.z();
            iVarX.v();
            com.google.android.gms.common.internal.c0.f(str);
            com.google.android.gms.common.internal.c0.i(zzmVarZzd);
            byte[] bArrZzca = zzmVarZzd.zzca();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrZzca);
            try {
                SQLiteDatabase sQLiteDatabaseD = iVarX.D();
                if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("audience_filter_values", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "audience_filter_values", null, contentValues, 5)) == -1) {
                    iVarX.zzj().f21443g.c("Failed to insert filter results (got -1). appId", h0.z(str));
                }
            } catch (SQLiteException e2) {
                iVarX.zzj().f21443g.a(h0.z(str), "Error storing filter results. appId", e2);
            }
        }
        return arrayList2;
    }
}

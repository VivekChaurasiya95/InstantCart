package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzlc;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21484a;
    public /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Bundle f21485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ String f21486d;

    public /* synthetic */ j1(int i2) {
        this.f21484a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ea A[Catch: SQLiteException -> 0x02df, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x02df, blocks: (B:92:0x02c8, B:94:0x02da, B:98:0x02e5, B:100:0x02ea, B:97:0x02e1), top: B:113:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0311  */
    /* JADX WARN: Code duplicated, block: B:109:0x031e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x023c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0246  */
    /* JADX WARN: Code duplicated, block: B:94:0x02da A[Catch: SQLiteException -> 0x02df, TryCatch #5 {SQLiteException -> 0x02df, blocks: (B:92:0x02c8, B:94:0x02da, B:98:0x02e5, B:100:0x02ea, B:97:0x02e1), top: B:113:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02e1 A[Catch: SQLiteException -> 0x02df, TryCatch #5 {SQLiteException -> 0x02df, blocks: (B:92:0x02c8, B:94:0x02da, B:98:0x02e5, B:100:0x02ea, B:97:0x02e1), top: B:113:0x02c8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        long j2;
        Cursor cursor;
        int size;
        int i2;
        long j3;
        String str;
        ContentValues contentValues;
        SQLiteDatabase sQLiteDatabaseD;
        String[] strArr;
        int iUpdate;
        long j4;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        switch (this.f21484a) {
            case 0:
                h1 h1Var = this.b;
                Bundle bundle = this.f21485c;
                String str2 = this.f21486d;
                boolean zIsEmpty = bundle.isEmpty();
                u3 u3Var = h1Var.f21450a;
                if (zIsEmpty) {
                    i iVar = u3Var.f21660c;
                    u3.p(iVar);
                    iVar.B0(str2);
                    return;
                }
                i iVar2 = u3Var.f21660c;
                u3.p(iVar2);
                iVar2.U(str2, bundle);
                i iVar3 = u3Var.f21660c;
                u3.p(iVar3);
                iVar3.v();
                iVar3.z();
                long j5 = -1;
                while (true) {
                    ArrayList arrayList = new ArrayList();
                    String[] strArr2 = {str2, String.valueOf(j5)};
                    int i3 = 0;
                    try {
                        SQLiteDatabase sQLiteDatabaseD2 = iVar3.D();
                        String[] strArr3 = {"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"};
                        if (sQLiteDatabaseD2 != null) {
                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseD2, "raw_events", strArr3, "app_id = ? and rowid > ?", strArr2, null, null, "rowid", "1000");
                        } else {
                            try {
                                cursorQuery = sQLiteDatabaseD2.query("raw_events", strArr3, "app_id = ? and rowid > ?", strArr2, null, null, "rowid", "1000");
                            } catch (SQLiteException e2) {
                                e = e2;
                                cursor = cursor2;
                                j2 = j5;
                                iVar3.zzj().f21443g.a(h0.z(str2), "Data loss. Error querying raw events. appId", e);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                size = arrayList.size();
                                i2 = 0;
                                while (i2 < size) {
                                    int i4 = i2 + 1;
                                    j jVar = (j) arrayList.get(i2);
                                    f1 f1Var = (f1) iVar3.b;
                                    androidx.camera.core.y yVar = jVar.f21480e;
                                    j3 = jVar.f21477a;
                                    com.google.android.exoplayer2.source.dash.i iVar4 = new com.google.android.exoplayer2.source.dash.i(f1Var, (String) yVar.f1955d, str2, (String) yVar.f1954c, yVar.b, jVar.f21479d, (Bundle) yVar.f1956e);
                                    long j6 = jVar.b;
                                    boolean z = jVar.f21478c;
                                    iVar3.v();
                                    iVar3.z();
                                    str = (String) iVar4.f18297d;
                                    com.google.android.gms.common.internal.c0.f(str);
                                    byte[] bArrZzca = iVar3.w().H(iVar4).zzca();
                                    contentValues = new ContentValues();
                                    contentValues.put("app_id", str);
                                    contentValues.put("name", (String) iVar4.f18298e);
                                    contentValues.put("timestamp", Long.valueOf(iVar4.b));
                                    contentValues.put("metadata_fingerprint", Long.valueOf(j6));
                                    contentValues.put("data", bArrZzca);
                                    contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                                    try {
                                        sQLiteDatabaseD = iVar3.D();
                                        strArr = new String[]{String.valueOf(j3)};
                                        if (sQLiteDatabaseD == null) {
                                            iUpdate = sQLiteDatabaseD.update("raw_events", contentValues, "rowid = ?", strArr);
                                        } else {
                                            iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseD, "raw_events", contentValues, "rowid = ?", strArr);
                                        }
                                        j4 = iUpdate;
                                        if (j4 != 1) {
                                            iVar3.zzj().f21443g.a(h0.z(str), "Failed to update raw event. appId, updatedRows", Long.valueOf(j4));
                                        }
                                    } catch (SQLiteException e3) {
                                        iVar3.zzj().f21443g.a(h0.z(str), "Error updating raw event. appId", e3);
                                    }
                                    if (j3 > j2) {
                                        j2 = j3;
                                    }
                                    i2 = i4;
                                }
                                j5 = j2;
                                cursor2 = null;
                            } catch (Throwable th) {
                                th = th;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        cursor = cursorQuery;
                        try {
                            try {
                                if (!cursor.moveToFirst()) {
                                    cursor.close();
                                    return;
                                }
                                while (true) {
                                    long j7 = cursor.getLong(i3);
                                    long j8 = cursor.getLong(3);
                                    boolean z2 = cursor.getLong(5) == 1 ? 1 : i3;
                                    try {
                                        zzgn.zzf.zza zzaVar = (zzgn.zzf.zza) x3.J(zzgn.zzf.zze(), cursor.getBlob(4));
                                        String string = cursor.getString(1);
                                        if (string == null) {
                                            string = "";
                                        }
                                        zzaVar.zza(string).zzb(cursor.getLong(2));
                                        x3 x3VarW = iVar3.w();
                                        zzgn.zzf zzfVar = (zzgn.zzf) ((zzlc) zzaVar.zzai());
                                        Bundle bundle2 = new Bundle();
                                        for (zzgn.zzh zzhVar : zzfVar.zzh()) {
                                            if (zzhVar.zzj()) {
                                                j2 = j5;
                                                try {
                                                    bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                                                } catch (SQLiteException e4) {
                                                    e = e4;
                                                }
                                            } else {
                                                j2 = j5;
                                                if (zzhVar.zzk()) {
                                                    bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                                                } else if (zzhVar.zzl()) {
                                                    bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                                                } else if (zzhVar.zzn()) {
                                                    bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                                                } else if (zzhVar.zzi().isEmpty()) {
                                                    x3VarW.zzj().f21443g.c("Unexpected parameter type for parameter", zzhVar);
                                                } else {
                                                    bundle2.putParcelableArray(zzhVar.zzg(), x3.i0(zzhVar.zzi()));
                                                }
                                            }
                                            j5 = j2;
                                        }
                                        j2 = j5;
                                        String string2 = bundle2.getString("_o");
                                        bundle2.remove("_o");
                                        androidx.camera.core.y yVar2 = new androidx.camera.core.y(zzfVar.zzg(), string2 == null ? "" : string2, bundle2, zzfVar.zzd());
                                        iVar3.u().N(bundle2, bundle);
                                        a4 a4VarU = iVar3.u();
                                        f fVar = ((f1) iVar3.b).f21416g;
                                        fVar.getClass();
                                        a4VarU.P(yVar2, Math.max(Math.min(fVar.C(str2, t.K), 100), 25));
                                        arrayList.add(new j(j7, j8, z2, zzaVar.zzb(), yVar2));
                                    } catch (IOException e5) {
                                        j2 = j5;
                                        iVar3.zzj().f21443g.a(h0.z(str2), "Data loss. Failed to merge raw event. appId", e5);
                                    }
                                    if (cursor.moveToNext()) {
                                        j5 = j2;
                                        i3 = 0;
                                    } else {
                                        cursor.close();
                                        size = arrayList.size();
                                        i2 = 0;
                                        while (i2 < size) {
                                            int i5 = i2 + 1;
                                            j jVar2 = (j) arrayList.get(i2);
                                            f1 f1Var2 = (f1) iVar3.b;
                                            androidx.camera.core.y yVar3 = jVar2.f21480e;
                                            j3 = jVar2.f21477a;
                                            com.google.android.exoplayer2.source.dash.i iVar5 = new com.google.android.exoplayer2.source.dash.i(f1Var2, (String) yVar3.f1955d, str2, (String) yVar3.f1954c, yVar3.b, jVar2.f21479d, (Bundle) yVar3.f1956e);
                                            long j9 = jVar2.b;
                                            boolean z3 = jVar2.f21478c;
                                            iVar3.v();
                                            iVar3.z();
                                            str = (String) iVar5.f18297d;
                                            com.google.android.gms.common.internal.c0.f(str);
                                            byte[] bArrZzca2 = iVar3.w().H(iVar5).zzca();
                                            contentValues = new ContentValues();
                                            contentValues.put("app_id", str);
                                            contentValues.put("name", (String) iVar5.f18298e);
                                            contentValues.put("timestamp", Long.valueOf(iVar5.b));
                                            contentValues.put("metadata_fingerprint", Long.valueOf(j9));
                                            contentValues.put("data", bArrZzca2);
                                            contentValues.put("realtime", Integer.valueOf(z3 ? 1 : 0));
                                            sQLiteDatabaseD = iVar3.D();
                                            strArr = new String[]{String.valueOf(j3)};
                                            if (sQLiteDatabaseD == null) {
                                                iUpdate = sQLiteDatabaseD.update("raw_events", contentValues, "rowid = ?", strArr);
                                            } else {
                                                iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseD, "raw_events", contentValues, "rowid = ?", strArr);
                                            }
                                            j4 = iUpdate;
                                            if (j4 != 1) {
                                                iVar3.zzj().f21443g.a(h0.z(str), "Failed to update raw event. appId, updatedRows", Long.valueOf(j4));
                                            }
                                            if (j3 > j2) {
                                                j2 = j3;
                                            }
                                            i2 = i5;
                                        }
                                        j5 = j2;
                                        cursor2 = null;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e6) {
                            e = e6;
                            j2 = j5;
                        }
                    } catch (SQLiteException e7) {
                        e = e7;
                        j2 = j5;
                        cursor = null;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = null;
                    }
                    iVar3.zzj().f21443g.a(h0.z(str2), "Data loss. Error querying raw events. appId", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        int i6 = i2 + 1;
                        j jVar3 = (j) arrayList.get(i2);
                        f1 f1Var3 = (f1) iVar3.b;
                        androidx.camera.core.y yVar4 = jVar3.f21480e;
                        j3 = jVar3.f21477a;
                        com.google.android.exoplayer2.source.dash.i iVar6 = new com.google.android.exoplayer2.source.dash.i(f1Var3, (String) yVar4.f1955d, str2, (String) yVar4.f1954c, yVar4.b, jVar3.f21479d, (Bundle) yVar4.f1956e);
                        long j10 = jVar3.b;
                        boolean z4 = jVar3.f21478c;
                        iVar3.v();
                        iVar3.z();
                        str = (String) iVar6.f18297d;
                        com.google.android.gms.common.internal.c0.f(str);
                        byte[] bArrZzca3 = iVar3.w().H(iVar6).zzca();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("name", (String) iVar6.f18298e);
                        contentValues.put("timestamp", Long.valueOf(iVar6.b));
                        contentValues.put("metadata_fingerprint", Long.valueOf(j10));
                        contentValues.put("data", bArrZzca3);
                        contentValues.put("realtime", Integer.valueOf(z4 ? 1 : 0));
                        sQLiteDatabaseD = iVar3.D();
                        strArr = new String[]{String.valueOf(j3)};
                        if (sQLiteDatabaseD == null) {
                            iUpdate = sQLiteDatabaseD.update("raw_events", contentValues, "rowid = ?", strArr);
                        } else {
                            iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseD, "raw_events", contentValues, "rowid = ?", strArr);
                        }
                        j4 = iUpdate;
                        if (j4 != 1) {
                            iVar3.zzj().f21443g.a(h0.z(str), "Failed to update raw event. appId, updatedRows", Long.valueOf(j4));
                        }
                        if (j3 > j2) {
                            j2 = j3;
                        }
                        i2 = i6;
                    }
                    j5 = j2;
                    cursor2 = null;
                    break;
                }
                break;
            default:
                h1 h1Var2 = this.b;
                Bundle bundle3 = this.f21485c;
                String str3 = this.f21486d;
                u3 u3Var2 = h1Var2.f21450a;
                boolean zI = u3Var2.M().I(null, t.h1);
                boolean zI2 = u3Var2.M().I(null, t.j1);
                if (bundle3.isEmpty() && zI && zI2) {
                    i iVar7 = u3Var2.f21660c;
                    u3.p(iVar7);
                    iVar7.B0(str3);
                    return;
                } else {
                    i iVar8 = u3Var2.f21660c;
                    u3.p(iVar8);
                    iVar8.U(str3, bundle3);
                    return;
                }
        }
    }
}

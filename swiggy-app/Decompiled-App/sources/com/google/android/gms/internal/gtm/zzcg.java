package com.google.android.gms.internal.gtm;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.analytics.n;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;
import com.google.android.gms.common.util.e;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcg extends zzbu implements Closeable {
    private static final String zza = "CREATE TABLE IF NOT EXISTS hits2 ( 'hit_id' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, 'hit_time' INTEGER NOT NULL, 'hit_url' TEXT NOT NULL, 'hit_string' TEXT NOT NULL, 'hit_app_id' INTEGER);";
    private static final String zzb = "SELECT MAX(hit_time) FROM hits2 WHERE 1;";
    private final zzcf zzc;
    private final zzfq zzd;
    private final zzfq zze;

    public zzcg(zzbx zzbxVar) {
        super(zzbxVar);
        this.zzd = new zzfq(zzC());
        this.zze = new zzfq(zzC());
        this.zzc = new zzcf(this, zzbxVar.zza(), zzad());
    }

    private final long zzac(String str, String[] strArr, long j2) {
        SQLiteDatabase sQLiteDatabaseZzf = zzf();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzf, str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return 0L;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e2) {
                zzK("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzad() {
        zzw();
        zzw();
        return "google_analytics_v4.db";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zzc.close();
        } catch (SQLiteException e2) {
            zzJ("Sql error closing database", e2);
        } catch (IllegalStateException e3) {
            zzJ("Error closing database", e3);
        }
    }

    public final void zzY(List list) {
        c0.i(list);
        n.b();
        zzV();
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("hit_id in (");
        for (int i2 = 0; i2 < list.size(); i2++) {
            Long l2 = (Long) list.get(i2);
            if (l2 == null || l2.longValue() == 0) {
                throw new SQLiteException("Invalid hit id");
            }
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append(l2);
        }
        sb.append(")");
        String string = sb.toString();
        try {
            SQLiteDatabase sQLiteDatabaseZzf = zzf();
            zzO("Deleting dispatched hits. count", Integer.valueOf(list.size()));
            int iDelete = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.delete("hits2", string, null) : SQLiteInstrumentation.delete(sQLiteDatabaseZzf, "hits2", string, null);
            if (iDelete != list.size()) {
                zzT("Deleted fewer hits then expected", Integer.valueOf(list.size()), Integer.valueOf(iDelete), string);
            }
        } catch (SQLiteException e2) {
            zzJ("Error deleting hits", e2);
            throw e2;
        }
    }

    public final void zzZ() {
        zzV();
        zzf().endTransaction();
    }

    public final int zza() {
        n.b();
        zzV();
        if (!this.zzd.zzc(86400000L)) {
            return 0;
        }
        this.zzd.zzb();
        zzN("Deleting stale hits (if any)");
        SQLiteDatabase sQLiteDatabaseZzf = zzf();
        ((c) zzC()).getClass();
        String[] strArr = {Long.toString(System.currentTimeMillis() - 2592000000L)};
        int iDelete = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.delete("hits2", "hit_time < ?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseZzf, "hits2", "hit_time < ?", strArr);
        zzO("Deleted stale hits, count", Integer.valueOf(iDelete));
        return iDelete;
    }

    public final void zzaa() {
        zzV();
        zzf().setTransactionSuccessful();
    }

    public final boolean zzab() {
        return zzb() == 0;
    }

    public final long zzb() {
        n.b();
        zzV();
        SQLiteDatabase sQLiteDatabaseZzf = zzf();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.rawQuery("SELECT COUNT(*) FROM hits2", null) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzf, "SELECT COUNT(*) FROM hits2", null);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                zzK("Database error", "SELECT COUNT(*) FROM hits2", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long zzc() {
        n.b();
        zzV();
        return zzac(zzb, null, 0L);
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
    }

    public final long zze(long j2, String str, String str2) {
        c0.f(str);
        c0.f(str2);
        zzV();
        n.b();
        return zzac("SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{"0", str, str2}, 0L);
    }

    public final SQLiteDatabase zzf() {
        try {
            return this.zzc.getWritableDatabase();
        } catch (SQLiteException e2) {
            zzR("Error opening database", e2);
            throw e2;
        }
    }

    public final List zzj(long j2) throws Throwable {
        c0.a(j2 >= 0);
        n.b();
        zzV();
        SQLiteDatabase sQLiteDatabaseZzf = zzf();
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"};
                String string = Long.toString(j2);
                Cursor cursorQuery = sQLiteDatabaseZzf == null ? sQLiteDatabaseZzf.query("hits2", strArr, null, null, null, null, "hit_id ASC", string) : SQLiteInstrumentation.query(sQLiteDatabaseZzf, "hits2", strArr, null, null, null, null, "hit_id ASC", string);
                try {
                    ArrayList arrayList = new ArrayList();
                    if (cursorQuery.moveToFirst()) {
                        do {
                            long j3 = cursorQuery.getLong(0);
                            long j4 = cursorQuery.getLong(1);
                            String string2 = cursorQuery.getString(2);
                            String string3 = cursorQuery.getString(3);
                            arrayList.add(new zzez(this, zzk(string2), j4, TextUtils.isEmpty(string3) || !string3.startsWith("http:"), j3, cursorQuery.getInt(4), null));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzJ("Error loading hits from the database", e);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e3) {
            e = e3;
        }
    }

    public final Map zzk(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            if (!str.startsWith("?")) {
                str = "?".concat(str);
            }
            return e.a(new URI(str));
        } catch (URISyntaxException e2) {
            zzJ("Error parsing hit parameters", e2);
            return new HashMap(0);
        }
    }

    public final Map zzl(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            return e.a(new URI("?" + str));
        } catch (URISyntaxException e2) {
            zzJ("Error parsing property parameters", e2);
            return new HashMap(0);
        }
    }

    public final void zzm() {
        zzV();
        zzf().beginTransaction();
    }

    public final void zzn(long j2) {
        n.b();
        zzV();
        ArrayList arrayList = new ArrayList(1);
        Long lValueOf = Long.valueOf(j2);
        arrayList.add(lValueOf);
        zzO("Deleting hit, id", lValueOf);
        zzY(arrayList);
    }
}

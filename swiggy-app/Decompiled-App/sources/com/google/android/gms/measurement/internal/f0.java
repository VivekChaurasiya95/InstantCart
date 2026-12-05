package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f21409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21410e;

    public f0(f1 f1Var) {
        super(f1Var);
        this.f21409d = new l(this, ((f1) this.b).f21411a);
    }

    public static long C(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "messages", new String[]{"rowid"}, "type=?", new String[]{LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j2 = cursorQuery.getLong(0);
            cursorQuery.close();
            return j2;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:110:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0060, SQLiteException -> 0x0064, SQLiteDatabaseLockedException -> 0x0068, SQLiteFullException -> 0x00c7, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:25:0x0055, B:27:0x005b, B:40:0x007d, B:42:0x009f, B:44:0x00a7, B:46:0x00af, B:58:0x00cf), top: B:107:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103 A[Catch: all -> 0x0107, TryCatch #4 {all -> 0x0107, blocks: (B:73:0x00fd, B:75:0x0103, B:78:0x010b), top: B:110:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    public final boolean D(int i2, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseG;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        long j2;
        long j3;
        long jDelete;
        v();
        boolean z3 = false;
        z3 = false;
        if (!this.f21410e) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i2));
            contentValues.put("entry", bArr);
            int i3 = 0;
            int i4 = 5;
            for (int i5 = 5; i3 < i5; i5 = 5) {
                Cursor cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                Cursor cursor2 = null;
                Cursor cursor3 = null;
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseG = G();
                    if (sQLiteDatabaseG != null) {
                        try {
                            try {
                                sQLiteDatabaseG.beginTransaction();
                                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseG, "select count(1) from messages", null);
                                if (cursorRawQuery == null) {
                                    j2 = 0;
                                    if (j2 >= 100000) {
                                        zzj().f21443g.b("Data loss, local db full");
                                        j3 = 100001 - j2;
                                        jDelete = SQLiteInstrumentation.delete(sQLiteDatabaseG, "messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j3)});
                                        if (jDelete != j3) {
                                            j0 j0Var = zzj().f21443g;
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                            j0Var.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j3), Long.valueOf(jDelete), Long.valueOf(j3 - jDelete));
                                        } else {
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                        }
                                    } else {
                                        z = z3 ? 1 : 0;
                                        z2 = true;
                                    }
                                    SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseG, "messages", null, contentValues);
                                    sQLiteDatabaseG.setTransactionSuccessful();
                                    sQLiteDatabaseG.endTransaction();
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    sQLiteDatabaseG.close();
                                    return z2;
                                }
                                try {
                                    try {
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                j2 = cursorRawQuery.getLong(z3 ? 1 : 0);
                                            } else {
                                                j2 = 0;
                                            }
                                            if (j2 >= 100000) {
                                                try {
                                                    zzj().f21443g.b("Data loss, local db full");
                                                    j3 = 100001 - j2;
                                                    jDelete = SQLiteInstrumentation.delete(sQLiteDatabaseG, "messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j3)});
                                                    if (jDelete != j3) {
                                                        j0 j0Var2 = zzj().f21443g;
                                                        z = z3 ? 1 : 0;
                                                        try {
                                                            try {
                                                                z2 = true;
                                                                try {
                                                                    j0Var2.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j3), Long.valueOf(jDelete), Long.valueOf(j3 - jDelete));
                                                                } catch (SQLiteFullException e2) {
                                                                    e = e2;
                                                                    cursor3 = cursorRawQuery;
                                                                    zzj().f21443g.c("Error writing entry; local database full", e);
                                                                    this.f21410e = true;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                    if (sQLiteDatabaseG != null) {
                                                                        sQLiteDatabaseG.close();
                                                                    }
                                                                    i3++;
                                                                    z3 = z;
                                                                } catch (SQLiteException e3) {
                                                                    e = e3;
                                                                    sQLiteDatabase = sQLiteDatabaseG;
                                                                    if (sQLiteDatabase != null) {
                                                                        if (sQLiteDatabase.inTransaction()) {
                                                                            sQLiteDatabase.endTransaction();
                                                                        }
                                                                    }
                                                                    zzj().f21443g.c("Error writing entry to local database", e);
                                                                    this.f21410e = z2;
                                                                    if (cursorRawQuery != null) {
                                                                        cursorRawQuery.close();
                                                                    }
                                                                    if (sQLiteDatabase != null) {
                                                                        sQLiteDatabase.close();
                                                                    }
                                                                    i3++;
                                                                    z3 = z;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused) {
                                                                cursor2 = cursorRawQuery;
                                                                SystemClock.sleep(i4);
                                                                i4 += 20;
                                                                if (cursor2 != null) {
                                                                    cursor2.close();
                                                                }
                                                                if (sQLiteDatabaseG != null) {
                                                                    sQLiteDatabaseG.close();
                                                                }
                                                                i3++;
                                                                z3 = z;
                                                            }
                                                        } catch (SQLiteFullException e4) {
                                                            e = e4;
                                                            cursor3 = cursorRawQuery;
                                                            zzj().f21443g.c("Error writing entry; local database full", e);
                                                            this.f21410e = true;
                                                            if (cursor3 != null) {
                                                                cursor3.close();
                                                            }
                                                            if (sQLiteDatabaseG != null) {
                                                                sQLiteDatabaseG.close();
                                                            }
                                                            i3++;
                                                            z3 = z;
                                                        } catch (SQLiteException e5) {
                                                            e = e5;
                                                            z2 = true;
                                                            sQLiteDatabase = sQLiteDatabaseG;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            zzj().f21443g.c("Error writing entry to local database", e);
                                                            this.f21410e = z2;
                                                            if (cursorRawQuery != null) {
                                                                cursorRawQuery.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i3++;
                                                            z3 = z;
                                                        }
                                                    } else {
                                                        z = z3 ? 1 : 0;
                                                        z2 = true;
                                                    }
                                                } catch (SQLiteFullException e6) {
                                                    e = e6;
                                                    z = z3 ? 1 : 0;
                                                }
                                            } else {
                                                z = z3 ? 1 : 0;
                                                z2 = true;
                                            }
                                            SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseG, "messages", null, contentValues);
                                            sQLiteDatabaseG.setTransactionSuccessful();
                                            sQLiteDatabaseG.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseG.close();
                                            return z2;
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e7) {
                                        e = e7;
                                        z = z3 ? 1 : 0;
                                        cursor3 = cursorRawQuery;
                                        zzj().f21443g.c("Error writing entry; local database full", e);
                                        this.f21410e = true;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        if (sQLiteDatabaseG != null) {
                                            sQLiteDatabaseG.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    z = z3 ? 1 : 0;
                                    cursor2 = cursorRawQuery;
                                    SystemClock.sleep(i4);
                                    i4 += 20;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseG != null) {
                                        sQLiteDatabaseG.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteException e8) {
                                    e = e8;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    sQLiteDatabase = sQLiteDatabaseG;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    zzj().f21443g.c("Error writing entry to local database", e);
                                    this.f21410e = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i3++;
                                    z3 = z;
                                }
                            } catch (SQLiteDatabaseLockedException unused3) {
                                z = z3 ? 1 : 0;
                            }
                        } catch (SQLiteFullException e9) {
                            e = e9;
                            z = z3 ? 1 : 0;
                        } catch (SQLiteException e10) {
                            e = e10;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseG != null) {
                            sQLiteDatabaseG.close();
                        }
                        throw th;
                    }
                    try {
                        try {
                            this.f21410e = true;
                            if (sQLiteDatabaseG != null) {
                                sQLiteDatabaseG.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteFullException e11) {
                        e = e11;
                        z = z3 ? 1 : 0;
                        zzj().f21443g.c("Error writing entry; local database full", e);
                        this.f21410e = true;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        if (sQLiteDatabaseG != null) {
                            sQLiteDatabaseG.close();
                        }
                        i3++;
                        z3 = z;
                    } catch (SQLiteException e12) {
                        e = e12;
                        z = z3 ? 1 : 0;
                        cursorRawQuery = null;
                        z2 = true;
                        sQLiteDatabase = sQLiteDatabaseG;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteDatabaseG = sQLiteDatabase;
                                cursor = cursorRawQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseG != null) {
                                    sQLiteDatabaseG.close();
                                }
                                throw th;
                            }
                        }
                        zzj().f21443g.c("Error writing entry to local database", e);
                        this.f21410e = z2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i3++;
                        z3 = z;
                    }
                    z = z3 ? 1 : 0;
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseG = null;
                } catch (SQLiteFullException e13) {
                    e = e13;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseG = null;
                } catch (SQLiteException e14) {
                    e = e14;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseG = null;
                }
                SystemClock.sleep(i4);
                i4 += 20;
                if (cursor2 != null) {
                    cursor2.close();
                }
                if (sQLiteDatabaseG != null) {
                    sQLiteDatabaseG.close();
                }
                i3++;
                z3 = z;
            }
            boolean z4 = z3 ? 1 : 0;
            zzj().o.b("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }

    public final void E() {
        int iDelete;
        v();
        try {
            SQLiteDatabase sQLiteDatabaseG = G();
            if (sQLiteDatabaseG == null || (iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseG, "messages", null, null)) <= 0) {
                return;
            }
            zzj().o.c("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e2) {
            zzj().f21443g.c("Error resetting local analytics data. error", e2);
        }
    }

    public final boolean F() {
        v();
        if (!this.f21410e && ((f1) this.b).f21411a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i2 = 5;
            for (int i3 = 0; i3 < 5; i3++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseG = G();
                            if (sQLiteDatabaseG != null) {
                                sQLiteDatabaseG.beginTransaction();
                                SQLiteInstrumentation.delete(sQLiteDatabaseG, "messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseG.setTransactionSuccessful();
                                sQLiteDatabaseG.endTransaction();
                                sQLiteDatabaseG.close();
                                return true;
                            }
                            this.f21410e = true;
                            if (sQLiteDatabaseG != null) {
                                sQLiteDatabaseG.close();
                            }
                        } catch (SQLiteException e2) {
                            if (0 != 0) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                            zzj().f21443g.c("Error deleting app launch break from local database", e2);
                            this.f21410e = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i2);
                        i2 += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e3) {
                    zzj().f21443g.c("Error deleting app launch break from local database", e3);
                    this.f21410e = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            zzj().f21446j.b("Error deleting app launch break from local database in reasonable time");
            return false;
        }
        return false;
    }

    public final SQLiteDatabase G() {
        if (this.f21410e) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f21409d.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f21410e = true;
        return null;
    }
}

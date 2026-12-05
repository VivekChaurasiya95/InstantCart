package com.google.android.exoplayer2.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17133a = 0;

    static {
        m0.a("goog.exo.database");
    }

    public static int a(SQLiteDatabase sQLiteDatabase, int i2, String str) throws DatabaseIOException {
        try {
            int i3 = x.f19759a;
            if (!(DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0)) {
                return -1;
            }
            String[] strArr = {LoggingConstants.VERSION_KEY};
            String[] strArr2 = {Integer.toString(i2), str};
            Cursor cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("ExoPlayerVersions", strArr, "feature = ? AND instance_uid = ?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "ExoPlayerVersions", strArr, "feature = ? AND instance_uid = ?", strArr2, null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i4 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i4;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw new DatabaseIOException(e);
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public static void b(SQLiteDatabase sQLiteDatabase, int i2, String str) throws DatabaseIOException {
        try {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i2));
            contentValues.put("instance_uid", str);
            contentValues.put(LoggingConstants.VERSION_KEY, (Integer) 1);
            SQLiteInstrumentation.replaceOrThrow(sQLiteDatabase, "ExoPlayerVersions", null, contentValues);
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }
}

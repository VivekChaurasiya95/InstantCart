package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f19520c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19521a;
    public Serializable b;

    public d() {
        this.f19521a = new HashMap();
        this.b = new ArrayList();
    }

    public void a(Object obj, String str) {
        HashMap map = (HashMap) this.f19521a;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.b).remove(str);
    }

    public HashMap b() throws DatabaseIOException {
        try {
            ((String) this.b).getClass();
            SQLiteDatabase readableDatabase = ((com.google.android.exoplayer2.database.b) this.f19521a).getReadableDatabase();
            String str = (String) this.b;
            String[] strArr = f19520c;
            Cursor cursorQuery = readableDatabase == null ? readableDatabase.query(str, strArr, null, null, null, null, null) : SQLiteInstrumentation.query(readableDatabase, str, strArr, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new c(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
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
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public void c(long j2) throws DatabaseIOException {
        com.google.android.exoplayer2.database.b bVar = (com.google.android.exoplayer2.database.b) this.f19521a;
        try {
            String hexString = Long.toHexString(j2);
            String strValueOf = String.valueOf(hexString);
            this.b = strValueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(strValueOf) : new String("ExoPlayerCacheFileMetadata");
            if (com.google.android.exoplayer2.database.c.a(bVar.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    com.google.android.exoplayer2.database.c.b(writableDatabase, 2, hexString);
                    String strValueOf2 = String.valueOf((String) this.b);
                    SQLiteInstrumentation.execSQL(writableDatabase, strValueOf2.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf2) : new String("DROP TABLE IF EXISTS "));
                    String str = (String) this.b;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                    sb.append("CREATE TABLE ");
                    sb.append(str);
                    sb.append(" (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    SQLiteInstrumentation.execSQL(writableDatabase, sb.toString());
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public void d(Set set) throws DatabaseIOException {
        ((String) this.b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.google.android.exoplayer2.database.b) this.f19521a).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    SQLiteInstrumentation.delete(writableDatabase, (String) this.b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public void e(long j2, long j3, String str) throws DatabaseIOException {
        ((String) this.b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.google.android.exoplayer2.database.b) this.f19521a).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j2));
            contentValues.put("last_touch_timestamp", Long.valueOf(j3));
            String str2 = (String) this.b;
            if (writableDatabase == null) {
                writableDatabase.replaceOrThrow(str2, null, contentValues);
            } else {
                SQLiteInstrumentation.replaceOrThrow(writableDatabase, str2, null, contentValues);
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public d(com.google.android.exoplayer2.database.b bVar) {
        this.f19521a = bVar;
    }
}

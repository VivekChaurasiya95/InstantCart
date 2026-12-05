package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import androidx.camera.camera2.internal.f2;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f19534e = {"id", PayU3DS2Constants.KEY, "metadata"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.database.b f19535a;
    public final SparseArray b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19537d;

    public i(com.google.android.exoplayer2.database.b bVar) {
        this.f19535a = bVar;
    }

    public static void i(SQLiteDatabase sQLiteDatabase, String str) {
        String strValueOf = String.valueOf(str);
        SQLiteInstrumentation.execSQL(sQLiteDatabase, strValueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf) : new String("DROP TABLE IF EXISTS "));
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void a(h hVar, boolean z) {
        int i2 = hVar.f19530a;
        SparseArray sparseArray = this.b;
        if (z) {
            sparseArray.delete(i2);
        } else {
            sparseArray.put(i2, null);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final boolean b() {
        SQLiteDatabase readableDatabase = this.f19535a.getReadableDatabase();
        String str = this.f19536c;
        str.getClass();
        return com.google.android.exoplayer2.database.c.a(readableDatabase, 1, str) != -1;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void c(HashMap map) throws DatabaseIOException {
        SparseArray sparseArray = this.b;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f19535a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                try {
                    h hVar = (h) sparseArray.valueAt(i2);
                    if (hVar == null) {
                        int iKeyAt = sparseArray.keyAt(i2);
                        String str = this.f19537d;
                        str.getClass();
                        SQLiteInstrumentation.delete(writableDatabase, str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        h(writableDatabase, hVar);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void d(long j2) {
        String hexString = Long.toHexString(j2);
        this.f19536c = hexString;
        String strValueOf = String.valueOf(hexString);
        this.f19537d = strValueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(strValueOf) : new String("ExoPlayerCacheIndex");
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void delete() throws DatabaseIOException {
        com.google.android.exoplayer2.database.b bVar = this.f19535a;
        String str = this.f19536c;
        str.getClass();
        try {
            String strConcat = str.length() != 0 ? "ExoPlayerCacheIndex".concat(str) : new String("ExoPlayerCacheIndex");
            SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i2 = com.google.android.exoplayer2.database.c.f17133a;
                try {
                    int i3 = x.f19759a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        SQLiteInstrumentation.delete(writableDatabase, "ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    i(writableDatabase, strConcat);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (SQLException e2) {
                    throw new DatabaseIOException(e2);
                }
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void e(HashMap map) throws DatabaseIOException {
        try {
            SQLiteDatabase writableDatabase = this.f19535a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                j(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    h(writableDatabase, (h) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.b.clear();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void f(h hVar) {
        this.b.put(hVar.f19530a, hVar);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.j
    public final void g(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
        com.google.android.exoplayer2.database.b bVar = this.f19535a;
        com.google.android.exoplayer2.util.c.i(this.b.size() == 0);
        try {
            SQLiteDatabase readableDatabase = bVar.getReadableDatabase();
            String str = this.f19536c;
            str.getClass();
            if (com.google.android.exoplayer2.database.c.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    j(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = bVar.getReadableDatabase();
            String str2 = this.f19537d;
            str2.getClass();
            String[] strArr = f19534e;
            Cursor cursorQuery = readableDatabase2 == null ? readableDatabase2.query(str2, strArr, null, null, null, null, null) : SQLiteInstrumentation.query(readableDatabase2, str2, strArr, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i2 = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new h(i2, string, f2.n(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i2, string);
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e2) {
            map.clear();
            sparseArray.clear();
            throw new DatabaseIOException(e2);
        }
    }

    public final void h(SQLiteDatabase sQLiteDatabase, h hVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        f2.p(hVar.f19533e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(hVar.f19530a));
        contentValues.put(PayU3DS2Constants.KEY, hVar.b);
        contentValues.put("metadata", byteArray);
        String str = this.f19537d;
        str.getClass();
        SQLiteInstrumentation.replaceOrThrow(sQLiteDatabase, str, null, contentValues);
    }

    public final void j(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
        String str = this.f19536c;
        str.getClass();
        com.google.android.exoplayer2.database.c.b(sQLiteDatabase, 1, str);
        String str2 = this.f19537d;
        str2.getClass();
        i(sQLiteDatabase, str2);
        String str3 = this.f19537d;
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(88, str3));
        sb.append("CREATE TABLE ");
        sb.append(str3);
        sb.append(" (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        SQLiteInstrumentation.execSQL(sQLiteDatabase, sb.toString());
    }
}

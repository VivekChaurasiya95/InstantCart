package com.mixpanel.android.mpmetrics;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f23546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f23548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f23549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f23551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23552i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f23553j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f23554a;

    static {
        StringBuilder sb = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table = MPDbAdapter$Table.EVENTS;
        sb.append(mPDbAdapter$Table.getName());
        sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f23546c = sb.toString();
        StringBuilder sb2 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table2 = MPDbAdapter$Table.PEOPLE;
        sb2.append(mPDbAdapter$Table2.getName());
        sb2.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f23547d = sb2.toString();
        StringBuilder sb3 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table3 = MPDbAdapter$Table.GROUPS;
        sb3.append(mPDbAdapter$Table3.getName());
        sb3.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f23548e = sb3.toString();
        StringBuilder sb4 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table4 = MPDbAdapter$Table.ANONYMOUS_PEOPLE;
        sb4.append(mPDbAdapter$Table4.getName());
        sb4.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f23549f = sb4.toString();
        f23550g = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table.getName() + " (created_at);";
        f23551h = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table2.getName() + " (created_at);";
        f23552i = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table3.getName() + " (created_at);";
        f23553j = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table4.getName() + " (created_at);";
    }

    public r(Context context, o oVar) {
        oVar.getClass();
        this.f23554a = new q(context, "mixpanel", oVar);
    }

    public final boolean a() {
        q qVar = this.f23554a;
        o oVar = qVar.f23544c;
        File file = qVar.f23543a;
        if (file.exists()) {
            return file.length() > Math.max(file.getUsableSpace(), (long) oVar.f23534e) || file.length() > ((long) oVar.f23535f);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090 A[PHI: r10
  0x0090: PHI (r10v5 android.database.Cursor) = (r10v4 android.database.Cursor), (r10v7 android.database.Cursor) binds: [B:29:0x008e, B:38:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v3 */
    public final int b(JSONObject jSONObject, String str, MPDbAdapter$Table mPDbAdapter$Table) throws Throwable {
        Cursor cursorRawQuery;
        q qVar = this.f23554a;
        if (a()) {
            coil3.svg.internal.a.w("MixpanelAPI.Database", "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        String name = mPDbAdapter$Table.getName();
        ?? r10 = 0;
        cursor = null;
        Cursor cursor = null;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = qVar.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
                    contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, str);
                    if (writableDatabase == null) {
                        writableDatabase.insert(name, null, contentValues);
                    } else {
                        SQLiteInstrumentation.insert(writableDatabase, name, null, contentValues);
                    }
                    String str2 = "SELECT COUNT(*) FROM " + name + " WHERE token='" + str + "'";
                    cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(str2, null) : SQLiteInstrumentation.rawQuery(writableDatabase, str2, null);
                    try {
                        cursorRawQuery.moveToFirst();
                        int i2 = cursorRawQuery.getInt(0);
                        cursorRawQuery.close();
                        qVar.close();
                        return i2;
                    } catch (SQLiteException unused) {
                        coil3.svg.internal.a.w("MixpanelAPI.Database", "Could not add Mixpanel data to table");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor = cursorRawQuery;
                        }
                        qVar.a();
                        if (cursor != null) {
                            cursor.close();
                        }
                        qVar.close();
                        return -1;
                    } catch (OutOfMemoryError unused2) {
                        cursor = cursorRawQuery;
                        coil3.svg.internal.a.w("MixpanelAPI.Database", "Out of memory when adding Mixpanel data to table");
                        if (cursor != null) {
                            cursor.close();
                        }
                        qVar.close();
                        return -1;
                    }
                } catch (Throwable th) {
                    r10 = name;
                    th = th;
                    if (r10 != 0) {
                        r10.close();
                    }
                    qVar.close();
                    throw th;
                }
            } catch (SQLiteException unused3) {
                cursorRawQuery = null;
            } catch (OutOfMemoryError unused4) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void c(MPDbAdapter$Table mPDbAdapter$Table, String str) {
        q qVar = this.f23554a;
        String name = mPDbAdapter$Table.getName();
        try {
            SQLiteDatabase writableDatabase = qVar.getWritableDatabase();
            String str2 = "token = '" + str + "'";
            if (writableDatabase == null) {
                writableDatabase.delete(name, str2, null);
            } else {
                SQLiteInstrumentation.delete(writableDatabase, name, str2, null);
            }
        } catch (SQLiteException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e2);
            qVar.a();
        } finally {
            qVar.close();
        }
    }

    public final void d(long j2, MPDbAdapter$Table mPDbAdapter$Table) {
        q qVar = this.f23554a;
        String name = mPDbAdapter$Table.getName();
        try {
            SQLiteDatabase writableDatabase = qVar.getWritableDatabase();
            String str = "created_at <= " + j2;
            if (writableDatabase == null) {
                writableDatabase.delete(name, str, null);
            } else {
                SQLiteInstrumentation.delete(writableDatabase, name, str, null);
            }
        } catch (SQLiteException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e2);
            qVar.a();
        } finally {
            qVar.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0130  */
    public final String[] e(MPDbAdapter$Table mPDbAdapter$Table, String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        Cursor cursorRawQuery2;
        String strValueOf;
        String string;
        String string2;
        String name = mPDbAdapter$Table.getName();
        q qVar = this.f23554a;
        SQLiteDatabase readableDatabase = qVar.getReadableDatabase();
        Cursor cursor2 = null;
        try {
            String str2 = "SELECT * FROM " + name + " WHERE token = '" + str + "' ";
            String str3 = "SELECT COUNT(*) FROM " + name + " WHERE token = '" + str + "' ";
            String strConcat = str2.concat("ORDER BY created_at ASC LIMIT " + Integer.toString(qVar.f23544c.n));
            cursorRawQuery2 = readableDatabase == null ? readableDatabase.rawQuery(strConcat, null) : SQLiteInstrumentation.rawQuery(readableDatabase, strConcat, null);
            try {
                cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str3, null) : SQLiteInstrumentation.rawQuery(readableDatabase, str3, null);
                try {
                    try {
                        cursorRawQuery.moveToFirst();
                        strValueOf = String.valueOf(cursorRawQuery.getInt(0));
                        try {
                            JSONArray jSONArray = new JSONArray();
                            string2 = null;
                            while (cursorRawQuery2.moveToNext()) {
                                if (cursorRawQuery2.isLast()) {
                                    string2 = cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                                }
                                try {
                                    jSONArray.put(new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)));
                                } catch (JSONException unused) {
                                }
                            }
                            string = jSONArray.length() > 0 ? JSONArrayInstrumentation.toString(jSONArray) : null;
                            qVar.close();
                            cursorRawQuery2.close();
                            cursorRawQuery.close();
                        } catch (SQLiteException e2) {
                            cursor = cursorRawQuery;
                            e = e2;
                            try {
                                coil3.svg.internal.a.x("MixpanelAPI.Database", "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                                qVar.close();
                                if (cursorRawQuery2 != null) {
                                    cursorRawQuery2.close();
                                }
                                if (cursor != null) {
                                    cursor.close();
                                }
                                string = null;
                                string2 = null;
                            } catch (Throwable th) {
                                th = th;
                                cursorRawQuery = cursor;
                                cursor2 = cursorRawQuery2;
                                qVar.close();
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                throw th;
                            }
                        }
                    } catch (SQLiteException e3) {
                        cursor = cursorRawQuery;
                        e = e3;
                        strValueOf = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursorRawQuery2;
                    qVar.close();
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e = e4;
                cursor = null;
                strValueOf = null;
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        } catch (SQLiteException e5) {
            e = e5;
            cursor = null;
            cursorRawQuery2 = null;
            strValueOf = null;
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
            qVar.close();
            if (cursor2 != null) {
                cursor2.close();
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (string2 == null || string == null) {
            return null;
        }
        return new String[]{string2, string, strValueOf};
    }

    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int f(String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        q qVar = this.f23554a;
        if (a()) {
            coil3.svg.internal.a.w("MixpanelAPI.Database", "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        Cursor cursor2 = null;
        cursor2 = null;
        int i2 = -1;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = qVar.getWritableDatabase();
                    String str3 = "SELECT * FROM " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName() + " WHERE token = '" + str + "'";
                    cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery(str3, null) : SQLiteInstrumentation.rawQuery(writableDatabase, str3, null);
                    try {
                        writableDatabase.beginTransaction();
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("created_at", Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("created_at") >= 0 ? cursorRawQuery.getColumnIndex("created_at") : 2)));
                                    contentValues.put("automatic_data", Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("automatic_data") >= 0 ? cursorRawQuery.getColumnIndex("automatic_data") : 3)));
                                    contentValues.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN) >= 0 ? cursorRawQuery.getColumnIndex(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN) : 4));
                                    JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1));
                                    try {
                                        jSONObject.put("$distinct_id", str2);
                                        contentValues.put("data", JSONObjectInstrumentation.toString(jSONObject));
                                        SQLiteInstrumentation.insert(writableDatabase, MPDbAdapter$Table.PEOPLE.getName(), null, contentValues);
                                        int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0);
                                        SQLiteInstrumentation.delete(writableDatabase, MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName(), "_id = " + i3, null);
                                        i2++;
                                    } catch (JSONException unused) {
                                    }
                                } catch (JSONException unused2) {
                                }
                            } catch (Throwable th) {
                                writableDatabase.endTransaction();
                                throw th;
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        cursorRawQuery.close();
                    } catch (SQLiteException e2) {
                        e = e2;
                        coil3.svg.internal.a.x("MixpanelAPI.Database", "Could not push anonymous updates records from " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName() + ". Re-initializing database.", e);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor2 = cursorRawQuery;
                        }
                        qVar.a();
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = " WHERE token = '";
                    if (cursor != 0) {
                        cursor.close();
                    }
                    qVar.close();
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorRawQuery = null;
            }
            qVar.close();
            return i2;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
            if (cursor != 0) {
                cursor.close();
            }
            qVar.close();
            throw th;
        }
    }
}

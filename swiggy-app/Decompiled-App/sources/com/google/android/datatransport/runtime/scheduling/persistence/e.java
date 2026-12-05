package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16817a = 0;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16818c;

    public /* synthetic */ e(long j2, com.google.android.datatransport.runtime.j jVar) {
        this.b = j2;
        this.f16818c = jVar;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    /* JADX INFO: renamed from: apply */
    public final Object mo1apply(Object obj) {
        int i2 = this.f16817a;
        long j2 = this.b;
        Object obj2 = this.f16818c;
        switch (i2) {
            case 0:
                com.google.android.datatransport.runtime.j jVar = (com.google.android.datatransport.runtime.j) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j2));
                String str = jVar.f16750a;
                Priority priority = jVar.f16751c;
                String[] strArr = {str, String.valueOf(com.google.android.datatransport.runtime.util.a.a(priority))};
                if ((sQLiteDatabase == null ? sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabase, "transport_contexts", contentValues, "backend_name = ? and priority = ?", strArr)) < 1) {
                    contentValues.put("backend_name", str);
                    contentValues.put(HexAttribute.HEX_ATTR_THREAD_PRI, Integer.valueOf(com.google.android.datatransport.runtime.util.a.a(priority)));
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.insert("transport_contexts", null, contentValues);
                    } else {
                        SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", null, contentValues);
                    }
                }
                return null;
            default:
                j jVar2 = (j) obj2;
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) obj;
                jVar2.getClass();
                String[] strArr2 = {String.valueOf(j2)};
                Cursor cursorRawQuery = sQLiteDatabase2 == null ? sQLiteDatabase2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr2) : SQLiteInstrumentation.rawQuery(sQLiteDatabase2, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr2);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        jVar2.q(cursorRawQuery.getInt(0), LogEventDropped$Reason.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                return Integer.valueOf(sQLiteDatabase2 == null ? sQLiteDatabase2.delete("events", "timestamp_ms < ?", strArr2) : SQLiteInstrumentation.delete(sQLiteDatabase2, "events", "timestamp_ms < ?", strArr2));
        }
    }

    public /* synthetic */ e(j jVar, long j2) {
        this.f16818c = jVar;
        this.b = j2;
    }
}
